import React from 'react';
import ReactDOM from 'react-dom/client';
import { BrowserRouter as Router, Routes, Route, useLocation, matchPath  } from 'react-router-dom';
import Header from './Header/Header';
import UserHeader from './Header/UserHeader';
import OtherUserHeader from './Header/OtherUserHeader';
import reportWebVitals from './reportWebVitals';
import HomePage from './HomePage'; 
import CreateAccount from './Auth/CreateAccount';
import Login from './Auth/Login'; 
import AddPost from './Post/AddPost';
import ViewPosts from './Post/ViewPosts';
import ViewComments from './Comments/ViewComments';
import ViewLikes from './Likes/ViewLikes';
import ViewFollowers from './Followers/ViewFollowers';
import ViewFollowing from './Following/ViewFollowing';
import SearchUser from './Auth/SearchUser';
import ViewOtherUserPosts from './Post/ViewOtherUserPosts';
import AddComments from './Comments/AddComments';
import FollowingUserPosts from './Post/FollowingUserPosts';
import FollowerAddComments from './Comments/FollowerAddComments';
import Logout from './Auth/Logout';

const root = ReactDOM.createRoot(document.getElementById('root'));

const App = () => {
  
  const location = useLocation();
  
  const shouldShowHeader = !(
    location.pathname !== '/' ||
    location.pathname !== '/login' ||
    location.pathname !== '/createAccount'
  );

  const showUserHeader = !(
    location.pathname === "/" ||
    location.pathname === "/login" ||
    location.pathname === "/createAccount" ||
    location.pathname === "/viewOtherUserPost" ||
    matchPath("/addComment/:postId", location.pathname) 
  );

  const showHeaderRoutes = ['/viewOtherUserPost', '/addComment/:postId'];

  const showOtherUserHeader = showHeaderRoutes.includes(location.pathname) ;

  const isDynamicRoute = (pathPattern) => {
    return matchPath(pathPattern, location.pathname);
  };

  return (
    <>
      {shouldShowHeader && <Header />}
      {showUserHeader  && <UserHeader />} 
      {showOtherUserHeader && <OtherUserHeader />}
      {(isDynamicRoute('/addComment/:postId') || isDynamicRoute('/addLikes/:postId')) && <OtherUserHeader />}
      <Routes>
        <Route path="/" element={<HomePage />} />
        <Route path="/createAccount" element={<CreateAccount />} />
        <Route path="/login" element={<Login />} />
        <Route path="/addpost" element={<AddPost />} />
        <Route path="/viewPost" element={<ViewPosts />} />
        <Route path="/viewComment/:postId" element={<ViewComments />} />
        <Route path="/viewLikes/:postId" element={<ViewLikes />} />
        <Route path="/viewfollowers" element={<ViewFollowers />} />
        <Route path="/viewfollowing" element={<ViewFollowing />} />
        <Route path="/searchuser" element={<SearchUser />} />
        <Route path="/addComment/:postId" element={<AddComments />} />
        <Route path="/followerAddComments/:postId" element={<FollowerAddComments />} />
        <Route path="/viewOtherUserPost" element={<ViewOtherUserPosts />} />
        <Route path="/followingUserPost" element={<FollowingUserPosts />} />
        <Route path="/logout" element={<Logout />} />
      </Routes>
    </>
  );
};

root.render(
  <React.StrictMode>
    <Router>
      <App /> 
    </Router>
  </React.StrictMode>
);

reportWebVitals();