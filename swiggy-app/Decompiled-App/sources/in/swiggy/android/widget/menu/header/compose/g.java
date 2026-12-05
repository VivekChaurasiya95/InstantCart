package in.swiggy.android.widget.menu.header.compose;

import in.swiggy.android.widget.menu.header.compose.kit.m1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75445a;
    public final /* synthetic */ m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f75446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75447d;

    public /* synthetic */ g(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, int i2, int i3) {
        this.f75445a = i3;
        this.b = m1Var;
        this.f75446c = yVar;
        this.f75447d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f75445a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                h0.y(this.b, this.f75446c, mVar, androidx.compose.runtime.j.t(this.f75447d | 1));
                break;
            default:
                h0.R(this.b, this.f75446c, mVar, androidx.compose.runtime.j.t(this.f75447d | 1));
                break;
        }
        return Unit.f87273a;
    }
}
