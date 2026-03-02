import { Link, useNavigate } from "react-router-dom"
import { useState } from "react"
import axios from "axios"
import "../styles/Navbar.css"

export default function Navbar() {
  const [selectedFile, setSelectedFile] = useState(null)
  const [message, setMessage] = useState("")
  const navigate = useNavigate()

  const handleFileChange = (e) => {
    setSelectedFile(e.target.files[0])
    setMessage("")
  }

  const handleUpload = async () => {
    if (!selectedFile) {
      setMessage("Please select a file")
      return
    }

    const formData = new FormData()
    formData.append("file", selectedFile)

    try {
      const res = await axios.post(
        "http://localhost:5000/api/files/upload",
        formData,
        {
          headers: {
            "Content-Type": "multipart/form-data",
          },
        }
      )

      setMessage(
        `Uploaded! Category: ${res.data.category}`
      )

    } catch (err) {
      setMessage("Upload failed")
    }

    setSelectedFile(null)
  }

  const handleLogout = () => {
    localStorage.removeItem("token")
    navigate("/login")
  }

  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-dark px-4">
      <Link className="navbar-brand" to="/">MyDrive</Link>

      {/* File Upload */}
      <div className="upload-wrapper">
        <input
          type="file"
          className="form-control upload-box"
          onChange={handleFileChange}
        />
        <button
          className="btn btn-success upload-btn"
          onClick={handleUpload}
        >
          Upload
        </button>
      </div>

      <div className="nav-links">
        <Link to="/favorites">Favorites</Link>
        <Link to="/folders">Folders</Link>
        <Link to="/profile">Profile</Link>

        {/* Logout Button */}
        <button className="btn btn-danger ms-3" onClick={handleLogout}>
          Logout
        </button>
      </div>

      {message && <span className="upload-msg">{message}</span>}
    </nav>
  )
}