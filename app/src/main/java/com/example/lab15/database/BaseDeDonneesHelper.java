package com.example.lab15.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BaseDeDonneesHelper extends SQLiteOpenHelper {

    private static final int VERSION_BD = 1;
    private static final String NOM_BD = "scolarite.db";

    public static final String TABLE_APPRENTIS = "membres";
    public static final String COL_ID = "identifiant";
    public static final String COL_NOM = "nom_famille";
    public static final String COL_PRENOM = "prenom_usuel";

    private static final String REQUETE_CREATION =
            "CREATE TABLE " + TABLE_APPRENTIS + " (" +
                    COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_NOM + " TEXT, " +
                    COL_PRENOM + " TEXT)";

    public BaseDeDonneesHelper(Context context) {
        super(context, NOM_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(REQUETE_CREATION);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int ancienneVersion, int nouvelleVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APPRENTIS);
        onCreate(db);
    }
}
