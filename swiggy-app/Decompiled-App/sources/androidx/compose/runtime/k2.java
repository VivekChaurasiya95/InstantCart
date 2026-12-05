package androidx.compose.runtime;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends m2 {
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.collection.q0 f6600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.collection.q0 f6601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.channels.p f6602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.w f6603g = new androidx.compose.foundation.w(this, 8);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.activity.f0 f6604h;

    public k2() {
        androidx.compose.foundation.layout.b3 b3Var = new androidx.compose.foundation.layout.b3(this, 5);
        androidx.compose.runtime.snapshots.m.e(androidx.compose.runtime.snapshots.m.f6748a);
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            androidx.compose.runtime.snapshots.m.f6754h = CollectionsKt.k0(b3Var, androidx.compose.runtime.snapshots.m.f6754h);
        }
        this.f6604h = new androidx.activity.f0(b3Var, 1);
    }

    @Override // androidx.compose.runtime.m2
    public final void a(kotlinx.coroutines.channels.p pVar) {
        this.f6599c = null;
        this.f6601e = null;
    }

    @Override // androidx.compose.runtime.m2
    public final void b() {
        synchronized (this.f6615a) {
            try {
                this.b = this.f6599c;
                if (this.f6601e == null) {
                    this.f6600d = null;
                } else {
                    if (this.f6600d == null) {
                        androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
                        this.f6600d = new androidx.collection.q0();
                    }
                    androidx.collection.q0 q0Var2 = this.f6600d;
                    this.f6600d = this.f6601e;
                    this.f6601e = q0Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.m2
    public final void c() {
        this.f6604h.d();
        this.f6599c = null;
        this.f6601e = null;
        synchronized (this.f6615a) {
            this.f6602f = null;
            this.b = null;
            this.f6600d = null;
        }
    }

    @Override // androidx.compose.runtime.m2
    public final Function1 d(kotlinx.coroutines.channels.p pVar) {
        kotlinx.coroutines.channels.p pVar2 = this.f6602f;
        if (pVar2 != null && !pVar2.equals(pVar)) {
            s1.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.f6602f = pVar;
        return this.f6603g;
    }

    @Override // androidx.compose.runtime.m2
    public final void e(kotlinx.coroutines.channels.e eVar) {
        this.f6602f = null;
        this.f6599c = null;
        this.f6601e = null;
        b();
    }
}
