package in.swiggy.android.widget.deal.and.offer.compose;

import in.swiggy.android.widget.deal.and.offer.compose.kit.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70187a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f70188c;

    public /* synthetic */ n(u uVar, Function0 function0, int i2, int i3) {
        this.f70187a = i3;
        this.b = uVar;
        this.f70188c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70187a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                r.n(this.b, this.f70188c, mVar, androidx.compose.runtime.j.t(9));
                break;
            default:
                r.s(this.b, this.f70188c, mVar, androidx.compose.runtime.j.t(9));
                break;
        }
        return Unit.f87273a;
    }
}
