package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75809a;
    public final /* synthetic */ j b;

    public /* synthetic */ p(j jVar, int i2, int i3) {
        this.f75809a = i3;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f75809a;
        j jVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                y.i(jVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                y.f(jVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                y.e(jVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                y.d(jVar, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
