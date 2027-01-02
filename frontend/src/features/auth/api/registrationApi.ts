import type {
    RegistrationRequest,
    RegistrationResponse,
} from '../types'

export async function register(
    request: RegistrationRequest,
): Promise<RegistrationResponse> {
    const response = await fetch('/api/auth/register', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(request),
    })

    if (response.status === 409) {
        throw new Error('Email address is already registered')
    }

    if (response.status === 400) {
        throw new Error('Invalid registration data')
    }

    if (!response.ok) {
        throw new Error(`Registration failed (HTTP ${response.status})`)
    }

    return response.json()
}