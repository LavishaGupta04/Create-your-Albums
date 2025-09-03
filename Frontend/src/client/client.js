import axios from 'axios';

const API_VERSION = "/api/v1"

const fetchGetData = (uri) => {
  const url = `${API_VERSION}${uri}`;
  return axios.get(url)
    .catch(error => {
      // Handle exceptions/errors
      console.error('Error fetching data for URL:', url, 'Error', error.message);
      // You can throw the error again if you want to handle it elsewhere
      throw error;
    });
};

const fetchPostData = async (uri, payload) => {
  const url = `${API_VERSION}${uri}`;
  return await axios.post(url, payload)
    .catch(error => {
      // Handle exceptions/errors
      console.error('Error fetching data for URL:', url, 'Error', error.message);
      // You can throw the error again if you want to handle it elsewhere
      throw error;
    });
};

const fetchPostDataWithAuth = async (uri, payload) => {
  const token=localStorage.getItem('token')
  const url = `${API_VERSION}${uri}`;
  return await axios.post(url, payload,{headers:{
    "accept":"*/*",
    "Content-Type":"application/json",
    "Authorization":`Bearer ${token}`
  }})
  .catch(error => {
    // Handle exceptions/errors
    console.error('Error fetching data for URL:', url, 'Error', error.message);
    // You can throw the error again if you want to handle it elsewhere
    throw error;
  });
    
   
};

const fetchPutDataWithAuth = async (uri, payload) => {
  const token=localStorage.getItem('token')
  const url = `${API_VERSION}${uri}`;
  return await axios.put(url, payload,{headers:{
    "accept":"*/*",
    "Content-Type":"application/json",
    "Authorization":`Bearer ${token}`
  }})
  .catch(error => {
    // Handle exceptions/errors
    console.error('Error fetching data for URL:', url, 'Error', error.message);
    // You can throw the error again if you want to handle it elsewhere
    throw error;
  });
    
   
};

const fetchGetDataWithAuth = async (uri) => {
  const token=localStorage.getItem('token')
  const url = `${API_VERSION}${uri}`;
  try{
    const response=await axios.get(url,{headers:{

      "Authorization":`Bearer ${token}`
    }})
    return response;
    
  }
  catch(error){
    console.log("Error getting data : ",error)
  }

  
   
};

const fetchPostFileUploadWithAuth = async (uri,formData) => {
  const token=localStorage.getItem('token')
  const url = `${API_VERSION}${uri}`;
  try{
    const response=await axios.post(url,formData,{headers:{
      'Content-Type': 'multipart/form-data',

      "Authorization":`Bearer ${token}`
    }})
    return response;
    
  }
  catch(error){
    console.log("Error getting data : ",error)
  }
   
};

const fetchGetDataWithAuthArrayBuffer=async (uri) => {
  const token=localStorage.getItem('token')
  const url = `${API_VERSION}${uri}`;
  try{
    const response=await axios.get(url,{headers:{
     Authorization: `Bearer ${token}`
    },responseType: 'arraybuffer'
  
  })
    return response;
    
  }
  catch(error){
    console.log("Error getting data : ",error)
  }
   
};

const fetchGetBlobDataWithAuth = async(uri)=>{
  const token=localStorage.getItem('token');
  const url=`${API_VERSION}${uri}`
  try{
    const response=await axios.get(url,{
      headers:{
        "Authorization":`Bearer ${token}`
      },
      responseType:'blob'
    })
    return response
  }catch(error){
    console.log("Error detected",error)
  }

}
const fetchDeleteDataWithAuth=async (uri)=>{
  const token=localStorage.getItem('token');
  const url=`${API_VERSION}${uri}`
  try{
  const res= await axios.delete(url,{headers:{
    "Authorization":`Bearer ${token}`
  }})
  return res;
}catch(error){
  console.error("error while deleting")
}}

export default fetchGetData;
export { fetchPostData ,fetchPostDataWithAuth,fetchPutDataWithAuth,
  fetchGetDataWithAuth,fetchPostFileUploadWithAuth,fetchGetDataWithAuthArrayBuffer,fetchDeleteDataWithAuth,
fetchGetBlobDataWithAuth};