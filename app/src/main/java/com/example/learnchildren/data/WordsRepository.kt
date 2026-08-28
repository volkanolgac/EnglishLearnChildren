package com.example.learnchildren.data

import com.example.learnchildren.data.model.Category
import com.example.learnchildren.data.model.Word

object WordsRepository {

    val CATEGORIES: List<Category> = listOf(
        Category(id = "fruits", nameTr = "Meyveler", nameEn = "Fruits", emoji = "🍎", bgColor = "#FFF0F0", unlockAfter = 0),
        Category(id = "colors", nameTr = "Renkler", nameEn = "Colors", emoji = "🎨", bgColor = "#F0F8FF", unlockAfter = 5),
        Category(id = "shapes", nameTr = "Şekiller", nameEn = "Shapes", emoji = "🔷", bgColor = "#F0FFF0", unlockAfter = 10),
        Category(id = "animals", nameTr = "Hayvanlar", nameEn = "Animals", emoji = "🐶", bgColor = "#FFFAF0", unlockAfter = 15),
        Category(id = "kitchen", nameTr = "Mutfak Eşyaları", nameEn = "Kitchen Items", emoji = "🍽️", bgColor = "#FFF8E8", unlockAfter = 20),
        Category(id = "vehicles", nameTr = "Taşıtlar", nameEn = "Vehicles", emoji = "🚗", bgColor = "#E8F0FF", unlockAfter = 25),
        Category(id = "body", nameTr = "Vücudumuz", nameEn = "Body Parts", emoji = "👦", bgColor = "#FFF0F5", unlockAfter = 30),
        Category(id = "toys", nameTr = "Oyuncaklar", nameEn = "Toys", emoji = "🧸", bgColor = "#F5F0FF", unlockAfter = 35)
    )

    val WORDS: List<Word> = listOf(
        // FRUITS
        Word(id = "apple", tr = "Elma", en = "Apple", category = "fruits", bgColor = "#FFE8E8", emoji = "🍎"),
        Word(id = "banana", tr = "Muz", en = "Banana", category = "fruits", bgColor = "#FFF9E0", emoji = "🍌"),
        Word(id = "strawberry", tr = "Çilek", en = "Strawberry", category = "fruits", bgColor = "#FFE8F0", emoji = "🍓"),
        Word(id = "orange", tr = "Portakal", en = "Orange", category = "fruits", bgColor = "#FFF3E0", emoji = "🍊"),
        Word(id = "watermelon", tr = "Karpuz", en = "Watermelon", category = "fruits", bgColor = "#E8FFE8", emoji = "🍉"),
        Word(id = "grape", tr = "Üzüm", en = "Grape", category = "fruits", bgColor = "#F0E8FF", emoji = "🍇"),
        Word(id = "pear", tr = "Armut", en = "Pear", category = "fruits", bgColor = "#FFFFF0", emoji = "🍐"),
        Word(id = "peach", tr = "Şeftali", en = "Peach", category = "fruits", bgColor = "#FFE8D0", emoji = "🍑", illustration = "peach"),
        Word(id = "pineapple", tr = "Ananas", en = "Pineapple", category = "fruits", bgColor = "#FFFDE0", emoji = "🍍"),
        Word(id = "kiwi", tr = "Kivi", en = "Kiwi", category = "fruits", bgColor = "#E8FFE8", emoji = "🥝"),
        Word(id = "melon", tr = "Kavun", en = "Melon", category = "fruits", bgColor = "#FFFDE0", emoji = "🍈", illustration = "melon"),
        Word(id = "apricot", tr = "Kayısı", en = "Apricot", category = "fruits", bgColor = "#FFF3E0", emoji = "🥭", illustration = "apricot"),
        Word(id = "cherry", tr = "Kiraz", en = "Cherry", category = "fruits", bgColor = "#FFE8E8", emoji = "🍒"),
        Word(id = "lemon", tr = "Limon", en = "Lemon", category = "fruits", bgColor = "#FFFFE0", emoji = "🍋"),
        Word(id = "coconut", tr = "Hindistan Cevizi", en = "Coconut", category = "fruits", bgColor = "#F5EBE6", emoji = "🥥"),

        // COLORS
        Word(id = "red", tr = "Kırmızı", en = "Red", category = "colors", bgColor = "#FFE0E0", emoji = "🔴", illustration = "colorCircle", color = "#E53935"),
        Word(id = "blue", tr = "Mavi", en = "Blue", category = "colors", bgColor = "#E0EEFF", emoji = "🔵", illustration = "colorCircle", color = "#1E88E5"),
        Word(id = "yellow", tr = "Sarı", en = "Yellow", category = "colors", bgColor = "#FFFBE0", emoji = "🟡", illustration = "colorCircle", color = "#FDD835"),
        Word(id = "green", tr = "Yeşil", en = "Green", category = "colors", bgColor = "#E0FFE8", emoji = "🟢", illustration = "colorCircle", color = "#43A047"),
        Word(id = "orange_color", tr = "Turuncu", en = "Orange", category = "colors", bgColor = "#FFF0E0", emoji = "🟠", illustration = "colorCircle", color = "#FB8C00"),
        Word(id = "pink", tr = "Pembe", en = "Pink", category = "colors", bgColor = "#FFE8F5", emoji = "🩷", illustration = "colorCircle", color = "#EC407A"),
        Word(id = "purple", tr = "Mor", en = "Purple", category = "colors", bgColor = "#F0E8FF", emoji = "🟣", illustration = "colorCircle", color = "#8E24AA"),
        Word(id = "black", tr = "Siyah", en = "Black", category = "colors", bgColor = "#F0F0F0", emoji = "⚫", illustration = "colorCircle", color = "#212121"),
        Word(id = "white", tr = "Beyaz", en = "White", category = "colors", bgColor = "#F8F8F8", emoji = "⚪", illustration = "colorCircle", color = "#FAFAFA"),
        Word(id = "brown", tr = "Kahverengi", en = "Brown", category = "colors", bgColor = "#F0E8D8", emoji = "🟫", illustration = "colorCircle", color = "#795548"),
        Word(id = "gray", tr = "Gri", en = "Gray", category = "colors", bgColor = "#EEEEEE", emoji = "⬜", illustration = "colorCircle", color = "#9E9E9E"),

        // SHAPES
        Word(id = "circle", tr = "Daire", en = "Circle", category = "shapes", bgColor = "#E8F4FF", emoji = "⭕", illustration = "circle", color = "#42A5F5"),
        Word(id = "square", tr = "Kare", en = "Square", category = "shapes", bgColor = "#FFF0E8", emoji = "🟦", illustration = "square", color = "#EF5350"),
        Word(id = "triangle", tr = "Üçgen", en = "Triangle", category = "shapes", bgColor = "#E8FFE8", emoji = "🔺", illustration = "triangle", color = "#66BB6A"),
        Word(id = "star", tr = "Yıldız", en = "Star", category = "shapes", bgColor = "#FFFAE0", emoji = "⭐", illustration = "star", color = "#FFCA28"),
        Word(id = "heart", tr = "Kalp", en = "Heart", category = "shapes", bgColor = "#FFE8E8", emoji = "❤️", illustration = "heart", color = "#EC407A"),
        Word(id = "rectangle", tr = "Dikdörtgen", en = "Rectangle", category = "shapes", bgColor = "#F0E8FF", emoji = "🟩", illustration = "rectangle", color = "#AB47BC"),
        Word(id = "pentagon", tr = "Beşgen", en = "Pentagon", category = "shapes", bgColor = "#FFF0E0", emoji = "⬠", illustration = "pentagon", color = "#FF7043"),
        Word(id = "hexagon", tr = "Altıgen", en = "Hexagon", category = "shapes", bgColor = "#E0FFE8", emoji = "⬡", illustration = "hexagon", color = "#26C6DA"),

        // ANIMALS
        Word(id = "cat", tr = "Kedi", en = "Cat", category = "animals", bgColor = "#FFF8E0", emoji = "🐱"),
        Word(id = "dog", tr = "Köpek", en = "Dog", category = "animals", bgColor = "#FFF0E8", emoji = "🐶"),
        Word(id = "rabbit", tr = "Tavşan", en = "Rabbit", category = "animals", bgColor = "#F8F8F8", emoji = "🐰"),
        Word(id = "cow", tr = "İnek", en = "Cow", category = "animals", bgColor = "#F5F5F5", emoji = "🐮"),
        Word(id = "horse", tr = "At", en = "Horse", category = "animals", bgColor = "#FFF0E0", emoji = "🐴"),
        Word(id = "lion", tr = "Aslan", en = "Lion", category = "animals", bgColor = "#FFF8E0", emoji = "🦁"),
        Word(id = "elephant", tr = "Fil", en = "Elephant", category = "animals", bgColor = "#F0F0FF", emoji = "🐘"),
        Word(id = "monkey", tr = "Maymun", en = "Monkey", category = "animals", bgColor = "#FFF5E0", emoji = "🐵"),
        Word(id = "fish", tr = "Balık", en = "Fish", category = "animals", bgColor = "#E8F8FF", emoji = "🐟"),
        Word(id = "bird", tr = "Kuş", en = "Bird", category = "animals", bgColor = "#E8F8FF", emoji = "🐦"),
        Word(id = "chicken", tr = "Tavuk", en = "Chicken", category = "animals", bgColor = "#FFF8E0", emoji = "🐔"),
        Word(id = "duck", tr = "Ördek", en = "Duck", category = "animals", bgColor = "#E8F4FF", emoji = "🦆"),
        Word(id = "sheep", tr = "Koyun", en = "Sheep", category = "animals", bgColor = "#F8F8F8", emoji = "🐑"),
        Word(id = "donkey", tr = "Eşek", en = "Donkey", category = "animals", bgColor = "#F5F0E8", emoji = "🫏", illustration = "donkey"),
        Word(id = "giraffe", tr = "Zürafa", en = "Giraffe", category = "animals", bgColor = "#FFF8E0", emoji = "🦒"),
        Word(id = "zebra", tr = "Zebra", en = "Zebra", category = "animals", bgColor = "#F8F8F8", emoji = "🦓"),
        Word(id = "hippo", tr = "Hipopotam", en = "Hippo", category = "animals", bgColor = "#E8F0FF", emoji = "🦛"),
        Word(id = "snake", tr = "Yılan", en = "Snake", category = "animals", bgColor = "#E8FFE8", emoji = "🐍"),
        Word(id = "mouse", tr = "Fare", en = "Mouse", category = "animals", bgColor = "#F5F5F5", emoji = "🐭"),
        Word(id = "goat", tr = "Keçi", en = "Goat", category = "animals", bgColor = "#FFF5E0", emoji = "🐐"),
        Word(id = "goose", tr = "Kaz", en = "Goose", category = "animals", bgColor = "#F8F8F8", emoji = "🦢"),
        Word(id = "chick", tr = "Civciv", en = "Chick", category = "animals", bgColor = "#FFFBE0", emoji = "🐤"),

        // KITCHEN ITEMS
        Word(id = "spoon", tr = "Kaşık", en = "Spoon", category = "kitchen", bgColor = "#FFF8E8", emoji = "🥄"),
        Word(id = "fork", tr = "Çatal", en = "Fork", category = "kitchen", bgColor = "#FFF8E8", emoji = "🍴"),
        Word(id = "knife", tr = "Bıçak", en = "Knife", category = "kitchen", bgColor = "#FFF8E8", emoji = "🔪"),
        Word(id = "plate", tr = "Tabak", en = "Plate", category = "kitchen", bgColor = "#FFF8E8", emoji = "🍽️", illustration = "plate"),
        Word(id = "cup", tr = "Bardak", en = "Cup", category = "kitchen", bgColor = "#FFF8E8", emoji = "🥛", illustration = "cup"),
        Word(id = "bowl", tr = "Kase", en = "Bowl", category = "kitchen", bgColor = "#FFF8E8", emoji = "🥣", illustration = "bowl"),
        Word(id = "pot", tr = "Tencere", en = "Pot", category = "kitchen", bgColor = "#FFF8E8", emoji = "🍲", illustration = "pot"),
        Word(id = "pan", tr = "Tava", en = "Pan", category = "kitchen", bgColor = "#FFF8E8", emoji = "🍳"),
        Word(id = "bottle", tr = "Şişe", en = "Bottle", category = "kitchen", bgColor = "#FFF8E8", emoji = "🍼"),
        Word(id = "teapot", tr = "Çaydanlık", en = "Teapot", category = "kitchen", bgColor = "#FFF8E8", emoji = "🫖"),

        // VEHICLES
        Word(id = "car", tr = "Araba", en = "Car", category = "vehicles", bgColor = "#E8F0FF", emoji = "🚗"),
        Word(id = "bus", tr = "Otobüs", en = "Bus", category = "vehicles", bgColor = "#E8F0FF", emoji = "🚌"),
        Word(id = "truck", tr = "Kamyon", en = "Truck", category = "vehicles", bgColor = "#E8F0FF", emoji = "🚚"),
        Word(id = "train", tr = "Tren", en = "Train", category = "vehicles", bgColor = "#E8F0FF", emoji = "🚂"),
        Word(id = "plane", tr = "Uçak", en = "Plane", category = "vehicles", bgColor = "#E8F0FF", emoji = "✈️"),
        Word(id = "boat", tr = "Tekne", en = "Boat", category = "vehicles", bgColor = "#E8F0FF", emoji = "⛵"),
        Word(id = "bicycle", tr = "Bisiklet", en = "Bicycle", category = "vehicles", bgColor = "#E8F0FF", emoji = "🚲"),
        Word(id = "motorcycle", tr = "Motosiklet", en = "Motorcycle", category = "vehicles", bgColor = "#E8F0FF", emoji = "🏍️"),
        Word(id = "helicopter", tr = "Helikopter", en = "Helicopter", category = "vehicles", bgColor = "#E8F0FF", emoji = "🚁"),
        Word(id = "rocket", tr = "Roket", en = "Rocket", category = "vehicles", bgColor = "#E8F0FF", emoji = "🚀"),
        Word(id = "tractor", tr = "Traktör", en = "Tractor", category = "vehicles", bgColor = "#E8F0FF", emoji = "🚜"),

        // BODY PARTS
        Word(id = "head", tr = "Kafa", en = "Head", category = "body", bgColor = "#FFF0F5", emoji = "🙂"),
        Word(id = "eye", tr = "Göz", en = "Eye", category = "body", bgColor = "#FFF0F5", emoji = "👁️"),
        Word(id = "nose", tr = "Burun", en = "Nose", category = "body", bgColor = "#FFF0F5", emoji = "👃"),
        Word(id = "mouth", tr = "Ağız", en = "Mouth", category = "body", bgColor = "#FFF0F5", emoji = "👄"),
        Word(id = "ear", tr = "Kulak", en = "Ear", category = "body", bgColor = "#FFF0F5", emoji = "👂"),
        Word(id = "hand", tr = "El", en = "Hand", category = "body", bgColor = "#FFF0F5", emoji = "✋"),
        Word(id = "foot", tr = "Ayak", en = "Foot", category = "body", bgColor = "#FFF0F5", emoji = "🦶"),
        Word(id = "arm", tr = "Kol", en = "Arm", category = "body", bgColor = "#FFF0F5", emoji = "💪"),
        Word(id = "leg", tr = "Bacak", en = "Leg", category = "body", bgColor = "#FFF0F5", emoji = "🦵"),
        Word(id = "tooth", tr = "Diş", en = "Tooth", category = "body", bgColor = "#FFF0F5", emoji = "🦷"),
        Word(id = "heart_body", tr = "Kalp", en = "Heart", category = "body", bgColor = "#FFF0F5", emoji = "❤️"),
        Word(id = "tongue", tr = "Dil", en = "Tongue", category = "body", bgColor = "#FFF0F5", emoji = "👅"),

        // TOYS
        Word(id = "ball", tr = "Top", en = "Ball", category = "toys", bgColor = "#F5F0FF", emoji = "⚽"),
        Word(id = "teddy", tr = "Oyuncak Ayı", en = "Teddy Bear", category = "toys", bgColor = "#F5F0FF", emoji = "🧸"),
        Word(id = "doll", tr = "Bebek", en = "Doll", category = "toys", bgColor = "#F5F0FF", emoji = "🪆"),
        Word(id = "blocks", tr = "Bloklar", en = "Blocks", category = "toys", bgColor = "#F5F0FF", emoji = "🧱"),
        Word(id = "puzzle", tr = "Yapboz", en = "Puzzle", category = "toys", bgColor = "#F5F0FF", emoji = "🧩"),
        Word(id = "drum", tr = "Davul", en = "Drum", category = "toys", bgColor = "#F5F0FF", emoji = "🥁"),
        Word(id = "guitar", tr = "Gitar", en = "Guitar", category = "toys", bgColor = "#F5F0FF", emoji = "🎸"),
        Word(id = "ball_toy", tr = "Oyun Topu", en = "Toy Ball", category = "toys", bgColor = "#F5F0FF", emoji = "🎾"),
        Word(id = "robot", tr = "Robot", en = "Robot", category = "toys", bgColor = "#F5F0FF", emoji = "🤖"),
        Word(id = "kite", tr = "Uçurtma", en = "Kite", category = "toys", bgColor = "#F5F0FF", emoji = "🪁"),
        Word(id = "balloon", tr = "Balon", en = "Balloon", category = "toys", bgColor = "#F5F0FF", emoji = "🎈")
    )

    fun getWordsByCategory(categoryId: String): List<Word> {
        return WORDS.filter { it.category == categoryId }
    }
}
