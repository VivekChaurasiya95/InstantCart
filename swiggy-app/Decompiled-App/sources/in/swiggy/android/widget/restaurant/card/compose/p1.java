package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77067a;
    public final /* synthetic */ t1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f77068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f77069d;

    public /* synthetic */ p1(t1 t1Var, String str, int i2, int i3) {
        this.f77067a = i3;
        this.b = t1Var;
        this.f77068c = str;
        this.f77069d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77067a;
        int i3 = this.f77069d;
        String str = this.f77068c;
        t1 t1Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                t1Var.l(str, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                t1Var.d(str, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                t1Var.c(str, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
