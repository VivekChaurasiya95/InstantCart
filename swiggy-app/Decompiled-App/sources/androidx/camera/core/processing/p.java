package androidx.camera.core.processing;

import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.utils.q;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements androidx.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1823a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i2) {
        this.f1823a = i2;
        this.b = obj;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        int i2 = this.f1823a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                androidx.camera.core.k kVar = (androidx.camera.core.k) obj;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    int i3 = kVar.b - ((androidx.camera.core.processing.util.b) entry.getKey()).f1831f;
                    if (((androidx.camera.core.processing.util.b) entry.getKey()).f1832g) {
                        i3 = -i3;
                    }
                    int iG = q.g(i3);
                    m mVar = (m) entry.getValue();
                    mVar.getClass();
                    in.swiggy.android.nux.fragments.b.d0(new j(mVar, iG, -1, 0));
                }
                break;
            case 1:
                i0 i0Var = (i0) obj2;
                in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "Safe to release surface.");
                if (i0Var != null) {
                    i0Var.d();
                }
                break;
            default:
                ((androidx.concurrent.futures.j) obj2).b((androidx.camera.core.j) obj);
                break;
        }
    }
}
