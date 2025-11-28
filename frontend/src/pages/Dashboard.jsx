import { useState, useEffect } from 'react';
import { dashboardAPI } from '../services/api';
import { TrendingUp, TrendingDown, Wallet, Target, DollarSign, Activity } from 'lucide-react';
import { PieChart, Pie, Cell, BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import toast from 'react-hot-toast';
import './Dashboard.css';

const Dashboard = () => {
  const [dashboardData, setDashboardData] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    try {
      const response = await dashboardAPI.getData();
      setDashboardData(response.data);
    } catch (error) {
      toast.error('Failed to load dashboard data');
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="loading">Loading dashboard...</div>;
  }

  if (!dashboardData) {
    return <div className="loading">No data available</div>;
  }

  const stats = [
    {
      title: 'Total Balance',
      value: `₹${dashboardData.balance?.toFixed(2) || '0.00'}`,
      icon: Wallet,
      color: '#4F46E5',
      change: '+12.5%',
    },
    {
      title: 'Monthly Income',
      value: `₹${dashboardData.monthlyIncome?.toFixed(2) || '0.00'}`,
      icon: TrendingUp,
      color: '#10B981',
      change: '+8.2%',
    },
    {
      title: 'Monthly Expense',
      value: `₹${dashboardData.monthlyExpense?.toFixed(2) || '0.00'}`,
      icon: TrendingDown,
      color: '#EF4444',
      change: '-3.1%',
    },
    {
      title: 'Active Goals',
      value: dashboardData.activeGoals || '0',
      icon: Target,
      color: '#F59E0B',
      change: '+2',
    },
  ];

  // Prepare data for charts
  const categoryData = Object.entries(dashboardData.categoryWiseExpense || {}).map(([name, value]) => ({
    name,
    value: parseFloat(value),
  }));

  const monthlyData = Object.entries(dashboardData.monthlyTrend || {}).map(([month, value]) => ({
    month: month.substring(5),
    expense: parseFloat(value),
  }));

  const COLORS = ['#4F46E5', '#10B981', '#F59E0B', '#EF4444', '#8B5CF6', '#EC4899'];

  return (
    <div className="dashboard">
      <div className="stats-grid">
        {stats.map((stat, index) => {
          const Icon = stat.icon;
          return (
            <div key={index} className="stat-card" style={{ borderLeft: `4px solid ${stat.color}` }}>
              <div className="stat-header">
                <div className="stat-icon" style={{ background: `${stat.color}20`, color: stat.color }}>
                  <Icon size={24} />
                </div>
                <span className="stat-change positive">{stat.change}</span>
              </div>
              <div className="stat-content">
                <h3>{stat.title}</h3>
                <p className="stat-value">{stat.value}</p>
              </div>
            </div>
          );
        })}
      </div>

      <div className="charts-grid">
        <div className="chart-card">
          <h3>Category-wise Expenses</h3>
          {categoryData.length > 0 ? (
            <ResponsiveContainer width="100%" height={300}>
              <PieChart>
                <Pie
                  data={categoryData}
                  cx="50%"
                  cy="50%"
                  labelLine={false}
                  label={({ name, percent }) => `${name} ${(percent * 100).toFixed(0)}%`}
                  outerRadius={100}
                  fill="#8884d8"
                  dataKey="value"
                >
                  {categoryData.map((entry, index) => (
                    <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                  ))}
                </Pie>
                <Tooltip />
              </PieChart>
            </ResponsiveContainer>
          ) : (
            <div className="no-data">No expense data available</div>
          )}
        </div>

        <div className="chart-card">
          <h3>Monthly Expense Trend</h3>
          {monthlyData.length > 0 ? (
            <ResponsiveContainer width="100%" height={300}>
              <BarChart data={monthlyData}>
                <CartesianGrid strokeDasharray="3 3" />
                <XAxis dataKey="month" />
                <YAxis />
                <Tooltip />
                <Legend />
                <Bar dataKey="expense" fill="#4F46E5" />
              </BarChart>
            </ResponsiveContainer>
          ) : (
            <div className="no-data">No trend data available</div>
          )}
        </div>
      </div>

      <div className="info-cards">
        <div className="info-card">
          <Activity size={24} />
          <div>
            <h4>Total Transactions</h4>
            <p>{dashboardData.totalTransactions || 0}</p>
          </div>
        </div>
        <div className="info-card">
          <DollarSign size={24} />
          <div>
            <h4>Active Budgets</h4>
            <p>{dashboardData.activeBudgets || 0}</p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
