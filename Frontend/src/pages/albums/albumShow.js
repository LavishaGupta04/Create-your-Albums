import React from 'react';
import Header from './albums/headers';
import PhotoGrid from './albums/photoGrid';

// const photourls=[
//   {id:1,url:"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQiwzfZ6odU8pSWn8isj8K82KlCYnawdZk7CQ&s",title:"cute cat 1"},
//   {id:2,url:"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQiwzfZ6odU8pSWn8isj8K82KlCYnawdZk7CQ&s",title:"cute cat 2"},
//   {id:3,url:"https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQiwzfZ6odU8pSWn8isj8K82KlCYnawdZk7CQ&s",title:"cute cat 3"},
// ]



const Albums = () => {

  return (
    <div>
      <Header/>
      <div style={{ marginTop: '20px', padding: '20px' }}>         
      <PhotoGrid />
      </div>
    </div>
  );
};

export default Albums;
