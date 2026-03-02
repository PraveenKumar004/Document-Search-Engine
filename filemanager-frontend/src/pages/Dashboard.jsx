import { useEffect, useState } from "react"
import axios from "axios"
import { useNavigate } from "react-router-dom"
import "../styles/Dashboard.css"

export default function Dashboard() {
    const navigate = useNavigate()
    const [files, setFiles] = useState([])
    const [search, setSearch] = useState("")
    const [loading, setLoading] = useState(true)

//     const handleLogout = () => {
//     localStorage.removeItem("token")
//     window.location.href = "/login"
//   }

    useEffect(() => {
        // 🔁 USE DUMMY DATA FOR NOW
        loadDummyFiles()

        // 🔐 WHEN BACKEND IS READY → COMMENT ABOVE LINE
        // fetchFilesFromApi()
    }, [])

    /* ===============================
       DUMMY FILE DATA (TEMPORARY)
       =============================== */
    const loadDummyFiles = () => {
        const dummyFiles = [
            { id: 1, name: "Resume.pdf", type: "pdf", size: "1.2 MB" },
            { id: 2, name: "Project_Notes.txt", type: "txt", size: "850 KB" },
            { id: 3, name: "Report.docx", type: "docx", size: "2.1 MB" },
            { id: 4, name: "Invoice.pdf", type: "pdf", size: "640 KB" },
            { id: 5, name: "Ideas.txt", type: "txt", size: "300 KB" },
            { id: 6, name: "Presentation.docx", type: "docx", size: "3.4 MB" },
        ]

        setTimeout(() => {
            setFiles(dummyFiles)
            setLoading(false)
        }, 500) // simulate API delay
    }

    /* ===============================
       REAL API CALL (USE LATER)
       =============================== */
    /*
    const fetchFilesFromApi = async () => {
      try {
        const res = await axios.get("YOUR_API_URL_HERE")
  
        // expected backend format:
        // [{ id, name, type, size }]
  
        setFiles(res.data)
      } catch (error) {
        console.error("Failed to fetch files", error)
      } finally {
        setLoading(false)
      }
    }
    */

    const filteredFiles = files.filter(file =>
        file.name.toLowerCase().includes(search.toLowerCase())
    )

    return (
        <div className="dashboard-container">
            <h2 className="dashboard-title">Dashboard</h2>

            {/* Search Bar */}
            <div className="search-wrapper">
                <input
                    type="text"
                    className="search-input"
                    placeholder="Search files..."
                    value={search}
                    onChange={(e) => setSearch(e.target.value)}
                />
            </div>

            {/* File Section */}
            {loading ? (
                <p className="loading-text">Loading files...</p>
            ) : filteredFiles.length === 0 ? (
                <p className="loading-text">No files found</p>
            ) : (
                <div className="file-grid">
                    {filteredFiles.map(file => (
                        <div
                            className="file-card"
                            key={file.id}
                            onClick={() => navigate(`/file/${file.type}/${file.name}`)}
                        >
                            <div className="file-icon">
                                {file.type === "pdf" && "📄"}
                                {file.type === "txt" && "📝"}
                                {file.type === "docx" && "📃"}
                            </div>

                            <p className="file-name">{file.name}</p>
                            <p className="file-size">{file.size}</p>
                        </div>

                    ))}
                </div>
            )}
        </div>
    )
}
