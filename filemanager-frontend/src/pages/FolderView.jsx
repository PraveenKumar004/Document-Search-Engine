import { useParams, useNavigate } from "react-router-dom"
import "../styles/FolderView.css"

export default function FolderView() {
  const { folderId } = useParams()
  const navigate = useNavigate()

  // 🔹 Dummy folder files (API-ready)
  const folderFiles = {
    work: [
      { id: 1, name: "Project.pdf", type: "pdf", size: "1.4 MB" },
      { id: 2, name: "Meeting.txt", type: "txt", size: "420 KB" },
    ],
    personal: [
      { id: 3, name: "Resume.docx", type: "docx", size: "2.1 MB" },
    ],
    college: [
      { id: 4, name: "Notes.pdf", type: "pdf", size: "3.2 MB" },
      { id: 5, name: "Syllabus.txt", type: "txt", size: "280 KB" },
    ],
  }

  const files = folderFiles[folderId] || []

  return (
    <div className="folderview-container">
      <h2 className="folderview-title">
        Folder: {folderId.charAt(0).toUpperCase() + folderId.slice(1)}
      </h2>

      {files.length === 0 ? (
        <p>No files found</p>
      ) : (
        <div className="file-grid">
          {files.map(file => (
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
