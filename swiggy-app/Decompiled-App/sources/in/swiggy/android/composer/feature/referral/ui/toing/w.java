package in.swiggy.android.composer.feature.referral.ui.toing;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38736a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f38737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38738d;

    public /* synthetic */ w(int i2, float f2, androidx.compose.ui.q qVar, int i3) {
        this.f38736a = 2;
        this.f38738d = i2;
        this.b = f2;
        this.f38737c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38736a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                b.c(this.b, androidx.compose.runtime.j.t(this.f38738d | 1), mVar, this.f38737c);
                break;
            case 1:
                com.payu.crashlogger.e.h(this.b, androidx.compose.runtime.j.t(this.f38738d | 1), mVar, this.f38737c);
                break;
            case 2:
                in.swiggy.android.discovery.viewmodels.l.d(this.b, this.f38738d, androidx.compose.runtime.j.t(1), mVar, this.f38737c);
                break;
            case 3:
                in.swiggy.android.widget.primary.filters.compose.l.j(this.b, androidx.compose.runtime.j.t(this.f38738d | 1), mVar, this.f38737c);
                break;
            default:
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.e(this.b, androidx.compose.runtime.j.t(this.f38738d | 1), mVar, this.f38737c);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ w(float f2, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f38736a = i3;
        this.b = f2;
        this.f38737c = qVar;
        this.f38738d = i2;
    }
}
