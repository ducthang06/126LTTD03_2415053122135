package com.ute.dieuchuyenluot_2415053122135

data class TheLuot(
    val maThe_2135:String,
    val hoTen_2135:String,
    val soLuot_2135:Int,
    val tenVietTat_2135:String,
    val nhomLuot_2135:String
)
fun String.vietTatTen_2135(): String{
    return this.trim()
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .joinToString("") {it.substring(0,1).uppercase()}
}
object QuyTacThe_2135 {
    fun taoMaThe_2135(soThuTu: Int): String {
        return "T$soThuTu"
    }

    fun phanLoai_2135(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Ít lượt"
            in 4..6 -> "Vừa lượt"
            in 7..9 -> "Nhiều lượt"
            else -> "Không hợp lệ"
        }
    }
}
