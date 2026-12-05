package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72907a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f72908c;

    public /* synthetic */ n(p pVar, int i2, int i3) {
        this.f72907a = i3;
        this.b = pVar;
        this.f72908c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72907a;
        int i3 = this.f72908c;
        p pVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                in.swiggy.android.nux.fragments.b.e(pVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                in.swiggy.android.nux.fragments.b.g(pVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                in.swiggy.android.nux.fragments.b.f(pVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
