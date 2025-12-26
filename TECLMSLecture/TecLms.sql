CREATE DATABASE  IF NOT EXISTS `teclms_new` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `teclms_new`;
-- MySQL dump 10.13  Distrib 8.0.34, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: teclms_new
-- ------------------------------------------------------
-- Server version	8.0.34

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin` (
  `staff_no` int NOT NULL,
  `address` varchar(255) DEFAULT NULL,
  `position` varchar(100) DEFAULT NULL,
  `country` varchar(100) DEFAULT NULL,
  `telephone` int DEFAULT NULL,
  `profile` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`staff_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `attendance`
--

DROP TABLE IF EXISTS `attendance`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `attendance` (
  `attendance_id` int NOT NULL AUTO_INCREMENT,
  `student_Reg_no` int NOT NULL,
  `course_Course_id` char(7) NOT NULL,
  `state` tinyint DEFAULT NULL,
  `date` date DEFAULT NULL,
  PRIMARY KEY (`attendance_id`,`student_Reg_no`,`course_Course_id`),
  KEY `fk_attendance_student1_idx` (`student_Reg_no`),
  KEY `fk_attendance_course1_idx` (`course_Course_id`),
  CONSTRAINT `fk_attendance_course1` FOREIGN KEY (`course_Course_id`) REFERENCES `course` (`Course_id`),
  CONSTRAINT `fk_attendance_student1` FOREIGN KEY (`student_Reg_no`) REFERENCES `student` (`Reg_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `attendance`
--

LOCK TABLES `attendance` WRITE;
/*!40000 ALTER TABLE `attendance` DISABLE KEYS */;
/*!40000 ALTER TABLE `attendance` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `course`
--

DROP TABLE IF EXISTS `course`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `course` (
  `Course_id` char(7) NOT NULL,
  `Name` varchar(20) DEFAULT NULL,
  `Number_Of_Student` int DEFAULT NULL,
  `Offered_department` varchar(255) DEFAULT NULL,
  `Hours` int DEFAULT NULL,
  PRIMARY KEY (`Course_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `course`
--

LOCK TABLES `course` WRITE;
/*!40000 ALTER TABLE `course` DISABLE KEYS */;
/*!40000 ALTER TABLE `course` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `coursemetrial`
--

DROP TABLE IF EXISTS `coursemetrial`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `coursemetrial` (
  `Course_m_id` varchar(255) NOT NULL,
  `Describition` varchar(255) DEFAULT NULL,
  `File_url` varchar(255) DEFAULT NULL,
  `course_Course_id` char(7) NOT NULL,
  PRIMARY KEY (`Course_m_id`,`course_Course_id`),
  KEY `fk_coursemetrial_course1_idx` (`course_Course_id`),
  CONSTRAINT `fk_coursemetrial_course1` FOREIGN KEY (`course_Course_id`) REFERENCES `course` (`Course_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `coursemetrial`
--

LOCK TABLES `coursemetrial` WRITE;
/*!40000 ALTER TABLE `coursemetrial` DISABLE KEYS */;
/*!40000 ALTER TABLE `coursemetrial` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `department`
--

DROP TABLE IF EXISTS `department`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `department` (
  `name` varchar(255) NOT NULL,
  `location` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `department`
--

LOCK TABLES `department` WRITE;
/*!40000 ALTER TABLE `department` DISABLE KEYS */;
/*!40000 ALTER TABLE `department` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lecture`
--

DROP TABLE IF EXISTS `lecture`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lecture` (
  `staff_no` int NOT NULL,
  `address` varchar(255) DEFAULT NULL,
  `country` varchar(100) DEFAULT NULL,
  `position` varchar(100) DEFAULT NULL,
  `telephone` int DEFAULT NULL,
  `general` varchar(255) DEFAULT NULL,
  `profile` varchar(255) DEFAULT NULL,
  `department_name` varchar(255) NOT NULL,
  PRIMARY KEY (`staff_no`,`department_name`),
  KEY `fk_lecture_department1_idx` (`department_name`),
  CONSTRAINT `fk_lecture_department1` FOREIGN KEY (`department_name`) REFERENCES `department` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lecture`
--

LOCK TABLES `lecture` WRITE;
/*!40000 ALTER TABLE `lecture` DISABLE KEYS */;
/*!40000 ALTER TABLE `lecture` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `medical`
--

DROP TABLE IF EXISTS `medical`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `medical` (
  `Reference_no` varchar(45) NOT NULL,
  `Course_id` char(45) NOT NULL,
  `student_Reg_no` int NOT NULL,
  `Place` varchar(45) DEFAULT NULL,
  `Date` date DEFAULT NULL,
  `Reason` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`Reference_no`,`Course_id`,`student_Reg_no`),
  KEY `fk_medical_student1_idx` (`student_Reg_no`),
  CONSTRAINT `fk_medical_student1` FOREIGN KEY (`student_Reg_no`) REFERENCES `student` (`Reg_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `medical`
--

LOCK TABLES `medical` WRITE;
/*!40000 ALTER TABLE `medical` DISABLE KEYS */;
/*!40000 ALTER TABLE `medical` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notice`
--

DROP TABLE IF EXISTS `notice`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notice` (
  `notice_id` int NOT NULL AUTO_INCREMENT,
  `admin_staff_no` int NOT NULL,
  `title` varchar(255) DEFAULT NULL,
  `details` varchar(255) DEFAULT NULL,
  `date_time` datetime DEFAULT NULL,
  `documents` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`notice_id`,`admin_staff_no`),
  KEY `fk_notice_admin1_idx` (`admin_staff_no`),
  CONSTRAINT `fk_notice_admin1` FOREIGN KEY (`admin_staff_no`) REFERENCES `admin` (`staff_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notice`
--

LOCK TABLES `notice` WRITE;
/*!40000 ALTER TABLE `notice` DISABLE KEYS */;
/*!40000 ALTER TABLE `notice` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student`
--

DROP TABLE IF EXISTS `student`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `student` (
  `Reg_no` int NOT NULL,
  `Address` varchar(45) DEFAULT NULL,
  `Name` varchar(20) DEFAULT NULL,
  `Email` varchar(30) DEFAULT NULL,
  `Payables` int DEFAULT NULL,
  `Level` int DEFAULT NULL,
  `Last_login` time DEFAULT NULL,
  `department_name` varchar(255) NOT NULL,
  PRIMARY KEY (`Reg_no`,`department_name`),
  KEY `fk_student_department1_idx` (`department_name`),
  CONSTRAINT `fk_student_department1` FOREIGN KEY (`department_name`) REFERENCES `department` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student`
--

LOCK TABLES `student` WRITE;
/*!40000 ALTER TABLE `student` DISABLE KEYS */;
/*!40000 ALTER TABLE `student` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student_mark`
--

DROP TABLE IF EXISTS `student_mark`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `student_mark` (
  `student_Reg_no` int NOT NULL,
  `course_Course_id` char(7) NOT NULL,
  `Mid_term` decimal(10,0) DEFAULT NULL,
  `final_tyeory` decimal(10,0) DEFAULT NULL,
  `final_practical` decimal(10,0) DEFAULT NULL,
  `assesment` decimal(10,0) DEFAULT NULL,
  `final_marks` decimal(10,0) DEFAULT NULL,
  `GPA` decimal(10,0) DEFAULT NULL,
  `Student_markcol1` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`student_Reg_no`,`course_Course_id`),
  KEY `fk_student_mark_student_idx` (`student_Reg_no`),
  KEY `fk_student_mark_course1_idx` (`course_Course_id`),
  CONSTRAINT `fk_student_mark_course1` FOREIGN KEY (`course_Course_id`) REFERENCES `course` (`Course_id`),
  CONSTRAINT `fk_student_mark_student` FOREIGN KEY (`student_Reg_no`) REFERENCES `student` (`Reg_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student_mark`
--

LOCK TABLES `student_mark` WRITE;
/*!40000 ALTER TABLE `student_mark` DISABLE KEYS */;
/*!40000 ALTER TABLE `student_mark` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `technicalofficer`
--

DROP TABLE IF EXISTS `technicalofficer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `technicalofficer` (
  `staff_no` int NOT NULL,
  `address` varchar(255) DEFAULT NULL,
  `position` varchar(100) DEFAULT NULL,
  `country` varchar(100) DEFAULT NULL,
  `telephone` int DEFAULT NULL,
  `profile` varchar(255) DEFAULT NULL,
  `department_name` varchar(255) NOT NULL,
  PRIMARY KEY (`staff_no`,`department_name`),
  KEY `fk_technicalofficer_department1_idx` (`department_name`),
  CONSTRAINT `fk_technicalofficer_department1` FOREIGN KEY (`department_name`) REFERENCES `department` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `technicalofficer`
--

LOCK TABLES `technicalofficer` WRITE;
/*!40000 ALTER TABLE `technicalofficer` DISABLE KEYS */;
/*!40000 ALTER TABLE `technicalofficer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `timetable`
--

DROP TABLE IF EXISTS `timetable`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `timetable` (
  `Timetable_id` int NOT NULL,
  `Semester` varchar(45) DEFAULT NULL,
  `Year` int DEFAULT NULL,
  `Time` time DEFAULT NULL,
  `Timetablecol` int DEFAULT NULL,
  `Date` date DEFAULT NULL,
  `Activity` varchar(45) DEFAULT NULL,
  `course_Course_id` char(7) NOT NULL,
  PRIMARY KEY (`Timetable_id`,`course_Course_id`),
  KEY `fk_timetable_course1_idx` (`course_Course_id`),
  CONSTRAINT `fk_timetable_course1` FOREIGN KEY (`course_Course_id`) REFERENCES `course` (`Course_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `timetable`
--

LOCK TABLES `timetable` WRITE;
/*!40000 ALTER TABLE `timetable` DISABLE KEYS */;
/*!40000 ALTER TABLE `timetable` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-04-16 23:11:43
