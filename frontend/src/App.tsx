import {RegistrationForm} from "./features/auth/components/RegistrationForm.tsx";


function App() {
    return (
        <div className="min-h-screen bg-background text-text">
            <header className="bg-primary px-6 py-3 text-on-primary">
                <h1 className="text-2xl font-bold">SaddleUp</h1>
            </header>

            <main className="mx-auto max-w-lg px-4 py-8">
                <RegistrationForm />
            </main>
        </div>
    )
}

export default App