package in.swiggy.android.feature.kycDownloader;

import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements com.google.android.play.core.listener.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f49229a;

    public /* synthetic */ k(l lVar) {
        this.f49229a = lVar;
    }

    @Override // com.google.android.play.core.listener.a
    public final void a(Object obj) {
        com.google.android.play.core.splitinstall.b bVar = (com.google.android.play.core.splitinstall.b) obj;
        int i2 = bVar.f22762a;
        l lVar = this.f49229a;
        if (i2 == lVar.f49231c) {
            int i3 = bVar.b;
            if (i3 != 2) {
                if (i3 != 5) {
                    if (i3 != 6) {
                        return;
                    }
                    lVar.K3("error");
                    lVar.M3();
                    return;
                }
                lVar.K3("success");
                q0 q0Var = lVar.f49234f;
                a aVar = a.f49216c;
                q0Var.getClass();
                q0Var.l(null, aVar);
                q0Var.l(null, a.f49215a);
                return;
            }
            int i4 = (int) bVar.f22765e;
            int i5 = (int) bVar.f22764d;
            if (i4 != 0) {
                float f2 = (i5 * 1.0f) / i4;
                if (Float.isNaN(f2)) {
                    return;
                }
                e0 e0Var = lVar.f49233e;
                if (e0Var.f87960a.getValue() instanceof f) {
                    q0 q0Var2 = lVar.f49232d;
                    Object value = e0Var.f87960a.getValue();
                    value.getClass();
                    f fVar = (f) value;
                    String str = fVar.f49222a;
                    String str2 = fVar.b;
                    str.getClass();
                    str2.getClass();
                    f fVar2 = new f(str, f2, str2);
                    q0Var2.getClass();
                    q0Var2.l(null, fVar2);
                }
            }
        }
    }
}
