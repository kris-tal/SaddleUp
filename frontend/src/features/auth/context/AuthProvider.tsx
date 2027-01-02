import { useEffect, useState, type ReactNode } from 'react'
import { AuthContext } from './AuthContext'
import * as authApi from '../api/authApi'
import type { LoginRequest, UserProfile } from '../types'

export function AuthProvider({ children }: { children: ReactNode }) {
    const [user, setUser] = useState<UserProfile | null>(null)
    const [loading, setLoading] = useState(true)
    const [error, setError] = useState<string | null>(null)

    useEffect(() => {
        let cancelled = false

        authApi.getCurrentUser()
            .then(user => {
                if (!cancelled) {
                    setUser(user)
                }
            })
            .catch(() => {
                if (!cancelled) {
                    setError('Failed to restore session')
                }
            })
            .finally(() => {
                if (!cancelled) {
                    setLoading(false)
                }
            })

        return () => {
            cancelled = true
        }
    }, [])

    async function login(request: LoginRequest) {
        await authApi.login(request)

        const currentUser = await authApi.getCurrentUser()

        if (!currentUser) {
            throw new Error('Failed to establish session')
        }

        setUser(currentUser)
        setError(null)
    }

    async function logout() {
        await authApi.logout()
        setUser(null)
        setError(null)
    }

    return (
        <AuthContext.Provider value={{
            user,
            loading,
            error,
            login,
            logout,
        }}>
            {children}
        </AuthContext.Provider>
    )
}