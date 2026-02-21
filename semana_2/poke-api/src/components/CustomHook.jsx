import React from "react";
import { Loading } from "./loading";
import { useCounter } from "../hooks/useCounter";
import { useFetch } from "../hooks/useFetch";
import { Card } from "./card";

export const CustomHook = () => {
    const {
        counter: pokemonId,
        increment: nextPokemon,
        decrement: prevPokemon,
        reset: resetPokemon,
    } = useCounter(1);
    const {
        data: pokemon,
        isLoading: pokemonLoading,
        hasError: pokemonError,
    } = useFetch(`https://pokeapi.co/api/v2/pokemon/${pokemonId}`);

    const {
        counter: movieIndex,
        increment: nextMovie,
        decrement: prevMovie,
        reset: resetMovie,
    } = useCounter(1);
    const {
        data: moviesData,
        isLoading: moviesLoading,
        hasError: moviesError,
    } = useFetch("https://ghibliapi.vercel.app/films");

    const sprites = pokemon?.sprites ? [
        pokemon.sprites.front_default,
        pokemon.sprites.back_default,
        pokemon.sprites.front_shiny,
        pokemon.sprites.back_shiny,
        pokemon.sprites.other?.["official-artwork"]?.front_default,
        pokemon.sprites.other?.home?.front_default,
    ].filter(Boolean) : [];

    const movies = Array.isArray(moviesData) ? moviesData : [];
    const movieSafeIndex = movies.length
        ? ((movieIndex - 1) % movies.length + movies.length) % movies.length
        : 0;
    const currentMovie = movies.length ? movies[movieSafeIndex] : null;
    const movieSprites = currentMovie?.image
        ? [currentMovie.image]
        : currentMovie?.movie_banner
          ? [currentMovie.movie_banner]
          : [];

    const handleNextPokemon = () => {
        nextPokemon();
    };

    const handlePrevPokemon = () => {
        if (pokemonId > 1) {
            prevPokemon();
        }
    };

    return (
        <main className="page">
            <header className="hero">
                <div className="hero__eyebrow">Explorador visual</div>
                <h1 className="hero__title">Poke & Pelis</h1>
                <p className="hero__subtitle">
                    Navega por pokemones y peliculas con controles rapidos.
                </p>
            </header>

            <section className="panel">
                <div className="panel__header">
                    <div>
                        <h2>Informacion de API de Pokemon</h2>
                        <p className="panel__meta">#{pokemonId} • {pokemon?.name || 'Cargando...'}</p>
                    </div>
                    <div className="controls">
                        <button className="btn" onClick={handlePrevPokemon} disabled={pokemonId <= 1}>
                            Anterior
                        </button>
                        <button className="btn btn--primary" onClick={handleNextPokemon}>
                            Siguiente
                        </button>
                        <button className="btn btn--ghost" onClick={resetPokemon}>Reset</button>
                    </div>
                </div>
                <div className="panel__body">
                    {pokemonLoading && !pokemon ? (
                        <Loading />
                    ) : pokemon ? (
                        <>
                            {pokemonLoading && <Loading />}
                            <Card
                                id={pokemon.id}
                                name={pokemon.name}
                                sprites={sprites}
                            />
                        </>
                    ) : pokemonError ? (
                        <p className="panel__error">Error: {pokemonError}</p>
                    ) : (
                        <p className="panel__empty">No data available</p>
                    )}
                </div>
            </section>

            <section className="panel panel--movies">
                <div className="panel__header">
                    <div>
                        <h2>Informacion de API de Peliculas</h2>
                        <p className="panel__meta">
                            {currentMovie?.title || 'Cargando...'}
                        </p>
                    </div>
                    <div className="controls">
                        <button className="btn" onClick={prevMovie}>
                            Anterior
                        </button>
                        <button className="btn btn--primary" onClick={nextMovie}>
                            Siguiente
                        </button>
                        <button className="btn btn--ghost" onClick={resetMovie}>Reset</button>
                    </div>
                </div>
                <div className="panel__body">
                    {moviesLoading && !currentMovie ? (
                        <Loading />
                    ) : currentMovie ? (
                        <>
                            {moviesLoading && <Loading />}
                            <Card
                                id={currentMovie.id}
                                name={currentMovie.title}
                                sprites={movieSprites}
                            />
                        </>
                    ) : moviesError ? (
                        <p className="panel__error">Error: {moviesError}</p>
                    ) : (
                        <p className="panel__empty">No data available</p>
                    )}
                </div>
            </section>
        </main>
    )
}