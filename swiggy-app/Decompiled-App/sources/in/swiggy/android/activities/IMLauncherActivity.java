package in.swiggy.android.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.launchericons.LauncherType;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.utils.LauncherSourceEnums;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/activities/IMLauncherActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/mvvm/viewmodels/o;", "Lin/swiggy/android/commonapp/databinding/c;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class IMLauncherActivity extends BaseMvvmActivity<in.swiggy.android.mvvm.viewmodels.o, in.swiggy.android.commonapp.databinding.c> {
    public static final /* synthetic */ int L = 0;
    public in.swiggy.koordinates.compass.core.b A;
    public io.reactivex.processors.a B;
    public dagger.a C;
    public dagger.a D;
    public dagger.a E;
    public dagger.a F;
    public dagger.a G;
    public u1 H;
    public in.swiggy.android.repositories.interfaces.a I;
    public in.swiggy.android.compass.defaulting.d J;
    public boolean K;
    public dagger.a v;
    public dagger.a w;
    public dagger.a x;
    public dagger.a y;
    public in.swiggy.android.utils.launcher.a z;

    public IMLauncherActivity() {
        super(in.swiggy.android.commonapp.i.activity_deeplink, kotlin.jvm.internal.q.a(in.swiggy.android.mvvm.viewmodels.o.class));
        this.K = true;
    }

    public final in.swiggy.android.compass.defaulting.d U0() {
        in.swiggy.android.compass.defaulting.d dVar = this.J;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("appDefaultingContext");
        throw null;
    }

    public final in.swiggy.android.utils.launcher.a W0() {
        in.swiggy.android.utils.launcher.a aVar = this.z;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("launcherSession");
        throw null;
    }

    public final in.swiggy.koordinates.compass.core.b Y0() {
        in.swiggy.koordinates.compass.core.b bVar = this.A;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final dagger.a a1() {
        dagger.a aVar = this.F;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("locationEventManager");
        throw null;
    }

    public final boolean c1() {
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        Activity activityM = ((SwiggyApplication) applicationContext).m();
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("dashWebLinkProcessorUtils");
            throw null;
        }
        in.swiggy.android.apputils.bottombar.c cVar = (in.swiggy.android.apputils.bottombar.c) aVar.get();
        dagger.a aVar2 = this.w;
        if (aVar2 == null) {
            Intrinsics.l("bottomBarNavigator");
            throw null;
        }
        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) aVar2.get())).b;
        cVar.getClass();
        if (in.swiggy.android.apputils.bottombar.c.b(str)) {
            if (Intrinsics.e(activityM != null ? activityM.getClass() : null, HomeActivity.class)) {
                return true;
            }
        }
        if (activityM == null || !activityM.getClass().equals(LynxActivity.class)) {
            return false;
        }
        dagger.a aVar3 = this.v;
        if (aVar3 == null) {
            Intrinsics.l("dashWebLinkProcessorUtils");
            throw null;
        }
        in.swiggy.android.apputils.bottombar.c cVar2 = (in.swiggy.android.apputils.bottombar.c) aVar3.get();
        String strR1 = ((LynxActivity) activityM).r1();
        cVar2.getClass();
        return in.swiggy.android.apputils.bottombar.c.b(strR1);
    }

    public final void d1() {
        W0().b = true;
        dagger.a aVar = this.x;
        if (aVar == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        com.facebook.appevents.internal.e.P((SharedPreferences) obj, "get_intent_from_other_launcher", LauncherSourceEnums.INSTAMART.getSource());
        Intent intent = new Intent(this, (Class<?>) HomeActivity.class);
        intent.setAction(getIntent().getAction());
        dagger.a aVar2 = this.x;
        if (aVar2 == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        intent.setData(Uri.parse(((SharedPreferences) aVar2.get()).getString("im_deeplink_launcher", "swiggy://stores/instamart?entryId=9876&entryName=launcher")));
        intent.setFlags(872415232);
        intent.putExtra("get_intent_from_other_launcher", true);
        intent.putExtra("landingActivity", "IMLauncherActivity");
        if (getIntent().getDataString() != null) {
            io.reactivex.processors.a aVar3 = this.B;
            if (aVar3 == null) {
                Intrinsics.l("deeplinkBehaviorProcessor");
                throw null;
            }
            String dataString = getIntent().getDataString();
            if (dataString == null) {
                dataString = "";
            }
            aVar3.t(new in.swiggy.android.apputils.deeplink.a(dataString, DeeplinkSource.NORMAL_DEEPLINK));
            Intent intent2 = getIntent();
            intent2.getClass();
            in.swiggy.android.apputils.g0.f30337j = intent2.getDataString();
            Bundle extras = intent2.getExtras();
            if (extras != null && extras.containsKey("landingActivity")) {
                in.swiggy.android.apputils.g0.f30336i = extras.getString("landingActivity");
            }
        }
        startActivity(intent);
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zC1;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            androidx.work.impl.model.m eVar = Build.VERSION.SDK_INT >= 31 ? new androidx.core.splashscreen.e(this) : new androidx.work.impl.model.m(this);
            eVar.f();
            eVar.m(new androidx.core.splashscreen.f() { // from class: in.swiggy.android.activities.f0
                @Override // androidx.core.splashscreen.f
                public final boolean b() {
                    return this.f29841a.K;
                }
            });
        }
        setTheme(in.swiggy.android.commonapp.n.NavDrawerAppTheme);
        super.onCreate(bundle);
        if (i2 < 31) {
            ((in.swiggy.android.mvvm.viewmodels.o) D0()).U3().f(true);
        }
        dagger.a aVar = this.x;
        if (aVar == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        com.facebook.appevents.internal.e.P((SharedPreferences) obj, "navigating_from_other_launcher_screens", Boolean.TRUE);
        int i3 = 0;
        boolean booleanExtra = getIntent().getBooleanExtra("isFromPinnedShortcut", false);
        HashMap map = new HashMap();
        map.put("isFromPinnedShortcut", Boolean.valueOf(booleanExtra));
        dagger.a aVar2 = this.y;
        if (aVar2 == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        ((in.swiggy.android.analytics.newrelic.b) aVar2.get()).a("im_launcher_opened_v2", map);
        boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) N0().get()).getValue("im_launcher_restart_journey"), true);
        if (W0().b) {
            zC1 = true;
        } else {
            dagger.a aVar3 = this.v;
            if (aVar3 == null) {
                Intrinsics.l("dashWebLinkProcessorUtils");
                throw null;
            }
            in.swiggy.android.apputils.bottombar.c cVar = (in.swiggy.android.apputils.bottombar.c) aVar3.get();
            dagger.a aVar4 = this.w;
            if (aVar4 == null) {
                Intrinsics.l("bottomBarNavigator");
                throw null;
            }
            String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) aVar4.get())).b;
            cVar.getClass();
            if (in.swiggy.android.apputils.bottombar.c.b(str)) {
                zC1 = true;
            } else {
                zC1 = false;
            }
        }
        if (zO) {
            try {
                zC1 = c1();
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("IMLauncherActivity", e2);
            }
        }
        if (zC1) {
            W0().b = true;
            W0().a("im_launcher_opened_from_background", LauncherType.IM.getIcon(), booleanExtra);
            finish();
        } else {
            W0().a("im_launcher_opened_fresh", LauncherType.IM.getIcon(), booleanExtra);
            g0 g0Var = new g0(this, i3);
            u1 u1Var = this.H;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.H = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), new coil.f(8), null, new IMLauncherActivity$fetchLocationAndListen$2(this, g0Var, null), 2);
        }
    }
}
