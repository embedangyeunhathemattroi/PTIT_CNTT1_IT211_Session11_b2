Lỗi 1 — Sai loại exception

Code hiện tại:

if (newStock < 0) {
throw new IllegalStateException("Resulting stock would be negative");
}
Vấn đề

Nghiệp vụ cấm tồn kho âm nên đây là lỗi dữ liệu đầu vào.

=> Phải dùng:

IllegalArgumentException

không nên dùng IllegalStateException.

Lỗi 2 — Quên lưu database

Code hiện tại:

// productRepository.save(product);

đang bị comment.

Vấn đề

Dù đã đổi số lượng tồn kho trong object nhưng:

không gọi save()
database không cập nhật.
=> tồn kho thực tế bị sai lệch.