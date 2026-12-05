package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import androidx.compose.runtime.m;
import in.swiggy.android.dish.dishviewmodels.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67330a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f67331c;

    public /* synthetic */ j(int i2, int i3, Integer num, String str) {
        this.f67330a = i3;
        this.b = str;
        this.f67331c = num;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f67330a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                s.a(this.b, this.f67331c, mVar, androidx.compose.runtime.j.t(385));
                break;
            default:
                in.swiggy.android.widget.searchsuggestion.nudge.compose.g.a(this.b, this.f67331c, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
