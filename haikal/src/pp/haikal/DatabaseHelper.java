package pp.haikal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "data_siswa.db";
    public static final String TABLE_NAME = "table_siswa";
    public static final String COL_1 = "nis";
    public static final String COL_2 = "nama";
    public static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Perbaikan sintaks SQL, menambahkan tanda kurung tutup
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (" + COL_1 +" TEXT PRIMARY KEY, " + COL_2 + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public boolean insertData(String nis, String nama) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_1, nis);
        contentValues.put(COL_2, nama);
        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1;
    }

    public Cursor getAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("select * from " + TABLE_NAME, null);
    }

    public boolean updateData(String nis, String nama) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2, nama); // Hanya nama yang diupdate
        // Mengupdate data berdasarkan NIS
        int result = db.update(TABLE_NAME, contentValues, COL_1 + " = ?", new String[]{nis});
        return result > 0;
    }

    public Integer deleteData(String nis) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME, COL_1 + " = ?", new String[]{nis});
    }
}
