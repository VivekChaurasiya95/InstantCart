package androidx.room.coroutines;

import in.swiggy.android.network.interceptors.v;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements androidx.sqlite.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.sqlite.c f11772a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f11773c;

    public i(m mVar, androidx.sqlite.c cVar) {
        cVar.getClass();
        this.f11773c = mVar;
        this.f11772a = cVar;
        this.b = androidx.room.concurrent.b.a();
    }

    @Override // androidx.sqlite.c
    public final String R0(int i2) {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            return this.f11772a.R0(i2);
        }
        v.G(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void b(int i2, long j2) {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            this.f11772a.b(i2, j2);
        } else {
            v.G(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            this.f11772a.close();
        } else {
            v.G(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // androidx.sqlite.c
    public final int getColumnCount() {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            return this.f11772a.getColumnCount();
        }
        v.G(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final String getColumnName(int i2) {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            return this.f11772a.getColumnName(i2);
        }
        v.G(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final long getLong(int i2) {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            return this.f11772a.getLong(i2);
        }
        v.G(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void i(int i2) {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            this.f11772a.i(i2);
        } else {
            v.G(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // androidx.sqlite.c
    public final boolean isNull(int i2) {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            return this.f11772a.isNull(i2);
        }
        v.G(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void reset() {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            this.f11772a.reset();
        } else {
            v.G(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // androidx.sqlite.c
    public final boolean s1() {
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            return this.f11772a.s1();
        }
        v.G(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // androidx.sqlite.c
    public final void y(int i2, String str) {
        str.getClass();
        if (this.f11773c.f11779d.get()) {
            v.G(21, "Statement is recycled");
            throw null;
        }
        if (this.b == androidx.room.concurrent.b.a()) {
            this.f11772a.y(i2, str);
        } else {
            v.G(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
