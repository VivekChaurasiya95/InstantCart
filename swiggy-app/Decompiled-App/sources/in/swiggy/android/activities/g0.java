package in.swiggy.android.activities;

import android.location.LocationManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29843a;
    public final /* synthetic */ IMLauncherActivity b;

    public /* synthetic */ g0(IMLauncherActivity iMLauncherActivity, int i2) {
        this.f29843a = i2;
        this.b = iMLauncherActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29843a;
        int i3 = 1;
        IMLauncherActivity iMLauncherActivity = this.b;
        switch (i2) {
            case 0:
                int i4 = IMLauncherActivity.L;
                in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) iMLauncherActivity.Y0()).f85010f.getValue()).f84864a;
                eVar.getClass();
                if (eVar.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    ((in.swiggy.android.mvvm.viewmodels.o) iMLauncherActivity.D0()).L.f(false);
                    iMLauncherActivity.K = false;
                    iMLauncherActivity.d1();
                } else {
                    ((in.swiggy.android.mvvm.viewmodels.o) iMLauncherActivity.D0()).X3(eVar, SkeletonTrigger.DEEPLINK, new g0(iMLauncherActivity, i3));
                }
                return Unit.f87273a;
            default:
                int i5 = IMLauncherActivity.L;
                ((in.swiggy.android.mvvm.viewmodels.o) iMLauncherActivity.D0()).L.f(false);
                iMLauncherActivity.K = false;
                dagger.a aVar = iMLauncherActivity.D;
                if (aVar == null) {
                    Intrinsics.l("locationManager");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                if (com.facebook.appevents.c.f(iMLauncherActivity, (LocationManager) obj)) {
                    ((in.swiggy.android.mvvm.viewmodels.o) iMLauncherActivity.D0()).b4();
                    ((in.swiggy.android.mvvm.viewmodels.o) iMLauncherActivity.D0()).R.observe(iMLauncherActivity, new androidx.fragment.app.n(iMLauncherActivity, i3));
                } else {
                    iMLauncherActivity.d1();
                }
                return Unit.f87273a;
        }
    }
}
