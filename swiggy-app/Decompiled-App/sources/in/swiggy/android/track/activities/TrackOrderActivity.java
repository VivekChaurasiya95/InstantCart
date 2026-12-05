package in.swiggy.android.track.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.camera.core.impl.utils.executor.i;
import androidx.fragment.app.Fragment;
import androidx.navigation.c0;
import androidx.navigation.e0;
import androidx.navigation.f0;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.internal.h;
import com.google.android.gms.measurement.internal.w;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.u;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.rv.c;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.deeplink.interfaces.f;
import in.swiggy.android.perfkit.jankstats.d;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.track.k;
import in.swiggy.android.track.l;
import in.swiggy.android.track.n;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.trackkit.models.TrackFTUEToolTipData;
import in.swiggy.android.trackkit.models.TrackOrderStatusPnData;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;
import in.swiggy.dls.componentkit.snackbar.helpers.e;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0002\b\tB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lin/swiggy/android/track/activities/TrackOrderActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/track/viewmodels/b;", "Lin/swiggy/android/track/databinding/a;", "Lin/swiggy/android/swiggylynx/interfaces/a;", "Lin/swiggy/android/deeplink/interfaces/f;", "<init>", "()V", "in/swiggy/android/mxn/feature/floatingwidget/view/a", "in/swiggy/android/track/activities/a", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackOrderActivity extends BaseMvvmActivity<in.swiggy.android.track.viewmodels.b, in.swiggy.android.track.databinding.a> implements in.swiggy.android.swiggylynx.interfaces.a, f {
    public static final /* synthetic */ int N = 0;
    public dagger.a A;
    public dagger.a B;
    public c C;
    public dagger.a D;
    public dagger.a E;
    public String F;
    public String G;
    public TrackOrderType H;
    public String I;
    public in.swiggy.android.track.v4.repository.f J;
    public e K;
    public final Lazy L;
    public final in.swiggy.android.permission.b M;
    public SharedPreferences v;
    public dagger.a w;
    public dagger.a x;
    public dagger.a y;
    public dagger.a z;

    static {
        new in.swiggy.android.mxn.feature.floatingwidget.view.a(6);
    }

    public TrackOrderActivity() {
        super(k.activity_track_order, q.a(in.swiggy.android.track.viewmodels.b.class));
        this.L = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 16));
        new in.swiggy.android.permission.b(this, z.c("android.permission.RECORD_AUDIO"));
        this.M = new in.swiggy.android.permission.b(this, z.c("android.permission.CALL_PHONE"));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e3 A[Catch: Exception -> 0x00e6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e6, blocks: (B:56:0x00dd, B:58:0x00e3), top: B:111:0x00dd }] */
    public static void f1(TrackOrderActivity trackOrderActivity, a aVar, boolean z, int i2) {
        String string;
        String string2;
        String string3;
        Boolean boolValueOf;
        Parcelable parcelable;
        String string4;
        boolean z2;
        TrackOrderType trackOrderTypeValueOf;
        String str;
        Map map = null;
        a aVar2 = (i2 & 1) != 0 ? null : aVar;
        boolean z3 = (i2 & 2) == 0;
        boolean z4 = (i2 & 4) != 0 ? false : z;
        Bundle extras = trackOrderActivity.getIntent().getExtras();
        if (extras != null) {
            string = extras.getString("trackOrderJson");
            z2 = extras.getBoolean("trackLaunchedFromNotification");
            string2 = extras.getString("notification-title");
            String string5 = extras.getString("launchSource");
            if (string5 != null && !StringsKt.T(string5)) {
                in.swiggy.android.analytics.gtm.b.f30014f = string5;
                if (in.swiggy.android.analytics.gtm.b.f30012d != null) {
                    w.q(string5);
                }
                SharedPreferences sharedPreferences = trackOrderActivity.v;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                com.facebook.appevents.internal.e.P(sharedPreferences, "launch_source", string5);
            }
            string3 = extras.getString("TrackOrderActivityorderKey");
            boolValueOf = Boolean.valueOf(extras.getBoolean("showAskRating"));
            parcelable = extras.getParcelable("trackOrderStatusPnData");
            TrackFTUEToolTipData trackFTUEToolTipData = (TrackFTUEToolTipData) extras.getParcelable("trackFTUEToolTipData");
            if (trackFTUEToolTipData != null) {
                ((in.swiggy.android.track.viewmodels.b) trackOrderActivity.D0()).Z3(trackFTUEToolTipData);
            }
            string4 = extras.getString("TrackOrderActivityorderId");
        } else {
            string = null;
            string2 = null;
            string3 = null;
            boolValueOf = null;
            parcelable = null;
            string4 = null;
            z2 = false;
        }
        if ((string == null || StringsKt.T(string)) && Order.b(string) == null && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
            trackOrderActivity.finish();
            return;
        }
        if (string4 != null && string4.length() > 0) {
            trackOrderActivity.F = string4;
        }
        Bundle extras2 = trackOrderActivity.getIntent().getExtras();
        String string6 = extras2 != null ? extras2.getString("TrackOrderActivityorderType") : null;
        if (string6 != null) {
            try {
                trackOrderTypeValueOf = TrackOrderType.valueOf(string6);
                if (trackOrderTypeValueOf == null) {
                    trackOrderTypeValueOf = TrackOrderType.FOOD;
                }
            } catch (Exception unused) {
                trackOrderTypeValueOf = TrackOrderType.FOOD;
            }
        } else {
            trackOrderTypeValueOf = TrackOrderType.FOOD;
        }
        trackOrderTypeValueOf.getClass();
        trackOrderActivity.H = trackOrderTypeValueOf;
        int i3 = b.f66160a[trackOrderActivity.a1().ordinal()];
        if (i3 != 1) {
            str = i3 != 2 ? "track_v4" : "gifting_track_v4";
        } else {
            str = "im_track_v4";
        }
        trackOrderActivity.I = str;
        in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
        String str2 = trackOrderActivity.I;
        if (str2 == null) {
            Intrinsics.l("currentScreenName");
            throw null;
        }
        in.swiggy.android.perfkit.jankstats.b.f(trackOrderActivity, new d(6, str2, map));
        LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
        in.swiggy.android.perfmetrics.utils.a.a(trackOrderActivity.a1().toString(), "track", "orderType");
        if (aVar2 == null || !aVar2.a().equals(trackOrderActivity.U0())) {
            aVar2 = null;
        }
        trackOrderActivity.J = aVar2 != null ? aVar2.b() : trackOrderActivity.Y0(trackOrderActivity.U0());
        ((in.swiggy.android.track.v4.repository.e) trackOrderActivity.c1().get()).b(trackOrderActivity.U0());
        ((in.swiggy.android.track.v4.repository.e) trackOrderActivity.c1().get()).d(trackOrderActivity.a1());
        ((in.swiggy.android.track.v4.repository.e) trackOrderActivity.c1().get()).c(trackOrderActivity.W0());
        ((in.swiggy.android.track.v4.repository.e) trackOrderActivity.c1().get()).e(extras != null ? extras.getString("TrackOrderActivityreturnId") : null);
        dagger.a aVar3 = trackOrderActivity.E;
        if (aVar3 == null) {
            Intrinsics.l("initialLoadOptimizationConfigProvider");
            throw null;
        }
        if (((in.swiggy.android.track.v4.performance.d) aVar3.get()).a().a()) {
            ((in.swiggy.android.track.viewmodels.b) trackOrderActivity.D0()).V3(new in.swiggy.android.track.v4.performance.e(trackOrderActivity.U0(), trackOrderActivity.a1(), trackOrderActivity.W0(), extras != null ? extras.getString("TrackOrderActivityreturnId") : null), z3);
        }
        boolean zE = Intrinsics.e(boolValueOf, Boolean.TRUE);
        e0 e0VarJ0 = trackOrderActivity.J0(j.navHostFragment);
        in.swiggy.android.track.d dVarC0 = in.swiggy.android.feature.fingerprint.e.c0(string4, zE);
        if (((Boolean) trackOrderActivity.L.getF87262a()).booleanValue()) {
            boolean z5 = e0VarJ0.b.g() != null;
            if (!z4 || !z5) {
                if (z5) {
                    e0VarJ0.c(dVarC0);
                } else {
                    e0VarJ0.b.s(((f0) e0VarJ0.f11086h.getF87262a()).b(l.track_nav_graph), dVarC0.a());
                }
            }
        } else {
            c0 c0VarB = ((f0) e0VarJ0.f11086h.getF87262a()).b(l.track_nav_graph);
            c0VarB.f10950g.h(in.swiggy.android.track.j.trackOrderFragmentV4);
            h hVar = e0VarJ0.b;
            hVar.getClass();
            hVar.s(c0VarB, null);
            e0VarJ0.c(dVarC0);
        }
        ((in.swiggy.android.track.viewmodels.b) trackOrderActivity.D0()).X3(string4, string2, z2);
        ((in.swiggy.android.track.viewmodels.b) trackOrderActivity.D0()).Y3(string4, (TrackOrderStatusPnData) parcelable);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.commonsui.interfaces.a
    public final c D() {
        c cVar = this.C;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("customRecyclerViewPoolHandler");
        throw null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final Transition O0() {
        return Transition.DEFAULT;
    }

    public final String U0() {
        String str = this.F;
        if (str != null) {
            return str;
        }
        Intrinsics.l("orderId");
        throw null;
    }

    public final in.swiggy.android.track.v4.repository.f W0() {
        in.swiggy.android.track.v4.repository.f fVar = this.J;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("orderState");
        throw null;
    }

    @Override // in.swiggy.android.swiggylynx.interfaces.a
    public final void X0() {
        Fragment fragment;
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        fragments.getClass();
        Object objU = CollectionsKt.U(fragments);
        NavHostFragment navHostFragment = objU instanceof NavHostFragment ? (NavHostFragment) objU : null;
        if (navHostFragment != null) {
            List<Fragment> fragments2 = navHostFragment.getChildFragmentManager().getFragments();
            fragments2.getClass();
            fragment = (Fragment) CollectionsKt.U(fragments2);
        } else {
            fragment = null;
        }
        in.swiggy.android.swiggylynx.interfaces.a aVar = fragment instanceof in.swiggy.android.swiggylynx.interfaces.a ? (in.swiggy.android.swiggylynx.interfaces.a) fragment : null;
        if (aVar != null) {
            aVar.X0();
        }
    }

    public final in.swiggy.android.track.v4.repository.f Y0(String str) {
        SharedPreferences sharedPreferences = this.v;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        String string = sharedPreferences.getString("trackOrderState", "");
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return new in.swiggy.android.track.v4.repository.f((String) null, (String) null, (String) null, 15);
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (!jSONObject.has(str)) {
                return new in.swiggy.android.track.v4.repository.f((String) null, (String) null, (String) null, 15);
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            String strOptString = jSONObject2.optString("lastSeenAdBannerId", "");
            strOptString.getClass();
            String strOptString2 = jSONObject2.optString("lastSeenAdBannerPosition", "");
            strOptString2.getClass();
            String strOptString3 = jSONObject2.optString("lastSeenView", "");
            strOptString3.getClass();
            return new in.swiggy.android.track.v4.repository.f(jSONObject2.optLong("lastUpdateTimeStamp", System.currentTimeMillis()), strOptString, strOptString2, strOptString3);
        } catch (Exception e2) {
            HashMap map = new HashMap();
            map.put("error", e2.toString());
            map.put("TrackOrderActivityorderId", str);
            dagger.a aVar = this.A;
            if (aVar != null) {
                ((in.swiggy.android.analytics.newrelic.b) aVar.get()).h("track_order_persisted_state_error", map);
                return new in.swiggy.android.track.v4.repository.f((String) null, (String) null, (String) null, 15);
            }
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
    }

    public final TrackOrderType a1() {
        TrackOrderType trackOrderType = this.H;
        if (trackOrderType != null) {
            return trackOrderType;
        }
        Intrinsics.l("orderType");
        throw null;
    }

    public final dagger.a c1() {
        dagger.a aVar = this.y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("trackOrderIdRepository");
        throw null;
    }

    public final void d1() {
        try {
            Drawable drawable = getDrawable(u.green_tick_circular);
            e eVar = this.K;
            if (eVar != null) {
                eVar.b();
            }
            if (drawable != null) {
                dagger.a aVar = this.B;
                if (aVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                String string = ((in.swiggy.android.mvvm.services.k) aVar.get()).getString(n.coupon_code_copy_toast_title);
                dagger.a aVar2 = this.B;
                if (aVar2 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                g gVar = new g(string, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(22)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, new in.swiggy.android.dls.a(string, ((in.swiggy.android.mvvm.services.k) aVar2.get()).getString(n.coupon_code_copy_toast_action)), 84);
                View view = ((in.swiggy.android.track.databinding.a) C0()).f10142e;
                view.getClass();
                e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                this.K = eVarE;
                eVarE.c();
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("TrackOrderActivity", e2);
        }
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "TrackOrderScreen";
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 987 && intent != null && intent.getBooleanExtra("refresh", false)) {
            X0();
        }
        if (i2 == 1001 && i3 != -1 && i3 == 1) {
            in.swiggy.android.commons.utils.w.e("TrackOrderActivity", "App update failed");
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        fragments.getClass();
        Object objU = CollectionsKt.U(fragments);
        NavHostFragment navHostFragment = objU instanceof NavHostFragment ? (NavHostFragment) objU : null;
        if (navHostFragment != null) {
            List<Fragment> fragments2 = navHostFragment.getChildFragmentManager().getFragments();
            fragments2.getClass();
            Fragment fragment = (Fragment) CollectionsKt.U(fragments2);
            if (fragment != null) {
                fragment.onActivityResult(i2, i3, intent);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032 A[Catch: Exception -> 0x0035, TRY_LEAVE, TryCatch #0 {Exception -> 0x0035, blocks: (B:12:0x002c, B:14:0x0032), top: B:61:0x002c }] */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        TrackOrderType trackOrderTypeValueOf;
        String str;
        String string2;
        Bundle extras = getIntent().getExtras();
        String str2 = "";
        if (extras == null || (string = extras.getString("TrackOrderActivityorderId")) == null) {
            string = "";
        }
        this.F = string;
        Bundle extras2 = getIntent().getExtras();
        String string3 = extras2 != null ? extras2.getString("TrackOrderActivityorderType") : null;
        if (string3 != null) {
            try {
                trackOrderTypeValueOf = TrackOrderType.valueOf(string3);
                if (trackOrderTypeValueOf == null) {
                    trackOrderTypeValueOf = TrackOrderType.FOOD;
                }
            } catch (Exception unused) {
                trackOrderTypeValueOf = TrackOrderType.FOOD;
            }
        } else {
            trackOrderTypeValueOf = TrackOrderType.FOOD;
        }
        trackOrderTypeValueOf.getClass();
        this.H = trackOrderTypeValueOf;
        this.J = new in.swiggy.android.track.v4.repository.f((String) null, (String) null, (String) null, 15);
        int i2 = b.f66160a[a1().ordinal()];
        if (i2 != 1) {
            str = i2 != 2 ? "track_v4" : "gifting_track_v4";
        } else {
            str = "im_track_v4";
        }
        this.I = str;
        Bundle extras3 = getIntent().getExtras();
        if (extras3 != null && (string2 = extras3.getString("launchedFrom")) != null) {
            str2 = string2;
        }
        this.G = str2;
        setTheme(i.T(a1(), null));
        super.onCreate(bundle);
        dagger.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("featureFlag");
            throw null;
        }
        String value = ((IFeatureFlags) aVar.get()).getValue("enable_track_map_deferred_init");
        if (value == null) {
            value = "true";
        }
        if (Boolean.parseBoolean(value)) {
            com.google.android.gms.maps.h.b(this);
        }
        this.J = Y0(U0());
        ((in.swiggy.android.track.v4.repository.e) c1().get()).c(W0());
        androidx.activity.u.b(this);
        if (getIntent().getFlags() != 605028352) {
            dagger.a aVar2 = this.E;
            if (aVar2 != null) {
                f1(this, ((in.swiggy.android.track.v4.performance.d) aVar2.get()).a().b() ? new a(U0(), W0()) : null, ((Boolean) this.L.getF87262a()).booleanValue() && bundle != null, 2);
                return;
            } else {
                Intrinsics.l("initialLoadOptimizationConfigProvider");
                throw null;
            }
        }
        finish();
        dagger.a aVar3 = this.x;
        if (aVar3 == null) {
            Intrinsics.l("navigation");
            throw null;
        }
        ((in.swiggy.android.navigation.a) aVar3.get()).getClass();
        Intent intent = new Intent(this, (Class<?>) HomeActivity.class);
        intent.addFlags(603979776);
        intent.putExtra("launchReferrer", "track_v4");
        startActivity(intent);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        dagger.a aVar = this.w;
        if (aVar == null) {
            Intrinsics.l("irctcDataProvider");
            throw null;
        }
        ((in.swiggy.android.tejas.feature.irctc.a) aVar.get()).h(new in.swiggy.android.tejas.feature.tracking.a(8));
        dagger.a aVar2 = this.z;
        if (aVar2 == null) {
            Intrinsics.l("googleAdsManager");
            throw null;
        }
        ((in.swiggy.android.mxn.ads.c) aVar2.get()).e();
        this.K = null;
        super.onDestroy();
        c cVar = this.C;
        if (cVar != null) {
            cVar.a();
        } else {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        f1(this, null, false, 5);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        ((in.swiggy.android.track.viewmodels.b) D0()).getClass();
    }
}
