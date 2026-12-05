package in.swiggy.android.widget.presearchquery.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class y implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76242a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f76243c;

    public /* synthetic */ y(n nVar, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f76242a = i3;
        this.b = nVar;
        this.f76243c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76242a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                b0.f(this.b, this.f76243c, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                b0.d(this.b, this.f76243c, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
