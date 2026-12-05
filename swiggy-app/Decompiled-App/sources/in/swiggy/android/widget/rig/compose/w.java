package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77916a;
    public final /* synthetic */ String b;

    public /* synthetic */ w(String str, int i2, int i3) {
        this.f77916a = i3;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77916a;
        String str = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                c0.n(str, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                y0.o(str, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                i1.i(str, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
