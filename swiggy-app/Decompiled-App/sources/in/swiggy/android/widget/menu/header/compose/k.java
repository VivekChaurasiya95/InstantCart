package in.swiggy.android.widget.menu.header.compose;

import in.swiggy.android.widget.menu.header.compose.kit.m1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75473a;
    public final /* synthetic */ m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f75474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75475d;

    public /* synthetic */ k(m1 m1Var, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f75473a = i3;
        this.b = m1Var;
        this.f75474c = qVar;
        this.f75475d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f75473a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                h0.P(this.b, this.f75474c, mVar, androidx.compose.runtime.j.t(this.f75475d | 1));
                break;
            case 1:
                h0.P(this.b, this.f75474c, mVar, androidx.compose.runtime.j.t(this.f75475d | 1));
                break;
            case 2:
                h0.w(this.b, this.f75474c, mVar, androidx.compose.runtime.j.t(this.f75475d | 1));
                break;
            default:
                h0.w(this.b, this.f75474c, mVar, androidx.compose.runtime.j.t(this.f75475d | 1));
                break;
        }
        return Unit.f87273a;
    }
}
