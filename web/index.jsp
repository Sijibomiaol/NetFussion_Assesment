<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.netfussion.model.BankFixedAsset"%>
<%@page import="com.netfussion.dao.AssetDAO"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Bank Fixed Assets</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: linear-gradient(135deg, #1a1a2e 0%, #16213e 100%); min-height: 100vh; color: #fff; }
        .header { background: linear-gradient(90deg, #0f3460 0%, #533483 100%); padding: 30px; text-align: center; box-shadow: 0 4px 15px rgba(0,0,0,0.3); }
        .header h1 { font-size: 2.5rem; margin-bottom: 10px; color: #e94560; }
        .header p { font-size: 1.2rem; color: #a2d2ff; }
        .container { max-width: 95%; margin: 30px auto; padding: 20px; }
        .table-wrapper { background: rgba(255,255,255,0.05); border-radius: 15px; padding: 20px; overflow-x: auto; box-shadow: 0 8px 32px rgba(0,0,0,0.3); }
        table { width: 100%; border-collapse: collapse; }
        th { background: linear-gradient(90deg, #e94560 0%, #533483 100%); color: #fff; padding: 15px 10px; text-align: left; font-weight: 600; text-transform: uppercase; font-size: 0.85rem; }
        td { padding: 12px 10px; border-bottom: 1px solid rgba(255,255,255,0.1); }
        tr:hover { background: rgba(233,69,96,0.1); }
        .status-open { color: #00ff88; font-weight: bold; }
        .status-closed { color: #ff6b6b; font-weight: bold; }
        .amount { color: #ffd93d; font-weight: 600; }
        .footer { text-align: center; padding: 20px; color: #a2d2ff; margin-top: 20px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Aderinlewo Sijibomi</h1>
        <p>Lagos, Nigeria</p>
    </div>
    <div class="container">
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Category</th>
                        <th>Asset Name</th>
                        <th>Amount (₦)</th>
                        <th>Duration</th>
                        <th>Purchase Date</th>
                        <th>Branch</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    AssetDAO dao = new AssetDAO();
                    List<BankFixedAsset> assets = dao.getAllAssets();
                    for(BankFixedAsset asset : assets) {
                %>
                    <tr>
                        <td><%= asset.getId() %></td>
                        <td><%= asset.getCategoryId() %></td>
                        <td><%= asset.getAssetsName() %></td>
                        <td class="amount"><%= String.format("%,.2f", asset.getAssetsAmount()) %></td>
                        <td><%= asset.getDurationMonths() %> months</td>
                        <td><%= asset.getPurchasedDate() != null ? asset.getPurchasedDate() : "-" %></td>
                        <td><%= asset.getBranch() %></td>
                        <td class="<%= asset.getStatus().equals("OPEN") ? "status-open" : "status-closed" %>"><%= asset.getStatus() %></td>
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
    <div class="footer">
        <p>Bank Fixed Assets Management System &copy; 2026</p>
    </div>
</body>
</html>

