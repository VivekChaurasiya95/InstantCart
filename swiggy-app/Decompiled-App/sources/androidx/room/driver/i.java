package androidx.room.driver;

import in.swiggy.android.network.interceptors.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements androidx.sqlite.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.sqlite.db.framework.b f11797a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11798c;

    public i(androidx.sqlite.db.framework.b bVar, String str) {
        this.f11797a = bVar;
        this.b = str;
    }

    public final void a() {
        if (this.f11798c) {
            v.G(21, "statement is closed");
            throw null;
        }
    }
}
