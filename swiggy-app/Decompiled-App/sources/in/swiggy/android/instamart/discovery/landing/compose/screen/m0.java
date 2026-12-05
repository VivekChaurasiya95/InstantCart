package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53795a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53796c;

    public /* synthetic */ m0(Function0 function0, int i2, int i3) {
        this.f53795a = i3;
        this.b = function0;
        this.f53796c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (this.f53795a) {
            case 0:
                num.intValue();
                v0.m(this.b, mVar, androidx.compose.runtime.j.t(this.f53796c | 1));
                break;
            case 1:
                num.intValue();
                in.swiggy.android.track.v4.ui.orderinfo.c.b(this.b, mVar, androidx.compose.runtime.j.t(this.f53796c | 1));
                break;
            default:
                num.getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.n(this.b, mVar, androidx.compose.runtime.j.t(this.f53796c | 1));
                break;
        }
        return Unit.f87273a;
    }
}
