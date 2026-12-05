package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59293a = 1;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.m f59294c;

    public q(r rVar, kotlinx.coroutines.m mVar) {
        this.b = rVar;
        this.f59294c = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f59293a;
        kotlinx.coroutines.m mVar = this.f59294c;
        r rVar = this.b;
        switch (i2) {
            case 0:
                if (mVar.x()) {
                    rVar.B = false;
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(Unit.f87273a);
                }
                break;
            default:
                rVar.Z3(0, rVar.A, new q(mVar, rVar));
                break;
        }
        return Unit.f87273a;
    }

    public q(kotlinx.coroutines.m mVar, r rVar) {
        this.f59294c = mVar;
        this.b = rVar;
    }
}
