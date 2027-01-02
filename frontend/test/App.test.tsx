import { render, screen } from '@testing-library/react'
import { describe, expect, it } from 'vitest'
import App from '../src/App.tsx'

describe('App', () => {
    it('displays the application name', () => {
        render(<App />)

        expect(
            screen.getByRole('heading', { name: 'SaddleUp' }),
        ).toBeInTheDocument()
    })
})