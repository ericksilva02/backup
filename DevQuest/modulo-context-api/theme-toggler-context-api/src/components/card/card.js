import React, { useContext } from 'react'
import { ThemeContext } from '../../contexts/theme-context'

export const Card = () => {

    const { theme } = useContext(ThemeContext)

    return (
        <div style={{ color: theme.color, backgroundColor: theme.background }}>
            <h1>Título do card</h1>
            <p>Lorem ipsum domet sit som absai dum knoa abud, absai shalom adoca yamete kudasai shinderu</p>
        </div>
    )
}