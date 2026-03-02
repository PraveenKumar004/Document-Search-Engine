import { useNavigate } from "react-router-dom"
import "../styles/Folders.css"

export default function Folders() {
  const navigate = useNavigate()

  // 🔹 Dummy folders (replace with API later)
  const folders = [
    { id: "work", name: "Work" },
    { id: "personal", name: "Personal" },
    { id: "college", name: "College" },
  ]

  return (
    <div className="folders-container">
      <h2 className="folders-title">Folders</h2>

      <div className="folder-grid">
        {folders.map(folder => (
          <div
            key={folder.id}
            className="folder-card"
            onClick={() => navigate(`/folders/${folder.id}`)}
          >
            📁
            <p>{folder.name}</p>
          </div>
        ))}
      </div>
    </div>
  )
}
