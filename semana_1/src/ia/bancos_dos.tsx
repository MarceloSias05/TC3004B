import { useState } from "react";
import { bancos } from "../clases/banco.js";

// Tipo para banco
type Banco = {
    id: number;
    name: string;
    country: string;
};

// Componente que usa el archivo de importación bancos.js
const BancosDos = () => {
    const [searchId, setSearchId] = useState<string>("");
    const [selectedCountry, setSelectedCountry] = useState<string>("all");

    // Función para buscar banco por ID
    const getBancoById = (id: number) => {
        const banco = bancos.find((b: Banco) => b.id === id);
        return banco ? banco.name : "Banco no encontrado";
    };

    // Obtener países únicos para el filtro
    const uniqueCountries: string[] = Array.from(new Set(bancos.map((b: Banco) => b.country)));

    // Filtrar bancos por país
    const filteredBancos = selectedCountry === "all" 
        ? bancos 
        : bancos.filter((b: Banco) => b.country === selectedCountry);

    return (
        <div style={{ padding: "20px", fontFamily: "Arial, sans-serif", backgroundColor: "#fff", color: "#333", minHeight: "100vh" }}>
            <h1 style={{ color: "#1976d2" }}>Gestión de Bancos</h1>
            
            {/* Sección de búsqueda por ID */}
            <div style={{ marginBottom: "20px", padding: "15px", backgroundColor: "#f0f0f0", borderRadius: "5px" }}>
                <h2>Buscar Banco por ID</h2>
                <input
                    type="number"
                    placeholder="Ingresa el ID del banco"
                    value={searchId}
                    onChange={(e) => setSearchId(e.target.value)}
                    style={{ padding: "8px", marginRight: "10px", width: "200px" }}
                />
                {searchId && (
                    <p style={{ marginTop: "10px", fontWeight: "bold" }}>
                        Resultado: {getBancoById(parseInt(searchId))}
                    </p>
                )}
            </div>

            {/* Filtro por país */}
            <div style={{ marginBottom: "20px" }}>
                <label htmlFor="country-filter" style={{ marginRight: "10px", fontWeight: "bold" }}>
                    Filtrar por país:
                </label>
                <select
                    id="country-filter"
                    value={selectedCountry}
                    onChange={(e) => setSelectedCountry(e.target.value)}
                    style={{ padding: "8px", fontSize: "14px" }}
                >
                    <option value="all">Todos los países</option>
                    {uniqueCountries.map((country: string) => (
                        <option key={country} value={country}>
                            {country}
                        </option>
                    ))}
                </select>
            </div>

            {/* Lista de bancos */}
            <div>
                <h2>Lista de Bancos ({filteredBancos.length})</h2>
                <table style={{ width: "100%", borderCollapse: "collapse", marginTop: "10px" }}>
                    <thead>
                        <tr style={{ backgroundColor: "#4CAF50", color: "white" }}>
                            <th style={{ padding: "12px", textAlign: "left", border: "1px solid #ddd" }}>ID</th>
                            <th style={{ padding: "12px", textAlign: "left", border: "1px solid #ddd" }}>Nombre</th>
                            <th style={{ padding: "12px", textAlign: "left", border: "1px solid #ddd" }}>País</th>
                        </tr>
                    </thead>
                    <tbody>
                        {filteredBancos.map((banco: Banco, index: number) => (
                            <tr 
                                key={banco.id}
                                style={{ 
                                    backgroundColor: index % 2 === 0 ? "#f9f9f9" : "white"
                                }}
                            >
                                <td style={{ padding: "10px", border: "1px solid #ddd" }}>{banco.id}</td>
                                <td style={{ padding: "10px", border: "1px solid #ddd" }}>{banco.name}</td>
                                <td style={{ padding: "10px", border: "1px solid #ddd" }}>{banco.country}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>

            {/* Estadísticas */}
            <div style={{ marginTop: "20px", padding: "15px", backgroundColor: "#e3f2fd", borderRadius: "5px" }}>
                <h3>Estadísticas</h3>
                <p>Total de bancos: {bancos.length}</p>
                <p>Países representados: {uniqueCountries.length}</p>
                <p>Bancos mostrados: {filteredBancos.length}</p>
            </div>
        </div>
    );
};

export default BancosDos;
