package in.swiggy.android.searchlanding;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63781a;
    public final /* synthetic */ y b;

    public /* synthetic */ x(y yVar, int i2) {
        this.f63781a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f63781a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                if (yVar.p0) {
                    yVar.s.invoke(Boolean.TRUE);
                    yVar.p0 = false;
                }
                return Unit.f87273a;
            default:
                IFeatureFlags iFeatureFlags = yVar.N;
                if (iFeatureFlags != null) {
                    return com.airbnb.lottie.compose.a.i("true", iFeatureFlags.getValue("android_presearch_pagination_enabled"), false);
                }
                Intrinsics.l("featureFlags");
                throw null;
        }
    }
}
