package androidx.room.driver;

import in.swiggy.android.network.interceptors.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.sqlite.db.framework.h f11796d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.sqlite.db.framework.b bVar, String str) {
        super(bVar, str);
        bVar.getClass();
        str.getClass();
        this.f11796d = bVar.e(str);
    }

    @Override // androidx.sqlite.c
    public final String R0(int i2) {
        a();
        v.G(21, "no row");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void b(int i2, long j2) {
        a();
        this.f11796d.b(i2, j2);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f11796d.close();
        this.f11798c = true;
    }

    @Override // androidx.sqlite.c
    public final int getColumnCount() {
        a();
        return 0;
    }

    @Override // androidx.sqlite.c
    public final String getColumnName(int i2) {
        a();
        v.G(21, "no row");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final long getLong(int i2) {
        a();
        v.G(21, "no row");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void i(int i2) {
        a();
        this.f11796d.i(i2);
    }

    @Override // androidx.sqlite.c
    public final boolean isNull(int i2) {
        a();
        v.G(21, "no row");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void reset() {
    }

    @Override // androidx.sqlite.c
    public final boolean s1() {
        a();
        this.f11796d.b.execute();
        return false;
    }

    @Override // androidx.sqlite.c
    public final void y(int i2, String str) {
        str.getClass();
        a();
        this.f11796d.n0(i2, str);
    }
}
