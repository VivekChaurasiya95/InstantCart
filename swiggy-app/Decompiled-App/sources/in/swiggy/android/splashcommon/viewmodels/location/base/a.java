package in.swiggy.android.splashcommon.viewmodels.location.base;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dependencyconfig.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64592a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f64592a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f64592a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                boolean zU3 = bVar.U3();
                float f2 = bVar.n;
                in.swiggy.android.splashcommon.models.a aVar = bVar.p;
                if (aVar != null) {
                    return new c(zU3, f2, aVar, (AppType) bVar.B.getF87262a(), new a(bVar, 3));
                }
                Intrinsics.l("splashAppAssetReference");
                throw null;
            case 1:
                in.swiggy.android.commons.utils.a aVar2 = bVar.w;
                if (aVar2 != null) {
                    return ((d) aVar2).a();
                }
                Intrinsics.l("mAppBuildDetails");
                throw null;
            case 2:
                AppType appType = (AppType) bVar.B.getF87262a();
                IFeatureFlags iFeatureFlags = bVar.f64594e;
                SharedPreferences sharedPreferences = bVar.t;
                if (sharedPreferences != null) {
                    return new in.swiggy.android.splashcommon.usecase.b(appType, iFeatureFlags, sharedPreferences);
                }
                Intrinsics.l("mSharedPreferences");
                throw null;
            default:
                bVar.W3();
                return Unit.f87273a;
        }
    }
}
