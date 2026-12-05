package in.swiggy.android.nux.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.u;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation.c0;
import androidx.navigation.e0;
import androidx.navigation.f0;
import androidx.navigation.fragment.NavHostFragment;
import androidx.work.impl.model.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commoninterfaces.n;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.dls.q;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/nux/login/LoginActivityV2;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "Lin/swiggy/android/deeplink/interfaces/f;", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoginActivityV2 extends MvvmSwiggyBaseActivity implements in.swiggy.android.deeplink.interfaces.f {
    public static final /* synthetic */ int O = 0;
    public in.swiggy.android.nux.loginsignup.g A;
    public boolean B;
    public dagger.b C;
    public in.swiggy.android.repositories.interfaces.a D;
    public in.swiggy.android.eventMigration.b E;
    public in.swiggy.android.differentialapps.b F;
    public in.swiggy.android.nux.network.b G;
    public io.reactivex.processors.a H;
    public IFeatureFlags I;
    public dagger.a J;
    public dagger.a K;
    public in.swiggy.android.nux.utils.c L;
    public in.swiggy.android.commonapp.providers.b M;
    public u1 N;

    /* JADX INFO: renamed from: in.swiggy.android.nux.login.LoginActivityV2$onResume$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.login.LoginActivityV2$onResume$1", f = "LoginActivityV2.kt", l = {372}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60598a;

        public AnonymousClass1(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return LoginActivityV2.this.new AnonymousClass1(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f60598a;
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.nux.utils.c cVar = LoginActivityV2.this.L;
                if (cVar == null) {
                    Intrinsics.l("thirdPartySDKUtils");
                    throw null;
                }
                this.f60598a = 1;
                if (cVar.e(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.A == null) {
            if (this.w == null) {
                this.w = new j(this);
            }
            in.swiggy.android.nux.network.b bVar = this.G;
            if (bVar == null) {
                Intrinsics.l("nuxManager");
                throw null;
            }
            in.swiggy.android.nux.loginsignup.g gVar = new in.swiggy.android.nux.loginsignup.g(bVar, new LoginActivityV2$createViewModel$1(0, this, LoginActivityV2.class, "launchTamperActivity", "launchTamperActivity()V", 0), new LoginActivityV2$createViewModel$2(0, this, LoginActivityV2.class, "startTnsWorker", "startTnsWorker()V", 0));
            this.A = gVar;
            dagger.b bVar2 = this.C;
            if (bVar2 == null) {
                Intrinsics.l("loginActivityViewModelMembersInjector");
                throw null;
            }
            bVar2.injectMembers(gVar);
        }
        in.swiggy.android.nux.loginsignup.g gVar2 = this.A;
        gVar2.getClass();
        return gVar2;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.nux.g.activity_login_v2;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        return Transition.DEFAULT;
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "login";
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return in.swiggy.android.constants.h.a("LoginActivityV2");
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        List<Fragment> fragments;
        super.onActivityResult(i2, i3, intent);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(in.swiggy.android.nux.f.nav_host_fragment);
        if (fragmentFindFragmentById instanceof NavHostFragment) {
            NavHostFragment navHostFragment = (NavHostFragment) fragmentFindFragmentById;
            FragmentManager childFragmentManager = navHostFragment.getChildFragmentManager();
            if (((childFragmentManager == null || (fragments = childFragmentManager.getFragments()) == null) ? 0 : fragments.size()) > 0) {
                Fragment fragment = navHostFragment.getChildFragmentManager().getFragments().get(0);
                if (fragment instanceof GiftRevealFragment) {
                    ((GiftRevealFragment) fragment).onActivityResult(i2, i3, intent);
                }
            }
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        List<Fragment> fragments;
        Fragment fragment;
        super.onBackPressed();
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(in.swiggy.android.nux.f.nav_host_fragment);
        FragmentManager childFragmentManager = fragmentFindFragmentById != null ? fragmentFindFragmentById.getChildFragmentManager() : null;
        if (childFragmentManager != null) {
            try {
                int backStackEntryCount = childFragmentManager.getBackStackEntryCount();
                Integer numValueOf = Integer.valueOf(backStackEntryCount);
                if (backStackEntryCount != 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    in.swiggy.android.eventMigration.b bVar = this.E;
                    if (bVar == null) {
                        Intrinsics.l("eventPauseResumeUseCase");
                        throw null;
                    }
                    bVar.a(false);
                }
            } catch (Exception e2) {
                w.l("LoginActivityV2", e2);
            }
        }
        if (childFragmentManager == null || (fragments = childFragmentManager.getFragments()) == null || (fragment = (Fragment) CollectionsKt.firstOrNull(fragments)) == null) {
            finish();
        } else if (fragment instanceof GiftIntrigueFragment) {
            finish();
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i2;
        Object applicationContext = getApplicationContext();
        if ((applicationContext instanceof n ? (n) applicationContext : null) == null) {
            i2 = 0;
        } else {
            AppType appType = AppType.Swiggy;
            if (com.bumptech.glide.d.c0(appType)) {
                i2 = q.Theme_Swiggy_Instamart_Light;
            } else {
                i2 = com.bumptech.glide.d.h0(appType) ? q.Theme_Swiggy_Storefront_Toing : x.StorefrontLightActivityTheme;
            }
        }
        setTheme(i2);
        super.onCreate(bundle);
        u.b(this);
        z zVar = this.f57526l;
        zVar.getClass();
        in.swiggy.android.differentialapps.b bVar = this.F;
        if (bVar == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        if (bVar == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        IFeatureFlags iFeatureFlags = this.I;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("facebook_ddl_enabled");
        if (value == null) {
            value = "true";
        }
        if (com.facebook.appevents.j.O(value, false)) {
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new LoginActivityV2$addMetaDdlDeeplink$1(this, null), 2);
        }
        Intent intent = getIntent();
        intent.getClass();
        onNewIntent(intent);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:61:0x010d  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String string;
        String string2;
        dagger.a aVar;
        int i2;
        String string3;
        intent.getClass();
        super.onNewIntent(intent);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.getBoolean("launchNuxLocationSetup", false);
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 != null) {
            extras2.getBoolean("showSignupGiftJourney", false);
        }
        Bundle extras3 = intent.getExtras();
        this.B = extras3 != null ? extras3.getBoolean("showGiftReveal", false) : false;
        Bundle extras4 = intent.getExtras();
        if (extras4 != null) {
            extras4.getBoolean("login_flow", false);
        }
        Bundle extras5 = intent.getExtras();
        String str = "";
        if (extras5 == null || (string = extras5.getString("deferred_deeplink", "")) == null) {
            string = "";
        }
        if (string.length() != 0) {
            io.reactivex.processors.a aVar2 = this.H;
            if (aVar2 == null) {
                Intrinsics.l("deeplinkProcessor");
                throw null;
            }
            aVar2.t(new in.swiggy.android.apputils.deeplink.a(string, DeeplinkSource.DEEPLINK_ACTIVITY));
        }
        if (this.F == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(in.swiggy.android.nux.f.nav_host_fragment);
        fragmentFindFragmentById.getClass();
        e0 e0VarT1 = ((NavHostFragment) fragmentFindFragmentById).t1();
        c0 c0VarB = ((f0) e0VarT1.f11086h.getF87262a()).b(in.swiggy.android.nux.h.login_nav_graph);
        Intent intent2 = getIntent();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g(new Pair("skip_login_visibility", Boolean.valueOf(intent2 != null ? intent2.getBooleanExtra("skip_login_visibility", true) : true)));
        Bundle extras6 = getIntent().getExtras();
        if (extras6 == null || (string2 = extras6.getString("referral_code")) == null) {
            string2 = "";
        }
        Bundle extras7 = getIntent().getExtras();
        if (extras7 != null && (string3 = extras7.getString(FirebaseAnalytics.Param.CAMPAIGN_ID)) != null) {
            str = string3;
        }
        if (string2.length() > 0 && str.length() > 0) {
            in.swiggy.android.repositories.interfaces.a aVar3 = this.D;
            if (aVar3 == null) {
                Intrinsics.l("iUser");
                throw null;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.f) aVar3).T()) {
                i2 = in.swiggy.android.nux.f.giftRevealFragment;
            } else if (this.B) {
                i2 = in.swiggy.android.nux.f.giftRevealFragment;
            } else {
                aVar = this.J;
                if (aVar != null) {
                    Intrinsics.l("sharedLoginDataManager");
                    throw null;
                }
                ((in.swiggy.android.logincommon.sharedLogin.a) aVar.get()).getClass();
                i2 = in.swiggy.android.nux.f.phoneNumberFragmentV3;
            }
        } else if (this.B) {
            i2 = in.swiggy.android.nux.f.giftRevealFragment;
        } else {
            aVar = this.J;
            if (aVar != null) {
                Intrinsics.l("sharedLoginDataManager");
                throw null;
            }
            ((in.swiggy.android.logincommon.sharedLogin.a) aVar.get()).getClass();
            i2 = in.swiggy.android.nux.f.phoneNumberFragmentV3;
        }
        c0VarB.f10950g.h(i2);
        e0VarT1.b.s(c0VarB, bundleG);
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        dagger.a aVar = this.K;
        if (aVar == null) {
            Intrinsics.l("appIconController");
            throw null;
        }
        ((in.swiggy.android.feature.dynamicAppIcon.d) aVar.get()).f48636l = true;
        u1 u1Var = this.N;
        if (u1Var != null) {
            u1Var.e(null);
        }
        in.swiggy.android.nux.utils.c cVar = this.L;
        if (cVar == null) {
            Intrinsics.l("thirdPartySDKUtils");
            throw null;
        }
        if (((Boolean) cVar.f61020e.getF87262a()).booleanValue()) {
            this.N = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), kotlinx.coroutines.scheduling.d.f88225a, null, new AnonymousClass1(null), 2);
        }
    }
}
