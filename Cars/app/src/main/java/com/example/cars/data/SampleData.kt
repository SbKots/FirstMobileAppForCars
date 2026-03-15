package com.example.cars.data

import com.example.cars.R
import com.example.cars.model.Car

object SampleData {
    val cars = listOf(
        Car(
            1,
            "Toyota Camry",
            "3 500 000 ₽",
            "2022",
            "2.5 л",
            "181 л.с.",
            "Белый",
            "Автомат",
            "Надежный седан для города и трассы.",
            R.drawable.camry
        ),
        Car(
            2,
            "BMW 5 Series",
            "5 200 000 ₽",
            "2025",
            "2.0 л",
            "249 л.с.",
            "Чёрный",
            "Автомат",
            "Комфортный бизнес-седан.",
            R.drawable.bmw5
        ),
        Car(
            3,
            "Audi A6",
            "5 800 000 ₽",
            "2017",
            "2.0 л",
            "245 л.с.",
            "Чёрный",
            "Робот",
            "Стильный автомобиль премиум-класса.",
            R.drawable.audi_a6
        ),
        Car(
            4,
            "Kia Sportage",
            "3 100 000 ₽",
            "2022",
            "2.0 л",
            "150 л.с.",
            "Серебристый",
            "Автомат",
            "Популярный городской кроссовер.",
            R.drawable.kia_sportage
        ),
        Car(
            5,
            "Mercedes C-Class",
            "4 900 000 ₽",
            "2021",
            "2.0 л",
            "204 л.с.",
            "Серебристый",
            "Автомат",
            "Комфорт и престиж в одном автомобиле.",
            R.drawable.mercedes_c
        ),
        Car(
            6,
            "Hyundai Tucson",
            "2 950 000 ₽",
            "2022",
            "2.0 л",
            "156 л.с.",
            "Белый",
            "Автомат",
            "Практичный семейный кроссовер.",
            R.drawable.hyundai_tucson
        ),
        Car(
            7,
            "Skoda Octavia A7 FL RS",
            "2 750 000 ₽",
            "2020",
            "2.0 л TSI",
            "245 л.с.",
            "Зеленый",
            "Робот DSG",
            "Спортивная версия Octavia с мощным двигателем и агрессивным дизайном.",
            R.drawable.octavia_rs
        )
    )
}