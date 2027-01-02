import { Navigate, Route, Routes } from 'react-router'
import {RegistrationForm} from "./features/auth/components/RegistrationForm.tsx";
import { LoginForm } from './features/auth/components/LoginForm'
import { ProtectedRoute } from './features/auth/components/ProtectedRoute'
import { useAuth } from './features/auth/context/AuthContext'
import { homeRoutes } from './features/auth/routes'
import {AppHeader} from "./features/auth/components/AppHeader.tsx";

function App() {
    const { user, loading, error } = useAuth()

    return (
        <div className="min-h-screen bg-background text-text">
            <AppHeader />

            <main className="mx-auto max-w-lg px-4 py-8">
                {loading ? (
                    <p>Loading...</p>
                ) : error ? (
                    <p role="alert" className="text-error">{error}</p>
                ) : (
                    <Routes>
                        <Route
                            path="/"
                            element={
                                <Navigate
                                    to={user ? homeRoutes[user.role] : '/login'}
                                    replace
                                />
                            }
                        />

                        <Route
                            path="/login"
                            element={
                                user
                                    ? <Navigate to={homeRoutes[user.role]} replace />
                                    : <LoginForm />
                            }
                        />

                        <Route
                            path="/register"
                            element={
                                user
                                    ? <Navigate to={homeRoutes[user.role]} replace />
                                    : <RegistrationForm />
                            }
                        />

                        <Route element={<ProtectedRoute role="RIDER" />}>
                            <Route
                                path="/rider"
                                element={<h2>Rider dashboard</h2>}
                            />
                        </Route>

                        <Route element={<ProtectedRoute role="STABLE_OWNER" />}>
                            <Route
                                path="/owner"
                                element={<h2>Stable owner dashboard</h2>}
                            />
                        </Route>

                        <Route element={<ProtectedRoute role="ADMIN" />}>
                            <Route
                                path="/admin"
                                element={<h2>Admin dashboard</h2>}
                            />
                        </Route>

                        <Route path="*" element={<Navigate to="/" replace />} />
                    </Routes>
                )}
            </main>
        </div>
    )
}

export default App