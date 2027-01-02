import { useState } from 'react'
import type { FormEvent } from 'react'
import { Link } from 'react-router'
import { register } from '../api/registrationApi'
import type { RegistrationRole } from '../types'

const inputClassName = `
    min-w-0 w-full rounded-sm bg-surface-secondary px-2 py-1.5
    focus:outline-2 focus:outline-primary
`

const labelClassName = `
    grid grid-cols-[120px_1fr] items-center gap-2
`

export function RegistrationForm() {
    const [error, setError] = useState('')
    const [success, setSuccess] = useState(false)
    const [submitting, setSubmitting] = useState(false)

    async function handleSubmit(event: FormEvent<HTMLFormElement>) {
        event.preventDefault()

        const formData = new FormData(event.currentTarget)

        setError('')
        setSubmitting(true)

        try {
            await register({
                firstName: String(formData.get('firstName')),
                lastName: String(formData.get('lastName')),
                email: String(formData.get('email')),
                phoneNumber: String(formData.get('phoneNumber')) || null,
                password: String(formData.get('password')),
                role: formData.get('role') as RegistrationRole,
            })

            setSuccess(true)
        } catch (error) {
            setError(
                error instanceof Error
                    ? error.message
                    : 'Registration failed',
            )
        } finally {
            setSubmitting(false)
        }
    }

    if (success) {
        return (
            <div className="flex flex-col gap-3 rounded-lg bg-surface p-5">
                <p role="status" className="text-success">
                    Registration successful
                </p>

                <Link to="/login" className="text-primary underline">
                    Continue to login
                </Link>
            </div>
        )
    }

    return (
        <form
            className="flex flex-col gap-3 rounded-lg bg-surface p-5"
            onSubmit={handleSubmit}
        >
            <h2 className="mb-2 text-xl font-bold">Registration</h2>

            <label className={labelClassName}>
                First name
                <input
                    className={inputClassName}
                    name="firstName"
                    required
                    maxLength={50}
                />
            </label>

            <label className={labelClassName}>
                Last name
                <input
                    className={inputClassName}
                    name="lastName"
                    required
                    maxLength={50}
                />
            </label>

            <label className={labelClassName}>
                Email
                <input
                    className={inputClassName}
                    name="email"
                    type="email"
                    required
                    maxLength={254}
                />
            </label>

            <label className={labelClassName}>
                Phone number*
                <input
                    className={inputClassName}
                    name="phoneNumber"
                    type="tel"
                    pattern="[0-9]{9}"
                    maxLength={9}
                />
            </label>

            <label className={labelClassName}>
                Password
                <input
                    className={inputClassName}
                    name="password"
                    type="password"
                    required
                    minLength={15}
                    maxLength={128}
                    autoComplete="new-password"
                />
            </label>

            <label className={labelClassName}>
                Role
                <select
                    className={inputClassName}
                    name="role"
                    defaultValue="RIDER"
                >
                    <option value="RIDER">Rider</option>
                    <option value="STABLE_OWNER">Stable owner</option>
                </select>
            </label>

            {error && <p role="alert" className="text-error">{error}</p>}

            <button
                type="submit"
                disabled={submitting}
                className="self-end cursor-pointer rounded-sm bg-primary
           px-6 py-2 text-on-primary
           hover:bg-primary-hover disabled:opacity-50"
            >
                {submitting ? 'Registering...' : 'Register'}
            </button>
            <p className="text-sm text-text-secondary">
                Already have an account?{' '}
                <Link to="/login" className="text-primary underline">
                    Login
                </Link>
            </p>
        </form>
    )}