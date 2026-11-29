-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Nov 29, 2026 at 06:42 AM
-- Server version: 8.0.30
-- PHP Version: 8.2.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `asis4_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `transaksi`
--

CREATE TABLE `transaksi` (
  `idTransaksi` int NOT NULL,
  `nama` varchar(25) NOT NULL,
  `layanan` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `totalBayar` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `transaksi`
--

INSERT INTO `transaksi` (`idTransaksi`, `nama`, `layanan`, `totalBayar`) VALUES
(1, 'wahyu', 'Website Profesional (Rp1.049.000)', 1149000),
(2, 'abdi', 'Website Profesional (Rp1.049.000)', 1049000),
(3, 'nufa', 'Website Profesional (Rp1.049.000)', 1149000),
(4, 'fadila', '', 1149000),
(5, 'ifad', 'Website Profesional (Rp1.049.000)', 1049000),
(6, 'ya', 'Website Profesional (Rp1.049.000)', 1049000),
(7, 'fia', 'Website Profesional (Rp1.049.000)', 1149000),
(8, 'aldi', 'Website Profesional (Rp1.049.000)', 1049000),
(9, 'reksa', 'Website Profesional (Rp1.049.000)', 1049000),
(10, 'rama', 'Website Profesional (Rp1.049.000)', 1049000),
(12, 'yayaya', 'Website Profesional (Rp1.049.000)', 1049000);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `transaksi`
--
ALTER TABLE `transaksi`
  ADD PRIMARY KEY (`idTransaksi`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `transaksi`
--
ALTER TABLE `transaksi`
  MODIFY `idTransaksi` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
