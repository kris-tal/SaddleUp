import { useState } from 'react'
import { useAuth } from "../context/AuthContext.tsx";

export function AppHeader() {
    const { user, logout } = useAuth()
    const [submitting, setSubmitting] = useState(false)
    const [error, setError] = useState('')

    async function handleLogout() {
        setSubmitting(true)
        setError('')

        try {
            await logout()
        } catch {
            setError('Logout failed')
        } finally {
            setSubmitting(false)
        }
    }

    return (
        <header className="bg-primary px-6 py-3 text-on-primary">
            <div className="flex items-center justify-between gap-4">
                <h1 className="text-2xl font-bold">SaddleUp</h1>

                {user && (
                    <div className="flex items-center gap-4">
                        <span>
                            {user.firstName} {user.lastName}
                        </span>

                        <button
                            type="button"
                            onClick={handleLogout}
                            disabled={submitting}
                            className="cursor-pointer rounded-sm bg-primary-hover
                            px-4 py-1.5 text-on-primary
                            hover:bg-primary-light hover:text-primary
                            disabled:opacity-50"
                        >
                            {submitting ? 'Logging out...' : 'Logout'}
                        </button>
                    </div>
                )}
            </div>

            {error && (
                <p role="alert" className="mt-2 text-sm">
                    {error}
                </p>
            )}
        </header>
    )
}