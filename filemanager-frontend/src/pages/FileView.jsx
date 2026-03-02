import { useParams } from "react-router-dom"
import { useState } from "react"
import "../styles/FileView.css"

export default function FileView() {
  const { type, name } = useParams()
  const [isFavorite, setIsFavorite] = useState(false)

  const getIcon = () => {
    if (type === "pdf") return "📄"
    if (type === "txt") return "📝"
    if (type === "docx") return "📃"
    return "📁"
  }

  const toggleFavorite = () => {
    setIsFavorite(!isFavorite)

    // 🔐 API READY (use later)
    /*
    axios.post("YOUR_FAVORITE_API", {
      fileName: name,
      fileType: type,
      favorite: !isFavorite
    })
    */
  }

  return (
    <div className="fileview-container">
      <div className="fileview-card">
        <div className="fileview-icon">{getIcon()}</div>

        <h3 className="fileview-name">{name}</h3>
        <p className="fileview-type">File Type: {type.toUpperCase()}</p>

        {/* Favorite Button */}
        <button
          className={`favorite-btn ${isFavorite ? "active" : ""}`}
          onClick={toggleFavorite}
        >
          {isFavorite ? "⭐ Added to Favorites" : "☆ Mark as Favorite"}
        </button>

        <div className="fileview-preview">
          <p>🔍 File preview will appear here</p>
          <small>(Connect PDF / DOC viewer later)</small>
        </div>
      </div>
    </div>
  )
}
