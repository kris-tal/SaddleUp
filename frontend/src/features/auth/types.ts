export type RegistrationRole = 'RIDER' | 'STABLE_OWNER'

export interface RegistrationRequest {
    firstName: string
    lastName: string
    email: string
    phoneNumber: string | null
    password: string
    role: RegistrationRole
}

export interface RegistrationResponse {
    userId: string
}