一、实验实训目的和要求
实验目的:
1、掌握一对多、多对一表关联应用场景
2. 掌握掌握一对多、多对一表设计
3. 掌握多表关联查询sql语句的编写
4. 掌握Mybatis多表关联实体类及自定义结果集映射的代码开发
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
1、完成当前实验数据库、表创建。
(1)在mybatis_test数据库创建教师表teacher；
(2)复用上一个实验的学生表student；
(3)创建教师和学生中间关联表student_teacher 
(4)插入测试数据,理解表关联关系。
(将创建teacher表、中间关联表student_teacher表截图粘贴在下方)

2、在entity包下创建Teacher实体类，属性参考数据表，并完成Teacher和Student类关联设计。
（将Teacher、Student实体类代码截图粘贴在下方）


3、在StudentDao接口中定义查询所有学生及其对应的老师的信息的方法。
(1) 在StudentMapper.xml中编写自定义结果集映射。
(2) 在StudentMapper.xml中编写表关联查询SQL语句，并通过resultMap属性指定自定义结果集封装。
(3) 在测试类中完成测试。
（将StudentDao、StudentMapper.xml、测试类程序代码截图粘贴在下方）

4、在TeacherDao接口中定义所有老师及其对应的学生的信息的方法。
(1) 在TeacherMapper.xml中编写自定义结果集映射。
(2) 在TeacherMapper.xml中编写表关联查询SQL语句，并通过resultMap属性指定自定义结果集封装。
(3) 在测试类中完成测试。
（将TeacherDao、TeacherMapper.xml、测试类程序代码截图粘贴在下方）

5、在TeacherDao接口中定义根据老师姓名查询该老师对应的所有学生的信息。
(1) 在TeacherMapper.xml中编写表关联查询SQL语句，并通过resultMap属性指定自定义结果集封装。
(2) 在测试类中完成测试。