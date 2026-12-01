-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 01, 2026 at 09:02 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `school_management_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `admins`
--

CREATE TABLE `admins` (
  `admin_id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admins`
--

INSERT INTO `admins` (`admin_id`, `username`, `password`) VALUES
(1, 'admin', 'admin123');

-- --------------------------------------------------------

--
-- Table structure for table `attendance`
--

CREATE TABLE `attendance` (
  `student_id` varchar(20) NOT NULL,
  `course_name` varchar(100) NOT NULL,
  `date` date NOT NULL,
  `status` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `attendance`
--

INSERT INTO `attendance` (`student_id`, `course_name`, `date`, `status`) VALUES
('2026-2513-BN-0', 'Programming 3', '2026-11-30', 'Present'),
('2026-2513-BN-0', 'Programming 3', '2026-12-01', 'Present'),
('2026-3617-BN-0', 'Programming 3', '2026-12-01', 'Present'),
('2026-3845-BN-0', 'Programming 3', '2026-11-30', 'Present'),
('2026-3845-BN-0', 'Programming 3', '2026-12-01', 'Present'),
('2026-4983-BN-0', 'Programming 3', '2026-11-05', 'Present'),
('2026-4983-BN-0', 'Programming 3', '2026-11-30', 'Absent'),
('2026-4983-BN-0', 'Programming 3', '2026-12-01', 'Present'),
('2026-6663-BN-0', 'Programming 3', '2026-11-05', 'Present'),
('2026-6663-BN-0', 'Programming 3', '2026-11-30', 'Present'),
('2026-6663-BN-0', 'Programming 3', '2026-12-01', 'Present'),
('2026-8297-BN-0', 'Programming 3', '2026-11-30', 'Present'),
('2026-8297-BN-0', 'Programming 3', '2026-12-01', 'Present'),
('2026-9633-BN-0', 'Programming 3', '2026-11-05', 'Present'),
('2026-9633-BN-0', 'Programming 3', '2026-11-30', 'Present'),
('2026-9633-BN-0', 'Programming 3', '2026-12-01', 'Present'),
('2026-9701-BN-0', 'Programming 3', '2026-12-01', 'Present');

-- --------------------------------------------------------

--
-- Table structure for table `courses`
--

CREATE TABLE `courses` (
  `course_id` varchar(20) NOT NULL,
  `course_name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `courses`
--

INSERT INTO `courses` (`course_id`, `course_name`) VALUES
('CS101', 'Programming 3'),
('CS102', 'Data Structures'),
('CS103', 'Network Administration'),
('CS104', 'Object Oriented Programming'),
('GE101', 'Reading in Visual Arts'),
('GE102', 'Understanding Yourself'),
('IT101', 'Computer Networks'),
('IT102', 'Operating Systems'),
('PE101', 'PathFit 2');

-- --------------------------------------------------------

--
-- Table structure for table `enrollments`
--

CREATE TABLE `enrollments` (
  `student_id` varchar(20) NOT NULL,
  `course_name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `enrollments`
--

INSERT INTO `enrollments` (`student_id`, `course_name`) VALUES
('2026-2513-BN-0', 'Data Structures'),
('2026-2513-BN-0', 'Network Administration'),
('2026-2513-BN-0', 'Object Oriented Programming'),
('2026-2513-BN-0', 'Programming 3'),
('2026-3617-BN-0', 'Network Administration'),
('2026-3617-BN-0', 'Programming 3'),
('2026-3617-BN-0', 'Reading in Visual Arts'),
('2026-3845-BN-0', 'Computer Networks'),
('2026-3845-BN-0', 'Data Structures'),
('2026-3845-BN-0', 'Network Administration'),
('2026-3845-BN-0', 'Programming 3'),
('2026-3845-BN-0', 'Reading in Visual Arts'),
('2026-4983-BN-0', 'Data Structures'),
('2026-4983-BN-0', 'Network Administration'),
('2026-4983-BN-0', 'Programming 3'),
('2026-4983-BN-0', 'Reading in Visual Arts'),
('2026-5126-BN-0', 'Computer Networks'),
('2026-5126-BN-0', 'Reading in Visual Arts'),
('2026-6663-BN-0', 'Data Structures'),
('2026-6663-BN-0', 'Network Administration'),
('2026-6663-BN-0', 'Programming 3'),
('2026-8297-BN-0', 'Data Structures'),
('2026-8297-BN-0', 'Network Administration'),
('2026-8297-BN-0', 'Programming 3'),
('2026-9633-BN-0', 'Data Structures'),
('2026-9633-BN-0', 'Programming 3'),
('2026-9701-BN-0', 'Data Structures'),
('2026-9701-BN-0', 'Network Administration'),
('2026-9701-BN-0', 'Programming 3'),
('2026-9701-BN-0', 'Reading in Visual Arts');

-- --------------------------------------------------------

--
-- Table structure for table `grades`
--

CREATE TABLE `grades` (
  `student_id` varchar(20) NOT NULL,
  `course_name` varchar(100) NOT NULL,
  `score` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `grades`
--

INSERT INTO `grades` (`student_id`, `course_name`, `score`) VALUES
('2026-2513-BN-0', 'Data Structures', 99),
('2026-2513-BN-0', 'Network Administration', 97),
('2026-2513-BN-0', 'Programming 3', 98),
('2026-3617-BN-0', 'Network Administration', 55),
('2026-3617-BN-0', 'Programming 3', 78),
('2026-3617-BN-0', 'Reading in Visual Arts', 21),
('2026-3845-BN-0', 'Data Structures', 90),
('2026-3845-BN-0', 'Network Administration', 90),
('2026-3845-BN-0', 'Programming 3', 90),
('2026-4983-BN-0', 'Network Administration', 78),
('2026-4983-BN-0', 'Programming 3', 99),
('2026-5126-BN-0', 'Computer Networks', 68),
('2026-5126-BN-0', 'Reading in Visual Arts', 76);

-- --------------------------------------------------------

--
-- Table structure for table `students`
--

CREATE TABLE `students` (
  `student_id` varchar(20) NOT NULL,
  `name` varchar(100) NOT NULL,
  `gwa` double DEFAULT 0,
  `password` varchar(50) DEFAULT '12345'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `students`
--

INSERT INTO `students` (`student_id`, `name`, `gwa`, `password`) VALUES
('2026-2513-BN-0', 'Jean Silvio', 98, '12345'),
('2026-3617-BN-0', 'Ed Dela Cruz', 51.333333333333336, '12345'),
('2026-3845-BN-0', 'Shanise Relacion', 90, '12345'),
('2026-4983-BN-0', 'Anne Tiu', 88.5, '12345'),
('2026-5126-BN-0', 'Beatrice Tiu', 72, '12345'),
('2026-6663-BN-0', 'Angel Espejo', 0, '12345'),
('2026-8297-BN-0', 'Noemie', 0, '12345'),
('2026-9633-BN-0', 'Allesia Tiu', 0, '12345'),
('2026-9701-BN-0', 'Argel', 0, '12345');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admins`
--
ALTER TABLE `admins`
  ADD PRIMARY KEY (`admin_id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `attendance`
--
ALTER TABLE `attendance`
  ADD PRIMARY KEY (`student_id`,`course_name`,`date`);

--
-- Indexes for table `courses`
--
ALTER TABLE `courses`
  ADD PRIMARY KEY (`course_id`);

--
-- Indexes for table `enrollments`
--
ALTER TABLE `enrollments`
  ADD PRIMARY KEY (`student_id`,`course_name`);

--
-- Indexes for table `grades`
--
ALTER TABLE `grades`
  ADD PRIMARY KEY (`student_id`,`course_name`);

--
-- Indexes for table `students`
--
ALTER TABLE `students`
  ADD PRIMARY KEY (`student_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admins`
--
ALTER TABLE `admins`
  MODIFY `admin_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `attendance`
--
ALTER TABLE `attendance`
  ADD CONSTRAINT `attendance_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE CASCADE;

--
-- Constraints for table `enrollments`
--
ALTER TABLE `enrollments`
  ADD CONSTRAINT `enrollments_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE CASCADE;

--
-- Constraints for table `grades`
--
ALTER TABLE `grades`
  ADD CONSTRAINT `grades_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
