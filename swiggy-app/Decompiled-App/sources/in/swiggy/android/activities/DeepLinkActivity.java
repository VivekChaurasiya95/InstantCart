package in.swiggy.android.activities;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.app.a1;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder;
import in.swiggy.android.perfmetrics.AppLaunchContext;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.track.receivers.NotificationClickedBroadcastReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/activities/DeepLinkActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/mvvm/viewmodels/o;", "Lin/swiggy/android/commonapp/databinding/c;", "Lin/swiggy/android/deeplink/interfaces/f;", "", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class DeepLinkActivity extends BaseMvvmActivity<in.swiggy.android.mvvm.viewmodels.o, in.swiggy.android.commonapp.databinding.c> implements in.swiggy.android.deeplink.interfaces.f {
    public static final /* synthetic */ int P = 0;
    public dagger.a A;
    public in.swiggy.koordinates.compass.core.b B;
    public LocationManager C;
    public in.swiggy.android.repositories.saveablecontexts.g D;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b E;
    public dagger.a F;
    public in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a G;
    public dagger.a H;
    public dagger.a I;
    public final io.reactivex.disposables.a J;
    public final kotlinx.coroutines.scheduling.d K;
    public dagger.a L;
    public u1 M;
    public dagger.a N;
    public dagger.a O;
    public in.swiggy.android.repositories.interfaces.a v;
    public dagger.a w;
    public dagger.a x;
    public in.swiggy.android.analytics.interfaces.a y;
    public in.swiggy.android.apps.swiggy.a z;

    /* JADX INFO: renamed from: in.swiggy.android.activities.DeepLinkActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.DeepLinkActivity$onCreate$2", f = "DeepLinkActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f29759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f29760d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = str;
            this.f29759c = ref$BooleanRef;
            this.f29760d = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return DeepLinkActivity.this.new AnonymousClass2(this.b, this.f29759c, this.f29760d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:26:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:30:0x0102  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set<String> setKeySet;
            com.moengage.core.internal.model.analytics.c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            DeepLinkActivity deepLinkActivity = DeepLinkActivity.this;
            Intent intent = deepLinkActivity.getIntent();
            Uri data = intent != null ? intent.getData() : null;
            Intent intent2 = deepLinkActivity.getIntent();
            Bundle extras = intent2 != null ? intent2.getExtras() : null;
            in.swiggy.android.analytics.interfaces.a aVarA1 = deepLinkActivity.a1();
            if (data != null) {
                Set<String> queryParameterNames = data.getQueryParameterNames();
                com.moengage.core.internal.model.analytics.c cVar2 = queryParameterNames == null ? new com.moengage.core.internal.model.analytics.c(255, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null) : new com.moengage.core.internal.model.analytics.c(128, coil3.svg.internal.a.J(data, in.swiggy.android.analytics.a.f29949a, queryParameterNames), coil3.svg.internal.a.J(data, in.swiggy.android.analytics.a.f29950c, queryParameterNames), coil3.svg.internal.a.J(data, in.swiggy.android.analytics.a.b, queryParameterNames), coil3.svg.internal.a.J(data, in.swiggy.android.analytics.a.f29951d, queryParameterNames), data.toString(), coil3.svg.internal.a.J(data, in.swiggy.android.analytics.a.f29952e, queryParameterNames), coil3.svg.internal.a.J(data, in.swiggy.android.analytics.a.f29953f, queryParameterNames));
                if (!in.swiggy.android.feature.logout.a.J(cVar2)) {
                    aVarA1.a(aVarA1.f(9999, "DeepLinkActivity", "start_up_flow", "moengage_instrumentation_clone", cVar2.toString()));
                    String string = data.toString();
                    if (string != null && StringsKt.K(string, "meta-brandverse", false)) {
                        aVarA1.a(aVarA1.f(9999, "DeepLinkActivity", "realtime_deeplink_instrumentation", "moengage_instrumentation_clone", cVar2.toString()));
                    }
                } else if (extras != null) {
                    setKeySet = extras.keySet();
                    if (setKeySet == null) {
                        cVar = new com.moengage.core.internal.model.analytics.c(255, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null);
                    } else {
                        cVar = new com.moengage.core.internal.model.analytics.c(128, coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29949a), coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29950c), coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.b), coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29951d), (String) null, coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29952e), coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29953f));
                    }
                    if (!in.swiggy.android.feature.logout.a.J(cVar)) {
                        aVarA1.a(aVarA1.f(9999, "DeepLinkActivity", "start_up_flow", "moengage_instrumentation_clone", cVar.toString()));
                    }
                }
            } else if (extras != null) {
                setKeySet = extras.keySet();
                if (setKeySet == null) {
                    cVar = new com.moengage.core.internal.model.analytics.c(255, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null);
                } else {
                    cVar = new com.moengage.core.internal.model.analytics.c(128, coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29949a), coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29950c), coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.b), coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29951d), (String) null, coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29952e), coil3.svg.internal.a.K(extras, setKeySet, in.swiggy.android.analytics.a.f29953f));
                }
                if (!in.swiggy.android.feature.logout.a.J(cVar)) {
                    aVarA1.a(aVarA1.f(9999, "DeepLinkActivity", "start_up_flow", "moengage_instrumentation_clone", cVar.toString()));
                }
            }
            in.swiggy.android.analytics.interfaces.a aVarA2 = deepLinkActivity.a1();
            boolean z = this.f29759c.f87424a;
            String str = (String) this.f29760d.f87429a;
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            Pair pair = new Pair("is_launched_from_recent", String.valueOf(z));
            String str2 = this.b;
            Pair pair2 = new Pair("deeplink", str2 == null ? "-" : str2);
            Pair pair3 = new Pair("Source", str);
            Object obj2 = deepLinkActivity.N0().get();
            obj2.getClass();
            Map mapG = kotlin.collections.p0.g(pair, pair2, pair3, new Pair("enable_skip_page_skeleton", String.valueOf(in.swiggy.android.apputils.g0.b((IFeatureFlags) obj2))));
            kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
            rVar2.getClass();
            z1 z1Var = z1.f88597a;
            String strD = rVar2.d(new kotlinx.serialization.internal.r0(z1Var, z1Var), mapG);
            aVarA2.a(aVarA2.f(9999, "DeepLinkActivity", "start_up_flow", str2, strD));
            if (str2 != null && StringsKt.K(str2, "meta-brandverse", false)) {
                aVarA2.a(aVarA2.f(9999, "DeepLinkActivity", "realtime_deeplink_instrumentation", str2, strD));
            }
            String dataString = deepLinkActivity.getIntent().getDataString();
            if (dataString != null && StringsKt.K(dataString, "meta-brandverse", false)) {
                HashMap mapE = kotlin.collections.p0.e(new Pair("deeplink", dataString));
                dagger.a aVar = deepLinkActivity.I;
                if (aVar == null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                ((in.swiggy.android.analytics.impl.a) aVar.get()).k("Brandverse Deeplink Opened", mapE);
                dagger.a aVar2 = deepLinkActivity.H;
                if (aVar2 == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                ((in.swiggy.android.analytics.newrelic.b) aVar2.get()).a("start_up_flow", kotlin.collections.p0.i(new Pair("deeplink", dataString)));
            }
            return Unit.f87273a;
        }
    }

    public DeepLinkActivity() {
        super(in.swiggy.android.commonapp.i.activity_deeplink, kotlin.jvm.internal.q.a(in.swiggy.android.mvvm.viewmodels.o.class));
        this.J = new io.reactivex.disposables.a();
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        this.K = kotlinx.coroutines.scheduling.d.f88225a;
    }

    public static boolean i1(String str) {
        return StringsKt.K(str, "meta-brandverse", false) && kotlin.text.x.x(str, "swiggy://menu", false);
    }

    public final dagger.a U0() {
        dagger.a aVar = this.w;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appDefaultingContext");
        throw null;
    }

    public final in.swiggy.koordinates.compass.core.b W0() {
        in.swiggy.koordinates.compass.core.b bVar = this.B;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a Y0() {
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar = this.G;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("locationEventManager");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a a1() {
        in.swiggy.android.analytics.interfaces.a aVar = this.y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a c1() {
        in.swiggy.android.repositories.interfaces.a aVar = this.v;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final dagger.a d1() {
        dagger.a aVar = this.x;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    public final void f1(Intent intent, boolean z) throws JSONException {
        String queryParameter;
        Intent intent2;
        Bundle extras;
        String string;
        String dataString;
        ((IFeatureFlags) N0().get()).init();
        Uri data = intent.getData();
        if (data != null) {
            String string2 = data.buildUpon().clearQuery().fragment(null).build().toString();
            string2.getClass();
            dagger.a aVar = this.O;
            if (aVar == null) {
                Intrinsics.l("firebaseBreadCrumbLogger");
                throw null;
            }
            in.swiggy.android.commons.breadcrumb.a aVar2 = (in.swiggy.android.commons.breadcrumb.a) aVar.get();
            aVar2.getClass();
            aVar2.b(new in.swiggy.android.commons.breadcrumb.model.h(string2));
        }
        String dataString2 = intent.getDataString();
        if (dataString2 == null) {
            dataString2 = "";
        }
        Intent intent3 = getIntent();
        if (intent3 == null || (dataString = intent3.getDataString()) == null) {
            queryParameter = null;
        } else {
            Uri uri = Uri.parse(dataString);
            if (Intrinsics.e(uri.getHost(), "otpVerify") || Intrinsics.e(uri.getPath(), "/otpVerify")) {
                queryParameter = uri.getQueryParameter("otp");
            } else {
                queryParameter = null;
            }
        }
        if (queryParameter != null) {
            Object obj = N0().get();
            obj.getClass();
            if (in.swiggy.android.apputils.g0.a((IFeatureFlags) obj)) {
                Pair pair = new Pair("is_deeplink_activity_task_root", String.valueOf(isTaskRoot()));
                Pair pair2 = new Pair("show_location_animation", String.valueOf(z));
                Pair pair3 = new Pair("deeplink", dataString2);
                Object obj2 = N0().get();
                obj2.getClass();
                Map mapG = kotlin.collections.p0.g(pair, pair2, pair3, new Pair("enable_skip_page_skeleton", String.valueOf(in.swiggy.android.apputils.g0.b((IFeatureFlags) obj2))));
                s1(mapG);
                if (i1(dataString2)) {
                    t1(mapG);
                }
            }
            if (!isTaskRoot()) {
                finish();
                ((in.swiggy.android.repositories.saveablecontexts.f) c1()).P.onNext(queryParameter);
                return;
            }
        } else {
            Object obj3 = N0().get();
            obj3.getClass();
            if (in.swiggy.android.apputils.g0.a((IFeatureFlags) obj3)) {
                Pair pair4 = new Pair("show_location_animation", String.valueOf(z));
                Pair pair5 = new Pair("deeplink", dataString2);
                Object obj4 = N0().get();
                obj4.getClass();
                Map mapG2 = kotlin.collections.p0.g(pair4, pair5, new Pair("enable_skip_page_skeleton", String.valueOf(in.swiggy.android.apputils.g0.b((IFeatureFlags) obj4))));
                s1(mapG2);
                if (i1(dataString2)) {
                    t1(mapG2);
                }
            }
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 != null && extras2.getBoolean("fromWidget")) {
            if (this.z == null) {
                Intrinsics.l("widgetAnalyticsHelper");
                throw null;
            }
            in.swiggy.android.analytics.interfaces.a aVarA1 = a1();
            String dataString3 = intent.getDataString();
            if (dataString3 == null) {
                dataString3 = "";
            }
            in.swiggy.android.widget.grid.meals.view.di.a.H(aVarA1, dataString3);
        }
        Bundle extras3 = intent.getExtras();
        int i2 = 1;
        if (extras3 != null) {
            if (extras3.getInt(IconShortcutsBuilder.KEY_SHORTCUT_NOTIFICATION_ID, 0) != 0) {
                in.swiggy.android.perfmetrics.h.f62127i = true;
                in.swiggy.android.analytics.interfaces.a aVarA2 = a1();
                String string3 = extras3.getString(IconShortcutsBuilder.KEY_SHORTCUT_ITEM_ID);
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = extras3.getString("landing_activity");
                org.slf4j.helpers.g.J(this, aVarA2, string3, string4 != null ? string4 : "", extras3);
            } else {
                Context applicationContext = getApplicationContext();
                applicationContext.getClass();
                org.slf4j.helpers.g.K(applicationContext, extras3, a1());
            }
        }
        in.swiggy.android.widgetlist.menufooter.di.a.P(true);
        in.swiggy.android.widget.list.label.di.a.G();
        if ("android.intent.action.VIEW".equals(intent.getAction()) && intent.getDataString() != null) {
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a.plus(new coil.f(7)), null, new DeepLinkActivity$setLaunchSource$2(this, null), 2);
        }
        Object obj5 = N0().get();
        obj5.getClass();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj5;
        dagger.a aVar3 = this.H;
        if (aVar3 == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        Object obj6 = aVar3.get();
        obj6.getClass();
        Object obj7 = K0().get();
        obj7.getClass();
        Application application = getApplication();
        application.getClass();
        in.swiggy.android.utils.k.r(iFeatureFlags, (in.swiggy.android.analytics.newrelic.b) obj6, (in.swiggy.android.commons.utils.contextservice.c) obj7, AppType.Swiggy);
        in.swiggy.address.v5.ui.map.j jVar = new in.swiggy.address.v5.ui.map.j(this, dataString2, z, i2);
        u1 u1Var = this.M;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.M = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), new coil.f(4), null, new DeepLinkActivity$fetchLocationAndListen$2(this, jVar, null), 2);
        if (Build.VERSION.SDK_INT < 31 || (intent2 = getIntent()) == null || (extras = intent2.getExtras()) == null || (string = extras.getString("actionId")) == null) {
            return;
        }
        in.swiggy.android.commons.utils.w.e("actionId", string);
        int i3 = extras.getInt("notificationId", -1);
        if (i3 > -1) {
            Object systemService = getApplicationContext().getSystemService("notification");
            systemService.getClass();
            ((NotificationManager) systemService).cancel(i3);
        }
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "deeplink";
    }

    public final void k1(Intent intent) {
        Intent intent2 = new Intent(this, (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent.putExtra("deeplink_activity_processors_failed", true);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent2.putExtras(extras);
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 != null) {
            intent2.putExtras(extras2);
            intent2.putExtra("launchReferrer", intent.getDataString());
        }
        intent2.setFlags(872415232);
        startActivity(intent2);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Intent intent = getIntent();
        String dataString = intent != null ? intent.getDataString() : null;
        if (dataString != null && StringsKt.K(dataString, "meta-brandverse", false)) {
            Object obj = N0().get();
            obj.getClass();
            boolean zB = in.swiggy.android.apputils.g0.b((IFeatureFlags) obj);
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            Map mapG = kotlin.collections.p0.g(new Pair("deeplink", dataString), new Pair("enable_skip_page_skeleton", String.valueOf(zB)));
            kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
            rVar2.getClass();
            z1 z1Var = z1.f88597a;
            a1().a(a1().f(9999, "DeepLinkActivity", "realtime_deeplink_instrumentation", "back_press", rVar2.d(new kotlinx.serialization.internal.r0(z1Var, z1Var), mapG)));
        }
        ((in.swiggy.android.mvvm.viewmodels.o) D0()).R3();
        super.onBackPressed();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        Object failure;
        Intent intent;
        ArrayList<Uri> parcelableArrayListExtra;
        Intent intent2;
        Uri uri;
        String dataString;
        DeepLinkActivity deepLinkActivity;
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.f62126h = SystemClock.uptimeMillis();
        int i2 = 0;
        com.facebook.appevents.f.b = false;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.b(AppLaunchContext.DEEPLINK));
        super.onCreate(bundle);
        if (in.swiggy.android.widget.rxcards.viewmodels.rig.o.E(getIntent())) {
            try {
                kotlin.k kVar = Result.b;
                Intent intent3 = getIntent();
                intent3.getClass();
                failure = Boolean.valueOf(in.swiggy.android.widget.rxcards.viewmodels.rig.o.w(this, intent3));
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object obj = Boolean.FALSE;
            if (failure instanceof Result.Failure) {
                failure = obj;
            }
            if (((Boolean) failure).booleanValue()) {
                finishAndRemoveTask();
                return;
            }
        }
        androidx.compose.runtime.internal.b bVar2 = ((in.swiggy.android.commonapp.databinding.c) C0()).C;
        if (bVar2 != null) {
            bVar2.o(new f(this, i2));
        }
        ((in.swiggy.android.mvvm.viewmodels.o) D0()).T3();
        String value = ((IFeatureFlags) N0().get()).getValue("im_print_mxn_deeplink");
        if (value == null) {
            value = "https://www.swiggy.com/stores/instamart/campaign-collection/mxn?layoutId=13001&customerPage=STORES_MxN_15&custom_back=true&from_share=true";
        }
        Intent intent4 = getIntent();
        String action = intent4 != null ? intent4.getAction() : null;
        if (Intrinsics.e(action, "android.intent.action.SEND") || Intrinsics.e(action, "android.intent.action.SEND_MULTIPLE")) {
            ArrayList arrayList = new ArrayList();
            if (Intrinsics.e(action, "android.intent.action.SEND")) {
                Intent intent5 = getIntent();
                if (intent5 != null && (uri = (Uri) intent5.getParcelableExtra("android.intent.extra.STREAM")) != null && u1(uri)) {
                    arrayList.add(uri);
                }
            } else if (Intrinsics.e(action, "android.intent.action.SEND_MULTIPLE") && (intent = getIntent()) != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM")) != null) {
                for (Uri uri2 : parcelableArrayListExtra) {
                    uri2.getClass();
                    if (u1(uri2)) {
                        arrayList.add(uri2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Intent intent6 = getIntent();
                if (intent6 != null) {
                    intent6.putParcelableArrayListExtra("shared_file_uris_for_print", new ArrayList<>(arrayList));
                }
                Intent intent7 = getIntent();
                if (intent7 != null) {
                    intent7.putExtra("from_share", true);
                }
                Intent intent8 = getIntent();
                String dataString2 = intent8 != null ? intent8.getDataString() : null;
                if ((dataString2 == null || dataString2.length() == 0) && (intent2 = getIntent()) != null) {
                    intent2.setData(Uri.parse(value));
                }
            }
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        if ((getIntent().getFlags() & 1048576) == 1048576) {
            ref$BooleanRef.f87424a = true;
            setIntent(new Intent());
        }
        try {
            Intent intent9 = getIntent();
            dataString = intent9 != null ? intent9.getDataString() : null;
        } catch (Exception unused) {
            dataString = "-";
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Uri referrer = getReferrer();
        String string = referrer != null ? referrer.toString() : null;
        ref$ObjectRef.f87429a = string;
        if (string == null || string.length() == 0) {
            ref$ObjectRef.f87429a = "-";
        }
        Object obj2 = N0().get();
        obj2.getClass();
        if (in.swiggy.android.apputils.g0.a((IFeatureFlags) obj2)) {
            deepLinkActivity = this;
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), this.K.plus(new coil.f(5)), null, deepLinkActivity.new AnonymousClass2(dataString, ref$BooleanRef, ref$ObjectRef, null), 2);
        } else {
            deepLinkActivity = this;
        }
        Intent intent10 = deepLinkActivity.getIntent();
        intent10.getClass();
        deepLinkActivity.onNewIntent(intent10);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.J.dispose();
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.E;
        if (bVar == null) {
            Intrinsics.l("pageSkeletonDataManager");
            throw null;
        }
        ((in.swiggy.android.discovery.datamanager.c) bVar).F(false);
        in.swiggy.android.widgetlist.menufooter.di.a.P(false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) throws JSONException {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        if (!((in.swiggy.android.mvvm.viewmodels.o) D0()).Y3(intent) || ((in.swiggy.android.mvvm.viewmodels.o) D0()).a4()) {
            f1(intent, false);
        } else {
            f1(intent, true);
        }
    }

    public final void r1() {
        Intent intent;
        String string;
        Bundle extras;
        String string2;
        String[] strArr;
        int i2 = 0;
        in.swiggy.android.widgetlist.menufooter.di.a.P(false);
        if (getIntent().getDataString() != null) {
            dagger.a aVar = this.L;
            if (aVar == null) {
                Intrinsics.l("deeplinkBehaviorProcessor");
                throw null;
            }
            io.reactivex.processors.a aVar2 = (io.reactivex.processors.a) aVar.get();
            String dataString = getIntent().getDataString();
            if (dataString == null) {
                dataString = "";
            }
            aVar2.t(new in.swiggy.android.apputils.deeplink.a(dataString, DeeplinkSource.NORMAL_DEEPLINK));
            Intent intent2 = getIntent();
            intent2.getClass();
            in.swiggy.android.apputils.g0.f30337j = intent2.getDataString();
            Bundle extras2 = intent2.getExtras();
            if (extras2 != null && extras2.containsKey("landingActivity")) {
                in.swiggy.android.apputils.g0.f30336i = extras2.getString("landingActivity");
            }
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a.plus(new coil.f(3)), null, new DeepLinkActivity$clearDeeplinkType$2(this, null), 2);
        Intent intent3 = getIntent();
        if (intent3 != null && (extras = intent3.getExtras()) != null && (string2 = extras.getString("market_referrer")) != null && StringsKt.K(string2, "&", false) && (strArr = (String[]) StringsKt__StringsKt.split$default(string2, new String[]{"&"}, false, 0, 6, null).toArray(new String[0])) != null && strArr.length != 0) {
            for (String str : strArr) {
                if (StringsKt.K(str, "af_sub1=burn", false)) {
                    Object obj = d1().get();
                    obj.getClass();
                    com.facebook.appevents.internal.e.P((SharedPreferences) obj, "deeplink_type", "EARN_FLOW");
                    break;
                }
            }
        }
        Intent intent4 = getIntent();
        intent4.getClass();
        String dataString2 = intent4.getDataString();
        if (dataString2 != null && Intrinsics.e(Uri.parse(dataString2).getHost(), "menu")) {
            a1().k(new in.swiggy.android.analytics.attribution.b("", (String) null, dataString2, "deeplink", (in.swiggy.android.analytics.attribution.a) null, 50));
        }
        Bundle extras3 = getIntent().getExtras();
        if (extras3 != null) {
            String string3 = extras3.getString("metaInfo");
            if (string3 != null && string3.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(extras3.getString("metaInfo", ""));
                    String strOptString = jSONObject.optString(EntityTileTextContainer.EVENT_NAME);
                    String str2 = "deeplink";
                    String strOptString2 = jSONObject.optString("messageId");
                    String strOptString3 = jSONObject.optString("id");
                    String string4 = extras3.getString("category");
                    if (string4 != null) {
                        if (string4.equals("chat-with-direct-reply")) {
                            str2 = "notification";
                            strOptString = "click-decx-chat-pn";
                        }
                        if (string4.equals("order-status-update")) {
                            strOptString2 = extras3.getString("order_id", "");
                        }
                    }
                    String str3 = strOptString;
                    String str4 = str2;
                    String str5 = strOptString2;
                    if (str3 != null && str3.length() != 0) {
                        a1().d(a1().f(9999, str4, str3, str5, strOptString3));
                    }
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("DeepLinkActivity", e2);
                }
                in.swiggy.android.perfmetrics.h.f62127i = true;
            }
            int i3 = extras3.getInt(IconShortcutsBuilder.KEY_SHORTCUT_NOTIFICATION_ID, 0);
            if (i3 != 0) {
                new a1(this).b.cancel(null, i3);
            }
            if (androidx.transition.h.K(extras3)) {
                in.swiggy.android.perfmetrics.h.f62127i = true;
                androidx.transition.h.Q(a1(), extras3);
            }
            if (androidx.transition.o.x(extras3)) {
                in.swiggy.android.perfmetrics.h.f62127i = true;
                androidx.transition.o.C(a1(), extras3);
                String string5 = extras3.getString("orderId", "");
                string5.getClass();
                ((in.swiggy.android.mvvm.viewmodels.o) D0()).Z3(androidx.transition.o.u(string5));
            }
        }
        com.bumptech.glide.f.O(new g(this, i2));
        try {
            if (getIntent() != null) {
                finishAndRemoveTask();
            } else {
                in.swiggy.android.commons.utils.w.l("DeepLinkActivity", new Exception("Intent is null in postLocationHandleIntent"));
            }
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("DeepLinkActivity", e3);
        }
        Intent intent5 = getIntent();
        intent5.getClass();
        if (Intrinsics.e(intent5.getAction(), "com.google.android.gms.actions.SEARCH_ACTION")) {
            intent = new Intent(getApplicationContext(), (Class<?>) HomeActivity.class);
            intent.setFlags(603979776);
            Bundle bundle = new Bundle();
            bundle.putString("landingActivity", "explore");
            bundle.putString("query", intent5.getStringExtra("query"));
            intent.putExtras(bundle);
        } else {
            intent = null;
        }
        if (intent != null) {
            startActivity(intent);
            return;
        }
        sendBroadcast(new Intent(this, (Class<?>) NotificationClickedBroadcastReceiver.class));
        if (getIntent().getData() == null) {
            Intent intent6 = getIntent();
            intent6.getClass();
            k1(intent6);
            return;
        }
        Uri uriS = androidx.core.app.d.s(this);
        String string6 = uriS != null ? uriS.toString() : null;
        String string7 = ((SharedPreferences) d1().get()).getString("android_playstore_uri", "android-app://com.android.vending");
        String string8 = string7 != null ? StringsKt.u0(string7).toString() : null;
        if ((string8 != null && Intrinsics.e(string6, string8)) || ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) W0()).f85010f.getValue()).f84864a.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            dagger.a aVar3 = this.F;
            if (aVar3 == null) {
                Intrinsics.l("deepLinkHandler");
                throw null;
            }
            in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) aVar3.get();
            Intent intent7 = getIntent();
            intent7.getClass();
            if (cVar.a(intent7, this, false) != null) {
                dagger.a aVar4 = this.L;
                if (aVar4 == null) {
                    Intrinsics.l("deeplinkBehaviorProcessor");
                    throw null;
                }
                io.reactivex.processors.a aVar5 = (io.reactivex.processors.a) aVar4.get();
                String dataString3 = getIntent().getDataString();
                if (dataString3 == null) {
                    dataString3 = "";
                }
                aVar5.t(new in.swiggy.android.apputils.deeplink.a(dataString3, DeeplinkSource.FIREBASE_DYNAMIC_LINK));
                String dataString4 = getIntent().getDataString();
                String str6 = dataString4 != null ? dataString4 : "";
                Intent intent8 = new Intent(this, (Class<?>) HomeActivity.class);
                intent8.addFlags(603979776);
                intent8.putExtra("launchReferrer", str6);
                startActivity(intent8);
                return;
            }
        }
        getIntent().putExtra("launched_from_deeplink_activity", true);
        getIntent().putExtra("launch_source_package", string6);
        Uri data = getIntent().getData();
        if (data == null || (string = data.toString()) == null) {
            return;
        }
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), kotlinx.coroutines.scheduling.d.f88225a.plus(new coil.f(6)), null, new DeepLinkActivity$postLocationHandleIntent$4$2(this, string, string6, null), 2);
    }

    public final void s1(Map map) {
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        z1 z1Var = z1.f88597a;
        a1().a(a1().f(9999, "DeepLinkActivity", "start_up_flow", "handle_intent", rVar.d(new kotlinx.serialization.internal.r0(z1Var, z1Var), map)));
    }

    public final void t1(Map map) {
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        z1 z1Var = z1.f88597a;
        a1().a(a1().f(9999, "DeepLinkActivity", "realtime_deeplink_instrumentation", "handle_intent", rVar.d(new kotlinx.serialization.internal.r0(z1Var, z1Var), map)));
    }

    public final boolean u1(Uri uri) {
        try {
            grantUriPermission(getPackageName(), uri, 1);
            try {
                getContentResolver().takePersistableUriPermission(uri, 1);
                return true;
            } catch (SecurityException e2) {
                in.swiggy.android.commons.utils.w.l("DeepLinkActivity", e2);
                return true;
            }
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("DeepLinkActivity", e3);
            return false;
        }
    }
}
