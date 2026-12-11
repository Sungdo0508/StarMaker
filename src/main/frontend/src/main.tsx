import {Component, StrictMode} from 'react'
import { createRoot } from 'react-dom/client'
import MainPage from './pages/MainPage.tsx'
import './styles/index.css';

class Main extends Component {
    render() {
        return (
        <StrictMode>
            <MainPage/>
        </StrictMode>
        )
    }
}
export default Main;

createRoot(document.getElementById('main')!).render(<Main/>);
