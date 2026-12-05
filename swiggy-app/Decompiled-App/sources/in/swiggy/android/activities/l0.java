package in.swiggy.android.activities;

import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29853a = 0;
    public final /* synthetic */ ThemeType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RequestAddressActivity f29854c;

    public /* synthetic */ l0(RequestAddressActivity requestAddressActivity, ThemeType themeType) {
        this.f29854c = requestAddressActivity;
        this.b = themeType;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29853a;
        RequestAddressActivity requestAddressActivity = this.f29854c;
        ThemeType themeType = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i3 = RequestAddressActivity.s;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.commons.utils.a aVar = requestAddressActivity.n;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 28), androidx.compose.runtime.internal.g.d(482367674, new l0(themeType, requestAddressActivity), i0Var), i0Var, 48);
                    requestAddressActivity.D0(i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                int i4 = RequestAddressActivity.s;
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.runtime.j.a(in.swiggy.android.composer.common.s.f37745a.a(themeType), androidx.compose.runtime.internal.g.d(990788602, new m0(requestAddressActivity), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ l0(ThemeType themeType, RequestAddressActivity requestAddressActivity) {
        this.b = themeType;
        this.f29854c = requestAddressActivity;
    }
}
