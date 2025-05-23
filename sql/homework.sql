drop table if exists b_course;
CREATE TABLE b_course (
                          course_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                          course_name varchar(255) comment '课程名称',
                          user_id BIGINT comment '教师用户id'
)COMMENT '课程';

drop table if exists b_chapter;
CREATE TABLE b_chapter (
                           chapter_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                           course_id BIGINT comment '课程id',
                           parent_id BIGINT comment '上级章节id',
                           chapter_name varchar(20) comment '类型名称'
)COMMENT '章节信息';

drop table if exists b_topic_type;
CREATE TABLE b_topic_type (
                              topic_type_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                              course_id BIGINT comment '课程id',
                              chapter_id BIGINT comment '章节id',
                              topic_type_name varchar(20) comment '类型名称'
)COMMENT '题目类型';

drop table if exists b_topic_label;
CREATE TABLE b_topic_label (
                               topic_label_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                               course_id BIGINT comment '课程id',
                               chapter_id BIGINT comment '章节id',
                               topic_label_name varchar(20) comment '标签名称'
)COMMENT '标签';

drop table if exists b_comment_type;
CREATE TABLE b_comment_type (
                                comment_type_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                                course_id BIGINT comment '课程id',
                                parent_id BIGINT comment '上级id',
                                comment_type_name varchar(255) comment '评语类型名称'
)COMMENT '评语类型';

drop table if exists b_comment;
CREATE TABLE b_comment (
                           comment_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                           comment_type_id BIGINT comment '评语类型id',
                           comment_name varchar(255) comment '评语名称'
)COMMENT '评语';

drop table if exists b_topic;
CREATE TABLE b_topic (
                         topic_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                         course_id BIGINT comment '课程id',
                         topic_type_id BIGINT comment '题目类型',
                         topic_title varchar(20) comment '题目标题',
                         label_ids varchar(255) comment '标签ids',
                         topic_score varchar(10) comment '题目分数',
                         topic_urls varchar(500) comment '图片',
                         topic_info varchar(500) comment '题目叙述',
                         topic_answer_urls varchar(500) comment '题目答案图片',
                         topic_answer_info varchar(500) comment '题目答案信息'
)COMMENT '题库信息';

-- 批语 绑定 题目信息 =============================================================
drop table if exists b_topic_comment;
CREATE TABLE b_topic_comment (
                                 topic_id BIGINT comment '题库id',
                                 comment_id BIGINT comment '评语id',
                                 weight_num varchar(20) comment '权重数值'
)COMMENT '题目评语中间表';


drop table if exists b_class;
CREATE TABLE b_class (
                         class_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                         course_id varchar(255) comment '课程id',
                         class_name varchar(255) comment '班级名称',
                         class_state varchar(50) comment '班级状态',
                         last_time datetime comment '最近作业截止时间',
                         svg_num varchar(50) comment '平均分'
)COMMENT '班级信息';

drop table if exists b_student;
CREATE TABLE b_student (
                           student_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                           student_name varchar(255) comment '学生姓名',
                           student_tel varchar(255) comment '手机号',
                           student_email varchar(255) comment '邮箱',
                           student_no varchar(255) comment '学号',
                           user_id BIGINT comment '学生用户id'
)COMMENT '学生信息';

-- 学生班级 多对多   ===============================================================
drop table if exists b_student_class;
CREATE TABLE b_student_class (
                                 student_id BIGINT  COMMENT '学生id',
                                 class_id BIGINT  COMMENT '班级id'
)COMMENT '学生班级信息';

-- 作业可以发布班级  截至操作 删除
drop table if exists b_homework_content;
CREATE TABLE b_homework_content (
                                    homework_content_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                                    course_id BIGINT comment '课程id',
                                    homework_content_name varchar(255) comment '作业分类名称'
)COMMENT '作业分类';

drop table if exists b_homework;
CREATE TABLE b_homework (
                            homework_id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                            course_id BIGINT comment '课程id',
                            homework_title varchar(255) comment '标题',
                            homework_content_id BIGINT comment '目录id',
                            homework_describe varchar(255) comment '描述',
                            topic_ids varchar(255) comment '题目IDs',
                            limit_time datetime comment '截止时间',
                            class_ids varchar(255) comment '班级ids',
                            user_id BIGINT comment '用户id'
)COMMENT '作业信息';

drop table if exists b_homework_student;
CREATE TABLE b_homework_student (
                                    id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                                    homework_id BIGINT comment '作业信息id',
                                    student_id BIGINT comment '学生id',
                                    info_state varchar(50) comment '状态'
)COMMENT '学生作业';

drop table if exists b_topic_student;
CREATE TABLE b_topic_student (
                                 id BIGINT AUTO_INCREMENT PRIMARY KEY  COMMENT '主键ID',
                                 homework_student_id BIGINT comment '学生作业id',
                                 student_id BIGINT comment '学生id',
                                 info_state varchar(50) comment '状态',
                                 topic_id BIGINT comment '题目id',
                                 answer_info varchar(500) comment '回答信息',
                                 answer_urls varchar(500) comment '回答图片',
                                 info_num varchar(50) comment '得分',
                                 info_correct varchar(255) comment '批改信息'
)COMMENT '学生作业题目';

-- 作业题目批改标语 =============================================================================
drop table if exists b_topic_student_teacher;
CREATE TABLE b_topic_student_teacher (
                                         topic_student_id BIGINT comment '学生作业题目id',
                                         topic_id BIGINT comment '题目id',
                                         comment_id BIGINT comment '评语id',
                                         weight_num varchar(20) comment '权重数值'
)COMMENT '作业题目批改标语';







