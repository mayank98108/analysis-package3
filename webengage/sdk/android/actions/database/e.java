package com.webengage.sdk.android.actions.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.RequiresApi;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.b2;
import com.webengage.sdk.android.c2;
import com.webengage.sdk.android.h0;
import com.webengage.sdk.android.i0;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class e extends i0 implements b2 {

    /* renamed from: a, reason: collision with root package name */
    private static e f19648a;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19649a;

        static {
            int[] iArr = new int[c2.values().length];
            f19649a = iArr;
            try {
                iArr[c2.FORCE_UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19649a[c2.INCREMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private e(Context context) {
        super(context, "user_data.db", 4);
    }

    public static e b(Context context) {
        if (f19648a == null) {
            synchronized (e.class) {
                try {
                    if (f19648a == null) {
                        f19648a = new e(context);
                    }
                } finally {
                }
            }
        }
        return f19648a;
    }

    public Map<String, Object> a(String str) {
        h0 a6;
        HashMap hashMap = new HashMap();
        for (h0 h0Var : h0.values()) {
            if (h0Var.a()) {
                hashMap.put(h0Var.toString(), new HashMap());
            }
        }
        Cursor a7 = a("SELECT * FROM user WHERE cuid = ?", new String[]{str});
        if (a7 != null) {
            if (a7.moveToFirst()) {
                do {
                    String string = a7.getString(a7.getColumnIndex("user_attribute_name"));
                    String string2 = a7.getString(a7.getColumnIndex("user_attribute_container"));
                    byte[] blob = a7.getBlob(a7.getColumnIndex("user_attribute_value"));
                    Object a8 = a7.getInt(a7.getColumnIndex("user_encryption_flag")) == 1 ? a(string, blob, string2) : WebEngageUtils.a(blob);
                    if (a8 != null && (a6 = h0.a(string2)) != null && hashMap.get(a6.toString()) != null) {
                        ((Map) hashMap.get(a6.toString())).put(string, a8);
                    }
                } while (a7.moveToNext());
            }
            if (!a7.isClosed()) {
                a7.close();
            }
        }
        return hashMap;
    }

    public Map<String, Set<String>> d() {
        Cursor a6 = a("SELECT * FROM user WHERE user_attribute_container = ?", new String[]{h0.EVENT_CRITERIA.toString()});
        HashMap hashMap = new HashMap();
        if (a6 != null) {
            if (a6.moveToFirst()) {
                do {
                    String string = a6.getString(a6.getColumnIndex("user_attribute_name"));
                    String string2 = a6.getString(a6.getColumnIndex("cuid"));
                    if (hashMap.get(string2) == null) {
                        hashMap.put(string2, new HashSet());
                    }
                    ((Set) hashMap.get(string2)).add(string);
                } while (a6.moveToNext());
            }
            if (!a6.isClosed()) {
                a6.close();
            }
        }
        return hashMap;
    }

    public Map<String, Set<String>> e() {
        Cursor a6 = a("SELECT * FROM user WHERE user_attribute_container = ?", new String[]{h0.SCOPES.toString()});
        HashMap hashMap = new HashMap();
        if (a6 != null) {
            if (a6.moveToFirst()) {
                do {
                    String string = a6.getString(a6.getColumnIndex("user_attribute_name"));
                    String string2 = a6.getString(a6.getColumnIndex("cuid"));
                    if (hashMap.get(string2) == null) {
                        hashMap.put(string2, new HashSet());
                    }
                    ((Set) hashMap.get(string2)).add(string);
                } while (a6.moveToNext());
            }
            if (!a6.isClosed()) {
                a6.close();
            }
        }
        return hashMap;
    }

    public Map<String, Set<String>> f() {
        Cursor a6 = a("SELECT * FROM user WHERE user_attribute_container = ?", new String[]{h0.STATIC_LIST.toString()});
        HashMap hashMap = new HashMap();
        if (a6 != null) {
            if (a6.moveToFirst()) {
                do {
                    String string = a6.getString(a6.getColumnIndex("user_attribute_name"));
                    String string2 = a6.getString(a6.getColumnIndex("cuid"));
                    if (hashMap.get(string2) == null) {
                        hashMap.put(string2, new HashSet());
                    }
                    ((Set) hashMap.get(string2)).add(string);
                } while (a6.moveToNext());
            }
            if (!a6.isClosed()) {
                a6.close();
            }
        }
        return hashMap;
    }

    @Override // com.webengage.sdk.android.i0
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(String.format("CREATE TABLE %S (%s INTEGER PRIMARY KEY AUTOINCREMENT,%s TEXT, %s TEXT, %s BLOB,%s TEXT,%s TEXT,%s TEXT, %s INTEGER)", "user", "id", "cuid", "user_attribute_name", "user_attribute_value", "operation", "use_attribute_data_type", "user_attribute_container", "user_encryption_flag"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009d, code lost:
    
        if (r1 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b0, code lost:
    
        if (r13 >= 4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
    
        r3.execSQL("ALTER TABLE user ADD COLUMN user_encryption_flag INTEGER DEFAULT 0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ac, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00aa, code lost:
    
        if (r1 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0029, code lost:
    
        if (r2 == null) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[SYNTHETIC] */
    @Override // com.webengage.sdk.android.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(android.database.sqlite.SQLiteDatabase r12, int r13, int r14) {
        /*
            r11 = this;
            java.lang.String r14 = "DROP TABLE IF EXISTS user"
            java.lang.String r0 = "user_attribute_container"
            r1 = 0
            java.lang.String r2 = "SELECT * FROM user LIMIT 0"
            android.database.Cursor r2 = r12.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L1e android.database.SQLException -> L22
            int r3 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L19 android.database.SQLException -> L23
            r4 = -1
            if (r3 != r4) goto L2b
            r12.execSQL(r14)     // Catch: java.lang.Throwable -> L19 android.database.SQLException -> L23
            r11.a(r12)     // Catch: java.lang.Throwable -> L19 android.database.SQLException -> L23
            goto L2b
        L19:
            r0 = move-exception
            r12 = r0
            r1 = r2
            goto Lbe
        L1e:
            r0 = move-exception
            r12 = r0
            goto Lbe
        L22:
            r2 = r1
        L23:
            r12.execSQL(r14)     // Catch: java.lang.Throwable -> L19
            r11.a(r12)     // Catch: java.lang.Throwable -> L19
            if (r2 == 0) goto L2e
        L2b:
            r2.close()
        L2e:
            java.lang.String r6 = "user_attribute_container = ?"
            com.webengage.sdk.android.h0 r14 = com.webengage.sdk.android.h0.ANDROID     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> La0
            java.lang.String r14 = r14.toString()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> La0
            java.lang.String[] r7 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> La0
            java.lang.String r4 = "user"
            r9 = 0
            r10 = 0
            r5 = 0
            r8 = 0
            r3 = r12
            android.database.Cursor r1 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            if (r1 == 0) goto L9d
            boolean r12 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            if (r12 == 0) goto L9d
        L4d:
            java.lang.String r12 = "user_attribute_name"
            int r12 = r1.getColumnIndex(r12)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.String r12 = r1.getString(r12)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            if (r12 == 0) goto L97
            java.lang.String r14 = "_view"
            boolean r14 = r12.endsWith(r14)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            if (r14 != 0) goto L70
            java.lang.String r14 = "_click"
            boolean r12 = r12.endsWith(r14)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            if (r12 == 0) goto L97
            goto L70
        L6a:
            r0 = move-exception
            r12 = r0
            goto Lb8
        L6d:
            r0 = move-exception
        L6e:
            r12 = r0
            goto La3
        L70:
            android.content.ContentValues r12 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r12.<init>()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            com.webengage.sdk.android.h0 r14 = com.webengage.sdk.android.h0.SCOPES     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.String r14 = r14.toString()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r12.put(r0, r14)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.String r14 = "id = ?"
            java.lang.String r2 = "id"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            int r2 = r1.getInt(r2)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.String r2 = java.lang.Integer.toString(r2)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.String r4 = "user"
            r3.update(r4, r12, r14, r2)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
        L97:
            boolean r12 = r1.moveToNext()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            if (r12 != 0) goto L4d
        L9d:
            if (r1 == 0) goto Laf
            goto Lac
        La0:
            r0 = move-exception
            r3 = r12
            goto L6e
        La3:
            java.lang.String r14 = "WebEngage"
            java.lang.String r0 = "Error during database upgrade: "
            com.webengage.sdk.android.Logger.e(r14, r0, r12)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto Laf
        Lac:
            r1.close()
        Laf:
            r12 = 4
            if (r13 >= r12) goto Lb7
            java.lang.String r12 = "ALTER TABLE user ADD COLUMN user_encryption_flag INTEGER DEFAULT 0"
            r3.execSQL(r12)
        Lb7:
            return
        Lb8:
            if (r1 == 0) goto Lbd
            r1.close()
        Lbd:
            throw r12
        Lbe:
            if (r1 == 0) goto Lc3
            r1.close()
        Lc3:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.database.e.b(android.database.sqlite.SQLiteDatabase, int, int):void");
    }

    @Override // com.webengage.sdk.android.i0
    public void a(SQLiteDatabase sQLiteDatabase, int i, int i3) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS user");
        a(sQLiteDatabase);
    }

    @RequiresApi(api = 23)
    public void b(ArrayList<String> arrayList) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append("?");
            if (i < arrayList.size() - 1) {
                sb.append(" , ");
            }
        }
        arrayList.add(String.valueOf(0));
        Cursor a6 = a("SELECT  * FROM user WHERE user_attribute_container in ( " + ((Object) sb) + " ) AND user_encryption_flag = ?", (String[]) arrayList.toArray(new String[0]));
        if (a6 != null) {
            if (a6.moveToFirst()) {
                do {
                    try {
                        byte[] b6 = b(a6.getBlob(a6.getColumnIndex("user_attribute_value")));
                        if (b6 != null) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("user_attribute_value", b6);
                            contentValues.put("user_encryption_flag", (Integer) 1);
                            a("user", contentValues, "id = ?", new String[]{Integer.toString(a6.getInt(a6.getColumnIndex("id")))});
                        }
                    } catch (Exception e6) {
                        Logger.e("WebEngage", "failed to encrypt value for " + a6.getString(a6.getColumnIndex("user_attribute_name")) + "\n" + e6);
                    }
                } while (a6.moveToNext());
            }
            if (a6.isClosed()) {
                return;
            }
            a6.close();
        }
    }

    public void a(String str, h0 h0Var) {
        a("user", "cuid = ? AND user_attribute_container = ?", new String[]{str, h0Var.toString()});
    }

    public void a(String str, String str2) {
        Object a6;
        ArrayList arrayList = new ArrayList();
        Cursor a7 = a("SELECT * FROM user WHERE cuid = ? AND user_attribute_name IN (SELECT user_attribute_name FROM user WHERE cuid = ?)", new String[]{str, str2});
        if (a7 != null) {
            if (a7.moveToFirst()) {
                do {
                    Cursor a8 = a("SELECT * FROM user WHERE cuid = ? AND user_attribute_name = ? AND user_attribute_container = ?", new String[]{str2, a7.getString(a7.getColumnIndex("user_attribute_name")), a7.getString(a7.getColumnIndex("user_attribute_container"))});
                    if (a8 != null) {
                        if (a8.moveToFirst()) {
                            if (a8.getString(a8.getColumnIndex("operation")).equalsIgnoreCase(c2.INCREMENT.toString()) && (a6 = WebEngageUtils.a(a8.getBlob(a8.getColumnIndex("user_attribute_value")))) != null && DataType.isNumber(DataType.valueByString(a7.getString(a7.getColumnIndex("use_attribute_data_type"))))) {
                                Number number = (Number) a6;
                                Object a9 = WebEngageUtils.a(a7.getBlob(a7.getColumnIndex("user_attribute_value")));
                                if (a9 != null) {
                                    number = Double.valueOf(((Number) a9).doubleValue() + number.doubleValue());
                                }
                                ContentValues contentValues = new ContentValues();
                                try {
                                    contentValues.put("user_attribute_value", WebEngageUtils.a(DataType.convert(number, DataType.detect(a9), false)));
                                } catch (Exception unused) {
                                    contentValues.put("user_attribute_value", WebEngageUtils.a(number));
                                }
                                a("user", contentValues, "id = ?", new String[]{Integer.toString(a8.getInt(a8.getColumnIndex("id")))});
                            }
                            arrayList.add(String.valueOf(a7.getInt(a7.getColumnIndex("id"))));
                        }
                        a8.close();
                    }
                } while (a7.moveToNext());
            }
            a7.close();
        }
        if (!arrayList.isEmpty()) {
            a("user", android.support.v4.media.d.c("id IN (", new String(new char[arrayList.size()]).replace("\u0000", "?,").replaceAll(",$", ""), ")"), (String[]) arrayList.toArray(new String[0]));
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("cuid", str);
        a("user", contentValues2, "cuid = ?", new String[]{str2});
    }

    private void a(String str, String str2, h0 h0Var) {
        a("user", "user_attribute_name = ? AND cuid = ? AND user_attribute_container = ?", new String[]{str2, str, h0Var.toString()});
    }

    private void a(String str, String str2, Object obj, h0 h0Var, c2 c2Var) {
        int i;
        ContentValues contentValues = new ContentValues();
        contentValues.put("cuid", str);
        contentValues.put("user_attribute_name", str2);
        byte[] a6 = a(str2, obj, h0Var);
        if (a6 != null) {
            contentValues.put("user_attribute_value", a6);
            i = 1;
        } else {
            contentValues.put("user_attribute_value", WebEngageUtils.a(obj));
            i = 0;
        }
        contentValues.put("user_encryption_flag", Integer.valueOf(i));
        contentValues.put("operation", c2Var.toString());
        DataType detect = DataType.detect(obj);
        if (detect != null) {
            contentValues.put("use_attribute_data_type", detect.toString());
            contentValues.put("user_attribute_container", h0Var.toString());
            if (a("user", contentValues, "user_attribute_name = ? AND cuid = ? AND user_attribute_container = ?", new String[]{str2, str, h0Var.toString()}) <= 0) {
                a("user", contentValues);
            }
        }
    }

    @RequiresApi(api = 23)
    public void a(ArrayList<String> arrayList) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append("?");
            if (i < arrayList.size() - 1) {
                sb.append(" , ");
            }
        }
        arrayList.add(String.valueOf(1));
        Cursor a6 = a("SELECT  * FROM user WHERE user_attribute_container in ( " + ((Object) sb) + " ) AND user_encryption_flag = ?", (String[]) arrayList.toArray(new String[0]));
        if (a6 != null) {
            if (a6.moveToFirst()) {
                do {
                    try {
                        byte[] a7 = a(a6.getBlob(a6.getColumnIndex("user_attribute_value")));
                        if (a7 != null) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("user_attribute_value", a7);
                            contentValues.put("user_encryption_flag", (Integer) 0);
                            a("user", contentValues, "id = ?", new String[]{Integer.toString(a6.getInt(a6.getColumnIndex("id")))});
                        }
                    } catch (Exception e6) {
                        Logger.e("WebEngage", "failed to decrypt for " + a6.getString(a6.getColumnIndex("user_attribute_name")) + "\n " + e6);
                    }
                } while (a6.moveToNext());
            }
            if (a6.isClosed()) {
                return;
            }
            a6.close();
        }
    }

    @Override // com.webengage.sdk.android.b2
    public void a(List<Object> list, Object obj, String str, c2 c2Var) {
        h0 a6;
        if (list != null && list.size() > 1 && str != null && !str.isEmpty() && (a6 = h0.a(list.get(0).toString())) != null && a6.a()) {
            if (c2Var == null) {
                c2Var = c2.FORCE_UPDATE;
            }
            String obj2 = list.get(1).toString();
            int i = a.f19649a[c2Var.ordinal()];
            if (i == 1) {
                if (obj != null) {
                    a(str, obj2, obj, a6, c2.FORCE_UPDATE);
                    return;
                } else {
                    a(str, obj2, a6);
                    return;
                }
            }
            if (i == 2 && obj != null) {
                a(str, obj2, obj, a6, c2.INCREMENT);
            }
        }
    }

    public static boolean a(Context context) {
        return context.deleteDatabase("user_data.db");
    }
}
