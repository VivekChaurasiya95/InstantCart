package in.swiggy.android.composer.feature.referral.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38431a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.composer.feature.referral.data.m f38432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f38433d;

    public /* synthetic */ j(androidx.compose.ui.q qVar, in.swiggy.android.composer.feature.referral.data.m mVar, boolean z, int i2, int i3) {
        this.f38431a = i3;
        this.b = qVar;
        this.f38432c = mVar;
        this.f38433d = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38431a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                e.e(this.b, this.f38432c, this.f38433d, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                in.swiggy.android.composer.feature.referral.ui.pop.m.d(this.b, this.f38432c, this.f38433d, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
