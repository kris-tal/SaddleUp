import { getCsrfToken } from '../../../lib/api/csrf'
import type { LoginRequest, UserProfile } from '../types'

export async function login(request: LoginRequest): Promise<void> {
    const csrf = await getCsrfToken()

    const response = await fetch('/api/auth/login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
            [csrf.headerName]: csrf.token,
        },
        body: new URLSearchParams({
            email: request.email,
            password: request.password,
        }),
    })

    if (response.status === 401) {
        throw new Error('Invalid email or password')
    }

    if (!response.ok) {
        throw new Error('Login failed')
    }
}

export async function logout(): Promise<void> {
    const csrf = await getCsrfToken()

    const response = await fetch('/api/auth/logout', {
        method: 'POST',
        headers: {
            [csrf.headerName]: csrf.token,
        },
    })

    if (!response.ok) {
        throw new Error('Logout failed')
    }
}

export async function getCurrentUser(): Promise<UserProfile | null> {
    const response = await fetch('/api/users/me')

    if (response.status === 401) {
        return null
    }

    if (!response.ok) {
        throw new Error('Failed to retrieve user profile')
    }

    return response.json()
}