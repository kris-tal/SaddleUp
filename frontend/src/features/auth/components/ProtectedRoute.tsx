import { Navigate, Outlet} from 'react-router'
import { useAuth } from '../context/AuthContext'
import { homeRoutes } from '../routes'
import type { Role } from '../types'

interface ProtectedRouteProps {
    role: Role
}

export function ProtectedRoute({ role }: ProtectedRouteProps) {
    const { user } = useAuth()

    if (!user) {
        return <Navigate to="/login" replace />
    }

    if (user.role !== role) {
        return <Navigate to={homeRoutes[user.role]} replace />
    }

    return <Outlet />
}