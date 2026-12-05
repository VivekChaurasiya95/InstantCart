package in.swiggy.android;

import in.swiggy.android.dagger.m6;
import in.swiggy.android.dagger.w1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55356a;
    public final /* synthetic */ CommonAppApplication b;

    public /* synthetic */ j(CommonAppApplication commonAppApplication, int i2) {
        this.f55356a = i2;
        this.b = commonAppApplication;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f55356a;
        CommonAppApplication commonAppApplication = this.b;
        switch (i2) {
            case 0:
                int i3 = 1;
                if (commonAppApplication.W.compareAndSet(false, true)) {
                    commonAppApplication.V.execute(new i(commonAppApplication, i3));
                }
                return Unit.f87273a;
            case 1:
                String str = CommonAppApplication.c0;
                return new in.swiggy.android.application.c(commonAppApplication);
            case 2:
                String str2 = CommonAppApplication.c0;
                com.google.android.gms.analytics.b bVarO = com.google.android.gms.analytics.b.o(commonAppApplication);
                bVarO.getClass();
                return bVarO.p(in.swiggy.android.commonapp.p.ga_tracker);
            default:
                int i4 = SwiggyApplication.e1;
                dagger.internal.c cVar = m6.f40001a;
                return new w1(new in.swiggy.android.analytics.gtm.b(5), new in.swiggy.android.tejas.feature.tns.module.a(), (SwiggyApplication) commonAppApplication);
        }
    }
}
