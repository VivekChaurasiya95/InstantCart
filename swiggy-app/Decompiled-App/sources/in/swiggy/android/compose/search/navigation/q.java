package in.swiggy.android.compose.search.navigation;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36407a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i2) {
        this.f36407a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f36407a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new androidx.activity.compose.e((in.swiggy.android.compose.search.cart.h) obj2, 10);
            case 1:
                in.swiggy.android.compose.mrocart.x xVar = (in.swiggy.android.compose.mrocart.x) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                xVar.r();
                return new androidx.activity.compose.e(xVar, 11);
            default:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new androidx.activity.compose.e((j0) obj2, 12);
        }
    }
}
