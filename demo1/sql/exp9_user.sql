USE demo1;
CREATE TABLE IF NOT EXISTS `user` (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  city VARCHAR(50) DEFAULT NULL,
  sex VARCHAR(4) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- TRUNCATE 会清空数据并把自增主键重置为 1，保证每次执行后 id 稳定
TRUNCATE TABLE `user`;
INSERT INTO `user`(username,password,city,sex) VALUES
('jacky','123','ChongQing','男'),
('james','123','BeiJing','女'),
('Lilly','123','ChengDu','男'),
('Cherry','123','ChengDu','女'),
('joe','123','ChengDu','女'),
('jean','123','ChengDu','女'),
('admin','123456','HangZhou','男'),
('jeanne','123','ChengDu','女');

SELECT id,username,password,city,sex FROM `user`;

