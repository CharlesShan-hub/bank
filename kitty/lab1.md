二、实验实训器材（包括仪器、设备、主要试剂或元器件、软件等）

1、计算机设备：
一台配置满足 Java 开发环境要求的计算机，具备稳定的操作系统（如 Windows、Linux 等），且已安装必要的驱动程序。
2、软件工具：
Java 开发工具包（JDK）：用于提供 Java 程序运行和开发的基础环境，确保 Java 代码能够编译和运行。
集成开发环境（IDE）：如 Eclipse、IntelliJ IDEA 等，提供便捷的代码编写、调试和项目管理功能，提高开发效率。
数据库管理系统：如 MySQL、Oracle 等，用于存储和管理实验所需的数据，为 之后完整项目提供数据操作的基础。
Maven项目管理工具：在IntelliJ IDEA中完成Maven配置，确保可使用Maven创建项目。

三、实验实训内容和主要操作步骤
1、在entity包下创建实体类User，并通过lombok添加注解生成属性相关方法。
（将User类代码截图粘贴在下方）

2、基于Mybatis框架实现根据id查询用户信息功能。
(1)在dao包下创建UserDao接口。
(2)在UserDao中声明根据id查询用户信息抽象方法，方法名为getUserById。
(3)在mappers目录下复制UserMapper.xml文件。
(4)修改UserMapper.xml文件内容，编写SQL语句，并指定返回值类型。
(5)编写测试类，测试查询结果。
（将UserDao、UserMapper、测试类程序代码截图粘贴在下方）

3、基于Mybatis框架实现根据id删除用户信息功能。
(1)在UserDao中声明根据id删除用户抽象方法，方法名为deleteById。
(2)在UserMapper.xml文件中编写删除SQL语句。
(3)编写单元测试方法，调用删除方法，数据库中确认删除是否成功。
（将UserDao、UserMapper、测试类程序代码截图粘贴在下方）

4、基于Mybatis框架实现新增用户信息功能。
(1)在UserDao中声明插入用户抽象方法，方法名为insertUser。
(2)在UserMapper.xml文件中编写插入SQL语句。
(3)编写单元测试方法，调用新增方法，数据库中确认插入是否成功。
（将UserDao、UserMapper、测试类程序代码截图粘贴在下方）
	
5、基于Mybatis框架实现根据id修改用户信息功能。
(1)在UserDao中声明修改用户信息抽象方法，方法名为updateUserById。
(2)在UserMapper.xml文件中编写修改SQL语句。
(3)编写单元测试方法，调用修改方法，数据库中确认修改是否成功。
（将UserDao、UserMapper、测试类程序代码截图粘贴在下方）