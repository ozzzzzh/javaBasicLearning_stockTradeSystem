好 👍 我们就按照之前的计划，从 Day 1 开始逐项复习。今天目标是：
👉 快速打好 Java 基础 + 数据库建模 + Spring Boot 初始化 + 用户模块CRUD 的底子。

⸻

🟢 Day 1 学习安排

1️⃣ Java 快速复习（2 小时）

📌 面向对象基础
•	类与对象：类是模板，对象是实例

class User {
String username;
double balance;

    public User(String username, double balance) {
        this.username = username;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }
}

public class Main {
public static void main(String[] args) {
User u = new User("Alice", 1000);
u.deposit(500);
System.out.println(u.username + "余额：" + u.balance);
}
}


	•	继承：extends

class Trader extends User {
public Trader(String username, double balance) {
super(username, balance);
}
}


	•	接口与多态

interface Tradable {
void trade();
}

class Stock implements Tradable {
public void trade() {
System.out.println("执行股票交易");
}
}



⸻

📌 集合框架
•	List（有序，可重复）：存订单
•	Set（无序，不重复）：存股票代码
•	Map（键值对）：存用户名 → 用户对象

import java.util.*;

public class CollectionsDemo {
public static void main(String[] args) {
List<String> orders = new ArrayList<>();
orders.add("买入100股");
orders.add("卖出50股");

        Map<String, Double> prices = new HashMap<>();
        prices.put("STOCK-001", 100.5);

        System.out.println("订单: " + orders);
        System.out.println("股票价格: " + prices.get("STOCK-001"));
    }
}


⸻

📌 异常处理

try {
int x = 10 / 0;
} catch (ArithmeticException e) {
System.out.println("除数不能为0: " + e.getMessage());
}


⸻

📌 Java 8 新特性

List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
nums.stream()
.filter(n -> n % 2 == 0)
.forEach(System.out::println); // 输出偶数


⸻

2️⃣ 数据库 & MySQL 建模（2 小时）

我们要设计四张表：

CREATE TABLE user (
id BIGINT PRIMARY KEY AUTO_INCREMENT,
username VARCHAR(50) UNIQUE NOT NULL,
password VARCHAR(100) NOT NULL,
balance DECIMAL(15,2) DEFAULT 100000.00
);

CREATE TABLE stock (
id BIGINT PRIMARY KEY AUTO_INCREMENT,
symbol VARCHAR(20) UNIQUE NOT NULL,
price DECIMAL(10,2) NOT NULL,
last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE position (
id BIGINT PRIMARY KEY AUTO_INCREMENT,
user_id BIGINT NOT NULL,
stock_id BIGINT NOT NULL,
quantity INT NOT NULL,
avg_price DECIMAL(10,2) NOT NULL
);

CREATE TABLE order_record (
id BIGINT PRIMARY KEY AUTO_INCREMENT,
user_id BIGINT NOT NULL,
type VARCHAR(10) NOT NULL, -- BUY or SELL
quantity INT NOT NULL,
price DECIMAL(10,2) NOT NULL,
status VARCHAR(20) DEFAULT 'SUCCESS',
create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


⸻

3️⃣ Spring Boot 初始化（2 小时）
1.	在 IDEA 里 新建 Maven 项目，pom.xml 添加依赖：

<dependencies>
    <!-- Web 模块 -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>

    <!-- JPA + MySQL -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>


	2.	在 src/main/java/com/example/trading/TradingApplication.java：

@SpringBootApplication
public class TradingApplication {
public static void main(String[] args) {
SpringApplication.run(TradingApplication.class, args);
}
}


	3.	在 src/main/resources/application.properties 配置数据库：

spring.datasource.url=jdbc:mysql://localhost:3306/trading?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=你的密码

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true



⸻

4️⃣ 用户模块 CRUD（2 小时）
•	实体类

@Entity
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String username;
private String password;
private Double balance = 100000.0;
}


	•	Repository

public interface UserRepository extends JpaRepository<User, Long> {
Optional<User> findByUsername(String username);
}


	•	Controller

@RestController
@RequestMapping("/users")
public class UserController {
@Autowired
private UserRepository repo;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repo.save(user);
    }

    @GetMapping("/{id}/balance")
    public Double getBalance(@PathVariable Long id) {
        return repo.findById(id).map(User::getBalance).orElse(0.0);
    }
}



👉 至此 Day1，你已经完成：
✅ Java 基础复习
✅ 数据库建模
✅ Spring Boot 项目初始化
✅ 用户 CRUD 模块

⸻

要不要我帮你在 Day1 的基础上写一个「小目标」测试任务？比如注册一个用户，然后调用 API 查余额，这样你可以确认环境都跑通了。