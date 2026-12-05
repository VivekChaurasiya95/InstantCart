package androidx.work.impl.utils;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f12780e = androidx.work.r.g("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.app.v f12781a;
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f12782c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12783d = new Object();

    public v(androidx.appcompat.app.v vVar) {
        this.f12781a = vVar;
    }

    public final void a(androidx.work.impl.model.k kVar) {
        synchronized (this.f12783d) {
            try {
                if (((u) this.b.remove(kVar)) != null) {
                    androidx.work.r.e().a(f12780e, "Stopping timer for " + kVar);
                    this.f12782c.remove(kVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
