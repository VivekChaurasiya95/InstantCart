package in.swiggy.android.composer.common;

import in.swiggy.android.widget.grid.open.item.v4.compose.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37701a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f37703d;

    public /* synthetic */ h(int i2, int i3, int i4, androidx.compose.ui.q qVar) {
        this.f37701a = 0;
        this.b = i2;
        this.f37703d = qVar;
        this.f37702c = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37701a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                g.d(this.b, androidx.compose.runtime.j.t(7), this.f37702c, mVar, this.f37703d);
                break;
            case 1:
                in.swiggy.android.widget.grid.compose.f.f(this.b, this.f37702c, androidx.compose.runtime.j.t(1), mVar, this.f37703d);
                break;
            default:
                i0.e(this.b, this.f37702c, androidx.compose.runtime.j.t(1), mVar, this.f37703d);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h(int i2, int i3, androidx.compose.ui.q qVar, int i4, int i5) {
        this.f37701a = i5;
        this.b = i2;
        this.f37702c = i3;
        this.f37703d = qVar;
    }
}
