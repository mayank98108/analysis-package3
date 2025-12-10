package com.webengage.sdk.android.utils.http;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.support.v4.media.d;
import com.mobile.gro247.utility.graphql.GraphQLSchema;
import com.webengage.sdk.android.i0;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class b extends i0 {

    /* renamed from: b, reason: collision with root package name */
    private static b f20287b;

    /* renamed from: a, reason: collision with root package name */
    private Context f20288a;

    private b(Context context) {
        super(context, "http_data.db", 3);
        this.f20288a = context;
    }

    private static File c(Context context) {
        return new File(context.getFilesDir(), "we_http_cache");
    }

    private long e() {
        Cursor a6 = a("SELECT SUM(file_size) FROM cache_table", (String[]) null);
        if (a6 != null) {
            try {
                if (!a6.moveToFirst()) {
                    if (!a6.isClosed()) {
                        a6.close();
                    }
                    return 0L;
                }
                long j6 = a6.getInt(0);
                if (!a6.isClosed()) {
                    a6.close();
                }
                return j6;
            } catch (Exception unused) {
                if (!a6.isClosed()) {
                    a6.close();
                }
            } catch (Throwable th) {
                if (!a6.isClosed()) {
                    a6.close();
                }
                throw th;
            }
        }
        return 0L;
    }

    private File g() {
        File c6 = c(this.f20288a);
        if (!c6.exists()) {
            c6.mkdir();
        }
        return c6;
    }

    public int a(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (String str : set) {
                if (a(String.valueOf(str.hashCode()))) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                List nCopies = Collections.nCopies(hashSet.size(), "?");
                StringBuilder sb = new StringBuilder();
                Iterator it = nCopies.iterator();
                if (it.hasNext()) {
                    while (true) {
                        sb.append((CharSequence) it.next());
                        if (!it.hasNext()) {
                            break;
                        }
                        sb.append((CharSequence) ",");
                    }
                }
                return a("cache_table", d.c("url IN (", sb.toString(), ")"), (String[]) hashSet.toArray(new String[0]));
            }
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a0, code lost:
    
        if (r0.isClosed() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b3, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b1, code lost:
    
        if (r0.isClosed() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.webengage.sdk.android.utils.http.Response b(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String[] r0 = new java.lang.String[]{r8}
            java.lang.String r1 = "SELECT * FROM cache_table WHERE url = ?"
            android.database.Cursor r0 = r7.a(r1, r0)
            com.webengage.sdk.android.utils.http.Response$Builder r1 = new com.webengage.sdk.android.utils.http.Response$Builder
            r1.<init>()
            r2 = 0
            if (r0 == 0) goto Lb6
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            if (r3 == 0) goto L9c
            int r3 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r1.b(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r3 = "url"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r1.a(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r3 = "file"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r5.<init>()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.io.File r6 = r7.g()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r6 = r6.getAbsolutePath()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r5.append(r6)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r6 = "/"
            r5.append(r6)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r5.append(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r1.setInputStream(r4)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r3 = 0
            r1.a(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r1.a(r2)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r3 = 304(0x130, float:4.26E-43)
            r1.c(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r3 = "headers"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            byte[] r3 = r0.getBlob(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.util.Map r3 = r7.c(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r1.setResponseHeaders(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r3 = "timestamp"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            r1.a(r3)     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            com.webengage.sdk.android.utils.http.Response r8 = r1.build()     // Catch: java.lang.Throwable -> L9a java.lang.Exception -> Lad
            boolean r1 = r0.isClosed()
            if (r1 != 0) goto L99
            r0.close()
        L99:
            return r8
        L9a:
            r8 = move-exception
            goto La3
        L9c:
            boolean r3 = r0.isClosed()
            if (r3 != 0) goto Lb6
            goto Lb3
        La3:
            boolean r1 = r0.isClosed()
            if (r1 != 0) goto Lac
            r0.close()
        Lac:
            throw r8
        Lad:
            boolean r3 = r0.isClosed()
            if (r3 != 0) goto Lb6
        Lb3:
            r0.close()
        Lb6:
            r1.a(r8)
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.String r3 = "Unable to find file in cache : "
            java.lang.String r8 = a3.b.a(r3, r8)
            r0.<init>(r8)
            r1.a(r0)
            r1.a(r2)
            com.webengage.sdk.android.utils.http.Response r8 = r1.build()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.utils.http.b.b(java.lang.String):com.webengage.sdk.android.utils.http.Response");
    }

    public Set<String> d() {
        HashSet hashSet = new HashSet();
        Cursor a6 = a("SELECT url FROM cache_table WHERE flags & ? != ?", new String[]{String.valueOf(1), String.valueOf(1)});
        if (a6 != null) {
            if (a6.moveToFirst()) {
                do {
                    hashSet.add(a6.getString(a6.getColumnIndex(GraphQLSchema.URL_RESOLVER_KEY)));
                } while (a6.moveToNext());
            }
            a6.close();
        }
        return hashSet;
    }

    public int f() {
        Cursor a6 = a("SELECT id FROM cache_table ORDER BY timestamp ASC LIMIT 0,1", (String[]) null);
        int i = (a6 == null || !a6.moveToFirst()) ? -1 : a6.getInt(0);
        if (a6 != null && !a6.isClosed()) {
            a6.close();
        }
        return i;
    }

    private Map<String, List<String>> c(byte[] bArr) {
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2 = null;
        if (bArr == null) {
            return null;
        }
        try {
            objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
            try {
                Map<String, List<String>> map = (Map) objectInputStream.readObject();
                try {
                    objectInputStream.close();
                } catch (Exception unused) {
                }
                return map;
            } catch (Exception unused2) {
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                objectInputStream2 = objectInputStream;
                th = th;
                if (objectInputStream2 != null) {
                    try {
                        objectInputStream2.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static b b(Context context) {
        if (f20287b == null) {
            synchronized (b.class) {
                try {
                    if (f20287b == null) {
                        f20287b = new b(context);
                    }
                } finally {
                }
            }
        }
        return f20287b;
    }

    public void b(int i) {
        if (a(i)) {
            a("cache_table", "id= ?", new String[]{Integer.toString(i)});
        }
    }

    @Override // com.webengage.sdk.android.i0
    public void b(SQLiteDatabase sQLiteDatabase, int i, int i3) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cache_table");
        a(sQLiteDatabase);
        try {
            a(g());
        } catch (Exception unused) {
        }
    }

    @Override // com.webengage.sdk.android.i0
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(String.format("CREATE TABLE %S (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, %s TEXT, %s BLOB, %s TEXT, %s REAL, %s INTEGER)", "cache_table", "id", GraphQLSchema.URL_RESOLVER_KEY, "timestamp", "headers", "file", "file_size", "flags"));
    }

    @Override // com.webengage.sdk.android.i0
    public void a(SQLiteDatabase sQLiteDatabase, int i, int i3) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS cache_table");
        a(sQLiteDatabase);
        try {
            a(g());
        } catch (Exception unused) {
        }
    }

    private boolean a(int i) {
        Cursor a6 = a("SELECT file FROM cache_table WHERE id = ?", new String[]{String.valueOf(i)});
        if (a6 == null) {
            return false;
        }
        try {
        } catch (Exception unused) {
            if (a6.isClosed()) {
                return false;
            }
        } catch (Throwable th) {
            if (!a6.isClosed()) {
                a6.close();
            }
            throw th;
        }
        if (a6.moveToFirst()) {
            boolean a7 = a(a6.getString(a6.getColumnIndex("file")));
            if (!a6.isClosed()) {
                a6.close();
            }
            return a7;
        }
        if (a6.isClosed()) {
            return false;
        }
        a6.close();
        return false;
    }

    public static boolean a(Context context) {
        try {
            if (context.deleteDatabase("http_data.db")) {
                if (a(c(context))) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static boolean a(File file) {
        if (file == null || !file.isDirectory()) {
            if (file == null || !file.isFile()) {
                return false;
            }
            return file.delete();
        }
        for (String str : file.list()) {
            if (!a(new File(file, str))) {
                return false;
            }
        }
        return file.delete();
    }

    private boolean a(String str) {
        if (WebEngageUtils.c(str)) {
            return false;
        }
        try {
            return new File(g(), str).delete();
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean a(String str, byte[] bArr) {
        Throwable th;
        if (bArr == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(g(), str);
            if (file.exists()) {
                file.delete();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Exception unused) {
                }
                return true;
            } catch (Exception unused2) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream == null) {
                    return false;
                }
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public byte[] a(Response response) {
        int f6;
        if (c() + e() > 20971520 && (f6 = f()) != -1) {
            b(f6);
        }
        String c6 = response.c();
        String valueOf = String.valueOf(c6.hashCode());
        byte[] a6 = a(response.getInputStream());
        if (a(valueOf, a6)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(GraphQLSchema.URL_RESOLVER_KEY, c6);
            contentValues.put("timestamp", String.valueOf(response.f()));
            contentValues.put("headers", a(response.getResponseHeaders()));
            contentValues.put("file", valueOf);
            contentValues.put("file_size", Long.valueOf(a6 != null ? a6.length : 0L));
            contentValues.put("flags", Integer.valueOf(response.d()));
            if (a("cache_table", contentValues, "url = ?", new String[]{response.c()}) <= 0) {
                a("cache_table", contentValues);
            }
        }
        return a6;
    }

    private byte[] a(InputStream inputStream) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Exception unused) {
                    return null;
                }
            } catch (Exception unused2) {
                inputStream.close();
                return null;
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (Exception unused3) {
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            inputStream.close();
        } catch (Exception unused4) {
        }
        return byteArray;
    }

    private byte[] a(Map<String, List<String>> map) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(map);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            objectOutputStream.close();
            return byteArray;
        } catch (IOException unused) {
            return null;
        }
    }
}
