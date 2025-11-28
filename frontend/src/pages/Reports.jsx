import { useState } from 'react';
import { reportAPI } from '../services/api';
import { Download, FileText, Calendar } from 'lucide-react';
import toast from 'react-hot-toast';
import './Common.css';

const Reports = () => {
  const [startDate, setStartDate] = useState('');
  const [endDate, setEndDate] = useState('');
  const [loading, setLoading] = useState(false);

  const handleExport = async (format) => {
    if (!startDate || !endDate) {
      toast.error('Please select start and end dates');
      return;
    }

    setLoading(true);
    try {
      const response = format === 'csv' 
        ? await reportAPI.exportCSV(startDate, endDate)
        : await reportAPI.exportPDF(startDate, endDate);

      const blob = new Blob([response.data], {
        type: format === 'csv' ? 'text/csv' : 'application/pdf',
      });
      
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = `transactions_${startDate}_to_${endDate}.${format}`;
      link.click();
      
      toast.success(`Report exported as ${format.toUpperCase()}`);
    } catch (error) {
      toast.error('Failed to export report');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="page">
      <div className="page-header">
        <h2>Reports & Export</h2>
      </div>

      <div className="report-container">
        <div className="card report-card">
          <div className="report-icon">
            <FileText size={48} />
          </div>
          <h3>Export Transaction Report</h3>
          <p>Download your transaction history in CSV or PDF format</p>

          <div className="date-range">
            <div className="form-group">
              <label>
                <Calendar size={18} />
                Start Date
              </label>
              <input
                type="date"
                value={startDate}
                onChange={(e) => setStartDate(e.target.value)}
              />
            </div>

            <div className="form-group">
              <label>
                <Calendar size={18} />
                End Date
              </label>
              <input
                type="date"
                value={endDate}
                onChange={(e) => setEndDate(e.target.value)}
              />
            </div>
          </div>

          <div className="export-buttons">
            <button 
              className="btn btn-primary" 
              onClick={() => handleExport('csv')}
              disabled={loading}
            >
              <Download size={20} />
              {loading ? 'Exporting...' : 'Export as CSV'}
            </button>
            <button 
              className="btn btn-danger" 
              onClick={() => handleExport('pdf')}
              disabled={loading}
            >
              <Download size={20} />
              {loading ? 'Exporting...' : 'Export as PDF'}
            </button>
          </div>
        </div>

        <div className="report-info">
          <h4>📊 Report Features</h4>
          <ul>
            <li>✅ Transaction history with complete details</li>
            <li>✅ Category-wise breakdown</li>
            <li>✅ Income and expense summary</li>
            <li>✅ Balance calculation</li>
            <li>✅ Date range filtering</li>
          </ul>
        </div>
      </div>
    </div>
  );
};

export default Reports;
