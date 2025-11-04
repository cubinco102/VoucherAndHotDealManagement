<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Tạo yêu cầu hỗ trợ</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
    <div class="container mt-4">
        <h3 class="text-center mb-4">Tạo yêu cầu hỗ trợ mới</h3>

        <form action="<%= request.getContextPath() %>/SupportRequestController" method="post">
            <input type="hidden" name="action" value="Create">

            <div class="mb-3">
                <label class="form-label">Tiêu đề:</label>
                <input type="text" name="title" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Mô tả chi tiết:</label>
                <textarea name="description" class="form-control" rows="4" required></textarea>
            </div>

            <div class="mb-3">
                <label class="form-label">Độ ưu tiên:</label>
                <select name="priority" class="form-select">
                    <option value="THẤP">Thấp</option>
                    <option value="CAO">Cao</option>
                </select>
            </div>

            <div class="text-center">
                <button type="submit" class="btn btn-success px-4">Gửi yêu cầu</button>
                <a href="<%= request.getContextPath() %>/SupportRequestController" class="btn btn-secondary px-4">Hủy</a>
            </div>
        </form>
    </div>
</body>
</html>
