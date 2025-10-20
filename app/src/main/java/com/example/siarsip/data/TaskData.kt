package com.example.siarsip.data

import com.example.siarsip.model.Task

object TaskData {
    val initialTasks = mutableListOf(
        Task(
            id = 1,
            title = "Project UAS Kasir Warung Bakmie",
            course = "Dasar-dasar Pemograman",
            description = "Project ini merupakan implementasi sistem kasir sederhana untuk warung bakmi. Dibuat menggunakan bahasa pemograman C++ dengan framework Borland Builder.",
            isPublic = true,
            taskType = "Individu",
            link = "github.com/usn/kasir-bakmie",
            views = 24,
            timestamp = "6 hari lalu"
        ),
        Task(
            id = 2,
            title = "Project Praktikum Pemetaan Jumlah Toko Bangunan di Bypass",
            course = "Sistem Informasi Geografis",
            description = "Pemetaan SIG untuk toko bangunan di Bypass.",
            isPublic = true,
            taskType = "Kelompok",
            link = "github.com/usn/sig-project",
            views = 12,
            timestamp = "2 minggu lalu"
        ),
        Task(
            id = 3,
            title = "Penerapan ERP untuk Surat Sakit pada Klinik Ani",
            course = "Enterprise Resource Planning",
            description = "Analisis dan penerapan ERP Odoo.",
            isPublic = true,
            taskType = "Kelompok",
            link = "github.com/usn/erp-klinik",
            views = 18,
            timestamp = "1 bulan lalu"
        ),
        Task(
            id = 4,
            title = "Design UI/UX SISEMHAS",
            course = "Interaksi Manusia Komputer",
            description = "Desain high-fidelity untuk aplikasi SISEMHAS.",
            isPublic = false,
            taskType = "Individu",
            link = "figma.com/usn/sisemhas",
            views = 0,
            timestamp = "1 bulan lalu"
        ),
        Task(
            id = 5,
            title = "Analisis Performa Website Unand",
            course = "Interaksi Manusia Komputer",
            description = "Analisis performa menggunakan Lighthouse dan GTMetrix.",
            isPublic = true,
            taskType = "Kelompok",
            link = "github.com/usn/web-unand",
            views = 30,
            timestamp = "2 bulan lalu"
        ),
        Task(
            id = 6,
            title = "Prototyping Aplikasi Donor Darah",
            course = "Interaksi Manusia Komputer",
            description = "Membuat high-fidelity prototype di Figma.",
            isPublic = true,
            taskType = "Individu",
            link = "figma.com/usn/donor-darah",
            views = 22,
            timestamp = "2 bulan lalu"
        ),
        Task(
            id = 7,
            title = "Implementasi Algoritma Dijkstra",
            course = "Struktur Data dan Algoritma",
            description = "Mencari rute terpendek dengan Python.",
            isPublic = true,
            taskType = "Individu",
            link = "github.com/usn/dijkstra",
            views = 10,
            timestamp = "3 bulan lalu"
        ),
        Task(
            id = 8,
            title = "Cloud Service untuk Startup",
            course = "Cloud Computing",
            description = "Perbandingan AWS, GCP, dan Azure.",
            isPublic = false,
            taskType = "Kelompok",
            link = "drive.google.com/...",
            views = 32,
            timestamp = "3 bulan lalu"
        )
    )

    val courses = listOf(
        "Dasar-dasar Pemograman",
        "Interaksi Manusia dan Komputer",
        "Sistem Informasi Geografis",
        "Pengantar Bisnis dan Manajemen",
        "Enterprise Resource Planning",
        "Struktur Data dan Algoritma",
        "Cloud Computing"
    )

    val taskTypes = listOf("Individu", "Kelompok")
}