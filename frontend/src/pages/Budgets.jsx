import { useState, useEffect } from 'react';
import { budgetAPI } from '../services/api';
import { Plus, Edit2, Trash2 } from 'lucide-react';
import toast from 'react-hot-toast';
import './Common.css';

const Budgets = () => {
  const [budgets, setBudgets] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchBudgets();
  }, []);

  const fetchBudgets = async () => {
    try {
      const response = await budgetAPI.getAll();
      setBudgets(response.data);
    } catch (error) {
      toast.error('Failed to load budgets');
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this budget?')) {
      try {
        await budgetAPI.delete(id);
        toast.success('Budget deleted');
        fetchBudgets();
      } catch (error) {
        toast.error('Failed to delete budget');
      }
    }
  };

  return (
    <div className="page">
      <div className="page-header">
        <h2>Budgets</h2>
        <button className="btn btn-primary">
          <Plus size={20} />
          Add Budget
        </button>
      </div>

      {loading ? (
        <div className="loading">Loading budgets...</div>
      ) : (
        <div className="grid grid-3">
          {budgets.map((budget) => (
            <div key={budget.id} className="card budget-card">
              <div className="budget-header">
                <h3>{budget.name}</h3>
                <div className="action-buttons">
                  <button className="btn-icon">
                    <Edit2 size={16} />
                  </button>
                  <button className="btn-icon danger" onClick={() => handleDelete(budget.id)}>
                    <Trash2 size={16} />
                  </button>
                </div>
              </div>
              
              <div className="budget-info">
                <div className="budget-amount">
                  <span>₹{budget.spentAmount?.toFixed(2) || '0.00'}</span>
                  <span> / ₹{budget.amount?.toFixed(2) || '0.00'}</span>
                </div>
                
                <div className="progress-bar">
                  <div 
                    className="progress-fill" 
                    style={{ width: `${Math.min(budget.percentageUsed || 0, 100)}%` }}
                  />
                </div>
                
                <div className="budget-meta">
                  <span>{budget.percentageUsed?.toFixed(1) || '0'}% used</span>
                  <span className="budget-period">{budget.period}</span>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}

      {!loading && budgets.length === 0 && (
        <div className="no-data">No budgets found. Create your first budget!</div>
      )}
    </div>
  );
};

export default Budgets;
