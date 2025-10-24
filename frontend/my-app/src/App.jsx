import { useState, useEffect } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import axios from 'axios';
import api, { getAll } from './api'
function App() {
  const [count, setCount] = useState(0);
  const [recipes, setRecipes] = useState(null);
  const [rowData, setRowData] = useState(null);
  const [showTimes, setShowTimes] = useState(false);
  const [display, setDisplay] = useState(false);
  const [page, setPage] = useState(1);
  const [limit, setLimit] = useState(10);
 async function loadData(page, limit){
    if(page<0){
      setPage(0);
    }


    const res = await getAll(page,limit);
    console.log(res.data.data);
setRecipes(res.data.data);
    
        }

  

  
  return (
    <>
      
      <button onClick={()=>loadData(page, limit)} className='border-2 my-7 bg-blue-400'>Load Recipe Data</button>
      <h1 className='text-xl text-bold'>Recipes</h1>
      <table className='border-separate border-spacing-2 border border-gray-400 dark:border-gray-500'>
        <thead className=''>
        <tr className=''><th>Title</th><th>Cuisine</th><th>Rating</th><th>Total Time</th><th>No of People Serves</th><th>Calories</th><th>View Details</th></tr>
        </thead>
        <tbody>
        {recipes && recipes.map(recipe=>{
          return (<tr>
          <td>{recipe.title}</td>
          <td>{recipe.cuisine}</td>
          <td>{recipe.rating}</td>
          <td>{recipe.total_time}</td>
          <td>{recipe.serves}</td>
          <td>{recipe.calories}</td>
          <td onClick={()=>setRowData(recipe)} className='bg-gray-400'>View Details</td>
          </tr>
          )
          
        })}
        </tbody>
      </table>
      <button onClick={()=>{
        setPage(page-1);
        loadData(page, limit)
      }} className=''>[prev]</button>
      <button onClick={()=>{
        setPage(page+1)
        loadData(page, limit)}} className=''>[next]</button>
      
        { rowData && (
          <div className='my-7 border-2'>
            <h6 className='font-xl font-bold'>Details</h6>
          <p><span className='font-bold'>Cuisine & Title: </span>{rowData.cuisine} - {rowData.title}</p>
          <p><span className='font-bold'>Description :</span> {rowData.description}</p>
          <p onClick={()=>{
            setShowTimes(!showTimes)
          }}>Total time: {rowData.total_time} <span>[show details]</span></p>
          {showTimes && (
            <div>
              <p>Prep time : {rowData.prep_time}</p>
              <p>Cook time : {rowData.cook_time}</p>
            </div>
          )}
          <h1 className='text-xl text-bold'>Nutrients</h1>
          <table className='border-separate border-spacing-2 border border-gray-400 dark:border-gray-500'>
        <tr className=''><th>Calories</th><th>CarbohydrateContent</th><th>CholesterolContent</th><th>FiberContent</th><th>ProteinContent</th><th>SaturatedFatContent</th><th>SodiumContent</th><th>SugarContent</th><th>FatContent</th></tr>
        
          <tr>
          <td>{rowData.calories}</td>
          <td>{rowData.nutrients.carbohydrateContent}</td>
          <td>{rowData.nutrients.cholesterolContent}</td>
          <td>{rowData.nutrients.fiberContent}</td>
          <td>{rowData.nutrients.proteinContent}</td>
          <td>{rowData.nutrients.saturatedFatContent}</td>
          <td>{rowData.nutrients.sodiumContent}</td>
          <td>{rowData.nutrients.sugarContent}</td>
          <td>{rowData.nutrients.fatContent}</td>
          </tr>
          
          
        
      </table>
          </div>
          
        )}
    </>
  )
}

export default App