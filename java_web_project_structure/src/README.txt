Cấu trúc thư mục dự án Java Web

src/
└── main/
    ├── java/
    │   ├── Controllers/
    │   ├── Filter/
    │   ├── Models/
    │   ├── repository/
    │   ├── services/
    │   ├── servlet/
    │   └── Utils/
    ├── resources/
    │   ├── assets/
    │   └── js/
    └── webapp/
        ├── WEB-INF/
        │   └── web.xml
        └── index.jsp
└── test/
    └── java/
        └── ExampleTest.java

Ghi chú:
- main/webapp: chứa JSP, HTML và WEB-INF.
- test/java: chứa các lớp kiểm thử Java.
- ExampleTest.java là ví dụ chạy độc lập, không cần JUnit.
