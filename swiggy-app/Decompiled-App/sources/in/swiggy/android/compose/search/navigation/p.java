package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.g2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36404a = 1;
    public final /* synthetic */ SearchRoute b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f36405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36406d;

    public /* synthetic */ p(g2 g2Var, SearchRoute searchRoute, androidx.compose.runtime.internal.f fVar) {
        this.f36406d = g2Var;
        this.b = searchRoute;
        this.f36405c = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f36404a;
        androidx.compose.runtime.internal.f fVar = this.f36405c;
        SearchRoute searchRoute = this.b;
        Object obj3 = this.f36406d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                ((c0) obj3).a(searchRoute, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
            default:
                g2 g2Var = (g2) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((c0) g2Var.f34949a).a(searchRoute, fVar, i0Var, 8);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ p(c0 c0Var, SearchRoute searchRoute, androidx.compose.runtime.internal.f fVar, int i2) {
        this.f36406d = c0Var;
        this.b = searchRoute;
        this.f36405c = fVar;
    }
}
