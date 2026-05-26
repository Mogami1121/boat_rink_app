package com.example.boatrace

data class BoatStadium(
    val number: Int,
    val name: String,
    val reading: String,
    val region: String,
    val url: String,
)

val allBoatStadiums: List<BoatStadium> = listOf(
    BoatStadium(1, "桐生", "きりゅう", "関東", "https://www.kiryu-kyotei.com/"),
    BoatStadium(2, "戸田", "とだ", "関東", "https://www.boatrace-toda.jp/"),
    BoatStadium(3, "江戸川", "えどがわ", "関東", "https://www.boatrace-edogawa.com/"),
    BoatStadium(4, "平和島", "へいわじま", "関東", "https://www.heiwajima.gr.jp/"),
    BoatStadium(5, "多摩川", "たまがわ", "関東", "https://www.boatrace-tamagawa.com/"),
    BoatStadium(6, "浜名湖", "はまなこ", "東海", "https://www.boatrace-hamanako.jp/"),
    BoatStadium(7, "蒲郡", "がまごおり", "東海", "http://www.gamagori-kyotei.com/"),
    BoatStadium(8, "常滑", "とこなめ", "東海", "http://www.boatrace-tokoname.jp/"),
    BoatStadium(9, "津", "つ", "東海", "http://www.boatrace-tsu.com/"),
    BoatStadium(10, "三国", "みくに", "近畿", "https://www.boatrace-mikuni.jp/"),
    BoatStadium(11, "びわこ", "びわこ", "近畿", "https://www.boatrace-biwako.jp/"),
    BoatStadium(12, "住之江", "すみのえ", "近畿", "https://www.boatrace-suminoe.jp/"),
    BoatStadium(13, "尼崎", "あまがさき", "近畿", "https://www.boatrace-amagasaki.jp/"),
    BoatStadium(14, "鳴門", "なると", "四国", "http://www.n14.jp/"),
    BoatStadium(15, "丸亀", "まるがめ", "四国", "https://www.marugameboat.jp/"),
    BoatStadium(16, "児島", "こじま", "中国", "https://www.kojimaboat.jp/"),
    BoatStadium(17, "宮島", "みやじま", "中国", "https://www.boatrace-miyajima.com/"),
    BoatStadium(18, "徳山", "とくやま", "中国", "http://www.boatrace-tokuyama.jp/"),
    BoatStadium(19, "下関", "しものせき", "中国", "https://www.boatrace-shimonoseki.jp/"),
    BoatStadium(20, "若松", "わかまつ", "九州", "https://www.wmb.jp/"),
    BoatStadium(21, "芦屋", "あしや", "九州", "https://www.boatrace-ashiya.com/"),
    BoatStadium(22, "福岡", "ふくおか", "九州", "http://www.boatrace-fukuoka.com/"),
    BoatStadium(23, "唐津", "からつ", "九州", "http://www.boatrace-karatsu.jp/"),
    BoatStadium(24, "大村", "おおむら", "九州", "http://omurakyotei.jp/"),
)
