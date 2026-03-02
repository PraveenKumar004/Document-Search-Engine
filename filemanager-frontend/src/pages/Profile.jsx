import { useState } from "react"
import "../styles/Profile.css"

export default function Profile() {
  const [currentPassword, setCurrentPassword] = useState("")
  const [newPassword, setNewPassword] = useState("")
  const [confirmPassword, setConfirmPassword] = useState("")
  const [message, setMessage] = useState("")

  const handleChangePassword = (e) => {
    e.preventDefault()

    if (newPassword !== confirmPassword) {
      setMessage("❌ New passwords do not match")
      return
    }

    // 🔐 API CALL READY (use later)
    /*
    axios.post("YOUR_API_URL", {
      currentPassword,
      newPassword
    })
    */

    setMessage("✅ Password changed successfully (dummy)")
    setCurrentPassword("")
    setNewPassword("")
    setConfirmPassword("")
  }

  return (
    <div className="profile-container">
      <div className="profile-card">
        <h2 className="profile-title">Profile</h2>

        {/* User Info */}
        <div className="profile-info">
          <p><b>Name:</b> Praveen Kumar</p>
          <p><b>Email:</b> user@email.com</p>
        </div>

        <hr />

        {/* Change Password */}
        <h4 className="section-title">Change Password</h4>

        {message && <p className="status-message">{message}</p>}

        <form onSubmit={handleChangePassword}>
          <input
            type="password"
            placeholder="Current Password"
            className="profile-input"
            value={currentPassword}
            onChange={(e) => setCurrentPassword(e.target.value)}
            required
          />

          <input
            type="password"
            placeholder="New Password"
            className="profile-input"
            value={newPassword}
            onChange={(e) => setNewPassword(e.target.value)}
            required
          />

          <input
            type="password"
            placeholder="Confirm New Password"
            className="profile-input"
            value={confirmPassword}
            onChange={(e) => setConfirmPassword(e.target.value)}
            required
          />

          <button className="profile-btn">Update Password</button>
        </form>
      </div>
    </div>
  )
}
