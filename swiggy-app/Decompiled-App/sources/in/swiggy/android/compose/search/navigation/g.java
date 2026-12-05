package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.compose.search.core.n0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36367a = 0;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(androidx.compose.runtime.internal.f fVar, int i2) {
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f36367a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                h.a((androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                break;
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                ((in.swiggy.android.compose.search.state.l) obj3).k4(new n0(str, str2));
                break;
        }
        return Unit.f87273a;
    }
}
