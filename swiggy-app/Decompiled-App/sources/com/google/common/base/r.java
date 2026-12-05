package com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.exoplayer2.o f22925c = new com.google.android.exoplayer2.o(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile q f22926a;
    public Object b;

    @Override // java.util.function.Supplier
    public final Object get() {
        q qVar = this.f22926a;
        com.google.android.exoplayer2.o oVar = f22925c;
        if (qVar != oVar) {
            synchronized (this) {
                try {
                    if (this.f22926a != oVar) {
                        Object obj = this.f22926a.get();
                        this.b = obj;
                        this.f22926a = oVar;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    public final String toString() {
        Object objO = this.f22926a;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (objO == f22925c) {
            objO = androidx.activity.a.o(new StringBuilder("<supplier that returned "), this.b, ">");
        }
        return androidx.activity.a.o(sb, objO, ")");
    }
}
