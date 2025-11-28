import { useState, useEffect } from 'react';
import { goalAPI } from '../services/api';
import { Plus, Edit2, Trash2, TrendingUp } from 'lucide-react';
import toast from 'react-hot-toast';
import './Common.css';

const Goals = () => {
  const [goals, setGoals] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchGoals();
  }, []);

  const fetchGoals = async () => {
    try {
      const response = await goalAPI.getAll();
      setGoals(response.data);
    } catch (error) {
      toast.error('Failed to load goals');
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this goal?')) {
      try {
        await goalAPI.delete(id);
        toast.success('Goal deleted');
        fetchGoals();
      } catch (error) {
        toast.error('Failed to delete goal');
      }
    }
  };

  return (
    <div className="page">
      <div className="page-header">
        <h2>Financial Goals</h2>
        <button className="btn btn-primary">
          <Plus size={20} />
          Add Goal
        </button>
      </div>

      {loading ? (
        <div className="loading">Loading goals...</div>
      ) : (
        <div className="grid grid-3">
          {goals.map((goal) => (
            <div key={goal.id} className="card goal-card">
              <div className="goal-header">
                <div className="goal-icon">{goal.icon || '🎯'}</div>
                <div className="action-buttons">
                  <button className="btn-icon">
                    <Edit2 size={16} />
                  </button>
                  <button className="btn-icon danger" onClick={() => handleDelete(goal.id)}>
                    <Trash2 size={16} />
                  </button>
                </div>
              </div>
              
              <h3>{goal.name}</h3>
              <p className="goal-description">{goal.description}</p>
              
              <div className="goal-progress">
                <div className="goal-amount">
                  <span className="current">₹{goal.currentAmount?.toFixed(2) || '0.00'}</span>
                  <span className="target"> / ₹{goal.targetAmount?.toFixed(2) || '0.00'}</span>
                </div>
                
                <div className="progress-bar">
                  <div 
                    className="progress-fill success" 
                    style={{ width: `${Math.min(goal.percentageAchieved || 0, 100)}%` }}
                  />
                </div>
                
                <div className="goal-meta">
                  <span>{goal.percentageAchieved?.toFixed(1) || '0'}% achieved</span>
                  <span className={`status ${goal.status?.toLowerCase()}`}>{goal.status}</span>
                </div>
              </div>

              <button className="btn btn-secondary btn-block contribute-btn">
                <TrendingUp size={16} />
                Contribute
              </button>
            </div>
          ))}
        </div>
      )}

      {!loading && goals.length === 0 && (
        <div className="no-data">No goals found. Set your first financial goal!</div>
      )}
    </div>
  );
};

export default Goals;
