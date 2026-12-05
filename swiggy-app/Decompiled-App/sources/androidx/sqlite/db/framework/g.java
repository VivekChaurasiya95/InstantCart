package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: classes.dex */
public class g implements androidx.sqlite.db.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f12016a;

    public g(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.f12016a = sQLiteProgram;
    }

    @Override // androidx.sqlite.db.e
    public final void G0(int i2, byte[] bArr) {
        bArr.getClass();
        this.f12016a.bindBlob(i2, bArr);
    }

    @Override // androidx.sqlite.db.e
    public final void b(int i2, long j2) {
        this.f12016a.bindLong(i2, j2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12016a.close();
    }

    @Override // androidx.sqlite.db.e
    public final void i(int i2) {
        this.f12016a.bindNull(i2);
    }

    @Override // androidx.sqlite.db.e
    public final void n0(int i2, String str) {
        str.getClass();
        this.f12016a.bindString(i2, str);
    }

    @Override // androidx.sqlite.db.e
    public final void p(int i2, double d2) {
        this.f12016a.bindDouble(i2, d2);
    }
}
