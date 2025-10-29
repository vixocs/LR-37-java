package com.example.a32_rpmy

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DrinkDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "drinks.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE drinks (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                description TEXT,
                imageUrl TEXT,
                price REAL
            )
        """.trimIndent())

        // Добавим тестовые данные при первом создании
        insertDrink(db, "Капучино", "Эспрессо с молоком и нежной пенкой.",
            "https://images.unsplash.com/photo-1572442388796-11668a67e53d?w=600", 5.50)
        insertDrink(db, "Латте", "Мягкий кофе с молоком, идеален для утра.",
            "https://images.unsplash.com/photo-1541167760496-1628856ab772?w=600", 5.90)
        insertDrink(db, "Эспрессо", "Крепкий бодрящий напиток из 100% арабики.",
            "https://images.unsplash.com/photo-1510626176961-4b37d0f0b52b?w=600", 4.50)
        insertDrink(db, "Мокко", "Кофе с шоколадом и сливками.",
            "https://images.unsplash.com/photo-1561882468-9110e03e0f78?w=600", 6.20)
        insertDrink(db, "Матча латте", "Зелёный чай с молоком и мягким вкусом.",
            "https://images.unsplash.com/photo-1613470208968-9773e9dcd8c7?w=600", 6.50)
        insertDrink(db, "Фраппе", "Холодный кофе со льдом и молочной пеной.",
            "https://images.unsplash.com/photo-1525382455947-f319bc05fb59?w=600", 6.00)
    }

    private fun insertDrink(db: SQLiteDatabase, name: String, desc: String, url: String, price: Double) {
        val values = ContentValues().apply {
            put("name", name)
            put("description", desc)
            put("imageUrl", url)
            put("price", price)
        }
        db.insert("drinks", null, values)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS drinks")
        onCreate(db)
    }

    fun getAllDrinks(): List<Drink> {
        val list = mutableListOf<Drink>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM drinks", null)
        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Drink(
                        id = cursor.getLong(0),
                        name = cursor.getString(1),
                        description = cursor.getString(2),
                        imageUrl = cursor.getString(3),
                        price = cursor.getDouble(4)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }
}
