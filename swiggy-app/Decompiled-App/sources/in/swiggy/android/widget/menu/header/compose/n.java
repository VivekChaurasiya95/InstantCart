package in.swiggy.android.widget.menu.header.compose;

import in.swiggy.android.widget.menu.header.compose.kit.m1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75625a;
    public final /* synthetic */ m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f75626c;

    public /* synthetic */ n(m1 m1Var, int i2, int i3) {
        this.f75625a = i3;
        this.b = m1Var;
        this.f75626c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (this.f75625a) {
            case 0:
                num.getClass();
                h0.S(this.b, mVar, androidx.compose.runtime.j.t(this.f75626c | 1));
                break;
            case 1:
                num.getClass();
                h0.S(this.b, mVar, androidx.compose.runtime.j.t(this.f75626c | 1));
                break;
            case 2:
                num.intValue();
                h0.z(this.b, mVar, androidx.compose.runtime.j.t(this.f75626c | 1));
                break;
            default:
                num.intValue();
                h0.z(this.b, mVar, androidx.compose.runtime.j.t(this.f75626c | 1));
                break;
        }
        return Unit.f87273a;
    }
}
