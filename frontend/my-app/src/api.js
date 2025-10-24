import axios from 'axios';

const api  =axios.create(
    {
    baseURL: 'http://localhost:8080', 
    
    }
);


export const getAll = async (page, limit)=>
{

    const response  = await api.get("http://localhost:8080/api/receipes?page="+page+"&limit="+limit)
return response;

}


export default api;