import { useNavigate } from "react-router-dom"
import "../styles/Favorites.css"

export default function Favorites() {
  const navigate = useNavigate()

  // ⭐ Dummy favorite files (replace with API later)
  const favoriteFiles = [
    { id: 1, name: "Resume.pdf", type: "pdf", size: "1.2 MB" },
    { id: 2, name: "Project_Plan.docx", type: "docx", size: "2.8 MB" },
    { id: 3, name: "Daily_Notes.txt", type: "txt", size: "650 KB" },
  ]

  return (
    <div className="favorites-container">
      <h2 className="favorites-title">Favorites</h2>

      {favoriteFiles.length === 0 ? (
        <p>No favorite files</p>
      ) : (
        <div className="file-grid">
          {favoriteFiles.map(file => (
            <div
              key={file.id}
              className="file-card"
              onClick={() =>
                navigate(`/file/${file.type}/${file.name}`)
              }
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
