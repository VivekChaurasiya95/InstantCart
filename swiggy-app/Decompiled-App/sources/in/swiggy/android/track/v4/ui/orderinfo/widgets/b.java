package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.cart.crouton.compose.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67319a;
    public final /* synthetic */ androidx.compose.ui.text.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f67320c;

    public /* synthetic */ b(androidx.compose.ui.text.h hVar, q qVar, int i2, int i3) {
        this.f67319a = i3;
        this.b = hVar;
        this.f67320c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f67319a;
        q qVar = this.f67320c;
        androidx.compose.ui.text.h hVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                in.swiggy.android.discovery.b.d(hVar, qVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                u.c(hVar, qVar, mVar, androidx.compose.runtime.j.t(49));
                break;
        }
        return Unit.f87273a;
    }
}
