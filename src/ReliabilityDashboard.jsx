import React, {useState, useEffect} from "react";

const ReliabilityDashBoard = () => {
    const [telemetry, setTelemetry] = useState({
        status: 'LOADING',
        memoryUsage: '0%',
        RecoveryAction: 'NONE'
    });

    const fetchStatus = async()=>{
        try{
            const response=await fetch('http://localhost:8080/api/v1/observability/health-check');
            const data= await response.json();
            setTelemetry(data);
        } catch(e){
            setTelemetry({status: 'OFFLINE', memoryUsage: 'N/A', RecoveryAction:'Check Backend'});
        }
    };


    useEffect(()=>{
        const interval= setInterval(fetchStatus, 3000); // Fast polling for "Live" feel
        return () => clearInterval(interval);

    }, []);

    const isHealthy=telemetry.status === 'HEALTHY';

    return(
        <div style={{ fontFamily: 'sans-serif', padding: '30px', maxWidth: '500px', margin: 'auto' }}>
            <h2 style={{ borderBottom: '2px solid #005bb7' }}>Edge Node Observability</h2>
            
            <div style={{ 
                padding: '20px', 
                marginTop: '10px',
                borderRadius: '8px',
                backgroundColor: isHealthy ? '#e6fffa' : '#fff5f5',
                border: `2px solid ${isHealthy ? '#38b2ac' : '#e53e3e'}`,
                color: isHealthy ? '#234e52' : '#822727'
            }}>
                <h3 style={{ margin: '0' }}>Status: {telemetry.status}</h3>
                <p>Memory Saturation: <strong>{telemetry.memoryUsage}</strong></p>
                <p>Auto-Recovery: <span style={{ fontStyle: 'italic' }}>{telemetry.recoveryAction}</span></p>
            </div>

            <p style={{ fontSize: '12px', color: '#666', marginTop: '15px' }}>
                Last Telemetry Sync: {new Date().toLocaleTimeString()}
            </p>
        </div>
    );
};

export default ReliabilityDashBoard;