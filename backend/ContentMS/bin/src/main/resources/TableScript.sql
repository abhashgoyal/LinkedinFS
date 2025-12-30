DROP SCHEMA IF EXISTS infymentor_db;

CREATE SCHEMA infymentor_db;
USE infymentor_db;
   
create table mentor (
   mentor_id INT AUTO_INCREMENT,
   mentor_name VARCHAR(20) not null,
   projects_mentored INT not null,
   CONSTRAINT ps_mentor_id_pk PRIMARY KEY (mentor_id)
);



INSERT INTO Mentor VALUES(1000,'William',0);
INSERT INTO Mentor VALUES(1001,'John',1);
INSERT INTO Mentor VALUES(1002,'Warner',3);
INSERT INTO Mentor VALUES(1003,'James',0);
INSERT INTO Mentor VALUES(1004,'Allen',0); 
INSERT INTO Mentor VALUES(1005,'Peter',1); 
INSERT INTO Mentor VALUES(1006,'Smith',1); 
INSERT INTO Mentor VALUES(1007,'Chris',1);
INSERT INTO Mentor VALUES(1008,'Alice',2);
INSERT INTO Mentor VALUES(1009,'Bethany',2);



commit;

select * from mentor;

