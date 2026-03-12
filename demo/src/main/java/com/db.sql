
//数据库表


     CREATE TABLE `user` (
         `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
         `username` VARCHAR(50) NOT NULL COMMENT '用户名',
         `password` VARCHAR(50) NOT NULL COMMENT '密码',
         `email` VARCHAR(100) COMMENT '邮箱',
         `phone` VARCHAR(20) COMMENT '手机号',
         UNIQUE KEY `username_unique` (`username`),
         UNIQUE KEY `email_unique` (`email`),
         UNIQUE KEY `phone_unique` (`phone`)
     ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

//插入10条用户数据
     INSERT INTO `user` (`username`, `password`, `email`, `phone`) VALUES
     ('user1', 'password1', 'user1@example.com', '12345678901'),
     ('user2', 'password2', 'user2@example.com', '12345678902'),
      ('user3', 'password3', 'user3@example.com', '12345678903'),
      ('user4', 'password4', 'user4@example.com', '12345678904'),
      ('user5', 'password5', 'user5@example.com', '12345678905'),
      ('user6', 'password6', 'user6@example.com', '12345678906'),
      ('user7', 'password7', 'user7@example.com', '12345678907'),
      ('user8', 'password8', 'user8@example.com', '12345678908'),
      ('user9', 'password9', 'user9@example.com', '12345678909'),
      ('user10', 'password10', 'user10@example.com', '12345678910');
