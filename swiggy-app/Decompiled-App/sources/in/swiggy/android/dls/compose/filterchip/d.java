package in.swiggy.android.dls.compose.filterchip;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rig.compose.kit.g0;
import in.swiggy.android.widget.rig.compose.t0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44214a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44215c;

    public /* synthetic */ d(Object obj, float f2, int i2, int i3) {
        this.f44214a = i3;
        this.f44215c = obj;
        this.b = f2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44214a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(1);
                o.d((n) this.f44215c, this.b, (m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = j.t(49);
                in.swiggy.android.track.v4.ui.orderinfo.widgets.h.a((String) this.f44215c, this.b, (m) obj, iT2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT3 = j.t(1);
                t0.d((g0) this.f44215c, this.b, (m) obj, iT3);
                break;
        }
        return Unit.f87273a;
    }
}
