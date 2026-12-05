package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.LifecycleOwner;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class q2 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35435a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35437d;

    public /* synthetic */ q2(int i2, Object obj, Object obj2, Object obj3) {
        this.f35435a = i2;
        this.b = obj;
        this.f35436c = obj2;
        this.f35437d = obj3;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f35435a;
        Object obj = this.f35437d;
        Object obj2 = this.f35436c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                w2 w2Var = (w2) obj3;
                h3 h3Var = (h3) obj2;
                h3Var.getClass();
                if (w2Var.f35821a == h3Var) {
                    w2Var.f35821a = null;
                }
                ((c2) obj).f34713a.clear();
                break;
            case 1:
                h3 h3Var2 = ((s2) obj3).f35549a;
                ComposeHostRoute composeHostRoute = (ComposeHostRoute) obj2;
                androidx.navigation3.runtime.f fVar = (androidx.navigation3.runtime.f) obj;
                h3Var2.getClass();
                composeHostRoute.getClass();
                fVar.getClass();
                u0 u0Var = h3Var2.f34994c;
                String f33965g = composeHostRoute.getF34558e();
                u0Var.getClass();
                f33965g.getClass();
                LinkedHashMap linkedHashMap = u0Var.f35669a;
                if (linkedHashMap.get(f33965g) == fVar) {
                    linkedHashMap.remove(f33965g);
                }
                break;
            case 2:
                ((LifecycleOwner) obj3).getLifecycle().removeObserver((a6) obj2);
                in.swiggy.android.compose.mrocart.x xVar = ((j1) obj).F;
                kotlinx.coroutines.u1 u1Var = xVar.f33826k;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                xVar.f33826k = null;
                xVar.f33824i.e(null);
                break;
            default:
                ((LifecycleOwner) obj3).getLifecycle().removeObserver((wd) obj2);
                ((pb) obj).g4();
                break;
        }
    }
}
