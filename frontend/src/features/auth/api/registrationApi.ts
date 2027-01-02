import type {
    RegistrationRequest,
    RegistrationResponse
} from '../types';
import { getCsrfToken } from '../../../lib/api/csrf';

export async function register(
    request: RegistrationRequest
): Promise<RegistrationResponse> {
    const csrf = await getCsrfToken();

    const response = await fetch('/api/auth/register', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            [csrf.headerName]: csrf.token
        },
        body: JSON.stringify(request)
    });

    if (response.status === 409) {
        throw new Error('Email address is already registered');
    }

    if (response.status === 400) {
        throw new Error('Invalid registration data');
    }

    if (!response.ok) {
        throw new Error('Registration failed');
    }

    return response.json();
}