package in.swiggy.android.composer.feature.referral.ui.pop;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38539a = 1;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f38540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f38541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f38542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f38543f;

    public /* synthetic */ l(androidx.compose.ui.q qVar, float f2, float f3, float f4, long j2, int i2) {
        this.b = qVar;
        this.f38540c = f2;
        this.f38541d = f3;
        this.f38542e = f4;
        this.f38543f = j2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38539a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(7);
                m.u(this.f38540c, this.f38541d, this.f38542e, iT, this.f38543f, (androidx.compose.runtime.m) obj, this.b);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(7);
                in.swiggy.android.composer.feature.referral.ui.toing.b.h(this.f38540c, this.f38541d, this.f38542e, iT2, this.f38543f, (androidx.compose.runtime.m) obj, this.b);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l(androidx.compose.ui.q qVar, long j2, float f2, float f3, float f4, int i2) {
        this.b = qVar;
        this.f38543f = j2;
        this.f38540c = f2;
        this.f38541d = f3;
        this.f38542e = f4;
    }
}
