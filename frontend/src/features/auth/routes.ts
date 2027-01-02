import type { Role } from './types'

export const homeRoutes: Record<Role, string> = {
    RIDER: '/rider',
    STABLE_OWNER: '/owner',
    ADMIN: '/admin',
}