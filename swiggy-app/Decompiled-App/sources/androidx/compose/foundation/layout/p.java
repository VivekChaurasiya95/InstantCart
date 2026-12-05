package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3614a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3615c;

    public /* synthetic */ p(int i2, androidx.compose.ui.q qVar, int i3) {
        this.f3614a = 4;
        this.f3615c = i2;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (this.f3614a) {
            case 0:
                num.intValue();
                r.a(this.b, mVar, androidx.compose.runtime.j.t(this.f3615c | 1));
                break;
            case 1:
                num.getClass();
                androidx.compose.foundation.text.d.b(androidx.compose.runtime.j.t(1), this.f3615c, mVar, this.b);
                break;
            case 2:
                num.getClass();
                in.swiggy.android.commons.utils.c.j(this.b, mVar, androidx.compose.runtime.j.t(this.f3615c | 1));
                break;
            case 3:
                num.getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.m(androidx.compose.runtime.j.t(1), this.f3615c, mVar, this.b);
                break;
            case 4:
                num.getClass();
                in.swiggy.android.widget.animated.carousel.compose.p.e(this.f3615c, androidx.compose.runtime.j.t(49), mVar, this.b);
                break;
            case 5:
                num.getClass();
                in.swiggy.android.widget.searchlanding.loading.compose.j.b(this.b, mVar, androidx.compose.runtime.j.t(this.f3615c | 1));
                break;
            default:
                num.getClass();
                in.swiggy.android.widget.searchlanding.loading.compose.j.h(this.b, mVar, androidx.compose.runtime.j.t(this.f3615c | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ p(int i2, int i3, int i4, androidx.compose.ui.q qVar) {
        this.f3614a = i4;
        this.b = qVar;
        this.f3615c = i3;
    }

    public /* synthetic */ p(androidx.compose.ui.q qVar, int i2, int i3) {
        this.f3614a = i3;
        this.b = qVar;
        this.f3615c = i2;
    }
}
