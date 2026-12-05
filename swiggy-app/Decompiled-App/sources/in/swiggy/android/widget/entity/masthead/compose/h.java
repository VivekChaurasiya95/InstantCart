package in.swiggy.android.widget.entity.masthead.compose;

import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71293a;
    public final /* synthetic */ in.swiggy.android.widget.entity.masthead.compose.kit.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f71294c;

    public /* synthetic */ h(in.swiggy.android.widget.entity.masthead.compose.kit.j jVar, q qVar, int i2, int i3) {
        this.f71293a = i3;
        this.b = jVar;
        this.f71294c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71293a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                m.b(this.b, this.f71294c, mVar, androidx.compose.runtime.j.t(9));
                break;
            case 1:
                m.r(this.b, this.f71294c, mVar, androidx.compose.runtime.j.t(9));
                break;
            default:
                m.r(this.b, this.f71294c, mVar, androidx.compose.runtime.j.t(9));
                break;
        }
        return Unit.f87273a;
    }
}
