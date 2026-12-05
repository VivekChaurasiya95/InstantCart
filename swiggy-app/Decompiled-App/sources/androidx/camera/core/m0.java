package androidx.camera.core;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1721a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m0(Object obj, int i2) {
        this.f1721a = i2;
        this.b = obj;
    }

    @Override // androidx.camera.core.z
    public final void c(a0 a0Var) {
        z zVar;
        int i2 = this.f1721a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                o0 o0Var = (o0) ((WeakReference) ((n0) obj).f1726e).get();
                if (o0Var != null) {
                    o0Var.t.execute(new androidx.activity.o(o0Var, 4));
                    return;
                }
                return;
            default:
                defpackage.b bVar = (defpackage.b) obj;
                synchronized (bVar.f12927c) {
                    try {
                        int i3 = bVar.f12926a - 1;
                        bVar.f12926a = i3;
                        if (bVar.b && i3 == 0) {
                            bVar.close();
                        }
                        zVar = (z) bVar.f12930f;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (zVar != null) {
                    zVar.c(a0Var);
                    return;
                }
                return;
        }
    }
}
