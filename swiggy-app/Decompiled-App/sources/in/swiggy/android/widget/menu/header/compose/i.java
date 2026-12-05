package in.swiggy.android.widget.menu.header.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75469a;
    public final /* synthetic */ in.swiggy.android.widget.menu.header.compose.kit.g b;

    public /* synthetic */ i(in.swiggy.android.widget.menu.header.compose.kit.g gVar, int i2, int i3) {
        this.f75469a = i3;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f75469a;
        in.swiggy.android.widget.menu.header.compose.kit.g gVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                h0.Y(gVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                h0.f(gVar, mVar, androidx.compose.runtime.j.t(7));
                break;
            case 2:
                h0.f(gVar, mVar, androidx.compose.runtime.j.t(7));
                break;
            default:
                h0.g(gVar, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
