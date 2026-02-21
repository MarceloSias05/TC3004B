export const Card = ({ id, name, sprites = [] }) => {
    return (
        <section className="card-grid">
            <h3 className="text-capitalize">#{id} - {name}</h3>
            <div className="card-grid">
                {sprites.map((sprite) => (
                    <img src={sprite} key={sprite} alt={name} />
                ))}
            </div>
        </section>
    )
}