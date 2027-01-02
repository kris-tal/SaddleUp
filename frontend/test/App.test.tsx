import { render, screen } from '@testing-library/react'
import { describe, expect, it, vi } from 'vitest'
import { MemoryRouter } from 'react-router'
import { AuthContext } from '../src/features/auth/context/AuthContext'
import App from '../src/App'

describe('App', () => {
    it('displays the application name', () => {
        render(
            <MemoryRouter initialEntries={['/login']}>
                <AuthContext.Provider value={{
                    user: null,
                    loading: false,
                    error: null,
                    login: vi.fn(),
                    logout: vi.fn(),
                }}>
                    <App />
                </AuthContext.Provider>
            </MemoryRouter>
        )

        expect(
            screen.getByRole('heading', { name: 'SaddleUp' })
        ).toBeInTheDocument()
    })
})