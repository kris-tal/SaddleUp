import {createContext, useContext} from 'react'
import type { LoginRequest, UserProfile } from '../types'

export interface AuthContextValue {
    user: UserProfile | null
    loading: boolean
    error: string | null
    login: (request: LoginRequest) => Promise<void>
    logout: () => Promise<void>
}

export const AuthContext = createContext<AuthContextValue | null>(null)

export function useAuth() {
    const context = useContext(AuthContext)

    if (!context) {
        throw new Error('useAuth must be used within AuthProvider')
    }

    return context
}