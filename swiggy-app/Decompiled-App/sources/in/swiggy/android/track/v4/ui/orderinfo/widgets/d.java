package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import androidx.compose.runtime.m;
import in.swiggy.android.discovery.services.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67323a;
    public final /* synthetic */ in.swiggy.android.track.v4.data.trackactions.c b;

    public /* synthetic */ d(in.swiggy.android.track.v4.data.trackactions.c cVar, int i2, int i3) {
        this.f67323a = i3;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f67323a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                e.a(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                b0.h(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
