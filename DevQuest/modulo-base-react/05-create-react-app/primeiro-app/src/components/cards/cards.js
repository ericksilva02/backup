import Card from '../card/card'

const cardsTitle = ['Title card 1', 'Title card 2', 'Title card 3']

const showCardColor = (color) => {
    console.log(color)
}

const Cards = () => {
    return (
        <div>
            <h2>My cards</h2>

            <div>
                {
                    cardsTitle.map((cardTitle, index) => (
                        <Card key={cardTitle} showCardColor={showCardColor}>
                            <h3>{cardTitle}</h3>
                            <p>This is a text of the card 1</p>
                        </Card>
                    )
                    )
                }

                <Card color='blue' showCardColor={showCardColor}>
                    <h3>Card with blue backgorund</h3>
                    <p>This is a text of the card 1</p>
                </Card>
            </div>
        </div>
    )
}

export default Cards