package in.swiggy.android.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.l;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.bottombar.d;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.rating.b;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.p004dynamicwidget.i;
import in.swiggy.android.mvvm.home.f1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.f;
import in.swiggy.android.tejas.oldapi.c;
import in.swiggy.android.track.activities.TrackOrderActivity;
import java.util.Optional;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.web.a f60181a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f60182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.address.dormantNudges.a f60183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f60184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f60185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f60186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.overlay.handler.b f60188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f60189j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f60190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c0 f60191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60192m;
    public final in.swiggy.android.commoninterfaces.a n;
    public dagger.a o;
    public io.reactivex.processors.a p;

    public a(in.swiggy.android.feature.web.a aVar, com.moengage.core.internal.repository.e eVar, b bVar, e eVar2, d dVar, in.swiggy.android.discovery.shortcuts.a aVar2, in.swiggy.android.feature.address.dormantNudges.a aVar3, k kVar, in.swiggy.android.analytics.interfaces.a aVar4, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.overlay.handler.b bVar3, IFeatureFlags iFeatureFlags, in.swiggy.android.differentialapps.b bVar4, e eVar3, in.swiggy.android.repositories.interfaces.b bVar5, c0 c0Var, in.swiggy.android.commons.utils.a aVar5, in.swiggy.android.commoninterfaces.a aVar6) {
        aVar.getClass();
        eVar2.getClass();
        dVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        kVar.getClass();
        aVar4.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        bVar3.getClass();
        iFeatureFlags.getClass();
        bVar4.getClass();
        eVar3.getClass();
        bVar5.getClass();
        c0Var.getClass();
        aVar5.getClass();
        aVar6.getClass();
        this.f60181a = aVar;
        this.b = bVar;
        this.f60182c = eVar2;
        this.f60183d = aVar3;
        this.f60184e = kVar;
        this.f60185f = aVar4;
        this.f60186g = sharedPreferences;
        this.f60187h = bVar2;
        this.f60188i = bVar3;
        this.f60189j = iFeatureFlags;
        this.f60190k = bVar4;
        this.f60191l = c0Var;
        this.f60192m = aVar5;
        this.n = aVar6;
    }

    public static i c(f fVar) {
        CardType cardTypeJ = fVar.getCardType();
        BannerType bannerTypeG = fVar.getBannerType();
        String strW = fVar.getUrl();
        boolean zK = fVar.getDismissible();
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPositionT = fVar.getPosition();
        float fB = fVar.getAspectRatio();
        float fO = fVar.getHorizontalMargin();
        String strC = m.t().c(fVar);
        strC.getClass();
        return new i(cardTypeJ, bannerTypeG, strW, zK, popUpWidgetCrossButtonPositionT, fB, fO, strC, fVar.getCta(), Integer.valueOf(fVar.getAutoCloseTime()), fVar.getAutoDismiss(), fVar.getBackgroundTransparency(), fVar.getEntityId(), fVar.getEntityType(), fVar.getPage(), fVar.getFrequencyCapping(), fVar.getServerTimeStamp(), fVar.getBusinessLine(), fVar.getCardTransparency(), fVar.getLottieStyle(), null, null, fVar.getPopUpPeriodicFrequencyCap(), false, false, null, null, null, null, null, null, null, null, -5242880, 1);
    }

    public static void g(a aVar, Activity activity, String str, String str2, String str3) {
        aVar.getClass();
        activity.getClass();
        Context applicationContext = activity.getApplicationContext();
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication == null) {
            return;
        }
        Optional optionalA = ((in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()).a();
        Optional optional = optionalA.isPresent() ? optionalA : null;
        if (optional == null || ((in.swiggy.android.commonapp.navigator.f) optional.get()) == null) {
            return;
        }
        in.swiggy.android.commonapp.navigator.f.a(activity, str, str2);
    }

    public final void a(Activity activity, f fVar) {
        String name;
        activity.getClass();
        fVar.getClass();
        try {
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity != null) {
                in.swiggy.android.commonapp.navigator.d dVar = DynamicWidgetFragment.L2;
                i iVarC = c(fVar);
                dVar.getClass();
                DynamicWidgetFragment dynamicWidgetFragmentZ = in.swiggy.android.commonapp.navigator.d.z(iVarC);
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                String strR = fVar.getPage();
                strR.getClass();
                in.swiggy.android.dodineoutwidgets.di.a.O(dynamicWidgetFragmentZ, supportFragmentManager, strR);
            }
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
    }

    public final void b(FragmentActivity fragmentActivity, boolean z) {
        fragmentActivity.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), in.swiggy.android.commons.utils.f.b().R0(), null, new NavigationImpl$askRating$1(fragmentActivity, this, z, null), 2);
    }

    public final void d(Activity activity, String str) {
        activity.getClass();
        str.getClass();
        if (j.O(this.f60189j.getValue("enable_track_convergence"), false)) {
            int i2 = TrackOrderActivity.N;
            in.swiggy.android.mxn.feature.floatingwidget.view.a.f(activity, str, null);
            return;
        }
        LynxData lynxData = new LynxData(l.o(this.f60181a.y, str), false, 0, null, null, null, false, androidx.compose.ui.unit.a.p("showInAppRating", "true"), 126, null);
        int requestCode = lynxData.getRequestCode();
        Intent intent = new Intent(activity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            activity.startActivity(intent, null);
        } else {
            activity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final void e(String str, AppCompatActivity appCompatActivity, boolean z) {
        str.getClass();
        appCompatActivity.getClass();
        this.f60182c.a(appCompatActivity, str);
        if (z) {
            appCompatActivity.finish();
        }
    }

    public final void f(AppCompatActivity appCompatActivity, Address address, String str, String str2, Function2 function2, boolean z, BusinessLine businessLine) {
        address.getClass();
        businessLine.getClass();
        Fragment fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("DirectionsToReachBottomDialogFragment");
        if ((fragmentFindFragmentByTag instanceof DirectionsToReachBottomDialogFragment ? (DirectionsToReachBottomDialogFragment) fragmentFindFragmentByTag : null) == null && j.C(Boolean.valueOf(appCompatActivity.isFinishing())) && j.C(Boolean.valueOf(appCompatActivity.getSupportFragmentManager().isDestroyed()))) {
            in.swiggy.android.commonapp.navigator.d dVar = DirectionsToReachBottomDialogFragment.j2;
            OperationType operationType = OperationType.UPDATE_INSTRUCTIONS;
            dVar.getClass();
            DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragmentY = in.swiggy.android.commonapp.navigator.d.y(address, operationType, str2);
            directionsToReachBottomDialogFragmentY.e2 = function2;
            directionsToReachBottomDialogFragmentY.Z1 = z;
            directionsToReachBottomDialogFragmentY.d2 = str;
            Context applicationContext = appCompatActivity.getApplicationContext();
            applicationContext.getClass();
            ((w1) ((in.swiggy.android.mvvm.e) ((CommonAppApplication) applicationContext).k().get()).f57536a).a0(directionsToReachBottomDialogFragmentY);
            in.swiggy.android.dodineoutwidgets.di.a.M(directionsToReachBottomDialogFragmentY, appCompatActivity.getSupportFragmentManager(), "DirectionsToReachBottomDialogFragment", false);
        }
    }

    public final void h(Activity activity, String str, Boolean bool) {
        activity.getClass();
        str.getClass();
        LynxData lynxData = new LynxData(l.p(this.f60181a.p, str, "&fromOrderDetails=true", Intrinsics.e(bool, Boolean.TRUE) ? "&serviceLine=INSTAMART" : ""), false, 1992, null, null, null, false, null, 218, null);
        int requestCode = lynxData.getRequestCode();
        Intent intent = new Intent(activity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            activity.startActivity(intent, null);
        } else {
            activity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final void i(FragmentActivity fragmentActivity) {
        FragmentActivity activity;
        HomeActivity homeActivity = fragmentActivity instanceof HomeActivity ? (HomeActivity) fragmentActivity : null;
        if (homeActivity != null) {
            homeActivity.F1();
        }
        CollectionActivity collectionActivity = fragmentActivity instanceof CollectionActivity ? (CollectionActivity) fragmentActivity : null;
        if (collectionActivity != null) {
            LifecycleOwner lifecycleOwnerT0 = collectionActivity.T0();
            in.swiggy.android.discovery.interfaces.a aVar = lifecycleOwnerT0 instanceof in.swiggy.android.discovery.interfaces.a ? (in.swiggy.android.discovery.interfaces.a) lifecycleOwnerT0 : null;
            if (aVar == null || (activity = ((CollectionViewPagerFragment) aVar).getActivity()) == null) {
                return;
            }
            activity.finish();
        }
    }

    public final void j(AppCompatActivity appCompatActivity) {
        appCompatActivity.getClass();
        f1.f57570f = false;
        in.swiggy.android.feature.chatbubble.v2.manager.b bVar = in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a;
        if (in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m) {
            return;
        }
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m = false;
        if (in.swiggy.android.feature.chatbubble.v2.manager.b.f47910h) {
            in.swiggy.android.feature.chatbubble.v2.manager.b.c();
            return;
        }
        in.swiggy.android.tejas.apiServices.f fVar = ChatBubbleService.y;
        Context applicationContext = appCompatActivity.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.tejas.apiServices.f fVar2 = ChatBubbleService.y;
        if (fVar2 != null) {
            c cVar = new c(new com.airbnb.lottie.c(applicationContext), new in.swiggy.android.perfkit.perfprofiling.network.a(6));
            in.swiggy.android.perfkit.perfprofiling.network.a aVar = new in.swiggy.android.perfkit.perfprofiling.network.a(7);
            in.swiggy.android.accounts.viewmodel.i iVar = new in.swiggy.android.accounts.viewmodel.i(7);
            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.feature.chathead.models.b>> dVarC = fVar2.k() ? fVar2.f().c(in.swiggy.android.tejas.oldapi.models.help.b.OPEN) : null;
            if (!fVar2.k()) {
                dVarC = fVar2.f().c(in.swiggy.android.tejas.oldapi.models.help.b.OPEN).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
            }
            io.reactivex.d dVarJ = fVar2.j(dVarC);
            in.swiggy.android.networkutils.e eVarI = fVar2.i(cVar, aVar, iVar);
            dVarJ.a(eVarI);
            fVar2.b().b(eVarI);
        }
    }
}
