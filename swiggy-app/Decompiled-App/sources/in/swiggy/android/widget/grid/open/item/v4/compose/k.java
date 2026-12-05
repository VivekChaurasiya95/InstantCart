package in.swiggy.android.widget.grid.open.item.v4.compose;

import in.swiggy.android.widget.rig.compose.t0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72609a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f72610c;

    public /* synthetic */ k(List list, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f72609a = i3;
        this.b = list;
        this.f72610c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72609a;
        androidx.compose.ui.q qVar = this.f72610c;
        List list = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                y.x(list, qVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                t0.a(list, qVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                in.swiggy.android.widget.grid.rxcards.view.di.b.k(list, qVar, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
