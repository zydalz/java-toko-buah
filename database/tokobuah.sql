-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 29, 2025 at 01:42 AM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.0.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

-- Tambahkan dua baris ini:
CREATE DATABASE IF NOT EXISTS `tokobuah`;
USE `tokobuah`;

--
-- Table structure for table `buah`
--
CREATE TABLE `buah` (
... (dan seterusnya ke bawah sesuai kode Anda)


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `tokobuah`
--

-- --------------------------------------------------------

--
-- Table structure for table `buah`
--

CREATE TABLE `buah` (
  `kode_buah` char(10) NOT NULL,
  `nama_buah` varchar(50) NOT NULL,
  `kategori` varchar(20) NOT NULL,
  `harga` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `buah`
--

INSERT INTO `buah` (`kode_buah`, `nama_buah`, `kategori`, `harga`) VALUES
('Ag-A', 'Anggur', 'Jumbo', 79200.00),
('Ag-B', 'Anggur', 'Sedang', 75600.00),
('Ag-C', 'Anggur', 'Kecil', 72000.00),
('Jr-A', 'Jeruk', 'Jumbo', 44000.00),
('Jr-B', 'Jeruk', 'Sedang', 42000.00),
('Jr-C', 'Jeruk', 'Kecil', 40000.00),
('Mg-A', 'Mangga', 'Jumbo', 33000.00),
('Mg-B', 'Mangga', 'Sedang', 31500.00),
('Mg-C', 'Mangga', 'Kecil', 30000.00);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `buah`
--
ALTER TABLE `buah`
  ADD PRIMARY KEY (`kode_buah`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
