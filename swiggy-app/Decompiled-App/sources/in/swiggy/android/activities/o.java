package in.swiggy.android.activities;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.startup.AppInitializer;
import in.swiggy.android.commonsui.view.TouchConsumerConstraintLayout;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.utils.ComposeInitializer;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsInstrumentationEventSender;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29861a;
    public final /* synthetic */ HomeActivity b;

    public /* synthetic */ o(HomeActivity homeActivity, int i2) {
        this.f29861a = i2;
        this.b = homeActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        int i2 = this.f29861a;
        char c2 = 1;
        HomeActivity homeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = HomeActivity.r2;
                AppInitializer.c(homeActivity).d(ComposeInitializer.class);
                ConcurrentHashMap.KeySetView keySetView = in.swiggy.android.ondevicellm.instrumentation.a.f61166a;
                Context applicationContext = homeActivity.getApplicationContext();
                applicationContext.getClass();
                String strU = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) homeActivity.z1().get())).u();
                SharedPreferences sharedPreferencesX1 = homeActivity.x1();
                dagger.a aVar = homeActivity.C;
                if (aVar == null) {
                    Intrinsics.l("swiggylyticsInstrumentationEventSender");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                in.swiggy.android.ondevicellm.instrumentation.a.c(applicationContext, strU, sharedPreferencesX1, (ISwiggylyticsInstrumentationEventSender) obj);
                return Unit.f87273a;
            case 1:
                int i4 = HomeActivity.r2;
                return ((in.swiggy.android.mvvm.home.services.j) homeActivity.t1().get()).d();
            case 2:
                int i5 = HomeActivity.r2;
                Fragment fragmentV = ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) homeActivity.u1().get())).v();
                in.swiggy.android.discovery.interfaces.j jVar = fragmentV instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) fragmentV : null;
                if (jVar == null || (bVarC1 = ((DiscoveryWrapperFragment) jVar).C1()) == null) {
                    return null;
                }
                return bVarC1.b();
            case 3:
                int i6 = HomeActivity.r2;
                ViewStub viewStub = (ViewStub) homeActivity.w1().G.f6552a;
                if (viewStub != null) {
                    viewStub.inflate();
                }
                return Unit.f87273a;
            case 4:
                int i7 = HomeActivity.r2;
                if (homeActivity.D() != null) {
                    return new in.swiggy.android.listingkit.rv.a(homeActivity);
                }
                return null;
            case 5:
                int i8 = HomeActivity.r2;
                return (in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0();
            case 6:
                int i9 = HomeActivity.r2;
                return (in.swiggy.android.commonapp.databinding.f) homeActivity.C0();
            case 7:
                int i10 = HomeActivity.r2;
                return Boolean.valueOf((((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).J5() || ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).u5().g()) ? false : true);
            case 8:
                int i11 = HomeActivity.r2;
                TouchConsumerConstraintLayout touchConsumerConstraintLayout = ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).J;
                touchConsumerConstraintLayout.getClass();
                LinearLayout linearLayout = ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).O;
                linearLayout.getClass();
                return new in.swiggy.android.discovery.dynamicbottombar.a(touchConsumerConstraintLayout, linearLayout, ((Boolean) homeActivity.j2.getF87262a()).booleanValue(), new in.swiggy.android.cappingsdk.periodic.module.b(15));
            default:
                int i12 = HomeActivity.r2;
                TouchConsumerConstraintLayout touchConsumerConstraintLayout2 = ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).J;
                touchConsumerConstraintLayout2.getClass();
                LinearLayout linearLayout2 = ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).K;
                linearLayout2.getClass();
                return new in.swiggy.android.discovery.dynamicbottombar.a(touchConsumerConstraintLayout2, linearLayout2, true, new u(homeActivity, c2 == true ? 1 : 0));
        }
    }
}
