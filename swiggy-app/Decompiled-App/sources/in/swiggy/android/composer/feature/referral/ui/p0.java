package in.swiggy.android.composer.feature.referral.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38492a;
    public final /* synthetic */ in.swiggy.android.composer.feature.referral.data.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f38493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38494d;

    public /* synthetic */ p0(in.swiggy.android.composer.feature.referral.data.l lVar, Function0 function0, int i2, int i3) {
        this.f38492a = i3;
        this.b = lVar;
        this.f38493c = function0;
        this.f38494d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38492a;
        int i3 = this.f38494d;
        Function0 function0 = this.f38493c;
        in.swiggy.android.composer.feature.referral.data.l lVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                c.t(lVar, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                in.swiggy.android.composer.feature.referral.ui.pop.m.t(lVar, function0, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
