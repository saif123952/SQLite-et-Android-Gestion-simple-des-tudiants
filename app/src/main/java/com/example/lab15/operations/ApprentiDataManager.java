package com.example.lab15.operations;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.lab15.database.BaseDeDonneesHelper;
import com.example.lab15.models.Apprenti;

import java.util.ArrayList;
import java.util.List;

public class ApprentiDataManager {

    private final BaseDeDonneesHelper dbHelper;

    public ApprentiDataManager(Context ctx) {
        this.dbHelper = new BaseDeDonneesHelper(ctx);
    }

    public void enregistrer(Apprenti a) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(BaseDeDonneesHelper.COL_NOM, a.getNomFamille());
        contentValues.put(BaseDeDonneesHelper.COL_PRENOM, a.getPrenomUsuel());

        db.insert(BaseDeDonneesHelper.TABLE_APPRENTIS, null, contentValues);
        Log.i("DB_OP", "Insertion réussie : " + a.getNomFamille());
        db.close();
    }

    public void modifier(Apprenti a) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(BaseDeDonneesHelper.COL_NOM, a.getNomFamille());
        values.put(BaseDeDonneesHelper.COL_PRENOM, a.getPrenomUsuel());

        db.update(BaseDeDonneesHelper.TABLE_APPRENTIS, values, BaseDeDonneesHelper.COL_ID + " = ?", new String[]{String.valueOf(a.getIdUnique())});
        db.close();
    }

    public Apprenti chercherParCle(int code) {
        Apprenti apprenti = null;
        SQLiteDatabase db = this.dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                BaseDeDonneesHelper.TABLE_APPRENTIS,
                new String[]{BaseDeDonneesHelper.COL_ID, BaseDeDonneesHelper.COL_NOM, BaseDeDonneesHelper.COL_PRENOM},
                BaseDeDonneesHelper.COL_ID + " = ?",
                new String[]{String.valueOf(code)},
                null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            apprenti = new Apprenti();
            apprenti.setIdUnique(cursor.getInt(0));
            apprenti.setNomFamille(cursor.getString(1));
            apprenti.setPrenomUsuel(cursor.getString(2));
            cursor.close();
        }

        db.close();
        return apprenti;
    }

    public void retirer(int code) {
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        db.delete(BaseDeDonneesHelper.TABLE_APPRENTIS, BaseDeDonneesHelper.COL_ID + " = ?", new String[]{String.valueOf(code)});
        db.close();
    }

    public List<Apprenti> recupererTout() {
        List<Apprenti> liste = new ArrayList<>();
        SQLiteDatabase db = this.dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + BaseDeDonneesHelper.TABLE_APPRENTIS, null);

        if (cursor.moveToFirst()) {
            do {
                Apprenti a = new Apprenti();
                a.setIdUnique(cursor.getInt(0));
                a.setNomFamille(cursor.getString(1));
                a.setPrenomUsuel(cursor.getString(2));
                liste.add(a);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return liste;
    }
}
