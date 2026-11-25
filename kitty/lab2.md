一、实验实训目的和要求
实验目的:
1、掌握maven web项目搭建
2. 掌握银行管理系统的项目迁移和配置
3. 掌握基于mybatis实现银行管理系统功能
实验要求：
1、完成规定实验题目的程序设计；
2、在编译环境中进行测试
3、将调试通过的源程序和运行界面以截图的形式粘贴到本文档中；运行界面一定是完整的运行结果；
4、对于实验中出现的问题，可以组成课程学习小组讨论并由组长针对出现的问题进行汇总和存档，方便小组后续提高；

二、实验实训器材（包括仪器、设备、主要试剂或元器件、软件等）

1、计算机设备：
一台配置满足 Java 开发环境要求的计算机，具备稳定的操作系统（如 Windows、Linux 等），且已安装必要的驱动程序。
2、软件工具：
Java 开发工具包（JDK）：用于提供 Java 程序运行和开发的基础环境，确保 Java 代码能够编译和运行。
集成开发环境（IDE）：如 Eclipse、IntelliJ IDEA 等，提供便捷的代码编写、调试和项目管理功能，提高开发效率。
数据库管理系统：如 MySQL、Oracle 等，用于存储和管理实验所需的数据，为 之后完整项目提供数据操作的基础。
Maven项目管理工具：在IntelliJ IDEA中完成Maven配置，确保可使用Maven创建项目。

三、实验实训内容和主要操作步骤
1、在entity包下创建实体类Account，并通过lombok添加注解生成属性相关方法。
（将Account类代码截图粘贴在下方）

2、基于Mybatis框架,使用注解方式，实现根据用户id查询账户信息功能。
(1)在dao包下创建AccountDao接口。
(2)在AccountDao中声明根据id查询账户信息功能抽象方法，方法名为getAccountByUserId，并通过@Select注解指定SQL语句。
(3)在mappers目录下复制UserMapper.xml文件为AccountMapper.xml。
(4)修改AccountMapper.xml文件内容，指定namespace配置信息。
(5)编写测试类，测试查询结果。
（将AccountDao、AccountMapper.xml、测试类程序代码截图粘贴在下方）


3、基于Mybatis框架,使用注解方式，实现根据用户id修改账户余额功能。
(1)在AccountDao中声明根据id修改账户余额功能抽象方法，方法名为updateBalanceByUserId。
(2)在updateBalanceByUserId方法上添加@Update注解，并编写SQL语句。
(3)编写单元测试方法，测试程序结果是否正确。
（将AccountDao、测试类程序代码截图粘贴在下方）


4、基于Mybatis框架,使用注解方式，实现开通新账户功能。
(1)在AccountDao中声明新增账户信息功能抽象方法，方法名为insertAccount。
(2)在insertAccount方法上添加@Insert注解，并编写SQL语句。
(3)编写单元测试方法，测试程序结果是否正确。
（将AccountDao、测试类程序代码截图粘贴在下方）

5、基于Mybatis框架,使用注解方式，实现注销账户功能。
(1)在AccountDao中声明删除账户信息功能抽象方法，方法名为deleteAccountByUserId。
(2)在deleteAccountByUserId方法上添加@Delete注解，并编写SQL语句。
(3)编写单元测试方法，测试程序结果是否正确。
（将AccountDao、测试类程序代码截图粘贴在下方）