export type Role = 'RIDER' | 'STABLE_OWNER' | 'ADMIN'

export type RegistrationRole = Exclude<Role, 'ADMIN'>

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

export interface LoginRequest {
    email: string
    password: string
}

export interface UserProfile {
    id: string
    firstName: string
    lastName: string
    email: string
    phoneNumber: string | null
    role: Role
    version: number
}