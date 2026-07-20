Feature: Google Search
  Kiểm tra trang chủ Google load đúng tiêu đề

  Scenario: Mở trang Google và kiểm tra title
    Given tôi mở trình duyệt
    When tôi truy cập trang "https://www.google.com"
    Then tiêu đề trang phải chứa "Google"