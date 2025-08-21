const SERVER = 'http://localhost:8080'

const api = async (endpoint : string, 
    config? : RequestInit) => {

    console.log('Endpoint: ' + SERVER + endpoint)
    console.log(`Endpoint: (TL) ${SERVER}${endpoint}`)
  
    const result = await fetch(SERVER + endpoint, config)
    
    // Detecta se a resposta é JSON ou texto puro
    const contentType = result.headers.get("content-type")
    if (contentType && contentType.includes("application/json")) {
        return await result.json()
    } else {
        return await result.text()
    }
}

export default api // import api from ...
// export { api } // import { api } from ...