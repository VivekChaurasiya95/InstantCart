package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q extends androidx.activity.result.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f10768a;

    public q(AtomicReference atomicReference) {
        this.f10768a = atomicReference;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        androidx.activity.result.b bVar = (androidx.activity.result.b) this.f10768a.get();
        if (bVar != null) {
            bVar.a(obj);
        } else {
            defpackage.e.f("Operation cannot be started before fragment is in created state");
        }
    }

    @Override // androidx.activity.result.b
    public final void b() {
        androidx.activity.result.b bVar = (androidx.activity.result.b) this.f10768a.getAndSet(null);
        if (bVar != null) {
            bVar.b();
        }
    }
}
