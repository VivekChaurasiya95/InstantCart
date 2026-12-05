package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76983a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f76984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76985d;

    public /* synthetic */ l(m mVar, in.swiggy.android.widget.compose.kit.y yVar, int i2, int i3) {
        this.f76983a = i3;
        this.b = mVar;
        this.f76984c = yVar;
        this.f76985d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76983a;
        int i3 = this.f76985d;
        in.swiggy.android.widget.compose.kit.y yVar = this.f76984c;
        m mVar = this.b;
        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                y0.c(mVar, yVar, mVar2, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                y0.b(mVar, yVar, mVar2, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
