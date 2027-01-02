import { useState, type FormEvent } from 'react'
import { Link } from 'react-router'
import { useAuth } from '../context/AuthContext'

const inputClassName = `
    min-w-0 w-full rounded-sm bg-surface-secondary
    px-2 py-1.5 focus:outline-2 focus:outline-primary
`

const labelClassName = 'grid grid-cols-[120px_1fr] items-center gap-2'

export function LoginForm() {
    const { login } = useAuth()
    const [error, setError] = useState('')
    const [submitting, setSubmitting] = useState(false)

    async function handleSubmit(event: FormEvent<HTMLFormElement>) {
        event.preventDefault()

        const formData = new FormData(event.currentTarget)

        setError('')
        setSubmitting(true)

        try {
            await login({
                email: String(formData.get('email')),
                password: String(formData.get('password')),
            })
        } catch (error) {
            setError(
                error instanceof Error ? error.message : 'Login failed'
            )
        } finally {
            setSubmitting(false)
        }
    }

    return (
        <form
            onSubmit={handleSubmit}
            className="flex flex-col gap-3 rounded-lg bg-surface p-5"
        >
            <h2 className="mb-2 text-xl font-bold">Login</h2>

            <label className={labelClassName}>
                Email
                <input
                    name="email"
                    type="email"
                    autoComplete="username"
                    required
                    className={inputClassName}
                />
            </label>

            <label className={labelClassName}>
                Password
                <input
                    name="password"
                    type="password"
                    autoComplete="current-password"
                    required
                    className={inputClassName}
                />
            </label>

            {error && (
                <p role="alert" className="text-error">{error}</p>
            )}

            <button
                type="submit"
                disabled={submitting}
                className="self-end cursor-pointer rounded-sm bg-primary
                    px-6 py-2 text-on-primary hover:bg-primary-hover
                    disabled:opacity-50"
            >
                {submitting ? 'Logging in...' : 'Login'}
            </button>

            <p className="text-sm text-text-secondary">
                Don't have an account?{' '}
                <Link to="/register" className="text-primary underline">
                    Register
                </Link>
            </p>
        </form>
    )
}