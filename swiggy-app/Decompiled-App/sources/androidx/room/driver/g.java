package androidx.room.driver;

import android.database.Cursor;
import in.swiggy.android.network.interceptors.v;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f11790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f11791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double[] f11792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String[] f11793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[][] f11794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Cursor f11795i;

    public static void k(Cursor cursor, int i2) {
        if (i2 < 0 || i2 >= cursor.getColumnCount()) {
            v.G(25, "column index out of range");
            throw null;
        }
    }

    @Override // androidx.sqlite.c
    public final String R0(int i2) {
        a();
        Cursor cursor = this.f11795i;
        if (cursor == null) {
            v.G(21, "no row");
            throw null;
        }
        k(cursor, i2);
        String string = cursor.getString(i2);
        string.getClass();
        return string;
    }

    @Override // androidx.sqlite.c
    public final void b(int i2, long j2) {
        a();
        d(1, i2);
        this.f11790d[i2] = 1;
        this.f11791e[i2] = j2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.f11798c) {
            a();
            this.f11790d = new int[0];
            this.f11791e = new long[0];
            this.f11792f = new double[0];
            this.f11793g = new String[0];
            this.f11794h = new byte[0][];
            reset();
        }
        this.f11798c = true;
    }

    public final void d(int i2, int i3) {
        int i4 = i3 + 1;
        int[] iArr = this.f11790d;
        if (iArr.length < i4) {
            this.f11790d = Arrays.copyOf(iArr, i4);
        }
        if (i2 == 1) {
            long[] jArr = this.f11791e;
            if (jArr.length < i4) {
                this.f11791e = Arrays.copyOf(jArr, i4);
                return;
            }
            return;
        }
        if (i2 == 2) {
            double[] dArr = this.f11792f;
            if (dArr.length < i4) {
                this.f11792f = Arrays.copyOf(dArr, i4);
                return;
            }
            return;
        }
        if (i2 == 3) {
            String[] strArr = this.f11793g;
            if (strArr.length < i4) {
                this.f11793g = (String[]) Arrays.copyOf(strArr, i4);
                return;
            }
            return;
        }
        if (i2 != 4) {
            return;
        }
        byte[][] bArr = this.f11794h;
        if (bArr.length < i4) {
            this.f11794h = (byte[][]) Arrays.copyOf(bArr, i4);
        }
    }

    public final void e() {
        if (this.f11795i == null) {
            this.f11795i = this.f11797a.u(new c(this));
        }
    }

    @Override // androidx.sqlite.c
    public final int getColumnCount() {
        a();
        e();
        Cursor cursor = this.f11795i;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // androidx.sqlite.c
    public final String getColumnName(int i2) {
        a();
        e();
        Cursor cursor = this.f11795i;
        if (cursor == null) {
            defpackage.e.f("Required value was null.");
            return null;
        }
        k(cursor, i2);
        String columnName = cursor.getColumnName(i2);
        columnName.getClass();
        return columnName;
    }

    @Override // androidx.sqlite.c
    public final long getLong(int i2) {
        a();
        Cursor cursor = this.f11795i;
        if (cursor != null) {
            k(cursor, i2);
            return cursor.getLong(i2);
        }
        v.G(21, "no row");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void i(int i2) {
        a();
        d(5, i2);
        this.f11790d[i2] = 5;
    }

    @Override // androidx.sqlite.c
    public final boolean isNull(int i2) {
        a();
        Cursor cursor = this.f11795i;
        if (cursor != null) {
            k(cursor, i2);
            return cursor.isNull(i2);
        }
        v.G(21, "no row");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void reset() {
        a();
        Cursor cursor = this.f11795i;
        if (cursor != null) {
            cursor.close();
        }
        this.f11795i = null;
    }

    @Override // androidx.sqlite.c
    public final boolean s1() {
        a();
        e();
        Cursor cursor = this.f11795i;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        defpackage.e.f("Required value was null.");
        return false;
    }

    @Override // androidx.sqlite.c
    public final void y(int i2, String str) {
        str.getClass();
        a();
        d(3, i2);
        this.f11790d[i2] = 3;
        this.f11793g[i2] = str;
    }
}
