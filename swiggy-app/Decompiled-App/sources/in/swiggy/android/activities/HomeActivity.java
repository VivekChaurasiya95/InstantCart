package in.swiggy.android.activities;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.a1;
import androidx.core.view.k2;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.startup.AppInitializer;
import com.appsflyer.AppsFlyerConversionListener;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.util.Streams;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.activities.ForceUpdateActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.commonapp.databinding.a5;
import in.swiggy.android.commonapp.databinding.b3;
import in.swiggy.android.commonapp.databinding.d2;
import in.swiggy.android.commonapp.databinding.j2;
import in.swiggy.android.commonapp.databinding.n1;
import in.swiggy.android.commonapp.databinding.n5;
import in.swiggy.android.commonapp.databinding.o2;
import in.swiggy.android.commonapp.databinding.p2;
import in.swiggy.android.commonapp.databinding.r2;
import in.swiggy.android.commonapp.databinding.r6;
import in.swiggy.android.commonapp.databinding.s6;
import in.swiggy.android.commonapp.databinding.u5;
import in.swiggy.android.commonapp.databinding.y2;
import in.swiggy.android.commonapp.databinding.z2;
import in.swiggy.android.commonapp.databinding.z4;
import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import in.swiggy.android.discovery.services.y;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.appUpdate.AppUpdateFragment;
import in.swiggy.android.feature.fraudDetection.ClonedAppDetectFragment;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.mndutils.enums.L1BottomBarState;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.a0;
import in.swiggy.android.mvvm.home.b0;
import in.swiggy.android.mvvm.home.b1;
import in.swiggy.android.mvvm.home.c0;
import in.swiggy.android.mvvm.home.c1;
import in.swiggy.android.mvvm.home.e0;
import in.swiggy.android.mvvm.home.f0;
import in.swiggy.android.mvvm.home.g1;
import in.swiggy.android.mvvm.home.h0;
import in.swiggy.android.mvvm.home.h1;
import in.swiggy.android.mvvm.home.i0;
import in.swiggy.android.mvvm.home.i1;
import in.swiggy.android.mvvm.home.j0;
import in.swiggy.android.mvvm.home.k0;
import in.swiggy.android.mvvm.home.l0;
import in.swiggy.android.mvvm.home.m0;
import in.swiggy.android.mvvm.home.n0;
import in.swiggy.android.mvvm.home.o0;
import in.swiggy.android.mvvm.home.p0;
import in.swiggy.android.mvvm.home.q0;
import in.swiggy.android.mvvm.home.r;
import in.swiggy.android.mvvm.home.r0;
import in.swiggy.android.mvvm.home.s;
import in.swiggy.android.mvvm.home.s0;
import in.swiggy.android.mvvm.home.t0;
import in.swiggy.android.mvvm.home.u;
import in.swiggy.android.mvvm.home.u0;
import in.swiggy.android.mvvm.home.v0;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.mvvm.home.w0;
import in.swiggy.android.mvvm.home.x;
import in.swiggy.android.mvvm.home.y0;
import in.swiggy.android.mvvm.home.z;
import in.swiggy.android.mvvm.home.z0;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.perfmetrics.AppLaunchContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.android.splashold.fragment.SplashLocationFragment;
import in.swiggy.android.splashrevamped.SplashInstrumentationEvent;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PaymentPendingRequestPayload;
import in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PendingPaymentRequestParams;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.edm.model.RatingSource;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.network.responses.FeedbackOrder;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.snowfall.SnowfallView;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.ImAddressSelectorItem;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonType;
import in.swiggy.dls.componentkit.ratingbar.CustomRatingBar;
import in.swiggy.dls.componentkit.ratingbar.SwiggyRatingBar;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u00112\u00020\u00122\u00020\u00132\u00020\u00142\u00020\u00152\u00020\u00162\u00020\u00172\u00020\u00182\u00020\u00192\u00020\u001a2\u00020\u001b2\u00020\u001c2\u00020\u001d:\u0001 B\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lin/swiggy/android/activities/HomeActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/mvvm/home/viewmodel/w;", "Lin/swiggy/android/commonapp/databinding/f;", "Lin/swiggy/android/commoninterfaces/g;", "Lin/swiggy/android/feature/homevideopopup/b;", "Lin/swiggy/android/fragmentservices/impl/d;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/permissions/c;", "Lin/swiggy/android/mndutils/interfaces/u;", "Lin/swiggy/android/bottombar/interfaces/a;", "", "Lin/swiggy/android/swiggylynx/interfaces/a;", "Lin/swiggy/android/commonsFeature/b;", "Lin/swiggy/android/tejas/network/c;", "Lin/swiggy/android/commonsui/bindingadapters/interfaces/a;", "Lin/swiggy/dls/componentkit/b;", "Lin/swiggy/android/commoninterfaces/b;", "Lin/swiggy/android/feature/address/smartNudges/a;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/deeplink/interfaces/c;", "Lin/swiggy/android/feature/address/dormantNudges/f;", "Lin/swiggy/android/reels/interfaces/c;", "Lin/swiggy/android/reels/interfaces/a;", "Lin/swiggy/android/apputils/interfaces/e;", "Lin/swiggy/android/feature/appUpdate/interfaces/a;", "Lin/swiggy/android/discovery/interfaces/h;", "Lin/swiggy/android/commoninterfaces/c;", "Lin/swiggy/android/commonapp_kit/interfaces/b;", "Lin/swiggy/android/splashcommon/interfaces/b;", "Lin/swiggy/android/deeplink/interfaces/e;", "<init>", "()V", "kotlin/jvm/internal/m", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HomeActivity extends BaseMvvmActivity<in.swiggy.android.mvvm.home.viewmodel.w, in.swiggy.android.commonapp.databinding.f> implements in.swiggy.android.commoninterfaces.g, in.swiggy.android.feature.homevideopopup.b, in.swiggy.android.fragmentservices.impl.d, in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.c, in.swiggy.android.mndutils.interfaces.u, in.swiggy.android.bottombar.interfaces.a, in.swiggy.android.swiggylynx.interfaces.a, in.swiggy.android.commonsFeature.b, in.swiggy.android.tejas.network.c, in.swiggy.android.commonsui.bindingadapters.interfaces.a, in.swiggy.dls.componentkit.b, in.swiggy.android.commoninterfaces.b, in.swiggy.android.feature.address.smartNudges.a, in.swiggy.android.deeplink.interfaces.f, in.swiggy.android.deeplink.interfaces.c, in.swiggy.android.feature.address.dormantNudges.f, in.swiggy.android.reels.interfaces.c, in.swiggy.android.reels.interfaces.a, in.swiggy.android.apputils.interfaces.e, in.swiggy.android.feature.appUpdate.interfaces.a, in.swiggy.android.discovery.interfaces.h, in.swiggy.android.commoninterfaces.c, in.swiggy.android.commonapp_kit.interfaces.b, in.swiggy.android.splashcommon.interfaces.b, in.swiggy.android.deeplink.interfaces.e {
    public static final /* synthetic */ int r2 = 0;
    public boolean A;
    public dagger.a A0;
    public dagger.a A1;
    public dagger.a B;
    public dagger.a C;
    public dagger.a C0;
    public dagger.a C1;
    public in.swiggy.android.feature.dineout.loyalty.e D;
    public dagger.a E;
    public dagger.a F;
    public in.swiggy.android.commoninterfaces.d G;
    public SharedPreferences H;
    public in.swiggy.android.commonsui.rv.b I;
    public dagger.a J;
    public dagger.a K;
    public dagger.a L;
    public dagger.a M;
    public dagger.a N;
    public dagger.a O;
    public dagger.a P;
    public dagger.a Q;
    public dagger.a R;
    public dagger.a S;
    public dagger.a T;
    public final Lazy T1;
    public com.moengage.core.internal.repository.e U;
    public final Lazy U1;
    public dagger.a V;
    public u1 V1;
    public in.swiggy.android.mxn.launch.a W;
    public final Lazy W1;
    public dagger.a X;
    public dagger.a X1;
    public dagger.a Y;
    public dagger.a Y1;
    public dagger.a Z;
    public in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.d Z1;
    public u1 a2;
    public com.google.android.play.core.integrity.d b2;
    public SharedPreferences c0;
    public dagger.a c1;
    public boolean c2;
    public String d2;
    public dagger.a e1;
    public in.swiggy.android.feature.bottombar.f e2;
    public boolean f2;
    public dagger.a g1;
    public SwiggyRatingBar g2;
    public CustomRatingBar h2;
    public boolean i2;
    public final Lazy j2;
    public final Lazy k2;
    public final Lazy l2;
    public final CoroutineContext m2;
    public final CoroutineContext n2;
    public boolean o2;
    public in.swiggy.android.mvvm.services.k p0;
    public dagger.a p1;
    public boolean p2;
    public final HomeActivity q2;
    public in.swiggy.android.feature.dineout.loyalty.g v;
    public boolean w;
    public final in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.e x;
    public dagger.a x1;
    public in.swiggy.android.activityservices.impl.quickOverlayAnimation.f y;
    public dagger.a y1;
    public d0 z;

    /* JADX INFO: renamed from: in.swiggy.android.activities.HomeActivity$onNewIntent$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$onNewIntent$1", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {
        public final /* synthetic */ Intent b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Intent intent, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return HomeActivity.this.new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Uri uri;
            Set<String> queryParameterNames;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            HomeActivity homeActivity = HomeActivity.this;
            Intent intent = this.b;
            int i2 = HomeActivity.r2;
            try {
                String action = intent.getAction();
                String dataString = intent.getDataString();
                if ("android.intent.action.VIEW".equals(action) && dataString != null && (queryParameterNames = (uri = Uri.parse(dataString)).getQueryParameterNames()) != null && queryParameterNames.contains(PaymentConstants.CLIENT_ID) && queryParameterNames.contains("seller_id")) {
                    String str = "https://t.o-s.io/aclick?device_id=" + ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) homeActivity.z1().get())).J() + "&" + uri.getQuery();
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(homeActivity.v1());
                    kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                    kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivity$hitAppsFlyerPixel$1(homeActivity, str, null), 2);
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("HomeActivity", e2);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.activities.HomeActivity$onNewIntent$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$onNewIntent$2", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.seo.a f29781c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(in.swiggy.android.seo.a aVar, String str, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = str;
            this.f29781c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            String str = this.b;
            return HomeActivity.this.new AnonymousClass2(this.f29781c, str, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            HomeActivity homeActivity = HomeActivity.this;
            dagger.a aVar = homeActivity.L;
            if (aVar == null) {
                Intrinsics.l("analyticsFeatureGate");
                throw null;
            }
            in.swiggy.android.dependencyconfig.a aVar2 = (in.swiggy.android.dependencyconfig.a) aVar.get();
            in.swiggy.android.commons.utils.a aVar3 = (in.swiggy.android.commons.utils.a) homeActivity.f1().get();
            dagger.a aVar4 = homeActivity.P;
            if (aVar4 == null) {
                Intrinsics.l("appsFlyerConversionListener");
                throw null;
            }
            AppsFlyerConversionListener appsFlyerConversionListener = (AppsFlyerConversionListener) aVar4.get();
            try {
                if (aVar2.b()) {
                    in.swiggy.android.analytics.appsflyer.n.a(homeActivity, aVar2, ((in.swiggy.android.dependencyconfig.d) aVar3).f(), appsFlyerConversionListener).sendPushNotificationData(homeActivity);
                }
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l("n", th);
            }
            if (((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) homeActivity.z1().get())).T()) {
                Context applicationContext = homeActivity.getApplicationContext();
                applicationContext.getClass();
                new in.swiggy.android.nux.databinding.a0((Application) applicationContext).a0(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) homeActivity.z1().get())).t(), ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) homeActivity.z1().get())).T());
            }
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(homeActivity), homeActivity.m2, null, new HomeActivity$initGtm$1(homeActivity, this.f29781c, this.b, null), 2);
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.activities.HomeActivity$onStart$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$onStart$3", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/apputils/appUpdate/d;", LoggingConstants.THREE_DS_EVENT, "", "<anonymous>", "(Lin/swiggy/android/apputils/appUpdate/d;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<in.swiggy.android.apputils.appUpdate.d, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f29782a;

        public AnonymousClass3(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass3 anonymousClass3 = HomeActivity.this.new AnonymousClass3(dVar);
            anonymousClass3.f29782a = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((in.swiggy.android.apputils.appUpdate.d) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.android.apputils.appUpdate.d dVar = (in.swiggy.android.apputils.appUpdate.d) this.f29782a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            if (dVar instanceof in.swiggy.android.apputils.appUpdate.a) {
                HomeActivity homeActivity = HomeActivity.this;
                int iA = ((in.swiggy.android.apputils.appUpdate.a) dVar).a().a();
                if (iA == 2 || iA == 4) {
                    homeActivity.v1().q = false;
                    homeActivity.v1().Z5(8);
                } else if (iA == 11) {
                    homeActivity.K1();
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.activities.HomeActivity$onStart$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.HomeActivity$onStart$4", f = "HomeActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/apputils/appUpdate/d;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f29783a;

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (kotlin.coroutines.d) obj3);
            anonymousClass4.f29783a = (Throwable) obj2;
            return anonymousClass4.invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = this.f29783a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.commons.utils.w.l("HomeActivity", th);
            return Unit.f87273a;
        }
    }

    public HomeActivity() {
        super(in.swiggy.android.commonapp.i.activity_home, kotlin.jvm.internal.q.a(in.swiggy.android.mvvm.home.viewmodel.w.class));
        this.x = new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.permissions.e(this);
        this.T1 = LazyKt.lazy(new o(this, 4));
        this.U1 = LazyKt.lazy(new o(this, 5));
        this.W1 = LazyKt.lazy(new o(this, 6));
        this.i2 = true;
        this.j2 = LazyKt.lazy(new o(this, 7));
        this.k2 = LazyKt.lazy(new o(this, 8));
        this.l2 = LazyKt.lazy(new o(this, 9));
        androidx.compose.ui.text.font.n nVar = new androidx.compose.ui.text.font.n(kotlinx.coroutines.a0.f87708a, 1);
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        this.m2 = kotlinx.coroutines.scheduling.d.f88225a.plus(nVar);
        this.n2 = kotlinx.coroutines.internal.m.f88127a.f87714d.plus(nVar);
        this.o2 = true;
        this.p2 = true;
        this.q2 = this;
    }

    public static final void U0(HomeActivity homeActivity, in.swiggy.android.seo.a aVar) {
        Object obj = homeActivity.y1().get();
        obj.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj;
        in.swiggy.android.analytics.gtm.c cVarN = aVar2.n(aVar.f64247g, aVar.f64246f, aVar.f64242a, aVar.b, aVar.f64243c, aVar.f64244d, aVar.f64245e);
        cVarN.getClass();
        aVar2.e(cVarN);
    }

    public static void U1(a5 a5Var, boolean z, boolean z2, BottomBarItemThemeConfig bottomBarItemThemeConfig) {
        AddressSelectorItem addressSelectorItem;
        AddressSelectorItem addressSelectorItem2;
        if (a5Var != null) {
            a5Var.j();
        }
        if (z2) {
            if (a5Var != null) {
                androidx.databinding.z zVar = (androidx.databinding.z) a5Var.E.b;
                b3 b3Var = zVar instanceof b3 ? (b3) zVar : null;
                if (b3Var == null || (addressSelectorItem2 = b3Var.w) == null) {
                    return;
                }
                addressSelectorItem2.w(bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getSelectedTextColor() : null, bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getUnselectedTextColor() : null, z);
                return;
            }
            return;
        }
        if (a5Var != null) {
            androidx.databinding.z zVar2 = (androidx.databinding.z) a5Var.E.b;
            b3 b3Var2 = zVar2 instanceof b3 ? (b3) zVar2 : null;
            if (b3Var2 == null || (addressSelectorItem = b3Var2.w) == null) {
                return;
            }
            BaseAddressSelectorItem.x(addressSelectorItem, z, null, 6);
        }
    }

    public static void V1(a5 a5Var, boolean z, boolean z2, BottomBarItemThemeConfig bottomBarItemThemeConfig) {
        AddressSelectorItem addressSelectorItem;
        AddressSelectorItem addressSelectorItem2;
        if (a5Var != null) {
            a5Var.j();
        }
        if (z2) {
            if (a5Var != null) {
                androidx.databinding.z zVar = (androidx.databinding.z) a5Var.A.b;
                b3 b3Var = zVar instanceof b3 ? (b3) zVar : null;
                if (b3Var == null || (addressSelectorItem2 = b3Var.w) == null) {
                    return;
                }
                addressSelectorItem2.w(bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getSelectedTextColor() : null, bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getUnselectedTextColor() : null, z);
                return;
            }
            return;
        }
        if (a5Var != null) {
            androidx.databinding.z zVar2 = (androidx.databinding.z) a5Var.A.b;
            b3 b3Var2 = zVar2 instanceof b3 ? (b3) zVar2 : null;
            if (b3Var2 == null || (addressSelectorItem = b3Var2.w) == null) {
                return;
            }
            BaseAddressSelectorItem.x(addressSelectorItem, z, null, 6);
        }
    }

    public static b3 s1(a5 a5Var) {
        androidx.databinding.z zVar = (androidx.databinding.z) a5Var.z.b;
        if (zVar instanceof b3) {
            return (b3) zVar;
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.network.c
    public final boolean A() {
        return false;
    }

    public final dagger.a A1() {
        dagger.a aVar = this.S;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    @Override // in.swiggy.android.apputils.interfaces.e
    public final void B(String str) {
        LifecycleOwner lifecycleOwnerV = ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get())).v();
        in.swiggy.android.apputils.interfaces.e eVar = lifecycleOwnerV instanceof in.swiggy.android.apputils.interfaces.e ? (in.swiggy.android.apputils.interfaces.e) lifecycleOwnerV : null;
        if (eVar != null) {
            eVar.B(str);
        }
    }

    public final dagger.a B1() {
        dagger.a aVar = this.Q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("placeOrderUtility");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k C1() {
        in.swiggy.android.mvvm.services.k kVar = this.p0;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.commonsui.interfaces.a
    public final in.swiggy.android.commonsui.rv.c D() {
        dagger.a aVar = this.e1;
        if (aVar != null) {
            return (in.swiggy.android.commonsui.rv.c) aVar.get();
        }
        Intrinsics.l("customRecyclerViewPoolHandler");
        throw null;
    }

    public final SharedPreferences D1() {
        SharedPreferences sharedPreferences = this.c0;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [in.swiggy.android.activities.w] */
    /* JADX WARN: Type inference failed for: r10v6, types: [in.swiggy.android.activities.z] */
    /* JADX WARN: Type inference failed for: r12v3, types: [in.swiggy.android.activities.w] */
    /* JADX WARN: Type inference failed for: r15v4, types: [in.swiggy.android.activities.w] */
    /* JADX WARN: Type inference failed for: r4v2, types: [in.swiggy.android.activities.w] */
    public final void E1(ComposeView composeView) {
        if (composeView == null) {
            return;
        }
        final in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4 = v1().T4();
        final int i2 = 1;
        final g gVar = new g(composeView, i2);
        final x xVar = new x(c0VarT4, this);
        kotlinx.coroutines.flow.e0 e0Var = v1().Q4().f48923g;
        kotlinx.coroutines.flow.e0 e0Var2 = c0VarT4.E;
        kotlinx.coroutines.flow.e0 e0Var3 = c0VarT4.G;
        boolean zI = c0VarT4.d4().i();
        ObservableField observableField = c0VarT4.S3().z;
        in.swiggy.android.header_widget.analytics.b bVar = (in.swiggy.android.header_widget.analytics.b) c0VarT4.i2.getF87262a();
        int i3 = ((ObservableInt) c0VarT4.d2.getF87262a()).b;
        HomeActivity$initComposeHeaderView$1 homeActivity$initComposeHeaderView$1 = new HomeActivity$initComposeHeaderView$1(v1().Q4());
        HomeActivity$initComposeHeaderView$2 homeActivity$initComposeHeaderView$2 = new HomeActivity$initComposeHeaderView$2(c0VarT4);
        kotlinx.coroutines.flow.q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
        final int i4 = 0;
        boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) N0().get()).getValue("wp_global_pmm_defer_compose_enabled"), com.facebook.appevents.j.O("true", false));
        Function0 function0 = new Function0() { // from class: in.swiggy.android.activities.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                g gVar2 = gVar;
                x xVar2 = xVar;
                switch (i5) {
                    case 0:
                        int i6 = HomeActivity.r2;
                        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) xVar2.invoke();
                        if (iVar != null) {
                            iVar.b();
                        }
                        gVar2.invoke();
                        break;
                    default:
                        int i7 = HomeActivity.r2;
                        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) xVar2.invoke();
                        if (iVar2 != null) {
                            iVar2.q();
                        }
                        gVar2.invoke();
                        break;
                }
                return Unit.f87273a;
            }
        };
        x xVar2 = new x(this, gVar);
        Function0 function1 = new Function0() { // from class: in.swiggy.android.activities.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                g gVar2 = gVar;
                x xVar3 = xVar;
                switch (i5) {
                    case 0:
                        int i6 = HomeActivity.r2;
                        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) xVar3.invoke();
                        if (iVar != null) {
                            iVar.b();
                        }
                        gVar2.invoke();
                        break;
                    default:
                        int i7 = HomeActivity.r2;
                        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) xVar3.invoke();
                        if (iVar2 != null) {
                            iVar2.q();
                        }
                        gVar2.invoke();
                        break;
                }
                return Unit.f87273a;
            }
        };
        ?? r10 = new Function0() { // from class: in.swiggy.android.activities.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.tejas.feature.header.model.e eVarE;
                int i5 = i4;
                in.swiggy.android.mvvm.home.viewmodel.c0 c0Var = c0VarT4;
                switch (i5) {
                    case 0:
                        int i6 = HomeActivity.r2;
                        Object value = c0Var.f57827k.f48923g.f87960a.getValue();
                        String strA = null;
                        in.swiggy.android.commonapp_kit.feature.header.e eVar = value instanceof in.swiggy.android.commonapp_kit.feature.header.e ? (in.swiggy.android.commonapp_kit.feature.header.e) value : null;
                        if (eVar != null && (eVarE = eVar.f31841a.e()) != null) {
                            strA = eVarE.a();
                        }
                        c0Var.N.f(strA);
                        break;
                    default:
                        int i7 = HomeActivity.r2;
                        c0Var.f57827k.getClass();
                        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                        in.swiggy.android.discovery.pageviewmodels.n.f42266d = false;
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i5 = 3;
        Function1 function2 = new Function1() { // from class: in.swiggy.android.activities.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                in.swiggy.android.mvvm.home.viewmodel.c0 c0Var = c0VarT4;
                switch (i6) {
                    case 0:
                        int i7 = HomeActivity.r2;
                        c0Var.O.f((String) obj);
                        break;
                    case 1:
                        float fFloatValue = ((Float) obj).floatValue();
                        int i8 = HomeActivity.r2;
                        c0Var.P.f(fFloatValue);
                        break;
                    case 2:
                        int iIntValue = ((Integer) obj).intValue();
                        int i9 = HomeActivity.r2;
                        c0Var.Q.f(iIntValue);
                        break;
                    case 3:
                        CollapseReason collapseReason = (CollapseReason) obj;
                        int i10 = HomeActivity.r2;
                        collapseReason.getClass();
                        c0Var.N.f(null);
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = (BottomBarItemThemeConfig) c0Var.S3().z.b;
                        ObservableField observableField2 = c0Var.J;
                        String backgroundOverlayColor = bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getBackgroundOverlayColor() : null;
                        Integer numValueOf = c0Var.T3() == BusinessLine.Dineout ? Integer.valueOf(c0Var.d4().b()) : null;
                        if (numValueOf != null) {
                            backgroundOverlayColor = in.swiggy.android.restaurantlistingpage.repeatitems.e.G(c0Var.Z3(), backgroundOverlayColor, numValueOf.intValue());
                        }
                        if (backgroundOverlayColor == null) {
                            backgroundOverlayColor = "#00000000";
                        }
                        observableField2.f(backgroundOverlayColor);
                        c0Var.S3().D.f(false);
                        in.swiggy.android.feature.header.e eVar = c0Var.f57827k;
                        eVar.getClass();
                        if (!eVar.b()) {
                            eVar.f48918a.f(collapseReason);
                        }
                        break;
                    default:
                        float fFloatValue2 = ((Float) obj).floatValue();
                        int i11 = HomeActivity.r2;
                        c0Var.M.f(fFloatValue2);
                        boolean z = fFloatValue2 > 0.5f;
                        if (z != c0Var.S3().D.b) {
                            c0Var.S3().D.f(z);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i6 = 4;
        ?? r12 = new Function1() { // from class: in.swiggy.android.activities.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = i6;
                in.swiggy.android.mvvm.home.viewmodel.c0 c0Var = c0VarT4;
                switch (i7) {
                    case 0:
                        int i8 = HomeActivity.r2;
                        c0Var.O.f((String) obj);
                        break;
                    case 1:
                        float fFloatValue = ((Float) obj).floatValue();
                        int i9 = HomeActivity.r2;
                        c0Var.P.f(fFloatValue);
                        break;
                    case 2:
                        int iIntValue = ((Integer) obj).intValue();
                        int i10 = HomeActivity.r2;
                        c0Var.Q.f(iIntValue);
                        break;
                    case 3:
                        CollapseReason collapseReason = (CollapseReason) obj;
                        int i11 = HomeActivity.r2;
                        collapseReason.getClass();
                        c0Var.N.f(null);
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = (BottomBarItemThemeConfig) c0Var.S3().z.b;
                        ObservableField observableField2 = c0Var.J;
                        String backgroundOverlayColor = bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getBackgroundOverlayColor() : null;
                        Integer numValueOf = c0Var.T3() == BusinessLine.Dineout ? Integer.valueOf(c0Var.d4().b()) : null;
                        if (numValueOf != null) {
                            backgroundOverlayColor = in.swiggy.android.restaurantlistingpage.repeatitems.e.G(c0Var.Z3(), backgroundOverlayColor, numValueOf.intValue());
                        }
                        if (backgroundOverlayColor == null) {
                            backgroundOverlayColor = "#00000000";
                        }
                        observableField2.f(backgroundOverlayColor);
                        c0Var.S3().D.f(false);
                        in.swiggy.android.feature.header.e eVar = c0Var.f57827k;
                        eVar.getClass();
                        if (!eVar.b()) {
                            eVar.f48918a.f(collapseReason);
                        }
                        break;
                    default:
                        float fFloatValue2 = ((Float) obj).floatValue();
                        int i12 = HomeActivity.r2;
                        c0Var.M.f(fFloatValue2);
                        boolean z = fFloatValue2 > 0.5f;
                        if (z != c0Var.S3().D.b) {
                            c0Var.S3().D.f(z);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
        Function1 function3 = new Function1() { // from class: in.swiggy.android.activities.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str = (String) obj;
                int i7 = HomeActivity.r2;
                str.getClass();
                ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) this.f29828a.u1().get())).P(str);
                gVar.invoke();
                return Unit.f87273a;
            }
        };
        Function0 function4 = new Function0() { // from class: in.swiggy.android.activities.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.tejas.feature.header.model.e eVarE;
                int i7 = i2;
                in.swiggy.android.mvvm.home.viewmodel.c0 c0Var = c0VarT4;
                switch (i7) {
                    case 0:
                        int i8 = HomeActivity.r2;
                        Object value = c0Var.f57827k.f48923g.f87960a.getValue();
                        String strA = null;
                        in.swiggy.android.commonapp_kit.feature.header.e eVar = value instanceof in.swiggy.android.commonapp_kit.feature.header.e ? (in.swiggy.android.commonapp_kit.feature.header.e) value : null;
                        if (eVar != null && (eVarE = eVar.f31841a.e()) != null) {
                            strA = eVarE.a();
                        }
                        c0Var.N.f(strA);
                        break;
                    default:
                        int i9 = HomeActivity.r2;
                        c0Var.f57827k.getClass();
                        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                        in.swiggy.android.discovery.pageviewmodels.n.f42266d = false;
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i7 = 0;
        final int i8 = 1;
        final int i9 = 2;
        in.swiggy.android.header_widget.f.f(composeView, e0Var, xVar, e0Var2, e0Var3, observableField, function0, xVar2, function1, homeActivity$initComposeHeaderView$1, r10, function2, r12, function3, function4, new Function1() { // from class: in.swiggy.android.activities.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = i7;
                in.swiggy.android.mvvm.home.viewmodel.c0 c0Var = c0VarT4;
                switch (i10) {
                    case 0:
                        int i11 = HomeActivity.r2;
                        c0Var.O.f((String) obj);
                        break;
                    case 1:
                        float fFloatValue = ((Float) obj).floatValue();
                        int i12 = HomeActivity.r2;
                        c0Var.P.f(fFloatValue);
                        break;
                    case 2:
                        int iIntValue = ((Integer) obj).intValue();
                        int i13 = HomeActivity.r2;
                        c0Var.Q.f(iIntValue);
                        break;
                    case 3:
                        CollapseReason collapseReason = (CollapseReason) obj;
                        int i14 = HomeActivity.r2;
                        collapseReason.getClass();
                        c0Var.N.f(null);
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = (BottomBarItemThemeConfig) c0Var.S3().z.b;
                        ObservableField observableField2 = c0Var.J;
                        String backgroundOverlayColor = bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getBackgroundOverlayColor() : null;
                        Integer numValueOf = c0Var.T3() == BusinessLine.Dineout ? Integer.valueOf(c0Var.d4().b()) : null;
                        if (numValueOf != null) {
                            backgroundOverlayColor = in.swiggy.android.restaurantlistingpage.repeatitems.e.G(c0Var.Z3(), backgroundOverlayColor, numValueOf.intValue());
                        }
                        if (backgroundOverlayColor == null) {
                            backgroundOverlayColor = "#00000000";
                        }
                        observableField2.f(backgroundOverlayColor);
                        c0Var.S3().D.f(false);
                        in.swiggy.android.feature.header.e eVar = c0Var.f57827k;
                        eVar.getClass();
                        if (!eVar.b()) {
                            eVar.f48918a.f(collapseReason);
                        }
                        break;
                    default:
                        float fFloatValue2 = ((Float) obj).floatValue();
                        int i15 = HomeActivity.r2;
                        c0Var.M.f(fFloatValue2);
                        boolean z = fFloatValue2 > 0.5f;
                        if (z != c0Var.S3().D.b) {
                            c0Var.S3().D.f(z);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1() { // from class: in.swiggy.android.activities.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = i8;
                in.swiggy.android.mvvm.home.viewmodel.c0 c0Var = c0VarT4;
                switch (i10) {
                    case 0:
                        int i11 = HomeActivity.r2;
                        c0Var.O.f((String) obj);
                        break;
                    case 1:
                        float fFloatValue = ((Float) obj).floatValue();
                        int i12 = HomeActivity.r2;
                        c0Var.P.f(fFloatValue);
                        break;
                    case 2:
                        int iIntValue = ((Integer) obj).intValue();
                        int i13 = HomeActivity.r2;
                        c0Var.Q.f(iIntValue);
                        break;
                    case 3:
                        CollapseReason collapseReason = (CollapseReason) obj;
                        int i14 = HomeActivity.r2;
                        collapseReason.getClass();
                        c0Var.N.f(null);
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = (BottomBarItemThemeConfig) c0Var.S3().z.b;
                        ObservableField observableField2 = c0Var.J;
                        String backgroundOverlayColor = bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getBackgroundOverlayColor() : null;
                        Integer numValueOf = c0Var.T3() == BusinessLine.Dineout ? Integer.valueOf(c0Var.d4().b()) : null;
                        if (numValueOf != null) {
                            backgroundOverlayColor = in.swiggy.android.restaurantlistingpage.repeatitems.e.G(c0Var.Z3(), backgroundOverlayColor, numValueOf.intValue());
                        }
                        if (backgroundOverlayColor == null) {
                            backgroundOverlayColor = "#00000000";
                        }
                        observableField2.f(backgroundOverlayColor);
                        c0Var.S3().D.f(false);
                        in.swiggy.android.feature.header.e eVar = c0Var.f57827k;
                        eVar.getClass();
                        if (!eVar.b()) {
                            eVar.f48918a.f(collapseReason);
                        }
                        break;
                    default:
                        float fFloatValue2 = ((Float) obj).floatValue();
                        int i15 = HomeActivity.r2;
                        c0Var.M.f(fFloatValue2);
                        boolean z = fFloatValue2 > 0.5f;
                        if (z != c0Var.S3().D.b) {
                            c0Var.S3().D.f(z);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1() { // from class: in.swiggy.android.activities.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = i9;
                in.swiggy.android.mvvm.home.viewmodel.c0 c0Var = c0VarT4;
                switch (i10) {
                    case 0:
                        int i11 = HomeActivity.r2;
                        c0Var.O.f((String) obj);
                        break;
                    case 1:
                        float fFloatValue = ((Float) obj).floatValue();
                        int i12 = HomeActivity.r2;
                        c0Var.P.f(fFloatValue);
                        break;
                    case 2:
                        int iIntValue = ((Integer) obj).intValue();
                        int i13 = HomeActivity.r2;
                        c0Var.Q.f(iIntValue);
                        break;
                    case 3:
                        CollapseReason collapseReason = (CollapseReason) obj;
                        int i14 = HomeActivity.r2;
                        collapseReason.getClass();
                        c0Var.N.f(null);
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = (BottomBarItemThemeConfig) c0Var.S3().z.b;
                        ObservableField observableField2 = c0Var.J;
                        String backgroundOverlayColor = bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getBackgroundOverlayColor() : null;
                        Integer numValueOf = c0Var.T3() == BusinessLine.Dineout ? Integer.valueOf(c0Var.d4().b()) : null;
                        if (numValueOf != null) {
                            backgroundOverlayColor = in.swiggy.android.restaurantlistingpage.repeatitems.e.G(c0Var.Z3(), backgroundOverlayColor, numValueOf.intValue());
                        }
                        if (backgroundOverlayColor == null) {
                            backgroundOverlayColor = "#00000000";
                        }
                        observableField2.f(backgroundOverlayColor);
                        c0Var.S3().D.f(false);
                        in.swiggy.android.feature.header.e eVar = c0Var.f57827k;
                        eVar.getClass();
                        if (!eVar.b()) {
                            eVar.f48918a.f(collapseReason);
                        }
                        break;
                    default:
                        float fFloatValue2 = ((Float) obj).floatValue();
                        int i15 = HomeActivity.r2;
                        c0Var.M.f(fFloatValue2);
                        boolean z = fFloatValue2 > 0.5f;
                        if (z != c0Var.S3().D.b) {
                            c0Var.S3().D.f(z);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, homeActivity$initComposeHeaderView$2, bVar, i3, zO, zI, 1048576);
    }

    @Override // in.swiggy.android.feature.address.smartNudges.a
    public final void F0() {
    }

    public final void F1() {
        in.swiggy.android.mndutils.interfaces.t tVar = (in.swiggy.android.mndutils.interfaces.t) u1().get();
        dagger.a aVar = this.Z;
        if (aVar == null) {
            Intrinsics.l("bottomBarHelper");
            throw null;
        }
        ((in.swiggy.android.mvvm.home.services.o) tVar).q0(null, ((in.swiggy.android.apputils.bottombar.d) aVar.get()).c());
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void G() {
    }

    public final void G1(int[] iArr, InitialSplashPage initialSplashPage) {
        iArr.getClass();
        initialSplashPage.getClass();
        LifecycleOwner lifecycleOwnerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("location-splash-screen");
        in.swiggy.android.splashrevamped.interfaces.a aVar = lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.splashrevamped.interfaces.a ? (in.swiggy.android.splashrevamped.interfaces.a) lifecycleOwnerFindFragmentByTag : null;
        if (aVar == null) {
            return;
        }
        ((in.swiggy.android.splashrevamped.viewmodel.a) ((SplashLocationFragmentRevamped) aVar).u1()).j4(iArr, initialSplashPage);
    }

    public final void H1(in.swiggy.koordinates.core.e eVar) {
        if (eVar != null) {
            in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = v1();
            wVarV1.getClass();
            if (in.swiggy.android.widgetlist.menufooter.di.a.s()) {
                return;
            }
            wVarV1.B5(eVar, SkeletonTrigger.LOCATION_CHANGE);
            if (com.facebook.appevents.j.O(wVarV1.L4().getValue("enable_launch_api_on_location_change"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                wVarV1.j4();
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void I(LocationHalfCardAction locationHalfCardAction) {
        locationHalfCardAction.getClass();
    }

    public final void I1(boolean z, InitialSplashPage initialSplashPage) {
        initialSplashPage.getClass();
        in.swiggy.android.swiggylynx.utils.f.F(this, (in.swiggy.android.commonapp.databinding.f) C0(), z, initialSplashPage);
    }

    @Override // in.swiggy.dls.componentkit.b
    public final in.swiggy.android.listingkit.rv.a J(int i2) {
        in.swiggy.android.listingkit.rv.a aVar = (in.swiggy.android.listingkit.rv.a) this.T1.getF87262a();
        if (aVar == null) {
            return null;
        }
        in.swiggy.android.commonsui.rv.c cVarD = D();
        return aVar.a(cVarD != null ? cVarD.d(i2) : null);
    }

    public final void J1(a5 a5Var) {
        if (a5Var == null) {
            return;
        }
        androidx.compose.runtime.internal.b bVar = a5Var.B;
        bVar.getClass();
        ComposeView composeView = (ComposeView) a5Var.f10142e.findViewById(in.swiggy.android.commonapp.h.global_pmm_header_compose_view);
        if (composeView != null) {
            E1(composeView);
        } else {
            bVar.o(new f(this, 1));
        }
    }

    @Override // in.swiggy.android.deeplink.interfaces.c
    public final boolean K(String str) {
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        LifecycleOwner lifecycleOwnerV = ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get())).v();
        in.swiggy.android.discovery.interfaces.j jVar = lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV : null;
        if (jVar == null || (bVarC1 = ((DiscoveryWrapperFragment) jVar).C1()) == null) {
            return false;
        }
        return bVarC1.a(str);
    }

    public final void K1() {
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) y1().get();
        k1();
        in.swiggy.android.analytics.gtm.c cVarT = aVar.t("ux4-home-page", "impression-in-app-restart-app", String.valueOf(1895), 9999);
        cVarT.getClass();
        ((in.swiggy.android.analytics.interfaces.a) y1().get()).a(cVarT);
        v1().q = true;
        v1().E3.f(false);
        v1().Z5(0);
        androidx.databinding.z zVar = (androidx.databinding.z) w1().C0.b;
        if (zVar instanceof in.swiggy.android.commonapp.databinding.k0) {
            in.swiggy.android.commonapp.databinding.k0 k0Var = (in.swiggy.android.commonapp.databinding.k0) zVar;
            k0Var.J(this);
            k0Var.N(225, v1());
            k0Var.N(22, v1().Y3);
            k0Var.x.setText(in.swiggy.android.commonapp.m.restart_btn_text);
            k0Var.x.setOnClickListener(new s(this, 0));
            DlsTextView dlsTextView = k0Var.B;
            k1();
            dlsTextView.setText("Version 4.122.0 (" + v1().d4 + ")");
            k0Var.C.setText(in.swiggy.android.commonapp.m.restart_title);
            k0Var.A.setImageResource(in.swiggy.android.commonapp.g.ic_app_restart_v2);
        }
    }

    public final void L1(boolean z, boolean z2) {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = v1();
        wVarV1.R4().a(new in.swiggy.android.mvvm.home.p0(z && wVarV1.w4().b().size() >= 2, z2));
        W0();
    }

    public final void M1(in.swiggy.android.mndutils.model.e eVar) {
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), this.n2, null, new HomeActivity$showFullScreenAnimation$1(this, eVar, null), 2);
    }

    public final void N1(final com.google.android.play.core.appupdate.a aVar, Boolean bool) {
        v1().q = Boolean.TRUE.equals(bool);
        v1().E3.f(true);
        v1().Z5(0);
        w1().C0.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.b0
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                int i2 = HomeActivity.r2;
                HomeActivity homeActivity = this.f29832a;
                androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().C0.b;
                if (zVar instanceof in.swiggy.android.commonapp.databinding.k0) {
                    in.swiggy.android.commonapp.databinding.k0 k0Var = (in.swiggy.android.commonapp.databinding.k0) zVar;
                    NormalButton normalButton = k0Var.x;
                    SwiggyImageView swiggyImageView = k0Var.A;
                    k0Var.J(homeActivity);
                    k0Var.N(225, homeActivity.v1());
                    ObservableInt observableInt = homeActivity.v1().Y3;
                    normalButton.setOnClickListener(new s(homeActivity, 1));
                    normalButton.setText(in.swiggy.android.commonapp.m.update_text);
                    com.google.android.play.core.appupdate.a aVar2 = aVar;
                    int i3 = aVar2 != null ? aVar2.f22614a : 0;
                    homeActivity.v1().d4 = i3;
                    k0Var.B.setText("Version " + i3);
                    k0Var.C.setText(in.swiggy.android.commonapp.m.update_title);
                    swiggyImageView.setImageResource(in.swiggy.android.commonapp.g.ic_in_app_update_icon_v2);
                    if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).m4().get())).a())) {
                        Resources.Theme theme = swiggyImageView.getContext().getTheme();
                        theme.getClass();
                        int iN = in.swiggy.android.feature.logout.a.N(theme, in.swiggy.android.dls.g.darkSpringGreen);
                        Drawable drawable = swiggyImageView.getDrawable();
                        if (drawable != null) {
                            drawable.setTintList(ColorStateList.valueOf(swiggyImageView.getContext().getColor(iN)));
                        }
                    }
                }
            }
        });
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final Transition O0() {
        return Transition.DEFAULT;
    }

    public final void O1() {
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) y1().get();
        k1();
        in.swiggy.android.analytics.gtm.c cVarT = aVar.t("ux4-home-page", "click-in-app-update-cta", String.valueOf(1895), 9999);
        cVarT.getClass();
        ((in.swiggy.android.analytics.interfaces.a) y1().get()).d(cVarT);
        dagger.a aVar2 = this.K;
        if (aVar2 != null) {
            ((in.swiggy.android.apputils.appUpdate.e) aVar2.get()).d(this, 1001);
        } else {
            Intrinsics.l("appUpdateManager");
            throw null;
        }
    }

    public final void P1(boolean z) {
        v1().b4(z);
        in.swiggy.android.discovery.dynamicbottombar.a aVarI1 = i1();
        if (!Intrinsics.e(aVarI1.f41801f, Boolean.valueOf(z))) {
            aVarI1.f41801f = Boolean.valueOf(z);
            DynamicBottomBar dynamicBottomBarB = aVarI1.b();
            if (dynamicBottomBarB != null) {
                dynamicBottomBarB.setForcedDarkMode(z);
            }
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = v1();
        wVarV1.E5 = z;
        wVarV1.T4().g4();
        wVarV1.p4.setValue(Boolean.valueOf(z));
        wVarV1.r4.f(z);
        wVarV1.r4().o.f(Boolean.valueOf(z));
        wVarV1.u5().l(z);
        wVarV1.i5().o.f(z);
    }

    public final void Q1() {
        ((in.swiggy.android.commonapp.databinding.f) C0()).f10142e.post(new androidx.activity.d(19, this, this.Z1));
    }

    public final void R1(in.swiggy.android.discovery.usecases.q qVar, boolean z, String str) {
        BottomBarItemThemeConfig bottomBarItemThemeConfigM;
        ImAddressSelectorItem imAddressSelectorItem;
        qVar.getClass();
        androidx.databinding.z zVar = (androidx.databinding.z) w1().p0.b;
        a5 a5Var = zVar instanceof a5 ? (a5) zVar : null;
        boolean zD = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) A1().get())).D();
        if (zD) {
            bottomBarItemThemeConfigM = (BottomBarItemThemeConfig) ((in.swiggy.android.mvvm.home.viewmodel.w) D0()).T4().S3().z.b;
            if (bottomBarItemThemeConfigM == null) {
                bottomBarItemThemeConfigM = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) A1().get())).m();
            }
        } else {
            bottomBarItemThemeConfigM = null;
        }
        boolean z2 = (!zD || bottomBarItemThemeConfigM == null || in.swiggy.android.dish.dishviewmodels.s.O(qVar)) ? false : true;
        switch (c0.f29834a[qVar.c().ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
                break;
            case 2:
                if (in.swiggy.android.dish.dishviewmodels.s.H(qVar)) {
                    T1(a5Var, z, z2, bottomBarItemThemeConfigM);
                }
                break;
            case 3:
                if (in.swiggy.android.dish.dishviewmodels.s.J(qVar)) {
                    U1(a5Var, z, z2, bottomBarItemThemeConfigM);
                }
                break;
            case 4:
                if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
                    if (a5Var != null) {
                        a5Var.j();
                    }
                    if (a5Var != null) {
                        androidx.databinding.z zVar2 = (androidx.databinding.z) a5Var.C.b;
                        z2 z2Var = zVar2 instanceof z2 ? (z2) zVar2 : null;
                        if (z2Var != null && (imAddressSelectorItem = z2Var.w) != null) {
                            imAddressSelectorItem.z(str, z);
                            break;
                        }
                    }
                }
                break;
            case 5:
                String strI = qVar.i();
                if (Intrinsics.e(strI != null ? Boolean.valueOf(com.bumptech.glide.e.E(strI)) : null, Boolean.TRUE)) {
                    V1(a5Var, z, z2, bottomBarItemThemeConfigM);
                }
                break;
            default:
                androidx.work.impl.model.p.j();
                break;
        }
    }

    @Override // in.swiggy.android.tejas.network.c
    public final boolean S() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    public final void S1(Boolean bool) {
        in.swiggy.android.feature.dineout.loyalty.e eVar = this.D;
        if (eVar == null) {
            Intrinsics.l("loyaltyManager");
            throw null;
        }
        if (eVar.f48543a == null) {
            return;
        }
        LifecycleOwner lifecycleOwnerV = ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get())).v();
        if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j) {
            in.swiggy.android.discovery.services.y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV)).B1();
            lifecycleOwnerV = yVarB1 != null ? yVarB1.c() : null;
        }
        boolean z = lifecycleOwnerV instanceof DiscoveryFragment;
        boolean zD = true;
        if (z) {
            DiscoveryFragment discoveryFragment = (DiscoveryFragment) lifecycleOwnerV;
            if (in.swiggy.android.dish.dishviewmodels.s.H(discoveryFragment.B1())) {
                in.swiggy.android.feature.dineout.loyalty.g gVar = this.v;
                if (gVar != null && gVar.e()) {
                    in.swiggy.android.feature.dineout.loyalty.e eVar2 = this.D;
                    if (eVar2 == null) {
                        Intrinsics.l("loyaltyManager");
                        throw null;
                    }
                    in.swiggy.android.mndutils.model.i iVar = eVar2.f48543a;
                    if ((iVar != null ? iVar.a() : null) != ThemeType.THEME_TYPE_LIGHT) {
                        zD = false;
                    }
                } else if (bool != null) {
                    zD = bool.booleanValue();
                } else if (in.swiggy.android.menu.header.s.w(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).X4().c())) {
                    zD = false;
                }
            } else if (z) {
                zD = ((in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) lifecycleOwnerV).u1()).D4().d();
            } else if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.e) {
                zD = ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwnerV)).u1()).l4().d();
            } else if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.d) {
                zD = ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerV)).u1()).K4().d();
            } else if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.b) {
                zD = ((in.swiggy.android.dinersone.viewmodel.scenes.i) ((DineoutScenesFragment) ((in.swiggy.android.discovery.interfaces.b) lifecycleOwnerV)).u1()).e4().d();
            }
        } else if (z) {
            zD = ((in.swiggy.android.discovery.pageviewmodels.k) ((DiscoveryFragment) lifecycleOwnerV).u1()).D4().d();
        } else if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.e) {
            zD = ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwnerV)).u1()).l4().d();
        } else if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.d) {
            zD = ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerV)).u1()).K4().d();
        } else if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.b) {
            zD = ((in.swiggy.android.dinersone.viewmodel.scenes.i) ((DineoutScenesFragment) ((in.swiggy.android.discovery.interfaces.b) lifecycleOwnerV)).u1()).e4().d();
        }
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, zD);
    }

    @Override // in.swiggy.android.feature.address.dormantNudges.f
    public final void T() {
    }

    public final void T1(a5 a5Var, boolean z, boolean z2, BottomBarItemThemeConfig bottomBarItemThemeConfig) {
        AddressSelectorItem addressSelectorItem;
        AddressSelectorItem addressSelectorItem2;
        if (a5Var != null) {
            a5Var.j();
        }
        if (!z2) {
            if (a5Var != null) {
                androidx.databinding.z zVar = (androidx.databinding.z) a5Var.y.b;
                b3 b3Var = zVar instanceof b3 ? (b3) zVar : null;
                if (b3Var == null || (addressSelectorItem = b3Var.w) == null) {
                    return;
                }
                BaseAddressSelectorItem.x(addressSelectorItem, z, null, 6);
                return;
            }
            return;
        }
        dagger.a aVar = this.T;
        if (aVar == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        int iB = ((in.swiggy.android.apputils.d0) obj).b();
        if (a5Var != null) {
            androidx.databinding.z zVar2 = (androidx.databinding.z) a5Var.y.b;
            b3 b3Var2 = zVar2 instanceof b3 ? (b3) zVar2 : null;
            if (b3Var2 == null || (addressSelectorItem2 = b3Var2.w) == null) {
                return;
            }
            addressSelectorItem2.w(in.swiggy.android.restaurantlistingpage.repeatitems.e.G(C1(), bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getSelectedTextColor() : null, iB), in.swiggy.android.restaurantlistingpage.repeatitems.e.G(C1(), bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getUnselectedTextColor() : null, iB), z);
        }
    }

    public final void W0() {
        LifecycleOwner lifecycleOwnerV = ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get())).v();
        in.swiggy.android.bottombar.interfaces.f fVar = lifecycleOwnerV instanceof in.swiggy.android.bottombar.interfaces.f ? (in.swiggy.android.bottombar.interfaces.f) lifecycleOwnerV : null;
        boolean zQ1 = fVar != null ? ((LynxFragment) fVar).Q1() : false;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = v1();
        wVarV1.getClass();
        if (zQ1 || !wVarV1.r) {
            return;
        }
        wVarV1.r = false;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVarV1.X4().get())).f85010f.getValue()).f84864a;
        SkeletonTrigger skeletonTrigger = wVarV1.k4;
        wVarV1.k4 = SkeletonTrigger.APP_STARTUP;
        wVarV1.B5(eVar, skeletonTrigger);
    }

    @Override // in.swiggy.android.swiggylynx.interfaces.a
    public final void X0() {
        ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get())).y1();
    }

    public final void Y0(boolean z) {
        in.swiggy.android.commonapp.databinding.f fVar;
        o2 o2Var;
        androidx.compose.runtime.internal.b bVar;
        ViewStub viewStub;
        in.swiggy.android.mvvm.viewmodels.a0 a0VarI5;
        o2 o2Var2;
        r2 r2Var;
        in.swiggy.android.foodcartcommons.databinding.a aVar;
        View view;
        in.swiggy.android.commonapp.databinding.f fVar2;
        o2 o2Var3;
        androidx.compose.runtime.internal.b bVar2;
        ViewStub viewStub2;
        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) r1().get();
        in.swiggy.android.commonapp.databinding.f fVar3 = cVar.f49248c;
        if (fVar3 != null && (o2Var2 = fVar3.Y) != null && (r2Var = o2Var2.x) != null) {
            View view2 = r2Var.z.f10142e;
            view2.getClass();
            view2.setVisibility(!z ? 0 : 8);
            if (z && (fVar2 = cVar.f49248c) != null && (o2Var3 = fVar2.Y) != null && (bVar2 = o2Var3.w) != null && !bVar2.m() && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                viewStub2.inflate();
            }
            r2 r2VarB = cVar.b();
            if (r2VarB != null && (aVar = r2VarB.z) != null && (view = aVar.f10142e) != null) {
                view.setVisibility(z ? 0 : 8);
            }
        }
        in.swiggy.android.feature.landing.c cVar2 = (in.swiggy.android.feature.landing.c) r1().get();
        cVar2.b.f(z);
        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar2.f49249d;
        if (wVar != null && (a0VarI5 = wVar.i5()) != null) {
            a0VarI5.o.f(z);
        }
        if (z && (fVar = cVar2.f49248c) != null && (o2Var = fVar.Y) != null && (bVar = o2Var.w) != null && !bVar.m() && (viewStub = (ViewStub) bVar.f6552a) != null) {
            viewStub.inflate();
        }
        com.google.android.material.shape.q qVar = cVar2.f49247a;
        if (qVar != null) {
            for (in.swiggy.dls.componentkit.basecrouton.ui.j jVar : kotlin.collections.x.v(new in.swiggy.dls.componentkit.basecrouton.ui.j[]{(in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22354e, (in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22357h, (in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22355f, (in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22356g, (in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22358i, (in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22359j, (in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22360k, (in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22361l})) {
                jVar.f80222d = z;
                if (jVar.f80221c) {
                    jVar.c();
                }
            }
        }
    }

    @Override // in.swiggy.android.reels.interfaces.c
    public final void Z0() {
        in.swiggy.android.mndutils.interfaces.t tVar = (in.swiggy.android.mndutils.interfaces.t) u1().get();
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).R("default", true);
        }
    }

    public final void a1() {
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) y1().get();
        k1();
        in.swiggy.android.analytics.gtm.c cVarT = aVar.t("ux4-home-page", "click-in-app-update-restart-app", String.valueOf(1895), 9999);
        cVarT.getClass();
        ((in.swiggy.android.analytics.interfaces.a) y1().get()).d(cVarT);
        dagger.a aVar2 = this.K;
        if (aVar2 != null) {
            ((in.swiggy.android.apputils.appUpdate.e) aVar2.get()).c();
        } else {
            Intrinsics.l("appUpdateManager");
            throw null;
        }
    }

    public final void c1() {
        if (in.swiggy.android.mvvm.home.viewmodel.y.c(v1())) {
            this.i2 = ((in.swiggy.android.mvvm.viewmodels.nux.b) v1().p5.getF87262a()).z.getValue() instanceof in.swiggy.android.tejas.feature.launch.prelaunch.a.b;
        } else if (this.i2) {
            this.i2 = false;
            ((in.swiggy.android.splashcommon.viewmodels.location.base.c) v1().M3.getF87262a()).f64608g.f(false);
        }
    }

    public final LiveData d1(String str, boolean z) {
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4 = ((in.swiggy.android.mvvm.home.viewmodel.w) D0()).T4();
        c0VarT4.getClass();
        if (str == null) {
            return null;
        }
        if (com.facebook.appevents.cloudbridge.c.C(str)) {
            return c0VarT4.U3().f();
        }
        if (com.bumptech.glide.e.F(str)) {
            return c0VarT4.V3().f();
        }
        if (com.bumptech.glide.e.A(str)) {
            return ((in.swiggy.android.discovery.viewmodels.i) c0VarT4.a2.getF87262a()).f();
        }
        if (com.bumptech.glide.e.B(str) || com.bumptech.glide.e.I(str) || (com.bumptech.glide.e.H(str) && !z)) {
            return ((in.swiggy.android.discovery.viewmodels.i) c0VarT4.b2.getF87262a()).f();
        }
        if (com.bumptech.glide.e.E(str)) {
            return ((in.swiggy.android.discovery.viewmodels.i) c0VarT4.c2.getF87262a()).f();
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        if (keyEvent.getAction() == 0 || (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1)) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            in.swiggy.android.instamart_tooltip_kit.u.p();
            if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f1().get())).a())) {
                in.swiggy.android.mxn.toing.a.c(this);
            }
        }
        try {
            return super.dispatchKeyEvent(keyEvent);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.f("HomeActivity", "onDispatchKeyEvent", e2);
            return false;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getAction() == 1) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    editText.clearFocus();
                    Object systemService = getSystemService("input_method");
                    systemService.getClass();
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
                }
            }
        }
        try {
            if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f1().get())).a())) {
                in.swiggy.android.mxn.toing.a.c(this);
            }
            return super.dispatchTouchEvent(motionEvent);
        } catch (AssertionError e2) {
            in.swiggy.android.commons.utils.w.f("HomeActivity", "onDispatchTouchEvent", e2);
            return false;
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.f("HomeActivity", "onDispatchTouchEvent", e3);
            return false;
        }
    }

    public final dagger.a f1() {
        dagger.a aVar = this.N;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.services.h
    /* JADX INFO: renamed from: getContext */
    public final Context getF30397e() {
        return this;
    }

    @Override // in.swiggy.android.deeplink.interfaces.e
    public final String getScope() {
        return CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) D0();
        dagger.a aVar = wVar.J;
        if (aVar == null) {
            Intrinsics.l("dashWebLinkProcessorUtils");
            throw null;
        }
        in.swiggy.android.apputils.bottombar.c cVar = (in.swiggy.android.apputils.bottombar.c) aVar.get();
        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) wVar.d5().get())).b;
        cVar.getClass();
        return in.swiggy.android.apputils.bottombar.c.b(str) ? "instamart" : "home";
    }

    public final in.swiggy.android.discovery.dynamicbottombar.a i1() {
        return (in.swiggy.android.discovery.dynamicbottombar.a) this.k2.getF87262a();
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        return this.q2;
    }

    public final in.swiggy.android.commoninterfaces.d k1() {
        in.swiggy.android.commoninterfaces.d dVar = this.G;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("buildConfigDataProvider");
        throw null;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return "ux4-home-page";
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.interfaces.a
    public final in.swiggy.android.commonsui.rv.b l0() {
        in.swiggy.android.commonsui.rv.b bVar = this.I;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("viewPool");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        coil3.svg.internal.a.u(this, i2, i3, intent);
        if (i2 == 1001) {
            if (i3 != -1) {
                if (i3 == 1) {
                    in.swiggy.android.commons.utils.w.l("HomeActivity", new Exception("APP_UPDATE_FAILED"));
                }
                v1().Z4().edit().putLong("app_update_cancelled_time_v2", System.currentTimeMillis()).putBoolean("app_update_cancelled", true).apply();
            }
            v1().q = false;
            v1().Z5(8);
            return;
        }
        if (i2 == 1002) {
            if (i3 != -1) {
                in.swiggy.android.commons.utils.w.l("HomeActivity", new Exception("APP_UPDATE_FAILED"));
                return;
            }
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) y1().get();
            k1();
            in.swiggy.android.analytics.gtm.c cVarT = aVar.t("ux4-home-page", "click-in-app-update-cta-deeplink", String.valueOf(1895), 9999);
            cVarT.getClass();
            ((in.swiggy.android.analytics.interfaces.a) y1().get()).d(cVarT);
            return;
        }
        if (i2 != 149) {
            if (i2 == 987) {
                if (Intrinsics.e(intent != null ? Boolean.valueOf(intent.getBooleanExtra("refresh", false)) : null, Boolean.TRUE)) {
                    X0();
                    return;
                }
                return;
            }
            return;
        }
        dagger.a aVar2 = this.J;
        if (aVar2 == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        in.swiggy.android.discovery.services.b0.U(intent, (in.swiggy.koordinates.compass.core.b) obj);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        WindowInsets rootWindowInsets;
        super.onAttachedToWindow();
        androidx.work.impl.model.z zVarU = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) K0().get())).u();
        Integer numZ = zVarU.z();
        if (!zVarU.F() && (rootWindowInsets = getWindow().getDecorView().getRootWindowInsets()) != null) {
            numZ = Integer.valueOf(k2.h(null, rootWindowInsets).f9964a.g(1).b);
        }
        if (numZ != null && numZ.intValue() > 0) {
            zVarU.U(numZ);
        }
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4 = ((in.swiggy.android.mvvm.home.viewmodel.w) D0()).T4();
        ((ObservableInt) c0VarT4.d2.getF87262a()).f(c0VarT4.a4());
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        getOnBackPressedDispatcher().c();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        kotlinx.coroutines.flow.q0 q0VarA;
        final int i2 = 0;
        com.facebook.appevents.f.b = false;
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.b(AppLaunchContext.NORMAL));
        in.swiggy.android.perfmetrics.h.c("event-first-load", new LinkedHashMap());
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("fn-onCreate-HomeActivity"));
        int i3 = Build.VERSION.SDK_INT;
        final int i4 = 14;
        if (i3 >= 31) {
            androidx.work.impl.model.m eVar = i3 >= 31 ? new androidx.core.splashscreen.e(this) : new androidx.work.impl.model.m(this);
            eVar.f();
            eVar.m(new androidx.activity.f0(this, i4));
        }
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        setTheme(in.swiggy.android.commonapp.n.NavDrawerAppTheme);
        final int i5 = 2;
        CoroutineContext coroutineContext = this.m2;
        if (i3 < 31) {
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), coroutineContext, null, new HomeActivity$preFetchSplashScreen$1(this, null), 2);
        }
        if (in.swiggy.android.analytics.newrelic.m.a()) {
            NewRelic.setInteractionName("ux4-home-page");
        }
        for (int i6 = 0; i6 < 200; i6++) {
            try {
                WeakHashMap weakHashMap = x0.f10008a;
                View.generateViewId();
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.e("HomeActivity", "viewPagerHackFix: " + e2);
            }
        }
        super.onCreate(bundle);
        ((IFeatureFlags) N0().get()).init();
        if (com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f1().get())).a()) || com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f1().get())).a())) {
            ((in.swiggy.android.commonapp.databinding.f) C0()).f10142e.post(new n(this, i2));
        }
        if (this.U == null) {
            Intrinsics.l("homeActivityHashCodeHolder");
            throw null;
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            in.swiggy.android.mxn.launch.a aVar = this.W;
            if (aVar == null) {
                Intrinsics.l("launchIntentHandler");
                throw null;
            }
            aVar.a(extras);
        }
        if (!isFinishing()) {
            ((in.swiggy.android.commonapp.databinding.f) C0()).f10142e.post(new n(this, i5));
        }
        final int i7 = 3;
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new HomeActivity$postCallSuperOnCreate$4(this, null), 3);
        dagger.a aVarU1 = u1();
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = v1();
        final androidx.compose.foundation.text.input.internal.n nVar = new androidx.compose.foundation.text.input.internal.n(aVarU1, wVarV1, LifecycleOwnerKt.getLifecycleScope(this));
        wVarV1.h4.observe(this, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.mvvm.d
            private final Object a(Object obj) {
                String strC;
                ObservableBoolean observableBoolean;
                ObservableBoolean observableBoolean2;
                i1 i1Var = (i1) obj;
                i1Var.getClass();
                dagger.a aVar2 = (dagger.a) nVar.b;
                boolean z2 = false;
                if (i1Var instanceof h1) {
                    in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                    oVar.y1 = true;
                    w wVarW = oVar.w();
                    if (wVarW != null && (observableBoolean2 = wVarW.s) != null) {
                        z2 = observableBoolean2.b;
                    }
                    if (z2) {
                        oVar.b.s(true, oVar.A1);
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar.r().get())).B.a(in.swiggy.android.discovery.pageskeleton.datamanager.d.f42028a);
                    }
                } else {
                    if (!(i1Var instanceof g1)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    t tVar = (t) aVar2.get();
                    boolean zA = ((g1) i1Var).a();
                    in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) tVar;
                    oVar2.y1 = false;
                    oVar2.b.s(false, oVar2.A1);
                    if (((in.swiggy.android.overlay.handler.b) oVar2.q().get()).e()) {
                        Object obj2 = oVar2.q().get();
                        obj2.getClass();
                        ((in.swiggy.android.overlay.handler.b) obj2).a(in.swiggy.android.overlay.data.f.f61264a, false);
                    }
                    w wVarW2 = oVar2.w();
                    if (Intrinsics.e((wVarW2 == null || (observableBoolean = wVarW2.s) == null) ? null : Boolean.valueOf(observableBoolean.b), Boolean.TRUE)) {
                        if (((in.swiggy.android.apputils.bottombar.d) oVar2.h().get()).e() && !zA && v.t(oVar2.s(), "home_page_redirection", "true")) {
                            dagger.a aVar3 = oVar2.W;
                            if (aVar3 == null) {
                                Intrinsics.l("atsService");
                                throw null;
                            }
                            in.swiggy.android.mxn.swiggyats.c cVar = ((in.swiggy.android.swiggyats.a) aVar3.get()).f64714e;
                            String str = (cVar == null || (strC = cVar.c()) == null || strC.length() == 0) ? false : true ? ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).b : null;
                            if (str != null) {
                                oVar2.q0(null, str);
                            } else {
                                oVar2.n0();
                            }
                        } else {
                            oVar2.n0();
                        }
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar2.r().get())).o();
                    }
                }
                return Unit.f87273a;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0106  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.payment.utility.placeorder.f fVar;
                w wVarW;
                in.swiggy.android.payment.utility.placeorder.f fVar2;
                w wVarW2;
                Object objE;
                String str;
                Object objE2;
                Object objE3;
                Object objE4;
                Fragment fragmentX;
                SkeletonTrigger skeletonTrigger;
                Fragment fragmentFindFragmentByTag;
                in.swiggy.android.commonapp.databinding.f fVarW1;
                FrameLayout frameLayout;
                int i8 = i2;
                boolean zO = false;
                boolean zO2 = false;
                boolean zO3 = false;
                boolean zO4 = false;
                androidx.compose.foundation.text.input.internal.n nVar2 = nVar;
                switch (i8) {
                    case 0:
                        d0 d0Var = (d0) nVar2.f4810c;
                        dagger.a aVar2 = (dagger.a) nVar2.b;
                        c1 c1Var = (c1) obj;
                        c1Var.getClass();
                        in.swiggy.android.commons.utils.w.e("HomeActivityNavigator", "listenToEventHandler " + c1Var);
                        if (c1Var instanceof x) {
                            Object obj2 = aVar2.get();
                            obj2.getClass();
                            x xVar = (x) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) obj2)).W(xVar.f57872a, null, xVar.b, "ux4-home-page", null, null, null, null);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.x0) {
                            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            in.swiggy.android.commonapp.worker.a aVarY = oVar.y();
                            AppCompatActivity appCompatActivity = oVar.f57674a;
                            Object obj3 = oVar.l().get();
                            obj3.getClass();
                            aVarY.a(appCompatActivity, (IFeatureFlags) obj3);
                        } else if (c1Var instanceof z) {
                            in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            boolean z2 = oVar2.s().getBoolean("nuxLocationSetupInProgress", false);
                            boolean z3 = oVar2.s().getBoolean("signupGiftJourneyInProgress", false);
                            boolean z4 = oVar2.s().getBoolean("nuxGiftRevealSetupInProgress", false);
                            int i9 = LoginActivityV2.O;
                            AppCompatActivity appCompatActivity2 = oVar2.f57674a;
                            appCompatActivity2.getClass();
                            Intent intent = new Intent(appCompatActivity2, (Class<?>) LoginActivityV2.class);
                            intent.addFlags(Streams.DEFAULT_BUFFER_SIZE);
                            intent.putExtra("launchNuxLocationSetup", z2);
                            intent.putExtra("showSignupGiftJourney", z3);
                            intent.putExtra("showGiftReveal", z4);
                            appCompatActivity2.startActivity(intent);
                            appCompatActivity2.finishAffinity();
                        } else if (c1Var instanceof a0) {
                            t tVar = (t) aVar2.get();
                            String str2 = ((a0) c1Var).f57553a;
                            in.swiggy.android.mvvm.home.services.o oVar3 = (in.swiggy.android.mvvm.home.services.o) tVar;
                            oVar3.getClass();
                            str2.getClass();
                            AppCompatActivity appCompatActivity3 = oVar3.f57674a;
                            if (appCompatActivity3 instanceof HomeActivity) {
                                LynxData lynxData = new LynxData(str2, true, 1123, null, null, null, false, null, 248, null);
                                int requestCode = lynxData.getRequestCode();
                                Intent intent2 = new Intent(appCompatActivity3, (Class<?>) LynxActivity.class);
                                intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                                if (requestCode == -9) {
                                    appCompatActivity3.startActivity(intent2, null);
                                } else {
                                    appCompatActivity3.startActivityForResult(intent2, requestCode, null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f();
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.h) {
                            in.swiggy.android.mvvm.home.services.o oVar4 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            if (((in.swiggy.android.mvvm.home.h) c1Var).f57578a) {
                                Fragment fragmentFindFragmentByTag2 = oVar4.f57674a.getSupportFragmentManager().findFragmentByTag("AppUpdateFragment");
                                if (fragmentFindFragmentByTag2 instanceof AppUpdateFragment) {
                                    AppUpdateFragment appUpdateFragment = (AppUpdateFragment) fragmentFindFragmentByTag2;
                                    appUpdateFragment.U = false;
                                    appUpdateFragment.dismiss();
                                }
                            } else {
                                oVar4.getClass();
                            }
                        } else if (c1Var instanceof w0) {
                            in.swiggy.android.mvvm.home.services.o oVar5 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            Window window = oVar5.f57674a.getWindow();
                            window.getClass();
                            com.facebook.internal.x.N(window, new in.swiggy.android.mvvm.home.services.m(oVar5, zO ? 1 : 0));
                        } else if (c1Var instanceof r0) {
                            in.swiggy.android.mvvm.home.services.o oVar6 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar6.getClass();
                            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("actual-splash-time"));
                            oVar6.w0(false);
                            oVar6.n();
                            AppCompatActivity appCompatActivity4 = oVar6.f57674a;
                            in.swiggy.android.splashcommon.b bVarT = oVar6.t();
                            dagger.a aVar3 = oVar6.f57677e;
                            if (aVar3 == null) {
                                Intrinsics.l("splashTimeInstrumenter");
                                throw null;
                            }
                            in.swiggy.android.menupage.service.a aVar4 = new in.swiggy.android.menupage.service.a(oVar6, 6);
                            appCompatActivity4.getClass();
                            if (appCompatActivity4.getSupportFragmentManager().findFragmentByTag("location-splash-screen") == null) {
                                boolean z5 = bVarT.c() && appCompatActivity4.getSupportFragmentManager().findFragmentByTag("cloned_app_screen") == null;
                                if (z5) {
                                    int i10 = SplashLocationFragmentRevamped.C1;
                                    fragmentX = in.swiggy.android.orderdetails.utils.b.N();
                                } else {
                                    int i11 = SplashLocationFragment.c1;
                                    fragmentX = in.swiggy.android.menupage.fragment.g.x();
                                }
                                if (z5) {
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.OverallTime);
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.Inflation);
                                    bVarT.d(true);
                                }
                                q1 q1VarBeginTransaction = appCompatActivity4.getSupportFragmentManager().beginTransaction();
                                q1VarBeginTransaction.getClass();
                                if (!z5) {
                                    q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.fragment_fade_in, in.swiggy.android.commonapp.d.slide_down, 0, 0);
                                }
                                q1VarBeginTransaction.j(in.swiggy.android.commonapp.h.home_activity_controller_container, fragmentX, "location-splash-screen");
                                androidx.camera.camera2.interop.a aVar5 = new androidx.camera.camera2.interop.a(aVar4, z5, 7);
                                if (q1VarBeginTransaction.f10775g) {
                                    defpackage.e.f("This transaction is already being added to the back stack");
                                    return null;
                                }
                                q1VarBeginTransaction.f10776h = false;
                                if (q1VarBeginTransaction.q == null) {
                                    q1VarBeginTransaction.q = new ArrayList();
                                }
                                q1VarBeginTransaction.q.add(aVar5);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            } else {
                                aVar4.invoke(Boolean.FALSE);
                            }
                            in.swiggy.android.mvvm.home.services.j jVar = oVar6.b;
                            jVar.f().X.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            jVar.f().X.setVisibility(0);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.f) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$1(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.p) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).F(((in.swiggy.android.mvvm.home.p) c1Var).f57600a);
                        } else if (c1Var instanceof z0) {
                            in.swiggy.android.mvvm.home.services.o oVar7 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar7.getClass();
                            in.swiggy.android.foodcartcommons.services.c.f0(oVar7);
                        } else if (c1Var instanceof u) {
                            t tVar2 = (t) aVar2.get();
                            u uVar = (u) c1Var;
                            boolean z6 = uVar.f57688a;
                            boolean z7 = uVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar8 = (in.swiggy.android.mvvm.home.services.o) tVar2;
                            AppCompatActivity appCompatActivity5 = oVar8.f57674a;
                            if (!oVar8.e1) {
                                oVar8.e1 = true;
                                if (z7) {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity5)) {
                                        FragmentManager supportFragmentManager = appCompatActivity5.getSupportFragmentManager();
                                        supportFragmentManager.getClass();
                                        AppUpdateFragment appUpdateFragmentO = in.swiggy.android.commonapp.navigator.e.o(!z6);
                                        if (in.swiggy.android.dodineoutwidgets.di.a.h(supportFragmentManager)) {
                                            try {
                                                q1 q1VarBeginTransaction2 = supportFragmentManager.beginTransaction();
                                                q1VarBeginTransaction2.getClass();
                                                q1VarBeginTransaction2.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, appUpdateFragmentO, "AppUpdateFragment", 1);
                                                ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                                                break;
                                            } catch (IllegalStateException unused) {
                                            }
                                        }
                                    }
                                } else {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    String str3 = ForceUpdateActivity.x;
                                    _COROUTINE.a.x(appCompatActivity5, z6);
                                    appCompatActivity5.finish();
                                }
                            }
                        } else if (c1Var instanceof o0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).e1 = false;
                        } else if (c1Var instanceof j0) {
                            in.swiggy.android.mvvm.home.services.o oVar9 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar9.n();
                            AppCompatActivity appCompatActivity6 = oVar9.f57674a;
                            appCompatActivity6.getClass();
                            int i12 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity6);
                        } else if (c1Var instanceof b0) {
                            t tVar3 = (t) aVar2.get();
                            Order order = ((b0) c1Var).f57558a;
                            in.swiggy.android.mvvm.home.services.o oVar10 = (in.swiggy.android.mvvm.home.services.o) tVar3;
                            oVar10.getClass();
                            int i13 = TrackOrderActivity.N;
                            in.swiggy.android.mxn.feature.floatingwidget.view.a.k(oVar10.f57674a, order.mOrderId, null, 12);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d) {
                            t tVar4 = (t) aVar2.get();
                            String str4 = ((in.swiggy.android.mvvm.home.d) c1Var).f57562a;
                            in.swiggy.android.mvvm.home.services.o oVar11 = (in.swiggy.android.mvvm.home.services.o) tVar4;
                            dagger.a aVar6 = oVar11.D;
                            if (aVar6 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            ((in.swiggy.android.feature.rating.b) ((in.swiggy.android.ratingkit.interfaces.a) aVar6.get())).a(oVar11.f57674a, str4 != null ? str4 : "");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.q) {
                            in.swiggy.android.mvvm.home.services.o oVar12 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar12.n();
                            AppCompatActivity appCompatActivity7 = oVar12.f57674a;
                            appCompatActivity7.getClass();
                            int i14 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity7);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.w) {
                            t tVar5 = (t) aVar2.get();
                            String str5 = ((in.swiggy.android.mvvm.home.w) c1Var).f57870a;
                            in.swiggy.android.mvvm.home.services.o oVar13 = (in.swiggy.android.mvvm.home.services.o) tVar5;
                            oVar13.getClass();
                            str5.getClass();
                            in.swiggy.android.foodcartcommons.services.c.I(oVar13, str5);
                        } else if (c1Var instanceof p0) {
                            p0 p0Var = (p0) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.p(p0Var.f57601a, p0Var.b);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.m) {
                            t tVar6 = (t) aVar2.get();
                            String str6 = ((in.swiggy.android.mvvm.home.m) c1Var).f57592a;
                            in.swiggy.android.mvvm.home.services.o oVar14 = (in.swiggy.android.mvvm.home.services.o) tVar6;
                            if (str6 != null) {
                                dagger.a aVar7 = oVar14.G;
                                if (aVar7 == null) {
                                    Intrinsics.l("deepLinkUrlUtils");
                                    throw null;
                                }
                                ((in.swiggy.android.apputils.e) aVar7.get()).a(oVar14.f57674a, str6);
                            } else {
                                oVar14.getClass();
                            }
                        } else if (c1Var instanceof v0) {
                            in.swiggy.android.mvvm.home.services.o oVar15 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar15.y();
                            AppCompatActivity appCompatActivity8 = oVar15.f57674a;
                            in.swiggy.android.repositories.interfaces.a aVar8 = oVar15.x;
                            if (aVar8 == null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            boolean zE0 = com.bumptech.glide.d.e0(((in.swiggy.android.repositories.saveablecontexts.f) aVar8).t());
                            in.swiggy.android.commons.utils.contextservice.c cVar = oVar15.H;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar).u();
                            String upperCase = Build.MANUFACTURER.toUpperCase();
                            upperCase.getClass();
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = oVar15.H;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u();
                            String strS = androidx.work.impl.model.z.s();
                            strS.getClass();
                            appCompatActivity8.getClass();
                            androidx.camera.core.impl.utils.executor.i.j0(appCompatActivity8, true, zE0, upperCase, strS);
                        } else if (c1Var instanceof r) {
                            in.swiggy.android.mvvm.home.services.o oVar16 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar16.y();
                            AppCompatActivity appCompatActivity9 = oVar16.f57674a;
                            oVar16.s();
                            Object obj4 = oVar16.l().get();
                            obj4.getClass();
                            appCompatActivity9.getClass();
                            Context applicationContext2 = appCompatActivity9.getApplicationContext();
                            applicationContext2.getClass();
                            String value = ((IFeatureFlags) obj4).getValue("use_remote_work");
                            boolean zO5 = com.facebook.appevents.j.O("true", true);
                            if (value == null) {
                                zO2 = zO5;
                            } else if (!StringsKt.T(value)) {
                                zO2 = com.facebook.appevents.j.O(value, zO5);
                            }
                            if (zO2) {
                                objE4 = androidx.work.multiprocess.p.c(applicationContext2);
                            } else {
                                objE4 = androidx.work.impl.q.e(applicationContext2);
                                objE4.getClass();
                            }
                            in.swiggy.android.commonapp.navigator.a.D(objE4);
                        } else if (c1Var instanceof c0) {
                            t tVar7 = (t) aVar2.get();
                            c0 c0Var = (c0) c1Var;
                            String str7 = c0Var.f57561a;
                            boolean z8 = c0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar17 = (in.swiggy.android.mvvm.home.services.o) tVar7;
                            oVar17.y();
                            AppCompatActivity appCompatActivity10 = oVar17.f57674a;
                            SharedPreferences sharedPreferencesS = oVar17.s();
                            Object obj5 = oVar17.l().get();
                            obj5.getClass();
                            appCompatActivity10.getClass();
                            in.swiggy.android.feature.egregiouscart.d.b0(appCompatActivity10, str7, sharedPreferencesS, z8, (IFeatureFlags) obj5);
                        } else if (c1Var instanceof h0) {
                            in.swiggy.android.mvvm.home.services.o oVar18 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar18.p1 = true;
                            in.swiggy.android.repositories.interfaces.b bVar3 = oVar18.u;
                            if (bVar3 == null) {
                                Intrinsics.l("xpExperimentContext");
                                throw null;
                            }
                            androidx.transition.o.w(bVar3);
                            if (g0.f30333f) {
                                g0.f30333f = false;
                                String string = oVar18.s().getString("FCM_KEY", "");
                                if (string == null || !com.google.android.play.core.appupdate.b.v0(string)) {
                                    FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new in.swiggy.android.menupage.provider.c(oVar18, 2)).d(new in.swiggy.android.docamerapaybill.fragments.a(24));
                                } else {
                                    in.swiggy.android.analytics.impl.a aVar9 = oVar18.f57683k;
                                    if (aVar9 == null) {
                                        Intrinsics.l("mSwiggyEventLogger");
                                        throw null;
                                    }
                                    aVar9.y(string);
                                    g0.f30334g = true;
                                }
                                in.swiggy.android.analytics.impl.a aVar10 = oVar18.f57683k;
                                if (aVar10 == null) {
                                    Intrinsics.l("mSwiggyEventLogger");
                                    throw null;
                                }
                                in.swiggy.android.repositories.interfaces.a aVar11 = oVar18.x;
                                if (aVar11 == null) {
                                    Intrinsics.l(LogSubCategory.Action.USER);
                                    throw null;
                                }
                                try {
                                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar11).T()) {
                                        g0.b = true;
                                    } else {
                                        String str8 = g0.f30336i;
                                        String str9 = g0.f30337j;
                                        try {
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).getClass();
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).h(str8, str9);
                                        } catch (Throwable th) {
                                            in.swiggy.android.analytics.impl.a.i(th);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    in.swiggy.android.commons.utils.w.l("EventLoggerSingleton", th2);
                                }
                            }
                            AppCompatActivity appCompatActivity11 = oVar18.f57674a;
                            if (oVar18.g1) {
                                oVar18.g1 = false;
                                dagger.a aVar12 = oVar18.J;
                                if (aVar12 == null) {
                                    Intrinsics.l("aggregatedLaunchLogger");
                                    throw null;
                                }
                                ((in.swiggy.android.feature.launch.a) aVar12.get()).c();
                                Context applicationContext3 = appCompatActivity11.getApplicationContext();
                                applicationContext3.getClass();
                                Object obj6 = oVar18.l().get();
                                obj6.getClass();
                                String value2 = ((IFeatureFlags) obj6).getValue("use_remote_work");
                                boolean zO6 = com.facebook.appevents.j.O("true", true);
                                if (value2 == null) {
                                    zO3 = zO6;
                                } else if (!StringsKt.T(value2)) {
                                    zO3 = com.facebook.appevents.j.O(value2, zO6);
                                }
                                if (zO3) {
                                    objE3 = androidx.work.multiprocess.p.c(applicationContext3);
                                } else {
                                    objE3 = androidx.work.impl.q.e(applicationContext3);
                                    objE3.getClass();
                                }
                                oVar18.y();
                                LayoutType layoutType = LayoutType.FOOD;
                                layoutType.getClass();
                                com.google.android.play.core.splitinstall.o.P(objE3, layoutType);
                                in.swiggy.android.foodcartcommons.services.c.f0(oVar18);
                                Context applicationContext4 = appCompatActivity11.getApplicationContext();
                                if (applicationContext4 != null && !new a1(applicationContext4).b.areNotificationsEnabled()) {
                                    in.swiggy.android.analytics.gtm.c cVarG = oVar18.o().g("pn", "pn-unsubscribe", "-", "-");
                                    cVarG.getClass();
                                    oVar18.o().d(cVarG);
                                }
                                com.facebook.internal.x.F(new androidx.work.impl.utils.g(oVar18, 13));
                            }
                            oVar18.H();
                            break;
                        } else if (c1Var instanceof u0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y0(((u0) c1Var).f57689a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.v) {
                            in.swiggy.android.mvvm.home.services.o oVar19 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity12 = oVar19.f57674a;
                            if (oVar19.s().getLong("image_cache_config", 0L) <= 0) {
                                Object obj7 = oVar19.l().get();
                                obj7.getClass();
                                String value3 = ((IFeatureFlags) obj7).getValue("use_remote_work");
                                boolean zO7 = com.facebook.appevents.j.O("true", true);
                                if (value3 == null) {
                                    zO4 = zO7;
                                } else if (!StringsKt.T(value3)) {
                                    zO4 = com.facebook.appevents.j.O(value3, zO7);
                                }
                                appCompatActivity12.getClass();
                                if (zO4) {
                                    objE2 = androidx.work.multiprocess.p.c(appCompatActivity12);
                                } else {
                                    objE2 = androidx.work.impl.q.e(appCompatActivity12);
                                    objE2.getClass();
                                }
                                oVar19.y();
                                try {
                                    kotlin.k kVar = Result.b;
                                    File cacheDir = appCompatActivity12.getCacheDir();
                                    com.facebook.appevents.iap.t.O(cacheDir != null ? new File[]{cacheDir} : null);
                                } catch (Throwable th3) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th3);
                                }
                                com.facebook.appevents.iap.t.Q(objE2);
                            }
                            break;
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.a1) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z0(((in.swiggy.android.mvvm.home.a1) c1Var).f57554a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.c) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$2(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.o) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).E();
                        } else if (c1Var instanceof q0) {
                            LifecycleOwner lifecycleOwnerC = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.c();
                            if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.e) {
                                ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwnerC)).u1()).h5();
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j) {
                                y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC)).B1();
                                Object objC = yVarB1 != null ? yVarB1.c() : null;
                                if (objC instanceof in.swiggy.android.discovery.interfaces.d) {
                                    ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) objC)).u1()).O6();
                                }
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.d) {
                                ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerC)).u1()).O6();
                            }
                        } else if (c1Var instanceof s) {
                            t tVar8 = (t) aVar2.get();
                            s sVar = (s) c1Var;
                            FeedbackLaunchItem feedbackLaunchItem = sVar.f57606a;
                            int i15 = sVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar20 = (in.swiggy.android.mvvm.home.services.o) tVar8;
                            oVar20.getClass();
                            if (feedbackLaunchItem != null) {
                                int i16 = DashActivity.n;
                                in.swiggy.android.widget.instamart.item.kit.marker.c.w(oVar20.f57674a, feedbackLaunchItem, Integer.valueOf(i15));
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.y) {
                            t tVar9 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.y yVar = (in.swiggy.android.mvvm.home.y) c1Var;
                            FeedbackOrder feedbackOrder = yVar.f57874a;
                            int i17 = yVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar21 = (in.swiggy.android.mvvm.home.services.o) tVar9;
                            dagger.a aVar13 = oVar21.D;
                            if (aVar13 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            Object obj8 = aVar13.get();
                            obj8.getClass();
                            in.swiggy.android.ratingkit.interfaces.a aVar14 = (in.swiggy.android.ratingkit.interfaces.a) obj8;
                            AppCompatActivity appCompatActivity13 = oVar21.f57674a;
                            String str10 = (feedbackOrder == null || (str = feedbackOrder.mOrderId) == null) ? "" : str;
                            EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
                            EdmRatingType edmRatingType = EdmRatingType.restaurant;
                            RatingSource ratingSource = RatingSource.HOME_CROUTON;
                            companion.getClass();
                            EdmRatingType.Companion.a(edmRatingType, ratingSource);
                            ((in.swiggy.android.feature.rating.b) aVar14).b(appCompatActivity13, str10, edmRatingType, i17, null);
                        } else if (c1Var instanceof k0) {
                            t tVar10 = (t) aVar2.get();
                            EdmPostableRating edmPostableRating = ((k0) c1Var).f57589a;
                            in.swiggy.android.mvvm.home.services.o oVar22 = (in.swiggy.android.mvvm.home.services.o) tVar10;
                            dagger.a aVar15 = oVar22.O;
                            if (aVar15 == null) {
                                Intrinsics.l("navigation");
                                throw null;
                            }
                            in.swiggy.android.navigation.a aVar16 = (in.swiggy.android.navigation.a) aVar15.get();
                            AppCompatActivity appCompatActivity14 = oVar22.f57674a;
                            edmPostableRating.getClass();
                            aVar16.getClass();
                            appCompatActivity14.getClass();
                            Context applicationContext5 = appCompatActivity14.getApplicationContext();
                            applicationContext5.getClass();
                            IFeatureFlags iFeatureFlags = aVar16.f60189j;
                            iFeatureFlags.getClass();
                            String value4 = iFeatureFlags.getValue("use_remote_work");
                            boolean zO8 = com.facebook.appevents.j.O("true", true);
                            if (value4 == null) {
                                zO = zO8;
                            } else if (!StringsKt.T(value4)) {
                                zO = com.facebook.appevents.j.O(value4, zO8);
                            }
                            if (zO) {
                                objE = androidx.work.multiprocess.p.c(applicationContext5);
                            } else {
                                objE = androidx.work.impl.q.e(applicationContext5);
                                objE.getClass();
                            }
                            in.swiggy.android.dodineoutwidgets.di.a.Q(objE, edmPostableRating);
                        } else if (c1Var instanceof i0) {
                            t tVar11 = (t) aVar2.get();
                            i0 i0Var = (i0) c1Var;
                            String str11 = i0Var.f57582a;
                            String str12 = i0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar23 = (in.swiggy.android.mvvm.home.services.o) tVar11;
                            dagger.a aVar17 = oVar23.o;
                            if (aVar17 == null) {
                                Intrinsics.l("paymentCartObjectService");
                                throw null;
                            }
                            ((in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar17.get())).a(str11, str12, "HomeActivityViewModel", "payment", oVar23.f57674a);
                        } else if (c1Var instanceof n0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z3();
                        } else if (c1Var instanceof m0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y1();
                        } else if (c1Var instanceof f0) {
                            ((in.swiggy.android.discovery.dynamicbottombar.c) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.u.getF87262a()).b(false);
                        } else if (c1Var instanceof l0) {
                            dagger.a aVar18 = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).V;
                            if (aVar18 == null) {
                                Intrinsics.l("instamartLottieLoaderHelper");
                                throw null;
                            }
                            ((in.swiggy.android.web.utility.a) aVar18.get()).a();
                        } else if (c1Var instanceof s0) {
                            in.swiggy.android.mvvm.home.services.o oVar24 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar24.i();
                            Object obj9 = oVar24.f57675c.get();
                            obj9.getClass();
                            SharedPreferences sharedPreferencesS2 = oVar24.s();
                            ChatBubbleService.y = (in.swiggy.android.tejas.apiServices.f) obj9;
                            ChatBubbleService.z = sharedPreferencesS2;
                            oVar24.i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
                        } else if (c1Var instanceof y0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.d(in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.i) {
                            in.swiggy.android.mvvm.home.services.o oVar25 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity15 = oVar25.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity15.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity = appCompatActivity15 instanceof HomeActivity ? (HomeActivity) appCompatActivity15 : null;
                                if (homeActivity != null && (fVar2 = (in.swiggy.android.payment.utility.placeorder.f) homeActivity.B1().get()) != null && (wVarW2 = oVar25.w()) != null) {
                                    dagger.a aVar19 = wVarW2.c1;
                                    if (aVar19 == null) {
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    }
                                    androidx.compose.ui.unit.a.s((SharedPreferences) aVar19.get(), "upi_payment_vpa_flow_started_time_v2");
                                    in.swiggy.android.mvvm.home.viewmodel.s sVar2 = wVarW2.F5;
                                    sVar2.getClass();
                                    fVar2.e(sVar2, "", kotlin.collections.p0.c(), null, null, "", null, false);
                                    wVarW2.S5("native", null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.j) {
                            t tVar12 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.j jVar2 = (in.swiggy.android.mvvm.home.j) c1Var;
                            String str13 = jVar2.f57583a;
                            HashMap map = jVar2.b;
                            PaymentPendingRequestPayload paymentPendingRequestPayload = jVar2.f57584c;
                            in.swiggy.android.mvvm.home.services.o oVar26 = (in.swiggy.android.mvvm.home.services.o) tVar12;
                            oVar26.getClass();
                            AppCompatActivity appCompatActivity16 = oVar26.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity16.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity2 = appCompatActivity16 instanceof HomeActivity ? (HomeActivity) appCompatActivity16 : null;
                                if (homeActivity2 != null && (fVar = (in.swiggy.android.payment.utility.placeorder.f) homeActivity2.B1().get()) != null && (wVarW = oVar26.w()) != null) {
                                    boolean zB = k.a.B(wVarW.L4());
                                    PendingPaymentRequestParams f65901d = paymentPendingRequestPayload.getF65901d();
                                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("paymentMethodName", paymentPendingRequestPayload.getF65899a()), new Pair("paymentRequestHost", paymentPendingRequestPayload.getF65901d().getB()), new Pair("paymentRequestEndpoint", paymentPendingRequestPayload.getF65901d().getF65904c()), new Pair("paymentRequestMethod", paymentPendingRequestPayload.getF65901d().getF65903a()), new Pair("paymentBusinessLine", paymentPendingRequestPayload.getB()), new Pair("paymentMarketplaceCategory", paymentPendingRequestPayload.getF65900c()));
                                    fVar.e(wVarW.F5, str13, f65901d.getF65906e(), map, f65901d.getF65907f(), f65901d.getF65903a(), linkedHashMapI, zB);
                                    wVarW.S5("web", linkedHashMapI);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.k(((in.swiggy.android.mvvm.home.g0) c1Var).f57576a);
                        } else if (c1Var instanceof e0) {
                            in.swiggy.android.mvvm.home.services.o oVar27 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar27.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar27.h().get()).c());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).m0("nux");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.l) {
                            t tVar13 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.l lVar = (in.swiggy.android.mvvm.home.l) c1Var;
                            String str14 = lVar.f57590a;
                            androidx.compose.foundation.lazy.b0 b0Var = lVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar28 = (in.swiggy.android.mvvm.home.services.o) tVar13;
                            oVar28.getClass();
                            b0Var.invoke(Boolean.valueOf(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar28.p().get())).a(oVar28.f57674a, str14)));
                            if (!com.bumptech.glide.e.E(str14)) {
                                in.swiggy.android.instamart_widgets.di.b.t();
                            }
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.b)) {
                            in.swiggy.android.mvvm.home.services.o oVar29 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar29.n();
                            AppCompatActivity appCompatActivity17 = oVar29.f57674a;
                            appCompatActivity17.getClass();
                            try {
                                int i18 = SystemCheckActivity.f66136k;
                                appCompatActivity17.startActivity(in.swiggy.android.widget.grid.rxcards.view.di.b.I(appCompatActivity17));
                                appCompatActivity17.finishAffinity();
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l("HomeActUICompService", e3);
                            }
                            break;
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.f57588a)) {
                            in.swiggy.android.tejas.apiServices.f fVar3 = (in.swiggy.android.tejas.apiServices.f) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57675c.get();
                            in.swiggy.android.tejas.oldapi.c cVar3 = new in.swiggy.android.tejas.oldapi.c(new in.swiggy.android.docamerapaybill.fragments.a(25), new in.swiggy.android.docamerapaybill.fragments.a(25));
                            in.swiggy.android.docamerapaybill.fragments.a aVar20 = new in.swiggy.android.docamerapaybill.fragments.a(26);
                            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarC = fVar3.k() ? fVar3.a().c(Collections.EMPTY_MAP) : null;
                            if (!fVar3.k()) {
                                dVarC = fVar3.a().c(Collections.EMPTY_MAP).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                            }
                            io.reactivex.d dVarJ = fVar3.j(dVarC);
                            in.swiggy.android.networkutils.e eVarI = fVar3.i(cVar3, aVar20, null);
                            dVarJ.a(eVarI);
                            fVar3.b().b(eVarI);
                        } else if (c1Var instanceof t0) {
                            in.swiggy.android.mvvm.home.services.o oVar30 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity18 = oVar30.f57674a;
                            Object obj10 = oVar30.l().get();
                            obj10.getClass();
                            in.swiggy.android.feature.fingerprint.e.t0(appCompatActivity18, (IFeatureFlags) obj10);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.e) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57674a.getWindow().setNavigationBarColor(((in.swiggy.android.mvvm.home.e) c1Var).f57566a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.n) {
                            Object obj11 = aVar2.get();
                            obj11.getClass();
                            in.swiggy.android.mvvm.home.n nVar3 = (in.swiggy.android.mvvm.home.n) c1Var;
                            in.swiggy.android.widget.clustercard.di.a.s((t) obj11, nVar3.b(), nVar3.a(), nVar3.c());
                        } else if (c1Var instanceof b1) {
                            b1 b1Var = (b1) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).B0(b1Var.a(), b1Var.b());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.t) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).P(((in.swiggy.android.mvvm.home.t) c1Var).a());
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                        eVar2.getClass();
                        in.swiggy.android.mvvm.home.services.o oVar31 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar31.getClass();
                        w wVarW3 = oVar31.w();
                        if (wVarW3 != null) {
                            skeletonTrigger = wVarW3.k4;
                            wVarW3.k4 = SkeletonTrigger.APP_STARTUP;
                            if (skeletonTrigger == null) {
                                skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                            }
                        } else {
                            skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                        }
                        LifecycleOwner lifecycleOwnerV = oVar31.v();
                        in.swiggy.android.bottombar.interfaces.f fVar4 = lifecycleOwnerV instanceof in.swiggy.android.bottombar.interfaces.f ? (in.swiggy.android.bottombar.interfaces.f) lifecycleOwnerV : null;
                        if (fVar4 != null ? ((LynxFragment) fVar4).Q1() : false) {
                            if (wVarW3 != null) {
                                wVarW3.r = true;
                            }
                            if (wVarW3 != null) {
                                skeletonTrigger.getClass();
                                wVarW3.k4 = skeletonTrigger;
                            }
                        } else {
                            in.swiggy.android.apputils.c0 c0Var2 = oVar31.c1;
                            if (c0Var2 == null) {
                                Intrinsics.l("swiggyDataSourceHandler");
                                throw null;
                            }
                            oVar31.A1 = c0Var2.h();
                            if (wVarW3 != null) {
                                in.swiggy.android.mvvm.home.viewmodel.y.a(wVarW3, eVar2, skeletonTrigger);
                            }
                        }
                        return Unit.f87273a;
                    case 2:
                        return a(obj);
                    case 3:
                        in.swiggy.android.mvvm.home.models.a aVar21 = (in.swiggy.android.mvvm.home.models.a) obj;
                        t tVar14 = (t) ((dagger.a) nVar2.b).get();
                        int iA = aVar21.a();
                        double dB = aVar21.b();
                        double dC = aVar21.c();
                        in.swiggy.android.mvvm.home.services.o oVar32 = (in.swiggy.android.mvvm.home.services.o) tVar14;
                        AppCompatActivity appCompatActivity19 = oVar32.f57674a;
                        if (oVar32.r == null) {
                            Intrinsics.l("buildConfigDataProvider");
                            throw null;
                        }
                        FragmentManager supportFragmentManager2 = appCompatActivity19.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        if (supportFragmentManager2.findFragmentByTag("cloned_app_screen") == null) {
                            ClonedAppDetectFragment clonedAppDetectFragmentC = in.swiggy.android.nux.loginlimit.h.C(iA, dB, dC);
                            if (oVar32.t().f64514f && (fragmentFindFragmentByTag = appCompatActivity19.getSupportFragmentManager().findFragmentByTag("location-splash-screen")) != null) {
                                q1 q1VarBeginTransaction3 = appCompatActivity19.getSupportFragmentManager().beginTransaction();
                                if (q1VarBeginTransaction3 != null) {
                                    q1VarBeginTransaction3.i(fragmentFindFragmentByTag);
                                    ((androidx.fragment.app.a) q1VarBeginTransaction3).p(true);
                                }
                                HomeActivity homeActivity3 = appCompatActivity19 instanceof HomeActivity ? (HomeActivity) appCompatActivity19 : null;
                                if (homeActivity3 != null && (fVarW1 = homeActivity3.w1()) != null && (frameLayout = fVarW1.U) != null) {
                                    frameLayout.removeAllViews();
                                }
                            }
                            q1 q1VarBeginTransaction4 = supportFragmentManager2.beginTransaction();
                            q1VarBeginTransaction4.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, clonedAppDetectFragmentC, "cloned_app_screen", 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction4).p(true);
                            oVar32.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar32.h().get()).c());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.mvvm.home.services.o oVar33 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar33.n();
                        AppCompatActivity appCompatActivity20 = oVar33.f57674a;
                        appCompatActivity20.getClass();
                        int i19 = IrctcActivity.I;
                        in.swiggy.android.nux.fragments.b.X(appCompatActivity20, (Bundle) obj);
                        return Unit.f87273a;
                    default:
                        ((in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get())).V((Bundle) obj);
                        return Unit.f87273a;
                }
            }
        }));
        final int i8 = 1;
        wVarV1.j4.observe(this, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.mvvm.d
            private final Object a(Object obj) {
                String strC;
                ObservableBoolean observableBoolean;
                ObservableBoolean observableBoolean2;
                i1 i1Var = (i1) obj;
                i1Var.getClass();
                dagger.a aVar2 = (dagger.a) nVar.b;
                boolean z2 = false;
                if (i1Var instanceof h1) {
                    in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                    oVar.y1 = true;
                    w wVarW = oVar.w();
                    if (wVarW != null && (observableBoolean2 = wVarW.s) != null) {
                        z2 = observableBoolean2.b;
                    }
                    if (z2) {
                        oVar.b.s(true, oVar.A1);
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar.r().get())).B.a(in.swiggy.android.discovery.pageskeleton.datamanager.d.f42028a);
                    }
                } else {
                    if (!(i1Var instanceof g1)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    t tVar = (t) aVar2.get();
                    boolean zA = ((g1) i1Var).a();
                    in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) tVar;
                    oVar2.y1 = false;
                    oVar2.b.s(false, oVar2.A1);
                    if (((in.swiggy.android.overlay.handler.b) oVar2.q().get()).e()) {
                        Object obj2 = oVar2.q().get();
                        obj2.getClass();
                        ((in.swiggy.android.overlay.handler.b) obj2).a(in.swiggy.android.overlay.data.f.f61264a, false);
                    }
                    w wVarW2 = oVar2.w();
                    if (Intrinsics.e((wVarW2 == null || (observableBoolean = wVarW2.s) == null) ? null : Boolean.valueOf(observableBoolean.b), Boolean.TRUE)) {
                        if (((in.swiggy.android.apputils.bottombar.d) oVar2.h().get()).e() && !zA && v.t(oVar2.s(), "home_page_redirection", "true")) {
                            dagger.a aVar3 = oVar2.W;
                            if (aVar3 == null) {
                                Intrinsics.l("atsService");
                                throw null;
                            }
                            in.swiggy.android.mxn.swiggyats.c cVar = ((in.swiggy.android.swiggyats.a) aVar3.get()).f64714e;
                            String str = (cVar == null || (strC = cVar.c()) == null || strC.length() == 0) ? false : true ? ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).b : null;
                            if (str != null) {
                                oVar2.q0(null, str);
                            } else {
                                oVar2.n0();
                            }
                        } else {
                            oVar2.n0();
                        }
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar2.r().get())).o();
                    }
                }
                return Unit.f87273a;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0106  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.payment.utility.placeorder.f fVar;
                w wVarW;
                in.swiggy.android.payment.utility.placeorder.f fVar2;
                w wVarW2;
                Object objE;
                String str;
                Object objE2;
                Object objE3;
                Object objE4;
                Fragment fragmentX;
                SkeletonTrigger skeletonTrigger;
                Fragment fragmentFindFragmentByTag;
                in.swiggy.android.commonapp.databinding.f fVarW1;
                FrameLayout frameLayout;
                int i9 = i8;
                boolean zO = false;
                boolean zO2 = false;
                boolean zO3 = false;
                boolean zO4 = false;
                androidx.compose.foundation.text.input.internal.n nVar2 = nVar;
                switch (i9) {
                    case 0:
                        d0 d0Var = (d0) nVar2.f4810c;
                        dagger.a aVar2 = (dagger.a) nVar2.b;
                        c1 c1Var = (c1) obj;
                        c1Var.getClass();
                        in.swiggy.android.commons.utils.w.e("HomeActivityNavigator", "listenToEventHandler " + c1Var);
                        if (c1Var instanceof x) {
                            Object obj2 = aVar2.get();
                            obj2.getClass();
                            x xVar = (x) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) obj2)).W(xVar.f57872a, null, xVar.b, "ux4-home-page", null, null, null, null);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.x0) {
                            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            in.swiggy.android.commonapp.worker.a aVarY = oVar.y();
                            AppCompatActivity appCompatActivity = oVar.f57674a;
                            Object obj3 = oVar.l().get();
                            obj3.getClass();
                            aVarY.a(appCompatActivity, (IFeatureFlags) obj3);
                        } else if (c1Var instanceof z) {
                            in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            boolean z2 = oVar2.s().getBoolean("nuxLocationSetupInProgress", false);
                            boolean z3 = oVar2.s().getBoolean("signupGiftJourneyInProgress", false);
                            boolean z4 = oVar2.s().getBoolean("nuxGiftRevealSetupInProgress", false);
                            int i10 = LoginActivityV2.O;
                            AppCompatActivity appCompatActivity2 = oVar2.f57674a;
                            appCompatActivity2.getClass();
                            Intent intent = new Intent(appCompatActivity2, (Class<?>) LoginActivityV2.class);
                            intent.addFlags(Streams.DEFAULT_BUFFER_SIZE);
                            intent.putExtra("launchNuxLocationSetup", z2);
                            intent.putExtra("showSignupGiftJourney", z3);
                            intent.putExtra("showGiftReveal", z4);
                            appCompatActivity2.startActivity(intent);
                            appCompatActivity2.finishAffinity();
                        } else if (c1Var instanceof a0) {
                            t tVar = (t) aVar2.get();
                            String str2 = ((a0) c1Var).f57553a;
                            in.swiggy.android.mvvm.home.services.o oVar3 = (in.swiggy.android.mvvm.home.services.o) tVar;
                            oVar3.getClass();
                            str2.getClass();
                            AppCompatActivity appCompatActivity3 = oVar3.f57674a;
                            if (appCompatActivity3 instanceof HomeActivity) {
                                LynxData lynxData = new LynxData(str2, true, 1123, null, null, null, false, null, 248, null);
                                int requestCode = lynxData.getRequestCode();
                                Intent intent2 = new Intent(appCompatActivity3, (Class<?>) LynxActivity.class);
                                intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                                if (requestCode == -9) {
                                    appCompatActivity3.startActivity(intent2, null);
                                } else {
                                    appCompatActivity3.startActivityForResult(intent2, requestCode, null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f();
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.h) {
                            in.swiggy.android.mvvm.home.services.o oVar4 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            if (((in.swiggy.android.mvvm.home.h) c1Var).f57578a) {
                                Fragment fragmentFindFragmentByTag2 = oVar4.f57674a.getSupportFragmentManager().findFragmentByTag("AppUpdateFragment");
                                if (fragmentFindFragmentByTag2 instanceof AppUpdateFragment) {
                                    AppUpdateFragment appUpdateFragment = (AppUpdateFragment) fragmentFindFragmentByTag2;
                                    appUpdateFragment.U = false;
                                    appUpdateFragment.dismiss();
                                }
                            } else {
                                oVar4.getClass();
                            }
                        } else if (c1Var instanceof w0) {
                            in.swiggy.android.mvvm.home.services.o oVar5 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            Window window = oVar5.f57674a.getWindow();
                            window.getClass();
                            com.facebook.internal.x.N(window, new in.swiggy.android.mvvm.home.services.m(oVar5, zO ? 1 : 0));
                        } else if (c1Var instanceof r0) {
                            in.swiggy.android.mvvm.home.services.o oVar6 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar6.getClass();
                            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("actual-splash-time"));
                            oVar6.w0(false);
                            oVar6.n();
                            AppCompatActivity appCompatActivity4 = oVar6.f57674a;
                            in.swiggy.android.splashcommon.b bVarT = oVar6.t();
                            dagger.a aVar3 = oVar6.f57677e;
                            if (aVar3 == null) {
                                Intrinsics.l("splashTimeInstrumenter");
                                throw null;
                            }
                            in.swiggy.android.menupage.service.a aVar4 = new in.swiggy.android.menupage.service.a(oVar6, 6);
                            appCompatActivity4.getClass();
                            if (appCompatActivity4.getSupportFragmentManager().findFragmentByTag("location-splash-screen") == null) {
                                boolean z5 = bVarT.c() && appCompatActivity4.getSupportFragmentManager().findFragmentByTag("cloned_app_screen") == null;
                                if (z5) {
                                    int i11 = SplashLocationFragmentRevamped.C1;
                                    fragmentX = in.swiggy.android.orderdetails.utils.b.N();
                                } else {
                                    int i12 = SplashLocationFragment.c1;
                                    fragmentX = in.swiggy.android.menupage.fragment.g.x();
                                }
                                if (z5) {
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.OverallTime);
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.Inflation);
                                    bVarT.d(true);
                                }
                                q1 q1VarBeginTransaction = appCompatActivity4.getSupportFragmentManager().beginTransaction();
                                q1VarBeginTransaction.getClass();
                                if (!z5) {
                                    q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.fragment_fade_in, in.swiggy.android.commonapp.d.slide_down, 0, 0);
                                }
                                q1VarBeginTransaction.j(in.swiggy.android.commonapp.h.home_activity_controller_container, fragmentX, "location-splash-screen");
                                androidx.camera.camera2.interop.a aVar5 = new androidx.camera.camera2.interop.a(aVar4, z5, 7);
                                if (q1VarBeginTransaction.f10775g) {
                                    defpackage.e.f("This transaction is already being added to the back stack");
                                    return null;
                                }
                                q1VarBeginTransaction.f10776h = false;
                                if (q1VarBeginTransaction.q == null) {
                                    q1VarBeginTransaction.q = new ArrayList();
                                }
                                q1VarBeginTransaction.q.add(aVar5);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            } else {
                                aVar4.invoke(Boolean.FALSE);
                            }
                            in.swiggy.android.mvvm.home.services.j jVar = oVar6.b;
                            jVar.f().X.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            jVar.f().X.setVisibility(0);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.f) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$1(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.p) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).F(((in.swiggy.android.mvvm.home.p) c1Var).f57600a);
                        } else if (c1Var instanceof z0) {
                            in.swiggy.android.mvvm.home.services.o oVar7 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar7.getClass();
                            in.swiggy.android.foodcartcommons.services.c.f0(oVar7);
                        } else if (c1Var instanceof u) {
                            t tVar2 = (t) aVar2.get();
                            u uVar = (u) c1Var;
                            boolean z6 = uVar.f57688a;
                            boolean z7 = uVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar8 = (in.swiggy.android.mvvm.home.services.o) tVar2;
                            AppCompatActivity appCompatActivity5 = oVar8.f57674a;
                            if (!oVar8.e1) {
                                oVar8.e1 = true;
                                if (z7) {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity5)) {
                                        FragmentManager supportFragmentManager = appCompatActivity5.getSupportFragmentManager();
                                        supportFragmentManager.getClass();
                                        AppUpdateFragment appUpdateFragmentO = in.swiggy.android.commonapp.navigator.e.o(!z6);
                                        if (in.swiggy.android.dodineoutwidgets.di.a.h(supportFragmentManager)) {
                                            try {
                                                q1 q1VarBeginTransaction2 = supportFragmentManager.beginTransaction();
                                                q1VarBeginTransaction2.getClass();
                                                q1VarBeginTransaction2.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, appUpdateFragmentO, "AppUpdateFragment", 1);
                                                ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                                                break;
                                            } catch (IllegalStateException unused) {
                                            }
                                        }
                                    }
                                } else {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    String str3 = ForceUpdateActivity.x;
                                    _COROUTINE.a.x(appCompatActivity5, z6);
                                    appCompatActivity5.finish();
                                }
                            }
                        } else if (c1Var instanceof o0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).e1 = false;
                        } else if (c1Var instanceof j0) {
                            in.swiggy.android.mvvm.home.services.o oVar9 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar9.n();
                            AppCompatActivity appCompatActivity6 = oVar9.f57674a;
                            appCompatActivity6.getClass();
                            int i13 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity6);
                        } else if (c1Var instanceof b0) {
                            t tVar3 = (t) aVar2.get();
                            Order order = ((b0) c1Var).f57558a;
                            in.swiggy.android.mvvm.home.services.o oVar10 = (in.swiggy.android.mvvm.home.services.o) tVar3;
                            oVar10.getClass();
                            int i14 = TrackOrderActivity.N;
                            in.swiggy.android.mxn.feature.floatingwidget.view.a.k(oVar10.f57674a, order.mOrderId, null, 12);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d) {
                            t tVar4 = (t) aVar2.get();
                            String str4 = ((in.swiggy.android.mvvm.home.d) c1Var).f57562a;
                            in.swiggy.android.mvvm.home.services.o oVar11 = (in.swiggy.android.mvvm.home.services.o) tVar4;
                            dagger.a aVar6 = oVar11.D;
                            if (aVar6 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            ((in.swiggy.android.feature.rating.b) ((in.swiggy.android.ratingkit.interfaces.a) aVar6.get())).a(oVar11.f57674a, str4 != null ? str4 : "");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.q) {
                            in.swiggy.android.mvvm.home.services.o oVar12 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar12.n();
                            AppCompatActivity appCompatActivity7 = oVar12.f57674a;
                            appCompatActivity7.getClass();
                            int i15 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity7);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.w) {
                            t tVar5 = (t) aVar2.get();
                            String str5 = ((in.swiggy.android.mvvm.home.w) c1Var).f57870a;
                            in.swiggy.android.mvvm.home.services.o oVar13 = (in.swiggy.android.mvvm.home.services.o) tVar5;
                            oVar13.getClass();
                            str5.getClass();
                            in.swiggy.android.foodcartcommons.services.c.I(oVar13, str5);
                        } else if (c1Var instanceof p0) {
                            p0 p0Var = (p0) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.p(p0Var.f57601a, p0Var.b);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.m) {
                            t tVar6 = (t) aVar2.get();
                            String str6 = ((in.swiggy.android.mvvm.home.m) c1Var).f57592a;
                            in.swiggy.android.mvvm.home.services.o oVar14 = (in.swiggy.android.mvvm.home.services.o) tVar6;
                            if (str6 != null) {
                                dagger.a aVar7 = oVar14.G;
                                if (aVar7 == null) {
                                    Intrinsics.l("deepLinkUrlUtils");
                                    throw null;
                                }
                                ((in.swiggy.android.apputils.e) aVar7.get()).a(oVar14.f57674a, str6);
                            } else {
                                oVar14.getClass();
                            }
                        } else if (c1Var instanceof v0) {
                            in.swiggy.android.mvvm.home.services.o oVar15 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar15.y();
                            AppCompatActivity appCompatActivity8 = oVar15.f57674a;
                            in.swiggy.android.repositories.interfaces.a aVar8 = oVar15.x;
                            if (aVar8 == null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            boolean zE0 = com.bumptech.glide.d.e0(((in.swiggy.android.repositories.saveablecontexts.f) aVar8).t());
                            in.swiggy.android.commons.utils.contextservice.c cVar = oVar15.H;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar).u();
                            String upperCase = Build.MANUFACTURER.toUpperCase();
                            upperCase.getClass();
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = oVar15.H;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u();
                            String strS = androidx.work.impl.model.z.s();
                            strS.getClass();
                            appCompatActivity8.getClass();
                            androidx.camera.core.impl.utils.executor.i.j0(appCompatActivity8, true, zE0, upperCase, strS);
                        } else if (c1Var instanceof r) {
                            in.swiggy.android.mvvm.home.services.o oVar16 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar16.y();
                            AppCompatActivity appCompatActivity9 = oVar16.f57674a;
                            oVar16.s();
                            Object obj4 = oVar16.l().get();
                            obj4.getClass();
                            appCompatActivity9.getClass();
                            Context applicationContext2 = appCompatActivity9.getApplicationContext();
                            applicationContext2.getClass();
                            String value = ((IFeatureFlags) obj4).getValue("use_remote_work");
                            boolean zO5 = com.facebook.appevents.j.O("true", true);
                            if (value == null) {
                                zO2 = zO5;
                            } else if (!StringsKt.T(value)) {
                                zO2 = com.facebook.appevents.j.O(value, zO5);
                            }
                            if (zO2) {
                                objE4 = androidx.work.multiprocess.p.c(applicationContext2);
                            } else {
                                objE4 = androidx.work.impl.q.e(applicationContext2);
                                objE4.getClass();
                            }
                            in.swiggy.android.commonapp.navigator.a.D(objE4);
                        } else if (c1Var instanceof c0) {
                            t tVar7 = (t) aVar2.get();
                            c0 c0Var = (c0) c1Var;
                            String str7 = c0Var.f57561a;
                            boolean z8 = c0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar17 = (in.swiggy.android.mvvm.home.services.o) tVar7;
                            oVar17.y();
                            AppCompatActivity appCompatActivity10 = oVar17.f57674a;
                            SharedPreferences sharedPreferencesS = oVar17.s();
                            Object obj5 = oVar17.l().get();
                            obj5.getClass();
                            appCompatActivity10.getClass();
                            in.swiggy.android.feature.egregiouscart.d.b0(appCompatActivity10, str7, sharedPreferencesS, z8, (IFeatureFlags) obj5);
                        } else if (c1Var instanceof h0) {
                            in.swiggy.android.mvvm.home.services.o oVar18 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar18.p1 = true;
                            in.swiggy.android.repositories.interfaces.b bVar3 = oVar18.u;
                            if (bVar3 == null) {
                                Intrinsics.l("xpExperimentContext");
                                throw null;
                            }
                            androidx.transition.o.w(bVar3);
                            if (g0.f30333f) {
                                g0.f30333f = false;
                                String string = oVar18.s().getString("FCM_KEY", "");
                                if (string == null || !com.google.android.play.core.appupdate.b.v0(string)) {
                                    FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new in.swiggy.android.menupage.provider.c(oVar18, 2)).d(new in.swiggy.android.docamerapaybill.fragments.a(24));
                                } else {
                                    in.swiggy.android.analytics.impl.a aVar9 = oVar18.f57683k;
                                    if (aVar9 == null) {
                                        Intrinsics.l("mSwiggyEventLogger");
                                        throw null;
                                    }
                                    aVar9.y(string);
                                    g0.f30334g = true;
                                }
                                in.swiggy.android.analytics.impl.a aVar10 = oVar18.f57683k;
                                if (aVar10 == null) {
                                    Intrinsics.l("mSwiggyEventLogger");
                                    throw null;
                                }
                                in.swiggy.android.repositories.interfaces.a aVar11 = oVar18.x;
                                if (aVar11 == null) {
                                    Intrinsics.l(LogSubCategory.Action.USER);
                                    throw null;
                                }
                                try {
                                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar11).T()) {
                                        g0.b = true;
                                    } else {
                                        String str8 = g0.f30336i;
                                        String str9 = g0.f30337j;
                                        try {
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).getClass();
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).h(str8, str9);
                                        } catch (Throwable th) {
                                            in.swiggy.android.analytics.impl.a.i(th);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    in.swiggy.android.commons.utils.w.l("EventLoggerSingleton", th2);
                                }
                            }
                            AppCompatActivity appCompatActivity11 = oVar18.f57674a;
                            if (oVar18.g1) {
                                oVar18.g1 = false;
                                dagger.a aVar12 = oVar18.J;
                                if (aVar12 == null) {
                                    Intrinsics.l("aggregatedLaunchLogger");
                                    throw null;
                                }
                                ((in.swiggy.android.feature.launch.a) aVar12.get()).c();
                                Context applicationContext3 = appCompatActivity11.getApplicationContext();
                                applicationContext3.getClass();
                                Object obj6 = oVar18.l().get();
                                obj6.getClass();
                                String value2 = ((IFeatureFlags) obj6).getValue("use_remote_work");
                                boolean zO6 = com.facebook.appevents.j.O("true", true);
                                if (value2 == null) {
                                    zO3 = zO6;
                                } else if (!StringsKt.T(value2)) {
                                    zO3 = com.facebook.appevents.j.O(value2, zO6);
                                }
                                if (zO3) {
                                    objE3 = androidx.work.multiprocess.p.c(applicationContext3);
                                } else {
                                    objE3 = androidx.work.impl.q.e(applicationContext3);
                                    objE3.getClass();
                                }
                                oVar18.y();
                                LayoutType layoutType = LayoutType.FOOD;
                                layoutType.getClass();
                                com.google.android.play.core.splitinstall.o.P(objE3, layoutType);
                                in.swiggy.android.foodcartcommons.services.c.f0(oVar18);
                                Context applicationContext4 = appCompatActivity11.getApplicationContext();
                                if (applicationContext4 != null && !new a1(applicationContext4).b.areNotificationsEnabled()) {
                                    in.swiggy.android.analytics.gtm.c cVarG = oVar18.o().g("pn", "pn-unsubscribe", "-", "-");
                                    cVarG.getClass();
                                    oVar18.o().d(cVarG);
                                }
                                com.facebook.internal.x.F(new androidx.work.impl.utils.g(oVar18, 13));
                            }
                            oVar18.H();
                            break;
                        } else if (c1Var instanceof u0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y0(((u0) c1Var).f57689a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.v) {
                            in.swiggy.android.mvvm.home.services.o oVar19 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity12 = oVar19.f57674a;
                            if (oVar19.s().getLong("image_cache_config", 0L) <= 0) {
                                Object obj7 = oVar19.l().get();
                                obj7.getClass();
                                String value3 = ((IFeatureFlags) obj7).getValue("use_remote_work");
                                boolean zO7 = com.facebook.appevents.j.O("true", true);
                                if (value3 == null) {
                                    zO4 = zO7;
                                } else if (!StringsKt.T(value3)) {
                                    zO4 = com.facebook.appevents.j.O(value3, zO7);
                                }
                                appCompatActivity12.getClass();
                                if (zO4) {
                                    objE2 = androidx.work.multiprocess.p.c(appCompatActivity12);
                                } else {
                                    objE2 = androidx.work.impl.q.e(appCompatActivity12);
                                    objE2.getClass();
                                }
                                oVar19.y();
                                try {
                                    kotlin.k kVar = Result.b;
                                    File cacheDir = appCompatActivity12.getCacheDir();
                                    com.facebook.appevents.iap.t.O(cacheDir != null ? new File[]{cacheDir} : null);
                                } catch (Throwable th3) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th3);
                                }
                                com.facebook.appevents.iap.t.Q(objE2);
                            }
                            break;
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.a1) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z0(((in.swiggy.android.mvvm.home.a1) c1Var).f57554a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.c) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$2(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.o) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).E();
                        } else if (c1Var instanceof q0) {
                            LifecycleOwner lifecycleOwnerC = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.c();
                            if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.e) {
                                ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwnerC)).u1()).h5();
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j) {
                                y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC)).B1();
                                Object objC = yVarB1 != null ? yVarB1.c() : null;
                                if (objC instanceof in.swiggy.android.discovery.interfaces.d) {
                                    ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) objC)).u1()).O6();
                                }
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.d) {
                                ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerC)).u1()).O6();
                            }
                        } else if (c1Var instanceof s) {
                            t tVar8 = (t) aVar2.get();
                            s sVar = (s) c1Var;
                            FeedbackLaunchItem feedbackLaunchItem = sVar.f57606a;
                            int i16 = sVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar20 = (in.swiggy.android.mvvm.home.services.o) tVar8;
                            oVar20.getClass();
                            if (feedbackLaunchItem != null) {
                                int i17 = DashActivity.n;
                                in.swiggy.android.widget.instamart.item.kit.marker.c.w(oVar20.f57674a, feedbackLaunchItem, Integer.valueOf(i16));
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.y) {
                            t tVar9 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.y yVar = (in.swiggy.android.mvvm.home.y) c1Var;
                            FeedbackOrder feedbackOrder = yVar.f57874a;
                            int i18 = yVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar21 = (in.swiggy.android.mvvm.home.services.o) tVar9;
                            dagger.a aVar13 = oVar21.D;
                            if (aVar13 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            Object obj8 = aVar13.get();
                            obj8.getClass();
                            in.swiggy.android.ratingkit.interfaces.a aVar14 = (in.swiggy.android.ratingkit.interfaces.a) obj8;
                            AppCompatActivity appCompatActivity13 = oVar21.f57674a;
                            String str10 = (feedbackOrder == null || (str = feedbackOrder.mOrderId) == null) ? "" : str;
                            EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
                            EdmRatingType edmRatingType = EdmRatingType.restaurant;
                            RatingSource ratingSource = RatingSource.HOME_CROUTON;
                            companion.getClass();
                            EdmRatingType.Companion.a(edmRatingType, ratingSource);
                            ((in.swiggy.android.feature.rating.b) aVar14).b(appCompatActivity13, str10, edmRatingType, i18, null);
                        } else if (c1Var instanceof k0) {
                            t tVar10 = (t) aVar2.get();
                            EdmPostableRating edmPostableRating = ((k0) c1Var).f57589a;
                            in.swiggy.android.mvvm.home.services.o oVar22 = (in.swiggy.android.mvvm.home.services.o) tVar10;
                            dagger.a aVar15 = oVar22.O;
                            if (aVar15 == null) {
                                Intrinsics.l("navigation");
                                throw null;
                            }
                            in.swiggy.android.navigation.a aVar16 = (in.swiggy.android.navigation.a) aVar15.get();
                            AppCompatActivity appCompatActivity14 = oVar22.f57674a;
                            edmPostableRating.getClass();
                            aVar16.getClass();
                            appCompatActivity14.getClass();
                            Context applicationContext5 = appCompatActivity14.getApplicationContext();
                            applicationContext5.getClass();
                            IFeatureFlags iFeatureFlags = aVar16.f60189j;
                            iFeatureFlags.getClass();
                            String value4 = iFeatureFlags.getValue("use_remote_work");
                            boolean zO8 = com.facebook.appevents.j.O("true", true);
                            if (value4 == null) {
                                zO = zO8;
                            } else if (!StringsKt.T(value4)) {
                                zO = com.facebook.appevents.j.O(value4, zO8);
                            }
                            if (zO) {
                                objE = androidx.work.multiprocess.p.c(applicationContext5);
                            } else {
                                objE = androidx.work.impl.q.e(applicationContext5);
                                objE.getClass();
                            }
                            in.swiggy.android.dodineoutwidgets.di.a.Q(objE, edmPostableRating);
                        } else if (c1Var instanceof i0) {
                            t tVar11 = (t) aVar2.get();
                            i0 i0Var = (i0) c1Var;
                            String str11 = i0Var.f57582a;
                            String str12 = i0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar23 = (in.swiggy.android.mvvm.home.services.o) tVar11;
                            dagger.a aVar17 = oVar23.o;
                            if (aVar17 == null) {
                                Intrinsics.l("paymentCartObjectService");
                                throw null;
                            }
                            ((in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar17.get())).a(str11, str12, "HomeActivityViewModel", "payment", oVar23.f57674a);
                        } else if (c1Var instanceof n0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z3();
                        } else if (c1Var instanceof m0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y1();
                        } else if (c1Var instanceof f0) {
                            ((in.swiggy.android.discovery.dynamicbottombar.c) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.u.getF87262a()).b(false);
                        } else if (c1Var instanceof l0) {
                            dagger.a aVar18 = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).V;
                            if (aVar18 == null) {
                                Intrinsics.l("instamartLottieLoaderHelper");
                                throw null;
                            }
                            ((in.swiggy.android.web.utility.a) aVar18.get()).a();
                        } else if (c1Var instanceof s0) {
                            in.swiggy.android.mvvm.home.services.o oVar24 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar24.i();
                            Object obj9 = oVar24.f57675c.get();
                            obj9.getClass();
                            SharedPreferences sharedPreferencesS2 = oVar24.s();
                            ChatBubbleService.y = (in.swiggy.android.tejas.apiServices.f) obj9;
                            ChatBubbleService.z = sharedPreferencesS2;
                            oVar24.i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
                        } else if (c1Var instanceof y0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.d(in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.i) {
                            in.swiggy.android.mvvm.home.services.o oVar25 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity15 = oVar25.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity15.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity = appCompatActivity15 instanceof HomeActivity ? (HomeActivity) appCompatActivity15 : null;
                                if (homeActivity != null && (fVar2 = (in.swiggy.android.payment.utility.placeorder.f) homeActivity.B1().get()) != null && (wVarW2 = oVar25.w()) != null) {
                                    dagger.a aVar19 = wVarW2.c1;
                                    if (aVar19 == null) {
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    }
                                    androidx.compose.ui.unit.a.s((SharedPreferences) aVar19.get(), "upi_payment_vpa_flow_started_time_v2");
                                    in.swiggy.android.mvvm.home.viewmodel.s sVar2 = wVarW2.F5;
                                    sVar2.getClass();
                                    fVar2.e(sVar2, "", kotlin.collections.p0.c(), null, null, "", null, false);
                                    wVarW2.S5("native", null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.j) {
                            t tVar12 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.j jVar2 = (in.swiggy.android.mvvm.home.j) c1Var;
                            String str13 = jVar2.f57583a;
                            HashMap map = jVar2.b;
                            PaymentPendingRequestPayload paymentPendingRequestPayload = jVar2.f57584c;
                            in.swiggy.android.mvvm.home.services.o oVar26 = (in.swiggy.android.mvvm.home.services.o) tVar12;
                            oVar26.getClass();
                            AppCompatActivity appCompatActivity16 = oVar26.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity16.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity2 = appCompatActivity16 instanceof HomeActivity ? (HomeActivity) appCompatActivity16 : null;
                                if (homeActivity2 != null && (fVar = (in.swiggy.android.payment.utility.placeorder.f) homeActivity2.B1().get()) != null && (wVarW = oVar26.w()) != null) {
                                    boolean zB = k.a.B(wVarW.L4());
                                    PendingPaymentRequestParams f65901d = paymentPendingRequestPayload.getF65901d();
                                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("paymentMethodName", paymentPendingRequestPayload.getF65899a()), new Pair("paymentRequestHost", paymentPendingRequestPayload.getF65901d().getB()), new Pair("paymentRequestEndpoint", paymentPendingRequestPayload.getF65901d().getF65904c()), new Pair("paymentRequestMethod", paymentPendingRequestPayload.getF65901d().getF65903a()), new Pair("paymentBusinessLine", paymentPendingRequestPayload.getB()), new Pair("paymentMarketplaceCategory", paymentPendingRequestPayload.getF65900c()));
                                    fVar.e(wVarW.F5, str13, f65901d.getF65906e(), map, f65901d.getF65907f(), f65901d.getF65903a(), linkedHashMapI, zB);
                                    wVarW.S5("web", linkedHashMapI);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.k(((in.swiggy.android.mvvm.home.g0) c1Var).f57576a);
                        } else if (c1Var instanceof e0) {
                            in.swiggy.android.mvvm.home.services.o oVar27 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar27.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar27.h().get()).c());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).m0("nux");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.l) {
                            t tVar13 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.l lVar = (in.swiggy.android.mvvm.home.l) c1Var;
                            String str14 = lVar.f57590a;
                            androidx.compose.foundation.lazy.b0 b0Var = lVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar28 = (in.swiggy.android.mvvm.home.services.o) tVar13;
                            oVar28.getClass();
                            b0Var.invoke(Boolean.valueOf(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar28.p().get())).a(oVar28.f57674a, str14)));
                            if (!com.bumptech.glide.e.E(str14)) {
                                in.swiggy.android.instamart_widgets.di.b.t();
                            }
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.b)) {
                            in.swiggy.android.mvvm.home.services.o oVar29 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar29.n();
                            AppCompatActivity appCompatActivity17 = oVar29.f57674a;
                            appCompatActivity17.getClass();
                            try {
                                int i19 = SystemCheckActivity.f66136k;
                                appCompatActivity17.startActivity(in.swiggy.android.widget.grid.rxcards.view.di.b.I(appCompatActivity17));
                                appCompatActivity17.finishAffinity();
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l("HomeActUICompService", e3);
                            }
                            break;
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.f57588a)) {
                            in.swiggy.android.tejas.apiServices.f fVar3 = (in.swiggy.android.tejas.apiServices.f) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57675c.get();
                            in.swiggy.android.tejas.oldapi.c cVar3 = new in.swiggy.android.tejas.oldapi.c(new in.swiggy.android.docamerapaybill.fragments.a(25), new in.swiggy.android.docamerapaybill.fragments.a(25));
                            in.swiggy.android.docamerapaybill.fragments.a aVar20 = new in.swiggy.android.docamerapaybill.fragments.a(26);
                            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarC = fVar3.k() ? fVar3.a().c(Collections.EMPTY_MAP) : null;
                            if (!fVar3.k()) {
                                dVarC = fVar3.a().c(Collections.EMPTY_MAP).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                            }
                            io.reactivex.d dVarJ = fVar3.j(dVarC);
                            in.swiggy.android.networkutils.e eVarI = fVar3.i(cVar3, aVar20, null);
                            dVarJ.a(eVarI);
                            fVar3.b().b(eVarI);
                        } else if (c1Var instanceof t0) {
                            in.swiggy.android.mvvm.home.services.o oVar30 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity18 = oVar30.f57674a;
                            Object obj10 = oVar30.l().get();
                            obj10.getClass();
                            in.swiggy.android.feature.fingerprint.e.t0(appCompatActivity18, (IFeatureFlags) obj10);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.e) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57674a.getWindow().setNavigationBarColor(((in.swiggy.android.mvvm.home.e) c1Var).f57566a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.n) {
                            Object obj11 = aVar2.get();
                            obj11.getClass();
                            in.swiggy.android.mvvm.home.n nVar3 = (in.swiggy.android.mvvm.home.n) c1Var;
                            in.swiggy.android.widget.clustercard.di.a.s((t) obj11, nVar3.b(), nVar3.a(), nVar3.c());
                        } else if (c1Var instanceof b1) {
                            b1 b1Var = (b1) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).B0(b1Var.a(), b1Var.b());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.t) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).P(((in.swiggy.android.mvvm.home.t) c1Var).a());
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                        eVar2.getClass();
                        in.swiggy.android.mvvm.home.services.o oVar31 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar31.getClass();
                        w wVarW3 = oVar31.w();
                        if (wVarW3 != null) {
                            skeletonTrigger = wVarW3.k4;
                            wVarW3.k4 = SkeletonTrigger.APP_STARTUP;
                            if (skeletonTrigger == null) {
                                skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                            }
                        } else {
                            skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                        }
                        LifecycleOwner lifecycleOwnerV = oVar31.v();
                        in.swiggy.android.bottombar.interfaces.f fVar4 = lifecycleOwnerV instanceof in.swiggy.android.bottombar.interfaces.f ? (in.swiggy.android.bottombar.interfaces.f) lifecycleOwnerV : null;
                        if (fVar4 != null ? ((LynxFragment) fVar4).Q1() : false) {
                            if (wVarW3 != null) {
                                wVarW3.r = true;
                            }
                            if (wVarW3 != null) {
                                skeletonTrigger.getClass();
                                wVarW3.k4 = skeletonTrigger;
                            }
                        } else {
                            in.swiggy.android.apputils.c0 c0Var2 = oVar31.c1;
                            if (c0Var2 == null) {
                                Intrinsics.l("swiggyDataSourceHandler");
                                throw null;
                            }
                            oVar31.A1 = c0Var2.h();
                            if (wVarW3 != null) {
                                in.swiggy.android.mvvm.home.viewmodel.y.a(wVarW3, eVar2, skeletonTrigger);
                            }
                        }
                        return Unit.f87273a;
                    case 2:
                        return a(obj);
                    case 3:
                        in.swiggy.android.mvvm.home.models.a aVar21 = (in.swiggy.android.mvvm.home.models.a) obj;
                        t tVar14 = (t) ((dagger.a) nVar2.b).get();
                        int iA = aVar21.a();
                        double dB = aVar21.b();
                        double dC = aVar21.c();
                        in.swiggy.android.mvvm.home.services.o oVar32 = (in.swiggy.android.mvvm.home.services.o) tVar14;
                        AppCompatActivity appCompatActivity19 = oVar32.f57674a;
                        if (oVar32.r == null) {
                            Intrinsics.l("buildConfigDataProvider");
                            throw null;
                        }
                        FragmentManager supportFragmentManager2 = appCompatActivity19.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        if (supportFragmentManager2.findFragmentByTag("cloned_app_screen") == null) {
                            ClonedAppDetectFragment clonedAppDetectFragmentC = in.swiggy.android.nux.loginlimit.h.C(iA, dB, dC);
                            if (oVar32.t().f64514f && (fragmentFindFragmentByTag = appCompatActivity19.getSupportFragmentManager().findFragmentByTag("location-splash-screen")) != null) {
                                q1 q1VarBeginTransaction3 = appCompatActivity19.getSupportFragmentManager().beginTransaction();
                                if (q1VarBeginTransaction3 != null) {
                                    q1VarBeginTransaction3.i(fragmentFindFragmentByTag);
                                    ((androidx.fragment.app.a) q1VarBeginTransaction3).p(true);
                                }
                                HomeActivity homeActivity3 = appCompatActivity19 instanceof HomeActivity ? (HomeActivity) appCompatActivity19 : null;
                                if (homeActivity3 != null && (fVarW1 = homeActivity3.w1()) != null && (frameLayout = fVarW1.U) != null) {
                                    frameLayout.removeAllViews();
                                }
                            }
                            q1 q1VarBeginTransaction4 = supportFragmentManager2.beginTransaction();
                            q1VarBeginTransaction4.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, clonedAppDetectFragmentC, "cloned_app_screen", 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction4).p(true);
                            oVar32.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar32.h().get()).c());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.mvvm.home.services.o oVar33 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar33.n();
                        AppCompatActivity appCompatActivity20 = oVar33.f57674a;
                        appCompatActivity20.getClass();
                        int i110 = IrctcActivity.I;
                        in.swiggy.android.nux.fragments.b.X(appCompatActivity20, (Bundle) obj);
                        return Unit.f87273a;
                    default:
                        ((in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get())).V((Bundle) obj);
                        return Unit.f87273a;
                }
            }
        }));
        wVarV1.t4.observe(this, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.mvvm.d
            private final Object a(Object obj) {
                String strC;
                ObservableBoolean observableBoolean;
                ObservableBoolean observableBoolean2;
                i1 i1Var = (i1) obj;
                i1Var.getClass();
                dagger.a aVar2 = (dagger.a) nVar.b;
                boolean z2 = false;
                if (i1Var instanceof h1) {
                    in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                    oVar.y1 = true;
                    w wVarW = oVar.w();
                    if (wVarW != null && (observableBoolean2 = wVarW.s) != null) {
                        z2 = observableBoolean2.b;
                    }
                    if (z2) {
                        oVar.b.s(true, oVar.A1);
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar.r().get())).B.a(in.swiggy.android.discovery.pageskeleton.datamanager.d.f42028a);
                    }
                } else {
                    if (!(i1Var instanceof g1)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    t tVar = (t) aVar2.get();
                    boolean zA = ((g1) i1Var).a();
                    in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) tVar;
                    oVar2.y1 = false;
                    oVar2.b.s(false, oVar2.A1);
                    if (((in.swiggy.android.overlay.handler.b) oVar2.q().get()).e()) {
                        Object obj2 = oVar2.q().get();
                        obj2.getClass();
                        ((in.swiggy.android.overlay.handler.b) obj2).a(in.swiggy.android.overlay.data.f.f61264a, false);
                    }
                    w wVarW2 = oVar2.w();
                    if (Intrinsics.e((wVarW2 == null || (observableBoolean = wVarW2.s) == null) ? null : Boolean.valueOf(observableBoolean.b), Boolean.TRUE)) {
                        if (((in.swiggy.android.apputils.bottombar.d) oVar2.h().get()).e() && !zA && v.t(oVar2.s(), "home_page_redirection", "true")) {
                            dagger.a aVar3 = oVar2.W;
                            if (aVar3 == null) {
                                Intrinsics.l("atsService");
                                throw null;
                            }
                            in.swiggy.android.mxn.swiggyats.c cVar = ((in.swiggy.android.swiggyats.a) aVar3.get()).f64714e;
                            String str = (cVar == null || (strC = cVar.c()) == null || strC.length() == 0) ? false : true ? ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).b : null;
                            if (str != null) {
                                oVar2.q0(null, str);
                            } else {
                                oVar2.n0();
                            }
                        } else {
                            oVar2.n0();
                        }
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar2.r().get())).o();
                    }
                }
                return Unit.f87273a;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0106  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.payment.utility.placeorder.f fVar;
                w wVarW;
                in.swiggy.android.payment.utility.placeorder.f fVar2;
                w wVarW2;
                Object objE;
                String str;
                Object objE2;
                Object objE3;
                Object objE4;
                Fragment fragmentX;
                SkeletonTrigger skeletonTrigger;
                Fragment fragmentFindFragmentByTag;
                in.swiggy.android.commonapp.databinding.f fVarW1;
                FrameLayout frameLayout;
                int i9 = i5;
                boolean zO = false;
                boolean zO2 = false;
                boolean zO3 = false;
                boolean zO4 = false;
                androidx.compose.foundation.text.input.internal.n nVar2 = nVar;
                switch (i9) {
                    case 0:
                        d0 d0Var = (d0) nVar2.f4810c;
                        dagger.a aVar2 = (dagger.a) nVar2.b;
                        c1 c1Var = (c1) obj;
                        c1Var.getClass();
                        in.swiggy.android.commons.utils.w.e("HomeActivityNavigator", "listenToEventHandler " + c1Var);
                        if (c1Var instanceof x) {
                            Object obj2 = aVar2.get();
                            obj2.getClass();
                            x xVar = (x) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) obj2)).W(xVar.f57872a, null, xVar.b, "ux4-home-page", null, null, null, null);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.x0) {
                            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            in.swiggy.android.commonapp.worker.a aVarY = oVar.y();
                            AppCompatActivity appCompatActivity = oVar.f57674a;
                            Object obj3 = oVar.l().get();
                            obj3.getClass();
                            aVarY.a(appCompatActivity, (IFeatureFlags) obj3);
                        } else if (c1Var instanceof z) {
                            in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            boolean z2 = oVar2.s().getBoolean("nuxLocationSetupInProgress", false);
                            boolean z3 = oVar2.s().getBoolean("signupGiftJourneyInProgress", false);
                            boolean z4 = oVar2.s().getBoolean("nuxGiftRevealSetupInProgress", false);
                            int i10 = LoginActivityV2.O;
                            AppCompatActivity appCompatActivity2 = oVar2.f57674a;
                            appCompatActivity2.getClass();
                            Intent intent = new Intent(appCompatActivity2, (Class<?>) LoginActivityV2.class);
                            intent.addFlags(Streams.DEFAULT_BUFFER_SIZE);
                            intent.putExtra("launchNuxLocationSetup", z2);
                            intent.putExtra("showSignupGiftJourney", z3);
                            intent.putExtra("showGiftReveal", z4);
                            appCompatActivity2.startActivity(intent);
                            appCompatActivity2.finishAffinity();
                        } else if (c1Var instanceof a0) {
                            t tVar = (t) aVar2.get();
                            String str2 = ((a0) c1Var).f57553a;
                            in.swiggy.android.mvvm.home.services.o oVar3 = (in.swiggy.android.mvvm.home.services.o) tVar;
                            oVar3.getClass();
                            str2.getClass();
                            AppCompatActivity appCompatActivity3 = oVar3.f57674a;
                            if (appCompatActivity3 instanceof HomeActivity) {
                                LynxData lynxData = new LynxData(str2, true, 1123, null, null, null, false, null, 248, null);
                                int requestCode = lynxData.getRequestCode();
                                Intent intent2 = new Intent(appCompatActivity3, (Class<?>) LynxActivity.class);
                                intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                                if (requestCode == -9) {
                                    appCompatActivity3.startActivity(intent2, null);
                                } else {
                                    appCompatActivity3.startActivityForResult(intent2, requestCode, null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f();
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.h) {
                            in.swiggy.android.mvvm.home.services.o oVar4 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            if (((in.swiggy.android.mvvm.home.h) c1Var).f57578a) {
                                Fragment fragmentFindFragmentByTag2 = oVar4.f57674a.getSupportFragmentManager().findFragmentByTag("AppUpdateFragment");
                                if (fragmentFindFragmentByTag2 instanceof AppUpdateFragment) {
                                    AppUpdateFragment appUpdateFragment = (AppUpdateFragment) fragmentFindFragmentByTag2;
                                    appUpdateFragment.U = false;
                                    appUpdateFragment.dismiss();
                                }
                            } else {
                                oVar4.getClass();
                            }
                        } else if (c1Var instanceof w0) {
                            in.swiggy.android.mvvm.home.services.o oVar5 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            Window window = oVar5.f57674a.getWindow();
                            window.getClass();
                            com.facebook.internal.x.N(window, new in.swiggy.android.mvvm.home.services.m(oVar5, zO ? 1 : 0));
                        } else if (c1Var instanceof r0) {
                            in.swiggy.android.mvvm.home.services.o oVar6 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar6.getClass();
                            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("actual-splash-time"));
                            oVar6.w0(false);
                            oVar6.n();
                            AppCompatActivity appCompatActivity4 = oVar6.f57674a;
                            in.swiggy.android.splashcommon.b bVarT = oVar6.t();
                            dagger.a aVar3 = oVar6.f57677e;
                            if (aVar3 == null) {
                                Intrinsics.l("splashTimeInstrumenter");
                                throw null;
                            }
                            in.swiggy.android.menupage.service.a aVar4 = new in.swiggy.android.menupage.service.a(oVar6, 6);
                            appCompatActivity4.getClass();
                            if (appCompatActivity4.getSupportFragmentManager().findFragmentByTag("location-splash-screen") == null) {
                                boolean z5 = bVarT.c() && appCompatActivity4.getSupportFragmentManager().findFragmentByTag("cloned_app_screen") == null;
                                if (z5) {
                                    int i11 = SplashLocationFragmentRevamped.C1;
                                    fragmentX = in.swiggy.android.orderdetails.utils.b.N();
                                } else {
                                    int i12 = SplashLocationFragment.c1;
                                    fragmentX = in.swiggy.android.menupage.fragment.g.x();
                                }
                                if (z5) {
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.OverallTime);
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.Inflation);
                                    bVarT.d(true);
                                }
                                q1 q1VarBeginTransaction = appCompatActivity4.getSupportFragmentManager().beginTransaction();
                                q1VarBeginTransaction.getClass();
                                if (!z5) {
                                    q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.fragment_fade_in, in.swiggy.android.commonapp.d.slide_down, 0, 0);
                                }
                                q1VarBeginTransaction.j(in.swiggy.android.commonapp.h.home_activity_controller_container, fragmentX, "location-splash-screen");
                                androidx.camera.camera2.interop.a aVar5 = new androidx.camera.camera2.interop.a(aVar4, z5, 7);
                                if (q1VarBeginTransaction.f10775g) {
                                    defpackage.e.f("This transaction is already being added to the back stack");
                                    return null;
                                }
                                q1VarBeginTransaction.f10776h = false;
                                if (q1VarBeginTransaction.q == null) {
                                    q1VarBeginTransaction.q = new ArrayList();
                                }
                                q1VarBeginTransaction.q.add(aVar5);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            } else {
                                aVar4.invoke(Boolean.FALSE);
                            }
                            in.swiggy.android.mvvm.home.services.j jVar = oVar6.b;
                            jVar.f().X.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            jVar.f().X.setVisibility(0);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.f) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$1(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.p) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).F(((in.swiggy.android.mvvm.home.p) c1Var).f57600a);
                        } else if (c1Var instanceof z0) {
                            in.swiggy.android.mvvm.home.services.o oVar7 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar7.getClass();
                            in.swiggy.android.foodcartcommons.services.c.f0(oVar7);
                        } else if (c1Var instanceof u) {
                            t tVar2 = (t) aVar2.get();
                            u uVar = (u) c1Var;
                            boolean z6 = uVar.f57688a;
                            boolean z7 = uVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar8 = (in.swiggy.android.mvvm.home.services.o) tVar2;
                            AppCompatActivity appCompatActivity5 = oVar8.f57674a;
                            if (!oVar8.e1) {
                                oVar8.e1 = true;
                                if (z7) {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity5)) {
                                        FragmentManager supportFragmentManager = appCompatActivity5.getSupportFragmentManager();
                                        supportFragmentManager.getClass();
                                        AppUpdateFragment appUpdateFragmentO = in.swiggy.android.commonapp.navigator.e.o(!z6);
                                        if (in.swiggy.android.dodineoutwidgets.di.a.h(supportFragmentManager)) {
                                            try {
                                                q1 q1VarBeginTransaction2 = supportFragmentManager.beginTransaction();
                                                q1VarBeginTransaction2.getClass();
                                                q1VarBeginTransaction2.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, appUpdateFragmentO, "AppUpdateFragment", 1);
                                                ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                                                break;
                                            } catch (IllegalStateException unused) {
                                            }
                                        }
                                    }
                                } else {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    String str3 = ForceUpdateActivity.x;
                                    _COROUTINE.a.x(appCompatActivity5, z6);
                                    appCompatActivity5.finish();
                                }
                            }
                        } else if (c1Var instanceof o0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).e1 = false;
                        } else if (c1Var instanceof j0) {
                            in.swiggy.android.mvvm.home.services.o oVar9 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar9.n();
                            AppCompatActivity appCompatActivity6 = oVar9.f57674a;
                            appCompatActivity6.getClass();
                            int i13 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity6);
                        } else if (c1Var instanceof b0) {
                            t tVar3 = (t) aVar2.get();
                            Order order = ((b0) c1Var).f57558a;
                            in.swiggy.android.mvvm.home.services.o oVar10 = (in.swiggy.android.mvvm.home.services.o) tVar3;
                            oVar10.getClass();
                            int i14 = TrackOrderActivity.N;
                            in.swiggy.android.mxn.feature.floatingwidget.view.a.k(oVar10.f57674a, order.mOrderId, null, 12);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d) {
                            t tVar4 = (t) aVar2.get();
                            String str4 = ((in.swiggy.android.mvvm.home.d) c1Var).f57562a;
                            in.swiggy.android.mvvm.home.services.o oVar11 = (in.swiggy.android.mvvm.home.services.o) tVar4;
                            dagger.a aVar6 = oVar11.D;
                            if (aVar6 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            ((in.swiggy.android.feature.rating.b) ((in.swiggy.android.ratingkit.interfaces.a) aVar6.get())).a(oVar11.f57674a, str4 != null ? str4 : "");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.q) {
                            in.swiggy.android.mvvm.home.services.o oVar12 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar12.n();
                            AppCompatActivity appCompatActivity7 = oVar12.f57674a;
                            appCompatActivity7.getClass();
                            int i15 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity7);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.w) {
                            t tVar5 = (t) aVar2.get();
                            String str5 = ((in.swiggy.android.mvvm.home.w) c1Var).f57870a;
                            in.swiggy.android.mvvm.home.services.o oVar13 = (in.swiggy.android.mvvm.home.services.o) tVar5;
                            oVar13.getClass();
                            str5.getClass();
                            in.swiggy.android.foodcartcommons.services.c.I(oVar13, str5);
                        } else if (c1Var instanceof p0) {
                            p0 p0Var = (p0) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.p(p0Var.f57601a, p0Var.b);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.m) {
                            t tVar6 = (t) aVar2.get();
                            String str6 = ((in.swiggy.android.mvvm.home.m) c1Var).f57592a;
                            in.swiggy.android.mvvm.home.services.o oVar14 = (in.swiggy.android.mvvm.home.services.o) tVar6;
                            if (str6 != null) {
                                dagger.a aVar7 = oVar14.G;
                                if (aVar7 == null) {
                                    Intrinsics.l("deepLinkUrlUtils");
                                    throw null;
                                }
                                ((in.swiggy.android.apputils.e) aVar7.get()).a(oVar14.f57674a, str6);
                            } else {
                                oVar14.getClass();
                            }
                        } else if (c1Var instanceof v0) {
                            in.swiggy.android.mvvm.home.services.o oVar15 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar15.y();
                            AppCompatActivity appCompatActivity8 = oVar15.f57674a;
                            in.swiggy.android.repositories.interfaces.a aVar8 = oVar15.x;
                            if (aVar8 == null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            boolean zE0 = com.bumptech.glide.d.e0(((in.swiggy.android.repositories.saveablecontexts.f) aVar8).t());
                            in.swiggy.android.commons.utils.contextservice.c cVar = oVar15.H;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar).u();
                            String upperCase = Build.MANUFACTURER.toUpperCase();
                            upperCase.getClass();
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = oVar15.H;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u();
                            String strS = androidx.work.impl.model.z.s();
                            strS.getClass();
                            appCompatActivity8.getClass();
                            androidx.camera.core.impl.utils.executor.i.j0(appCompatActivity8, true, zE0, upperCase, strS);
                        } else if (c1Var instanceof r) {
                            in.swiggy.android.mvvm.home.services.o oVar16 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar16.y();
                            AppCompatActivity appCompatActivity9 = oVar16.f57674a;
                            oVar16.s();
                            Object obj4 = oVar16.l().get();
                            obj4.getClass();
                            appCompatActivity9.getClass();
                            Context applicationContext2 = appCompatActivity9.getApplicationContext();
                            applicationContext2.getClass();
                            String value = ((IFeatureFlags) obj4).getValue("use_remote_work");
                            boolean zO5 = com.facebook.appevents.j.O("true", true);
                            if (value == null) {
                                zO2 = zO5;
                            } else if (!StringsKt.T(value)) {
                                zO2 = com.facebook.appevents.j.O(value, zO5);
                            }
                            if (zO2) {
                                objE4 = androidx.work.multiprocess.p.c(applicationContext2);
                            } else {
                                objE4 = androidx.work.impl.q.e(applicationContext2);
                                objE4.getClass();
                            }
                            in.swiggy.android.commonapp.navigator.a.D(objE4);
                        } else if (c1Var instanceof c0) {
                            t tVar7 = (t) aVar2.get();
                            c0 c0Var = (c0) c1Var;
                            String str7 = c0Var.f57561a;
                            boolean z8 = c0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar17 = (in.swiggy.android.mvvm.home.services.o) tVar7;
                            oVar17.y();
                            AppCompatActivity appCompatActivity10 = oVar17.f57674a;
                            SharedPreferences sharedPreferencesS = oVar17.s();
                            Object obj5 = oVar17.l().get();
                            obj5.getClass();
                            appCompatActivity10.getClass();
                            in.swiggy.android.feature.egregiouscart.d.b0(appCompatActivity10, str7, sharedPreferencesS, z8, (IFeatureFlags) obj5);
                        } else if (c1Var instanceof h0) {
                            in.swiggy.android.mvvm.home.services.o oVar18 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar18.p1 = true;
                            in.swiggy.android.repositories.interfaces.b bVar3 = oVar18.u;
                            if (bVar3 == null) {
                                Intrinsics.l("xpExperimentContext");
                                throw null;
                            }
                            androidx.transition.o.w(bVar3);
                            if (g0.f30333f) {
                                g0.f30333f = false;
                                String string = oVar18.s().getString("FCM_KEY", "");
                                if (string == null || !com.google.android.play.core.appupdate.b.v0(string)) {
                                    FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new in.swiggy.android.menupage.provider.c(oVar18, 2)).d(new in.swiggy.android.docamerapaybill.fragments.a(24));
                                } else {
                                    in.swiggy.android.analytics.impl.a aVar9 = oVar18.f57683k;
                                    if (aVar9 == null) {
                                        Intrinsics.l("mSwiggyEventLogger");
                                        throw null;
                                    }
                                    aVar9.y(string);
                                    g0.f30334g = true;
                                }
                                in.swiggy.android.analytics.impl.a aVar10 = oVar18.f57683k;
                                if (aVar10 == null) {
                                    Intrinsics.l("mSwiggyEventLogger");
                                    throw null;
                                }
                                in.swiggy.android.repositories.interfaces.a aVar11 = oVar18.x;
                                if (aVar11 == null) {
                                    Intrinsics.l(LogSubCategory.Action.USER);
                                    throw null;
                                }
                                try {
                                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar11).T()) {
                                        g0.b = true;
                                    } else {
                                        String str8 = g0.f30336i;
                                        String str9 = g0.f30337j;
                                        try {
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).getClass();
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).h(str8, str9);
                                        } catch (Throwable th) {
                                            in.swiggy.android.analytics.impl.a.i(th);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    in.swiggy.android.commons.utils.w.l("EventLoggerSingleton", th2);
                                }
                            }
                            AppCompatActivity appCompatActivity11 = oVar18.f57674a;
                            if (oVar18.g1) {
                                oVar18.g1 = false;
                                dagger.a aVar12 = oVar18.J;
                                if (aVar12 == null) {
                                    Intrinsics.l("aggregatedLaunchLogger");
                                    throw null;
                                }
                                ((in.swiggy.android.feature.launch.a) aVar12.get()).c();
                                Context applicationContext3 = appCompatActivity11.getApplicationContext();
                                applicationContext3.getClass();
                                Object obj6 = oVar18.l().get();
                                obj6.getClass();
                                String value2 = ((IFeatureFlags) obj6).getValue("use_remote_work");
                                boolean zO6 = com.facebook.appevents.j.O("true", true);
                                if (value2 == null) {
                                    zO3 = zO6;
                                } else if (!StringsKt.T(value2)) {
                                    zO3 = com.facebook.appevents.j.O(value2, zO6);
                                }
                                if (zO3) {
                                    objE3 = androidx.work.multiprocess.p.c(applicationContext3);
                                } else {
                                    objE3 = androidx.work.impl.q.e(applicationContext3);
                                    objE3.getClass();
                                }
                                oVar18.y();
                                LayoutType layoutType = LayoutType.FOOD;
                                layoutType.getClass();
                                com.google.android.play.core.splitinstall.o.P(objE3, layoutType);
                                in.swiggy.android.foodcartcommons.services.c.f0(oVar18);
                                Context applicationContext4 = appCompatActivity11.getApplicationContext();
                                if (applicationContext4 != null && !new a1(applicationContext4).b.areNotificationsEnabled()) {
                                    in.swiggy.android.analytics.gtm.c cVarG = oVar18.o().g("pn", "pn-unsubscribe", "-", "-");
                                    cVarG.getClass();
                                    oVar18.o().d(cVarG);
                                }
                                com.facebook.internal.x.F(new androidx.work.impl.utils.g(oVar18, 13));
                            }
                            oVar18.H();
                            break;
                        } else if (c1Var instanceof u0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y0(((u0) c1Var).f57689a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.v) {
                            in.swiggy.android.mvvm.home.services.o oVar19 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity12 = oVar19.f57674a;
                            if (oVar19.s().getLong("image_cache_config", 0L) <= 0) {
                                Object obj7 = oVar19.l().get();
                                obj7.getClass();
                                String value3 = ((IFeatureFlags) obj7).getValue("use_remote_work");
                                boolean zO7 = com.facebook.appevents.j.O("true", true);
                                if (value3 == null) {
                                    zO4 = zO7;
                                } else if (!StringsKt.T(value3)) {
                                    zO4 = com.facebook.appevents.j.O(value3, zO7);
                                }
                                appCompatActivity12.getClass();
                                if (zO4) {
                                    objE2 = androidx.work.multiprocess.p.c(appCompatActivity12);
                                } else {
                                    objE2 = androidx.work.impl.q.e(appCompatActivity12);
                                    objE2.getClass();
                                }
                                oVar19.y();
                                try {
                                    kotlin.k kVar = Result.b;
                                    File cacheDir = appCompatActivity12.getCacheDir();
                                    com.facebook.appevents.iap.t.O(cacheDir != null ? new File[]{cacheDir} : null);
                                } catch (Throwable th3) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th3);
                                }
                                com.facebook.appevents.iap.t.Q(objE2);
                            }
                            break;
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.a1) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z0(((in.swiggy.android.mvvm.home.a1) c1Var).f57554a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.c) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$2(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.o) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).E();
                        } else if (c1Var instanceof q0) {
                            LifecycleOwner lifecycleOwnerC = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.c();
                            if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.e) {
                                ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwnerC)).u1()).h5();
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j) {
                                y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC)).B1();
                                Object objC = yVarB1 != null ? yVarB1.c() : null;
                                if (objC instanceof in.swiggy.android.discovery.interfaces.d) {
                                    ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) objC)).u1()).O6();
                                }
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.d) {
                                ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerC)).u1()).O6();
                            }
                        } else if (c1Var instanceof s) {
                            t tVar8 = (t) aVar2.get();
                            s sVar = (s) c1Var;
                            FeedbackLaunchItem feedbackLaunchItem = sVar.f57606a;
                            int i16 = sVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar20 = (in.swiggy.android.mvvm.home.services.o) tVar8;
                            oVar20.getClass();
                            if (feedbackLaunchItem != null) {
                                int i17 = DashActivity.n;
                                in.swiggy.android.widget.instamart.item.kit.marker.c.w(oVar20.f57674a, feedbackLaunchItem, Integer.valueOf(i16));
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.y) {
                            t tVar9 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.y yVar = (in.swiggy.android.mvvm.home.y) c1Var;
                            FeedbackOrder feedbackOrder = yVar.f57874a;
                            int i18 = yVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar21 = (in.swiggy.android.mvvm.home.services.o) tVar9;
                            dagger.a aVar13 = oVar21.D;
                            if (aVar13 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            Object obj8 = aVar13.get();
                            obj8.getClass();
                            in.swiggy.android.ratingkit.interfaces.a aVar14 = (in.swiggy.android.ratingkit.interfaces.a) obj8;
                            AppCompatActivity appCompatActivity13 = oVar21.f57674a;
                            String str10 = (feedbackOrder == null || (str = feedbackOrder.mOrderId) == null) ? "" : str;
                            EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
                            EdmRatingType edmRatingType = EdmRatingType.restaurant;
                            RatingSource ratingSource = RatingSource.HOME_CROUTON;
                            companion.getClass();
                            EdmRatingType.Companion.a(edmRatingType, ratingSource);
                            ((in.swiggy.android.feature.rating.b) aVar14).b(appCompatActivity13, str10, edmRatingType, i18, null);
                        } else if (c1Var instanceof k0) {
                            t tVar10 = (t) aVar2.get();
                            EdmPostableRating edmPostableRating = ((k0) c1Var).f57589a;
                            in.swiggy.android.mvvm.home.services.o oVar22 = (in.swiggy.android.mvvm.home.services.o) tVar10;
                            dagger.a aVar15 = oVar22.O;
                            if (aVar15 == null) {
                                Intrinsics.l("navigation");
                                throw null;
                            }
                            in.swiggy.android.navigation.a aVar16 = (in.swiggy.android.navigation.a) aVar15.get();
                            AppCompatActivity appCompatActivity14 = oVar22.f57674a;
                            edmPostableRating.getClass();
                            aVar16.getClass();
                            appCompatActivity14.getClass();
                            Context applicationContext5 = appCompatActivity14.getApplicationContext();
                            applicationContext5.getClass();
                            IFeatureFlags iFeatureFlags = aVar16.f60189j;
                            iFeatureFlags.getClass();
                            String value4 = iFeatureFlags.getValue("use_remote_work");
                            boolean zO8 = com.facebook.appevents.j.O("true", true);
                            if (value4 == null) {
                                zO = zO8;
                            } else if (!StringsKt.T(value4)) {
                                zO = com.facebook.appevents.j.O(value4, zO8);
                            }
                            if (zO) {
                                objE = androidx.work.multiprocess.p.c(applicationContext5);
                            } else {
                                objE = androidx.work.impl.q.e(applicationContext5);
                                objE.getClass();
                            }
                            in.swiggy.android.dodineoutwidgets.di.a.Q(objE, edmPostableRating);
                        } else if (c1Var instanceof i0) {
                            t tVar11 = (t) aVar2.get();
                            i0 i0Var = (i0) c1Var;
                            String str11 = i0Var.f57582a;
                            String str12 = i0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar23 = (in.swiggy.android.mvvm.home.services.o) tVar11;
                            dagger.a aVar17 = oVar23.o;
                            if (aVar17 == null) {
                                Intrinsics.l("paymentCartObjectService");
                                throw null;
                            }
                            ((in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar17.get())).a(str11, str12, "HomeActivityViewModel", "payment", oVar23.f57674a);
                        } else if (c1Var instanceof n0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z3();
                        } else if (c1Var instanceof m0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y1();
                        } else if (c1Var instanceof f0) {
                            ((in.swiggy.android.discovery.dynamicbottombar.c) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.u.getF87262a()).b(false);
                        } else if (c1Var instanceof l0) {
                            dagger.a aVar18 = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).V;
                            if (aVar18 == null) {
                                Intrinsics.l("instamartLottieLoaderHelper");
                                throw null;
                            }
                            ((in.swiggy.android.web.utility.a) aVar18.get()).a();
                        } else if (c1Var instanceof s0) {
                            in.swiggy.android.mvvm.home.services.o oVar24 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar24.i();
                            Object obj9 = oVar24.f57675c.get();
                            obj9.getClass();
                            SharedPreferences sharedPreferencesS2 = oVar24.s();
                            ChatBubbleService.y = (in.swiggy.android.tejas.apiServices.f) obj9;
                            ChatBubbleService.z = sharedPreferencesS2;
                            oVar24.i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
                        } else if (c1Var instanceof y0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.d(in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.i) {
                            in.swiggy.android.mvvm.home.services.o oVar25 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity15 = oVar25.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity15.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity = appCompatActivity15 instanceof HomeActivity ? (HomeActivity) appCompatActivity15 : null;
                                if (homeActivity != null && (fVar2 = (in.swiggy.android.payment.utility.placeorder.f) homeActivity.B1().get()) != null && (wVarW2 = oVar25.w()) != null) {
                                    dagger.a aVar19 = wVarW2.c1;
                                    if (aVar19 == null) {
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    }
                                    androidx.compose.ui.unit.a.s((SharedPreferences) aVar19.get(), "upi_payment_vpa_flow_started_time_v2");
                                    in.swiggy.android.mvvm.home.viewmodel.s sVar2 = wVarW2.F5;
                                    sVar2.getClass();
                                    fVar2.e(sVar2, "", kotlin.collections.p0.c(), null, null, "", null, false);
                                    wVarW2.S5("native", null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.j) {
                            t tVar12 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.j jVar2 = (in.swiggy.android.mvvm.home.j) c1Var;
                            String str13 = jVar2.f57583a;
                            HashMap map = jVar2.b;
                            PaymentPendingRequestPayload paymentPendingRequestPayload = jVar2.f57584c;
                            in.swiggy.android.mvvm.home.services.o oVar26 = (in.swiggy.android.mvvm.home.services.o) tVar12;
                            oVar26.getClass();
                            AppCompatActivity appCompatActivity16 = oVar26.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity16.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity2 = appCompatActivity16 instanceof HomeActivity ? (HomeActivity) appCompatActivity16 : null;
                                if (homeActivity2 != null && (fVar = (in.swiggy.android.payment.utility.placeorder.f) homeActivity2.B1().get()) != null && (wVarW = oVar26.w()) != null) {
                                    boolean zB = k.a.B(wVarW.L4());
                                    PendingPaymentRequestParams f65901d = paymentPendingRequestPayload.getF65901d();
                                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("paymentMethodName", paymentPendingRequestPayload.getF65899a()), new Pair("paymentRequestHost", paymentPendingRequestPayload.getF65901d().getB()), new Pair("paymentRequestEndpoint", paymentPendingRequestPayload.getF65901d().getF65904c()), new Pair("paymentRequestMethod", paymentPendingRequestPayload.getF65901d().getF65903a()), new Pair("paymentBusinessLine", paymentPendingRequestPayload.getB()), new Pair("paymentMarketplaceCategory", paymentPendingRequestPayload.getF65900c()));
                                    fVar.e(wVarW.F5, str13, f65901d.getF65906e(), map, f65901d.getF65907f(), f65901d.getF65903a(), linkedHashMapI, zB);
                                    wVarW.S5("web", linkedHashMapI);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.k(((in.swiggy.android.mvvm.home.g0) c1Var).f57576a);
                        } else if (c1Var instanceof e0) {
                            in.swiggy.android.mvvm.home.services.o oVar27 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar27.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar27.h().get()).c());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).m0("nux");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.l) {
                            t tVar13 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.l lVar = (in.swiggy.android.mvvm.home.l) c1Var;
                            String str14 = lVar.f57590a;
                            androidx.compose.foundation.lazy.b0 b0Var = lVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar28 = (in.swiggy.android.mvvm.home.services.o) tVar13;
                            oVar28.getClass();
                            b0Var.invoke(Boolean.valueOf(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar28.p().get())).a(oVar28.f57674a, str14)));
                            if (!com.bumptech.glide.e.E(str14)) {
                                in.swiggy.android.instamart_widgets.di.b.t();
                            }
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.b)) {
                            in.swiggy.android.mvvm.home.services.o oVar29 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar29.n();
                            AppCompatActivity appCompatActivity17 = oVar29.f57674a;
                            appCompatActivity17.getClass();
                            try {
                                int i19 = SystemCheckActivity.f66136k;
                                appCompatActivity17.startActivity(in.swiggy.android.widget.grid.rxcards.view.di.b.I(appCompatActivity17));
                                appCompatActivity17.finishAffinity();
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l("HomeActUICompService", e3);
                            }
                            break;
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.f57588a)) {
                            in.swiggy.android.tejas.apiServices.f fVar3 = (in.swiggy.android.tejas.apiServices.f) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57675c.get();
                            in.swiggy.android.tejas.oldapi.c cVar3 = new in.swiggy.android.tejas.oldapi.c(new in.swiggy.android.docamerapaybill.fragments.a(25), new in.swiggy.android.docamerapaybill.fragments.a(25));
                            in.swiggy.android.docamerapaybill.fragments.a aVar20 = new in.swiggy.android.docamerapaybill.fragments.a(26);
                            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarC = fVar3.k() ? fVar3.a().c(Collections.EMPTY_MAP) : null;
                            if (!fVar3.k()) {
                                dVarC = fVar3.a().c(Collections.EMPTY_MAP).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                            }
                            io.reactivex.d dVarJ = fVar3.j(dVarC);
                            in.swiggy.android.networkutils.e eVarI = fVar3.i(cVar3, aVar20, null);
                            dVarJ.a(eVarI);
                            fVar3.b().b(eVarI);
                        } else if (c1Var instanceof t0) {
                            in.swiggy.android.mvvm.home.services.o oVar30 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity18 = oVar30.f57674a;
                            Object obj10 = oVar30.l().get();
                            obj10.getClass();
                            in.swiggy.android.feature.fingerprint.e.t0(appCompatActivity18, (IFeatureFlags) obj10);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.e) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57674a.getWindow().setNavigationBarColor(((in.swiggy.android.mvvm.home.e) c1Var).f57566a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.n) {
                            Object obj11 = aVar2.get();
                            obj11.getClass();
                            in.swiggy.android.mvvm.home.n nVar3 = (in.swiggy.android.mvvm.home.n) c1Var;
                            in.swiggy.android.widget.clustercard.di.a.s((t) obj11, nVar3.b(), nVar3.a(), nVar3.c());
                        } else if (c1Var instanceof b1) {
                            b1 b1Var = (b1) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).B0(b1Var.a(), b1Var.b());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.t) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).P(((in.swiggy.android.mvvm.home.t) c1Var).a());
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                        eVar2.getClass();
                        in.swiggy.android.mvvm.home.services.o oVar31 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar31.getClass();
                        w wVarW3 = oVar31.w();
                        if (wVarW3 != null) {
                            skeletonTrigger = wVarW3.k4;
                            wVarW3.k4 = SkeletonTrigger.APP_STARTUP;
                            if (skeletonTrigger == null) {
                                skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                            }
                        } else {
                            skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                        }
                        LifecycleOwner lifecycleOwnerV = oVar31.v();
                        in.swiggy.android.bottombar.interfaces.f fVar4 = lifecycleOwnerV instanceof in.swiggy.android.bottombar.interfaces.f ? (in.swiggy.android.bottombar.interfaces.f) lifecycleOwnerV : null;
                        if (fVar4 != null ? ((LynxFragment) fVar4).Q1() : false) {
                            if (wVarW3 != null) {
                                wVarW3.r = true;
                            }
                            if (wVarW3 != null) {
                                skeletonTrigger.getClass();
                                wVarW3.k4 = skeletonTrigger;
                            }
                        } else {
                            in.swiggy.android.apputils.c0 c0Var2 = oVar31.c1;
                            if (c0Var2 == null) {
                                Intrinsics.l("swiggyDataSourceHandler");
                                throw null;
                            }
                            oVar31.A1 = c0Var2.h();
                            if (wVarW3 != null) {
                                in.swiggy.android.mvvm.home.viewmodel.y.a(wVarW3, eVar2, skeletonTrigger);
                            }
                        }
                        return Unit.f87273a;
                    case 2:
                        return a(obj);
                    case 3:
                        in.swiggy.android.mvvm.home.models.a aVar21 = (in.swiggy.android.mvvm.home.models.a) obj;
                        t tVar14 = (t) ((dagger.a) nVar2.b).get();
                        int iA = aVar21.a();
                        double dB = aVar21.b();
                        double dC = aVar21.c();
                        in.swiggy.android.mvvm.home.services.o oVar32 = (in.swiggy.android.mvvm.home.services.o) tVar14;
                        AppCompatActivity appCompatActivity19 = oVar32.f57674a;
                        if (oVar32.r == null) {
                            Intrinsics.l("buildConfigDataProvider");
                            throw null;
                        }
                        FragmentManager supportFragmentManager2 = appCompatActivity19.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        if (supportFragmentManager2.findFragmentByTag("cloned_app_screen") == null) {
                            ClonedAppDetectFragment clonedAppDetectFragmentC = in.swiggy.android.nux.loginlimit.h.C(iA, dB, dC);
                            if (oVar32.t().f64514f && (fragmentFindFragmentByTag = appCompatActivity19.getSupportFragmentManager().findFragmentByTag("location-splash-screen")) != null) {
                                q1 q1VarBeginTransaction3 = appCompatActivity19.getSupportFragmentManager().beginTransaction();
                                if (q1VarBeginTransaction3 != null) {
                                    q1VarBeginTransaction3.i(fragmentFindFragmentByTag);
                                    ((androidx.fragment.app.a) q1VarBeginTransaction3).p(true);
                                }
                                HomeActivity homeActivity3 = appCompatActivity19 instanceof HomeActivity ? (HomeActivity) appCompatActivity19 : null;
                                if (homeActivity3 != null && (fVarW1 = homeActivity3.w1()) != null && (frameLayout = fVarW1.U) != null) {
                                    frameLayout.removeAllViews();
                                }
                            }
                            q1 q1VarBeginTransaction4 = supportFragmentManager2.beginTransaction();
                            q1VarBeginTransaction4.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, clonedAppDetectFragmentC, "cloned_app_screen", 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction4).p(true);
                            oVar32.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar32.h().get()).c());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.mvvm.home.services.o oVar33 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar33.n();
                        AppCompatActivity appCompatActivity20 = oVar33.f57674a;
                        appCompatActivity20.getClass();
                        int i110 = IrctcActivity.I;
                        in.swiggy.android.nux.fragments.b.X(appCompatActivity20, (Bundle) obj);
                        return Unit.f87273a;
                    default:
                        ((in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get())).V((Bundle) obj);
                        return Unit.f87273a;
                }
            }
        }));
        wVarV1.o4.observe(this, new androidx.navigation.fragment.j(i8, new Function1() { // from class: in.swiggy.android.mvvm.d
            private final Object a(Object obj) {
                String strC;
                ObservableBoolean observableBoolean;
                ObservableBoolean observableBoolean2;
                i1 i1Var = (i1) obj;
                i1Var.getClass();
                dagger.a aVar2 = (dagger.a) nVar.b;
                boolean z2 = false;
                if (i1Var instanceof h1) {
                    in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                    oVar.y1 = true;
                    w wVarW = oVar.w();
                    if (wVarW != null && (observableBoolean2 = wVarW.s) != null) {
                        z2 = observableBoolean2.b;
                    }
                    if (z2) {
                        oVar.b.s(true, oVar.A1);
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar.r().get())).B.a(in.swiggy.android.discovery.pageskeleton.datamanager.d.f42028a);
                    }
                } else {
                    if (!(i1Var instanceof g1)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    t tVar = (t) aVar2.get();
                    boolean zA = ((g1) i1Var).a();
                    in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) tVar;
                    oVar2.y1 = false;
                    oVar2.b.s(false, oVar2.A1);
                    if (((in.swiggy.android.overlay.handler.b) oVar2.q().get()).e()) {
                        Object obj2 = oVar2.q().get();
                        obj2.getClass();
                        ((in.swiggy.android.overlay.handler.b) obj2).a(in.swiggy.android.overlay.data.f.f61264a, false);
                    }
                    w wVarW2 = oVar2.w();
                    if (Intrinsics.e((wVarW2 == null || (observableBoolean = wVarW2.s) == null) ? null : Boolean.valueOf(observableBoolean.b), Boolean.TRUE)) {
                        if (((in.swiggy.android.apputils.bottombar.d) oVar2.h().get()).e() && !zA && v.t(oVar2.s(), "home_page_redirection", "true")) {
                            dagger.a aVar3 = oVar2.W;
                            if (aVar3 == null) {
                                Intrinsics.l("atsService");
                                throw null;
                            }
                            in.swiggy.android.mxn.swiggyats.c cVar = ((in.swiggy.android.swiggyats.a) aVar3.get()).f64714e;
                            String str = (cVar == null || (strC = cVar.c()) == null || strC.length() == 0) ? false : true ? ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).b : null;
                            if (str != null) {
                                oVar2.q0(null, str);
                            } else {
                                oVar2.n0();
                            }
                        } else {
                            oVar2.n0();
                        }
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar2.r().get())).o();
                    }
                }
                return Unit.f87273a;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0106  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.payment.utility.placeorder.f fVar;
                w wVarW;
                in.swiggy.android.payment.utility.placeorder.f fVar2;
                w wVarW2;
                Object objE;
                String str;
                Object objE2;
                Object objE3;
                Object objE4;
                Fragment fragmentX;
                SkeletonTrigger skeletonTrigger;
                Fragment fragmentFindFragmentByTag;
                in.swiggy.android.commonapp.databinding.f fVarW1;
                FrameLayout frameLayout;
                int i9 = i7;
                boolean zO = false;
                boolean zO2 = false;
                boolean zO3 = false;
                boolean zO4 = false;
                androidx.compose.foundation.text.input.internal.n nVar2 = nVar;
                switch (i9) {
                    case 0:
                        d0 d0Var = (d0) nVar2.f4810c;
                        dagger.a aVar2 = (dagger.a) nVar2.b;
                        c1 c1Var = (c1) obj;
                        c1Var.getClass();
                        in.swiggy.android.commons.utils.w.e("HomeActivityNavigator", "listenToEventHandler " + c1Var);
                        if (c1Var instanceof x) {
                            Object obj2 = aVar2.get();
                            obj2.getClass();
                            x xVar = (x) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) obj2)).W(xVar.f57872a, null, xVar.b, "ux4-home-page", null, null, null, null);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.x0) {
                            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            in.swiggy.android.commonapp.worker.a aVarY = oVar.y();
                            AppCompatActivity appCompatActivity = oVar.f57674a;
                            Object obj3 = oVar.l().get();
                            obj3.getClass();
                            aVarY.a(appCompatActivity, (IFeatureFlags) obj3);
                        } else if (c1Var instanceof z) {
                            in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            boolean z2 = oVar2.s().getBoolean("nuxLocationSetupInProgress", false);
                            boolean z3 = oVar2.s().getBoolean("signupGiftJourneyInProgress", false);
                            boolean z4 = oVar2.s().getBoolean("nuxGiftRevealSetupInProgress", false);
                            int i10 = LoginActivityV2.O;
                            AppCompatActivity appCompatActivity2 = oVar2.f57674a;
                            appCompatActivity2.getClass();
                            Intent intent = new Intent(appCompatActivity2, (Class<?>) LoginActivityV2.class);
                            intent.addFlags(Streams.DEFAULT_BUFFER_SIZE);
                            intent.putExtra("launchNuxLocationSetup", z2);
                            intent.putExtra("showSignupGiftJourney", z3);
                            intent.putExtra("showGiftReveal", z4);
                            appCompatActivity2.startActivity(intent);
                            appCompatActivity2.finishAffinity();
                        } else if (c1Var instanceof a0) {
                            t tVar = (t) aVar2.get();
                            String str2 = ((a0) c1Var).f57553a;
                            in.swiggy.android.mvvm.home.services.o oVar3 = (in.swiggy.android.mvvm.home.services.o) tVar;
                            oVar3.getClass();
                            str2.getClass();
                            AppCompatActivity appCompatActivity3 = oVar3.f57674a;
                            if (appCompatActivity3 instanceof HomeActivity) {
                                LynxData lynxData = new LynxData(str2, true, 1123, null, null, null, false, null, 248, null);
                                int requestCode = lynxData.getRequestCode();
                                Intent intent2 = new Intent(appCompatActivity3, (Class<?>) LynxActivity.class);
                                intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                                if (requestCode == -9) {
                                    appCompatActivity3.startActivity(intent2, null);
                                } else {
                                    appCompatActivity3.startActivityForResult(intent2, requestCode, null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f();
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.h) {
                            in.swiggy.android.mvvm.home.services.o oVar4 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            if (((in.swiggy.android.mvvm.home.h) c1Var).f57578a) {
                                Fragment fragmentFindFragmentByTag2 = oVar4.f57674a.getSupportFragmentManager().findFragmentByTag("AppUpdateFragment");
                                if (fragmentFindFragmentByTag2 instanceof AppUpdateFragment) {
                                    AppUpdateFragment appUpdateFragment = (AppUpdateFragment) fragmentFindFragmentByTag2;
                                    appUpdateFragment.U = false;
                                    appUpdateFragment.dismiss();
                                }
                            } else {
                                oVar4.getClass();
                            }
                        } else if (c1Var instanceof w0) {
                            in.swiggy.android.mvvm.home.services.o oVar5 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            Window window = oVar5.f57674a.getWindow();
                            window.getClass();
                            com.facebook.internal.x.N(window, new in.swiggy.android.mvvm.home.services.m(oVar5, zO ? 1 : 0));
                        } else if (c1Var instanceof r0) {
                            in.swiggy.android.mvvm.home.services.o oVar6 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar6.getClass();
                            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("actual-splash-time"));
                            oVar6.w0(false);
                            oVar6.n();
                            AppCompatActivity appCompatActivity4 = oVar6.f57674a;
                            in.swiggy.android.splashcommon.b bVarT = oVar6.t();
                            dagger.a aVar3 = oVar6.f57677e;
                            if (aVar3 == null) {
                                Intrinsics.l("splashTimeInstrumenter");
                                throw null;
                            }
                            in.swiggy.android.menupage.service.a aVar4 = new in.swiggy.android.menupage.service.a(oVar6, 6);
                            appCompatActivity4.getClass();
                            if (appCompatActivity4.getSupportFragmentManager().findFragmentByTag("location-splash-screen") == null) {
                                boolean z5 = bVarT.c() && appCompatActivity4.getSupportFragmentManager().findFragmentByTag("cloned_app_screen") == null;
                                if (z5) {
                                    int i11 = SplashLocationFragmentRevamped.C1;
                                    fragmentX = in.swiggy.android.orderdetails.utils.b.N();
                                } else {
                                    int i12 = SplashLocationFragment.c1;
                                    fragmentX = in.swiggy.android.menupage.fragment.g.x();
                                }
                                if (z5) {
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.OverallTime);
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.Inflation);
                                    bVarT.d(true);
                                }
                                q1 q1VarBeginTransaction = appCompatActivity4.getSupportFragmentManager().beginTransaction();
                                q1VarBeginTransaction.getClass();
                                if (!z5) {
                                    q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.fragment_fade_in, in.swiggy.android.commonapp.d.slide_down, 0, 0);
                                }
                                q1VarBeginTransaction.j(in.swiggy.android.commonapp.h.home_activity_controller_container, fragmentX, "location-splash-screen");
                                androidx.camera.camera2.interop.a aVar5 = new androidx.camera.camera2.interop.a(aVar4, z5, 7);
                                if (q1VarBeginTransaction.f10775g) {
                                    defpackage.e.f("This transaction is already being added to the back stack");
                                    return null;
                                }
                                q1VarBeginTransaction.f10776h = false;
                                if (q1VarBeginTransaction.q == null) {
                                    q1VarBeginTransaction.q = new ArrayList();
                                }
                                q1VarBeginTransaction.q.add(aVar5);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            } else {
                                aVar4.invoke(Boolean.FALSE);
                            }
                            in.swiggy.android.mvvm.home.services.j jVar = oVar6.b;
                            jVar.f().X.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            jVar.f().X.setVisibility(0);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.f) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$1(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.p) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).F(((in.swiggy.android.mvvm.home.p) c1Var).f57600a);
                        } else if (c1Var instanceof z0) {
                            in.swiggy.android.mvvm.home.services.o oVar7 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar7.getClass();
                            in.swiggy.android.foodcartcommons.services.c.f0(oVar7);
                        } else if (c1Var instanceof u) {
                            t tVar2 = (t) aVar2.get();
                            u uVar = (u) c1Var;
                            boolean z6 = uVar.f57688a;
                            boolean z7 = uVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar8 = (in.swiggy.android.mvvm.home.services.o) tVar2;
                            AppCompatActivity appCompatActivity5 = oVar8.f57674a;
                            if (!oVar8.e1) {
                                oVar8.e1 = true;
                                if (z7) {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity5)) {
                                        FragmentManager supportFragmentManager = appCompatActivity5.getSupportFragmentManager();
                                        supportFragmentManager.getClass();
                                        AppUpdateFragment appUpdateFragmentO = in.swiggy.android.commonapp.navigator.e.o(!z6);
                                        if (in.swiggy.android.dodineoutwidgets.di.a.h(supportFragmentManager)) {
                                            try {
                                                q1 q1VarBeginTransaction2 = supportFragmentManager.beginTransaction();
                                                q1VarBeginTransaction2.getClass();
                                                q1VarBeginTransaction2.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, appUpdateFragmentO, "AppUpdateFragment", 1);
                                                ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                                                break;
                                            } catch (IllegalStateException unused) {
                                            }
                                        }
                                    }
                                } else {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    String str3 = ForceUpdateActivity.x;
                                    _COROUTINE.a.x(appCompatActivity5, z6);
                                    appCompatActivity5.finish();
                                }
                            }
                        } else if (c1Var instanceof o0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).e1 = false;
                        } else if (c1Var instanceof j0) {
                            in.swiggy.android.mvvm.home.services.o oVar9 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar9.n();
                            AppCompatActivity appCompatActivity6 = oVar9.f57674a;
                            appCompatActivity6.getClass();
                            int i13 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity6);
                        } else if (c1Var instanceof b0) {
                            t tVar3 = (t) aVar2.get();
                            Order order = ((b0) c1Var).f57558a;
                            in.swiggy.android.mvvm.home.services.o oVar10 = (in.swiggy.android.mvvm.home.services.o) tVar3;
                            oVar10.getClass();
                            int i14 = TrackOrderActivity.N;
                            in.swiggy.android.mxn.feature.floatingwidget.view.a.k(oVar10.f57674a, order.mOrderId, null, 12);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d) {
                            t tVar4 = (t) aVar2.get();
                            String str4 = ((in.swiggy.android.mvvm.home.d) c1Var).f57562a;
                            in.swiggy.android.mvvm.home.services.o oVar11 = (in.swiggy.android.mvvm.home.services.o) tVar4;
                            dagger.a aVar6 = oVar11.D;
                            if (aVar6 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            ((in.swiggy.android.feature.rating.b) ((in.swiggy.android.ratingkit.interfaces.a) aVar6.get())).a(oVar11.f57674a, str4 != null ? str4 : "");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.q) {
                            in.swiggy.android.mvvm.home.services.o oVar12 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar12.n();
                            AppCompatActivity appCompatActivity7 = oVar12.f57674a;
                            appCompatActivity7.getClass();
                            int i15 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity7);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.w) {
                            t tVar5 = (t) aVar2.get();
                            String str5 = ((in.swiggy.android.mvvm.home.w) c1Var).f57870a;
                            in.swiggy.android.mvvm.home.services.o oVar13 = (in.swiggy.android.mvvm.home.services.o) tVar5;
                            oVar13.getClass();
                            str5.getClass();
                            in.swiggy.android.foodcartcommons.services.c.I(oVar13, str5);
                        } else if (c1Var instanceof p0) {
                            p0 p0Var = (p0) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.p(p0Var.f57601a, p0Var.b);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.m) {
                            t tVar6 = (t) aVar2.get();
                            String str6 = ((in.swiggy.android.mvvm.home.m) c1Var).f57592a;
                            in.swiggy.android.mvvm.home.services.o oVar14 = (in.swiggy.android.mvvm.home.services.o) tVar6;
                            if (str6 != null) {
                                dagger.a aVar7 = oVar14.G;
                                if (aVar7 == null) {
                                    Intrinsics.l("deepLinkUrlUtils");
                                    throw null;
                                }
                                ((in.swiggy.android.apputils.e) aVar7.get()).a(oVar14.f57674a, str6);
                            } else {
                                oVar14.getClass();
                            }
                        } else if (c1Var instanceof v0) {
                            in.swiggy.android.mvvm.home.services.o oVar15 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar15.y();
                            AppCompatActivity appCompatActivity8 = oVar15.f57674a;
                            in.swiggy.android.repositories.interfaces.a aVar8 = oVar15.x;
                            if (aVar8 == null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            boolean zE0 = com.bumptech.glide.d.e0(((in.swiggy.android.repositories.saveablecontexts.f) aVar8).t());
                            in.swiggy.android.commons.utils.contextservice.c cVar = oVar15.H;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar).u();
                            String upperCase = Build.MANUFACTURER.toUpperCase();
                            upperCase.getClass();
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = oVar15.H;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u();
                            String strS = androidx.work.impl.model.z.s();
                            strS.getClass();
                            appCompatActivity8.getClass();
                            androidx.camera.core.impl.utils.executor.i.j0(appCompatActivity8, true, zE0, upperCase, strS);
                        } else if (c1Var instanceof r) {
                            in.swiggy.android.mvvm.home.services.o oVar16 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar16.y();
                            AppCompatActivity appCompatActivity9 = oVar16.f57674a;
                            oVar16.s();
                            Object obj4 = oVar16.l().get();
                            obj4.getClass();
                            appCompatActivity9.getClass();
                            Context applicationContext2 = appCompatActivity9.getApplicationContext();
                            applicationContext2.getClass();
                            String value = ((IFeatureFlags) obj4).getValue("use_remote_work");
                            boolean zO5 = com.facebook.appevents.j.O("true", true);
                            if (value == null) {
                                zO2 = zO5;
                            } else if (!StringsKt.T(value)) {
                                zO2 = com.facebook.appevents.j.O(value, zO5);
                            }
                            if (zO2) {
                                objE4 = androidx.work.multiprocess.p.c(applicationContext2);
                            } else {
                                objE4 = androidx.work.impl.q.e(applicationContext2);
                                objE4.getClass();
                            }
                            in.swiggy.android.commonapp.navigator.a.D(objE4);
                        } else if (c1Var instanceof c0) {
                            t tVar7 = (t) aVar2.get();
                            c0 c0Var = (c0) c1Var;
                            String str7 = c0Var.f57561a;
                            boolean z8 = c0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar17 = (in.swiggy.android.mvvm.home.services.o) tVar7;
                            oVar17.y();
                            AppCompatActivity appCompatActivity10 = oVar17.f57674a;
                            SharedPreferences sharedPreferencesS = oVar17.s();
                            Object obj5 = oVar17.l().get();
                            obj5.getClass();
                            appCompatActivity10.getClass();
                            in.swiggy.android.feature.egregiouscart.d.b0(appCompatActivity10, str7, sharedPreferencesS, z8, (IFeatureFlags) obj5);
                        } else if (c1Var instanceof h0) {
                            in.swiggy.android.mvvm.home.services.o oVar18 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar18.p1 = true;
                            in.swiggy.android.repositories.interfaces.b bVar3 = oVar18.u;
                            if (bVar3 == null) {
                                Intrinsics.l("xpExperimentContext");
                                throw null;
                            }
                            androidx.transition.o.w(bVar3);
                            if (g0.f30333f) {
                                g0.f30333f = false;
                                String string = oVar18.s().getString("FCM_KEY", "");
                                if (string == null || !com.google.android.play.core.appupdate.b.v0(string)) {
                                    FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new in.swiggy.android.menupage.provider.c(oVar18, 2)).d(new in.swiggy.android.docamerapaybill.fragments.a(24));
                                } else {
                                    in.swiggy.android.analytics.impl.a aVar9 = oVar18.f57683k;
                                    if (aVar9 == null) {
                                        Intrinsics.l("mSwiggyEventLogger");
                                        throw null;
                                    }
                                    aVar9.y(string);
                                    g0.f30334g = true;
                                }
                                in.swiggy.android.analytics.impl.a aVar10 = oVar18.f57683k;
                                if (aVar10 == null) {
                                    Intrinsics.l("mSwiggyEventLogger");
                                    throw null;
                                }
                                in.swiggy.android.repositories.interfaces.a aVar11 = oVar18.x;
                                if (aVar11 == null) {
                                    Intrinsics.l(LogSubCategory.Action.USER);
                                    throw null;
                                }
                                try {
                                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar11).T()) {
                                        g0.b = true;
                                    } else {
                                        String str8 = g0.f30336i;
                                        String str9 = g0.f30337j;
                                        try {
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).getClass();
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).h(str8, str9);
                                        } catch (Throwable th) {
                                            in.swiggy.android.analytics.impl.a.i(th);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    in.swiggy.android.commons.utils.w.l("EventLoggerSingleton", th2);
                                }
                            }
                            AppCompatActivity appCompatActivity11 = oVar18.f57674a;
                            if (oVar18.g1) {
                                oVar18.g1 = false;
                                dagger.a aVar12 = oVar18.J;
                                if (aVar12 == null) {
                                    Intrinsics.l("aggregatedLaunchLogger");
                                    throw null;
                                }
                                ((in.swiggy.android.feature.launch.a) aVar12.get()).c();
                                Context applicationContext3 = appCompatActivity11.getApplicationContext();
                                applicationContext3.getClass();
                                Object obj6 = oVar18.l().get();
                                obj6.getClass();
                                String value2 = ((IFeatureFlags) obj6).getValue("use_remote_work");
                                boolean zO6 = com.facebook.appevents.j.O("true", true);
                                if (value2 == null) {
                                    zO3 = zO6;
                                } else if (!StringsKt.T(value2)) {
                                    zO3 = com.facebook.appevents.j.O(value2, zO6);
                                }
                                if (zO3) {
                                    objE3 = androidx.work.multiprocess.p.c(applicationContext3);
                                } else {
                                    objE3 = androidx.work.impl.q.e(applicationContext3);
                                    objE3.getClass();
                                }
                                oVar18.y();
                                LayoutType layoutType = LayoutType.FOOD;
                                layoutType.getClass();
                                com.google.android.play.core.splitinstall.o.P(objE3, layoutType);
                                in.swiggy.android.foodcartcommons.services.c.f0(oVar18);
                                Context applicationContext4 = appCompatActivity11.getApplicationContext();
                                if (applicationContext4 != null && !new a1(applicationContext4).b.areNotificationsEnabled()) {
                                    in.swiggy.android.analytics.gtm.c cVarG = oVar18.o().g("pn", "pn-unsubscribe", "-", "-");
                                    cVarG.getClass();
                                    oVar18.o().d(cVarG);
                                }
                                com.facebook.internal.x.F(new androidx.work.impl.utils.g(oVar18, 13));
                            }
                            oVar18.H();
                            break;
                        } else if (c1Var instanceof u0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y0(((u0) c1Var).f57689a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.v) {
                            in.swiggy.android.mvvm.home.services.o oVar19 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity12 = oVar19.f57674a;
                            if (oVar19.s().getLong("image_cache_config", 0L) <= 0) {
                                Object obj7 = oVar19.l().get();
                                obj7.getClass();
                                String value3 = ((IFeatureFlags) obj7).getValue("use_remote_work");
                                boolean zO7 = com.facebook.appevents.j.O("true", true);
                                if (value3 == null) {
                                    zO4 = zO7;
                                } else if (!StringsKt.T(value3)) {
                                    zO4 = com.facebook.appevents.j.O(value3, zO7);
                                }
                                appCompatActivity12.getClass();
                                if (zO4) {
                                    objE2 = androidx.work.multiprocess.p.c(appCompatActivity12);
                                } else {
                                    objE2 = androidx.work.impl.q.e(appCompatActivity12);
                                    objE2.getClass();
                                }
                                oVar19.y();
                                try {
                                    kotlin.k kVar = Result.b;
                                    File cacheDir = appCompatActivity12.getCacheDir();
                                    com.facebook.appevents.iap.t.O(cacheDir != null ? new File[]{cacheDir} : null);
                                } catch (Throwable th3) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th3);
                                }
                                com.facebook.appevents.iap.t.Q(objE2);
                            }
                            break;
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.a1) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z0(((in.swiggy.android.mvvm.home.a1) c1Var).f57554a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.c) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$2(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.o) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).E();
                        } else if (c1Var instanceof q0) {
                            LifecycleOwner lifecycleOwnerC = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.c();
                            if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.e) {
                                ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwnerC)).u1()).h5();
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j) {
                                y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC)).B1();
                                Object objC = yVarB1 != null ? yVarB1.c() : null;
                                if (objC instanceof in.swiggy.android.discovery.interfaces.d) {
                                    ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) objC)).u1()).O6();
                                }
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.d) {
                                ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerC)).u1()).O6();
                            }
                        } else if (c1Var instanceof s) {
                            t tVar8 = (t) aVar2.get();
                            s sVar = (s) c1Var;
                            FeedbackLaunchItem feedbackLaunchItem = sVar.f57606a;
                            int i16 = sVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar20 = (in.swiggy.android.mvvm.home.services.o) tVar8;
                            oVar20.getClass();
                            if (feedbackLaunchItem != null) {
                                int i17 = DashActivity.n;
                                in.swiggy.android.widget.instamart.item.kit.marker.c.w(oVar20.f57674a, feedbackLaunchItem, Integer.valueOf(i16));
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.y) {
                            t tVar9 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.y yVar = (in.swiggy.android.mvvm.home.y) c1Var;
                            FeedbackOrder feedbackOrder = yVar.f57874a;
                            int i18 = yVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar21 = (in.swiggy.android.mvvm.home.services.o) tVar9;
                            dagger.a aVar13 = oVar21.D;
                            if (aVar13 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            Object obj8 = aVar13.get();
                            obj8.getClass();
                            in.swiggy.android.ratingkit.interfaces.a aVar14 = (in.swiggy.android.ratingkit.interfaces.a) obj8;
                            AppCompatActivity appCompatActivity13 = oVar21.f57674a;
                            String str10 = (feedbackOrder == null || (str = feedbackOrder.mOrderId) == null) ? "" : str;
                            EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
                            EdmRatingType edmRatingType = EdmRatingType.restaurant;
                            RatingSource ratingSource = RatingSource.HOME_CROUTON;
                            companion.getClass();
                            EdmRatingType.Companion.a(edmRatingType, ratingSource);
                            ((in.swiggy.android.feature.rating.b) aVar14).b(appCompatActivity13, str10, edmRatingType, i18, null);
                        } else if (c1Var instanceof k0) {
                            t tVar10 = (t) aVar2.get();
                            EdmPostableRating edmPostableRating = ((k0) c1Var).f57589a;
                            in.swiggy.android.mvvm.home.services.o oVar22 = (in.swiggy.android.mvvm.home.services.o) tVar10;
                            dagger.a aVar15 = oVar22.O;
                            if (aVar15 == null) {
                                Intrinsics.l("navigation");
                                throw null;
                            }
                            in.swiggy.android.navigation.a aVar16 = (in.swiggy.android.navigation.a) aVar15.get();
                            AppCompatActivity appCompatActivity14 = oVar22.f57674a;
                            edmPostableRating.getClass();
                            aVar16.getClass();
                            appCompatActivity14.getClass();
                            Context applicationContext5 = appCompatActivity14.getApplicationContext();
                            applicationContext5.getClass();
                            IFeatureFlags iFeatureFlags = aVar16.f60189j;
                            iFeatureFlags.getClass();
                            String value4 = iFeatureFlags.getValue("use_remote_work");
                            boolean zO8 = com.facebook.appevents.j.O("true", true);
                            if (value4 == null) {
                                zO = zO8;
                            } else if (!StringsKt.T(value4)) {
                                zO = com.facebook.appevents.j.O(value4, zO8);
                            }
                            if (zO) {
                                objE = androidx.work.multiprocess.p.c(applicationContext5);
                            } else {
                                objE = androidx.work.impl.q.e(applicationContext5);
                                objE.getClass();
                            }
                            in.swiggy.android.dodineoutwidgets.di.a.Q(objE, edmPostableRating);
                        } else if (c1Var instanceof i0) {
                            t tVar11 = (t) aVar2.get();
                            i0 i0Var = (i0) c1Var;
                            String str11 = i0Var.f57582a;
                            String str12 = i0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar23 = (in.swiggy.android.mvvm.home.services.o) tVar11;
                            dagger.a aVar17 = oVar23.o;
                            if (aVar17 == null) {
                                Intrinsics.l("paymentCartObjectService");
                                throw null;
                            }
                            ((in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar17.get())).a(str11, str12, "HomeActivityViewModel", "payment", oVar23.f57674a);
                        } else if (c1Var instanceof n0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z3();
                        } else if (c1Var instanceof m0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y1();
                        } else if (c1Var instanceof f0) {
                            ((in.swiggy.android.discovery.dynamicbottombar.c) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.u.getF87262a()).b(false);
                        } else if (c1Var instanceof l0) {
                            dagger.a aVar18 = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).V;
                            if (aVar18 == null) {
                                Intrinsics.l("instamartLottieLoaderHelper");
                                throw null;
                            }
                            ((in.swiggy.android.web.utility.a) aVar18.get()).a();
                        } else if (c1Var instanceof s0) {
                            in.swiggy.android.mvvm.home.services.o oVar24 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar24.i();
                            Object obj9 = oVar24.f57675c.get();
                            obj9.getClass();
                            SharedPreferences sharedPreferencesS2 = oVar24.s();
                            ChatBubbleService.y = (in.swiggy.android.tejas.apiServices.f) obj9;
                            ChatBubbleService.z = sharedPreferencesS2;
                            oVar24.i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
                        } else if (c1Var instanceof y0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.d(in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.i) {
                            in.swiggy.android.mvvm.home.services.o oVar25 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity15 = oVar25.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity15.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity = appCompatActivity15 instanceof HomeActivity ? (HomeActivity) appCompatActivity15 : null;
                                if (homeActivity != null && (fVar2 = (in.swiggy.android.payment.utility.placeorder.f) homeActivity.B1().get()) != null && (wVarW2 = oVar25.w()) != null) {
                                    dagger.a aVar19 = wVarW2.c1;
                                    if (aVar19 == null) {
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    }
                                    androidx.compose.ui.unit.a.s((SharedPreferences) aVar19.get(), "upi_payment_vpa_flow_started_time_v2");
                                    in.swiggy.android.mvvm.home.viewmodel.s sVar2 = wVarW2.F5;
                                    sVar2.getClass();
                                    fVar2.e(sVar2, "", kotlin.collections.p0.c(), null, null, "", null, false);
                                    wVarW2.S5("native", null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.j) {
                            t tVar12 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.j jVar2 = (in.swiggy.android.mvvm.home.j) c1Var;
                            String str13 = jVar2.f57583a;
                            HashMap map = jVar2.b;
                            PaymentPendingRequestPayload paymentPendingRequestPayload = jVar2.f57584c;
                            in.swiggy.android.mvvm.home.services.o oVar26 = (in.swiggy.android.mvvm.home.services.o) tVar12;
                            oVar26.getClass();
                            AppCompatActivity appCompatActivity16 = oVar26.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity16.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity2 = appCompatActivity16 instanceof HomeActivity ? (HomeActivity) appCompatActivity16 : null;
                                if (homeActivity2 != null && (fVar = (in.swiggy.android.payment.utility.placeorder.f) homeActivity2.B1().get()) != null && (wVarW = oVar26.w()) != null) {
                                    boolean zB = k.a.B(wVarW.L4());
                                    PendingPaymentRequestParams f65901d = paymentPendingRequestPayload.getF65901d();
                                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("paymentMethodName", paymentPendingRequestPayload.getF65899a()), new Pair("paymentRequestHost", paymentPendingRequestPayload.getF65901d().getB()), new Pair("paymentRequestEndpoint", paymentPendingRequestPayload.getF65901d().getF65904c()), new Pair("paymentRequestMethod", paymentPendingRequestPayload.getF65901d().getF65903a()), new Pair("paymentBusinessLine", paymentPendingRequestPayload.getB()), new Pair("paymentMarketplaceCategory", paymentPendingRequestPayload.getF65900c()));
                                    fVar.e(wVarW.F5, str13, f65901d.getF65906e(), map, f65901d.getF65907f(), f65901d.getF65903a(), linkedHashMapI, zB);
                                    wVarW.S5("web", linkedHashMapI);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.k(((in.swiggy.android.mvvm.home.g0) c1Var).f57576a);
                        } else if (c1Var instanceof e0) {
                            in.swiggy.android.mvvm.home.services.o oVar27 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar27.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar27.h().get()).c());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).m0("nux");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.l) {
                            t tVar13 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.l lVar = (in.swiggy.android.mvvm.home.l) c1Var;
                            String str14 = lVar.f57590a;
                            androidx.compose.foundation.lazy.b0 b0Var = lVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar28 = (in.swiggy.android.mvvm.home.services.o) tVar13;
                            oVar28.getClass();
                            b0Var.invoke(Boolean.valueOf(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar28.p().get())).a(oVar28.f57674a, str14)));
                            if (!com.bumptech.glide.e.E(str14)) {
                                in.swiggy.android.instamart_widgets.di.b.t();
                            }
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.b)) {
                            in.swiggy.android.mvvm.home.services.o oVar29 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar29.n();
                            AppCompatActivity appCompatActivity17 = oVar29.f57674a;
                            appCompatActivity17.getClass();
                            try {
                                int i19 = SystemCheckActivity.f66136k;
                                appCompatActivity17.startActivity(in.swiggy.android.widget.grid.rxcards.view.di.b.I(appCompatActivity17));
                                appCompatActivity17.finishAffinity();
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l("HomeActUICompService", e3);
                            }
                            break;
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.f57588a)) {
                            in.swiggy.android.tejas.apiServices.f fVar3 = (in.swiggy.android.tejas.apiServices.f) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57675c.get();
                            in.swiggy.android.tejas.oldapi.c cVar3 = new in.swiggy.android.tejas.oldapi.c(new in.swiggy.android.docamerapaybill.fragments.a(25), new in.swiggy.android.docamerapaybill.fragments.a(25));
                            in.swiggy.android.docamerapaybill.fragments.a aVar20 = new in.swiggy.android.docamerapaybill.fragments.a(26);
                            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarC = fVar3.k() ? fVar3.a().c(Collections.EMPTY_MAP) : null;
                            if (!fVar3.k()) {
                                dVarC = fVar3.a().c(Collections.EMPTY_MAP).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                            }
                            io.reactivex.d dVarJ = fVar3.j(dVarC);
                            in.swiggy.android.networkutils.e eVarI = fVar3.i(cVar3, aVar20, null);
                            dVarJ.a(eVarI);
                            fVar3.b().b(eVarI);
                        } else if (c1Var instanceof t0) {
                            in.swiggy.android.mvvm.home.services.o oVar30 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity18 = oVar30.f57674a;
                            Object obj10 = oVar30.l().get();
                            obj10.getClass();
                            in.swiggy.android.feature.fingerprint.e.t0(appCompatActivity18, (IFeatureFlags) obj10);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.e) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57674a.getWindow().setNavigationBarColor(((in.swiggy.android.mvvm.home.e) c1Var).f57566a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.n) {
                            Object obj11 = aVar2.get();
                            obj11.getClass();
                            in.swiggy.android.mvvm.home.n nVar3 = (in.swiggy.android.mvvm.home.n) c1Var;
                            in.swiggy.android.widget.clustercard.di.a.s((t) obj11, nVar3.b(), nVar3.a(), nVar3.c());
                        } else if (c1Var instanceof b1) {
                            b1 b1Var = (b1) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).B0(b1Var.a(), b1Var.b());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.t) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).P(((in.swiggy.android.mvvm.home.t) c1Var).a());
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                        eVar2.getClass();
                        in.swiggy.android.mvvm.home.services.o oVar31 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar31.getClass();
                        w wVarW3 = oVar31.w();
                        if (wVarW3 != null) {
                            skeletonTrigger = wVarW3.k4;
                            wVarW3.k4 = SkeletonTrigger.APP_STARTUP;
                            if (skeletonTrigger == null) {
                                skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                            }
                        } else {
                            skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                        }
                        LifecycleOwner lifecycleOwnerV = oVar31.v();
                        in.swiggy.android.bottombar.interfaces.f fVar4 = lifecycleOwnerV instanceof in.swiggy.android.bottombar.interfaces.f ? (in.swiggy.android.bottombar.interfaces.f) lifecycleOwnerV : null;
                        if (fVar4 != null ? ((LynxFragment) fVar4).Q1() : false) {
                            if (wVarW3 != null) {
                                wVarW3.r = true;
                            }
                            if (wVarW3 != null) {
                                skeletonTrigger.getClass();
                                wVarW3.k4 = skeletonTrigger;
                            }
                        } else {
                            in.swiggy.android.apputils.c0 c0Var2 = oVar31.c1;
                            if (c0Var2 == null) {
                                Intrinsics.l("swiggyDataSourceHandler");
                                throw null;
                            }
                            oVar31.A1 = c0Var2.h();
                            if (wVarW3 != null) {
                                in.swiggy.android.mvvm.home.viewmodel.y.a(wVarW3, eVar2, skeletonTrigger);
                            }
                        }
                        return Unit.f87273a;
                    case 2:
                        return a(obj);
                    case 3:
                        in.swiggy.android.mvvm.home.models.a aVar21 = (in.swiggy.android.mvvm.home.models.a) obj;
                        t tVar14 = (t) ((dagger.a) nVar2.b).get();
                        int iA = aVar21.a();
                        double dB = aVar21.b();
                        double dC = aVar21.c();
                        in.swiggy.android.mvvm.home.services.o oVar32 = (in.swiggy.android.mvvm.home.services.o) tVar14;
                        AppCompatActivity appCompatActivity19 = oVar32.f57674a;
                        if (oVar32.r == null) {
                            Intrinsics.l("buildConfigDataProvider");
                            throw null;
                        }
                        FragmentManager supportFragmentManager2 = appCompatActivity19.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        if (supportFragmentManager2.findFragmentByTag("cloned_app_screen") == null) {
                            ClonedAppDetectFragment clonedAppDetectFragmentC = in.swiggy.android.nux.loginlimit.h.C(iA, dB, dC);
                            if (oVar32.t().f64514f && (fragmentFindFragmentByTag = appCompatActivity19.getSupportFragmentManager().findFragmentByTag("location-splash-screen")) != null) {
                                q1 q1VarBeginTransaction3 = appCompatActivity19.getSupportFragmentManager().beginTransaction();
                                if (q1VarBeginTransaction3 != null) {
                                    q1VarBeginTransaction3.i(fragmentFindFragmentByTag);
                                    ((androidx.fragment.app.a) q1VarBeginTransaction3).p(true);
                                }
                                HomeActivity homeActivity3 = appCompatActivity19 instanceof HomeActivity ? (HomeActivity) appCompatActivity19 : null;
                                if (homeActivity3 != null && (fVarW1 = homeActivity3.w1()) != null && (frameLayout = fVarW1.U) != null) {
                                    frameLayout.removeAllViews();
                                }
                            }
                            q1 q1VarBeginTransaction4 = supportFragmentManager2.beginTransaction();
                            q1VarBeginTransaction4.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, clonedAppDetectFragmentC, "cloned_app_screen", 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction4).p(true);
                            oVar32.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar32.h().get()).c());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.mvvm.home.services.o oVar33 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar33.n();
                        AppCompatActivity appCompatActivity20 = oVar33.f57674a;
                        appCompatActivity20.getClass();
                        int i110 = IrctcActivity.I;
                        in.swiggy.android.nux.fragments.b.X(appCompatActivity20, (Bundle) obj);
                        return Unit.f87273a;
                    default:
                        ((in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get())).V((Bundle) obj);
                        return Unit.f87273a;
                }
            }
        }));
        final int i9 = 4;
        wVarV1.l4.observe(this, new androidx.navigation.fragment.j(i8, new Function1() { // from class: in.swiggy.android.mvvm.d
            private final Object a(Object obj) {
                String strC;
                ObservableBoolean observableBoolean;
                ObservableBoolean observableBoolean2;
                i1 i1Var = (i1) obj;
                i1Var.getClass();
                dagger.a aVar2 = (dagger.a) nVar.b;
                boolean z2 = false;
                if (i1Var instanceof h1) {
                    in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                    oVar.y1 = true;
                    w wVarW = oVar.w();
                    if (wVarW != null && (observableBoolean2 = wVarW.s) != null) {
                        z2 = observableBoolean2.b;
                    }
                    if (z2) {
                        oVar.b.s(true, oVar.A1);
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar.r().get())).B.a(in.swiggy.android.discovery.pageskeleton.datamanager.d.f42028a);
                    }
                } else {
                    if (!(i1Var instanceof g1)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    t tVar = (t) aVar2.get();
                    boolean zA = ((g1) i1Var).a();
                    in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) tVar;
                    oVar2.y1 = false;
                    oVar2.b.s(false, oVar2.A1);
                    if (((in.swiggy.android.overlay.handler.b) oVar2.q().get()).e()) {
                        Object obj2 = oVar2.q().get();
                        obj2.getClass();
                        ((in.swiggy.android.overlay.handler.b) obj2).a(in.swiggy.android.overlay.data.f.f61264a, false);
                    }
                    w wVarW2 = oVar2.w();
                    if (Intrinsics.e((wVarW2 == null || (observableBoolean = wVarW2.s) == null) ? null : Boolean.valueOf(observableBoolean.b), Boolean.TRUE)) {
                        if (((in.swiggy.android.apputils.bottombar.d) oVar2.h().get()).e() && !zA && v.t(oVar2.s(), "home_page_redirection", "true")) {
                            dagger.a aVar3 = oVar2.W;
                            if (aVar3 == null) {
                                Intrinsics.l("atsService");
                                throw null;
                            }
                            in.swiggy.android.mxn.swiggyats.c cVar = ((in.swiggy.android.swiggyats.a) aVar3.get()).f64714e;
                            String str = (cVar == null || (strC = cVar.c()) == null || strC.length() == 0) ? false : true ? ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).b : null;
                            if (str != null) {
                                oVar2.q0(null, str);
                            } else {
                                oVar2.n0();
                            }
                        } else {
                            oVar2.n0();
                        }
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar2.r().get())).o();
                    }
                }
                return Unit.f87273a;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0106  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.payment.utility.placeorder.f fVar;
                w wVarW;
                in.swiggy.android.payment.utility.placeorder.f fVar2;
                w wVarW2;
                Object objE;
                String str;
                Object objE2;
                Object objE3;
                Object objE4;
                Fragment fragmentX;
                SkeletonTrigger skeletonTrigger;
                Fragment fragmentFindFragmentByTag;
                in.swiggy.android.commonapp.databinding.f fVarW1;
                FrameLayout frameLayout;
                int i10 = i9;
                boolean zO = false;
                boolean zO2 = false;
                boolean zO3 = false;
                boolean zO4 = false;
                androidx.compose.foundation.text.input.internal.n nVar2 = nVar;
                switch (i10) {
                    case 0:
                        d0 d0Var = (d0) nVar2.f4810c;
                        dagger.a aVar2 = (dagger.a) nVar2.b;
                        c1 c1Var = (c1) obj;
                        c1Var.getClass();
                        in.swiggy.android.commons.utils.w.e("HomeActivityNavigator", "listenToEventHandler " + c1Var);
                        if (c1Var instanceof x) {
                            Object obj2 = aVar2.get();
                            obj2.getClass();
                            x xVar = (x) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) obj2)).W(xVar.f57872a, null, xVar.b, "ux4-home-page", null, null, null, null);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.x0) {
                            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            in.swiggy.android.commonapp.worker.a aVarY = oVar.y();
                            AppCompatActivity appCompatActivity = oVar.f57674a;
                            Object obj3 = oVar.l().get();
                            obj3.getClass();
                            aVarY.a(appCompatActivity, (IFeatureFlags) obj3);
                        } else if (c1Var instanceof z) {
                            in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            boolean z2 = oVar2.s().getBoolean("nuxLocationSetupInProgress", false);
                            boolean z3 = oVar2.s().getBoolean("signupGiftJourneyInProgress", false);
                            boolean z4 = oVar2.s().getBoolean("nuxGiftRevealSetupInProgress", false);
                            int i11 = LoginActivityV2.O;
                            AppCompatActivity appCompatActivity2 = oVar2.f57674a;
                            appCompatActivity2.getClass();
                            Intent intent = new Intent(appCompatActivity2, (Class<?>) LoginActivityV2.class);
                            intent.addFlags(Streams.DEFAULT_BUFFER_SIZE);
                            intent.putExtra("launchNuxLocationSetup", z2);
                            intent.putExtra("showSignupGiftJourney", z3);
                            intent.putExtra("showGiftReveal", z4);
                            appCompatActivity2.startActivity(intent);
                            appCompatActivity2.finishAffinity();
                        } else if (c1Var instanceof a0) {
                            t tVar = (t) aVar2.get();
                            String str2 = ((a0) c1Var).f57553a;
                            in.swiggy.android.mvvm.home.services.o oVar3 = (in.swiggy.android.mvvm.home.services.o) tVar;
                            oVar3.getClass();
                            str2.getClass();
                            AppCompatActivity appCompatActivity3 = oVar3.f57674a;
                            if (appCompatActivity3 instanceof HomeActivity) {
                                LynxData lynxData = new LynxData(str2, true, 1123, null, null, null, false, null, 248, null);
                                int requestCode = lynxData.getRequestCode();
                                Intent intent2 = new Intent(appCompatActivity3, (Class<?>) LynxActivity.class);
                                intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                                if (requestCode == -9) {
                                    appCompatActivity3.startActivity(intent2, null);
                                } else {
                                    appCompatActivity3.startActivityForResult(intent2, requestCode, null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f();
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.h) {
                            in.swiggy.android.mvvm.home.services.o oVar4 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            if (((in.swiggy.android.mvvm.home.h) c1Var).f57578a) {
                                Fragment fragmentFindFragmentByTag2 = oVar4.f57674a.getSupportFragmentManager().findFragmentByTag("AppUpdateFragment");
                                if (fragmentFindFragmentByTag2 instanceof AppUpdateFragment) {
                                    AppUpdateFragment appUpdateFragment = (AppUpdateFragment) fragmentFindFragmentByTag2;
                                    appUpdateFragment.U = false;
                                    appUpdateFragment.dismiss();
                                }
                            } else {
                                oVar4.getClass();
                            }
                        } else if (c1Var instanceof w0) {
                            in.swiggy.android.mvvm.home.services.o oVar5 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            Window window = oVar5.f57674a.getWindow();
                            window.getClass();
                            com.facebook.internal.x.N(window, new in.swiggy.android.mvvm.home.services.m(oVar5, zO ? 1 : 0));
                        } else if (c1Var instanceof r0) {
                            in.swiggy.android.mvvm.home.services.o oVar6 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar6.getClass();
                            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("actual-splash-time"));
                            oVar6.w0(false);
                            oVar6.n();
                            AppCompatActivity appCompatActivity4 = oVar6.f57674a;
                            in.swiggy.android.splashcommon.b bVarT = oVar6.t();
                            dagger.a aVar3 = oVar6.f57677e;
                            if (aVar3 == null) {
                                Intrinsics.l("splashTimeInstrumenter");
                                throw null;
                            }
                            in.swiggy.android.menupage.service.a aVar4 = new in.swiggy.android.menupage.service.a(oVar6, 6);
                            appCompatActivity4.getClass();
                            if (appCompatActivity4.getSupportFragmentManager().findFragmentByTag("location-splash-screen") == null) {
                                boolean z5 = bVarT.c() && appCompatActivity4.getSupportFragmentManager().findFragmentByTag("cloned_app_screen") == null;
                                if (z5) {
                                    int i12 = SplashLocationFragmentRevamped.C1;
                                    fragmentX = in.swiggy.android.orderdetails.utils.b.N();
                                } else {
                                    int i13 = SplashLocationFragment.c1;
                                    fragmentX = in.swiggy.android.menupage.fragment.g.x();
                                }
                                if (z5) {
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.OverallTime);
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.Inflation);
                                    bVarT.d(true);
                                }
                                q1 q1VarBeginTransaction = appCompatActivity4.getSupportFragmentManager().beginTransaction();
                                q1VarBeginTransaction.getClass();
                                if (!z5) {
                                    q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.fragment_fade_in, in.swiggy.android.commonapp.d.slide_down, 0, 0);
                                }
                                q1VarBeginTransaction.j(in.swiggy.android.commonapp.h.home_activity_controller_container, fragmentX, "location-splash-screen");
                                androidx.camera.camera2.interop.a aVar5 = new androidx.camera.camera2.interop.a(aVar4, z5, 7);
                                if (q1VarBeginTransaction.f10775g) {
                                    defpackage.e.f("This transaction is already being added to the back stack");
                                    return null;
                                }
                                q1VarBeginTransaction.f10776h = false;
                                if (q1VarBeginTransaction.q == null) {
                                    q1VarBeginTransaction.q = new ArrayList();
                                }
                                q1VarBeginTransaction.q.add(aVar5);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            } else {
                                aVar4.invoke(Boolean.FALSE);
                            }
                            in.swiggy.android.mvvm.home.services.j jVar = oVar6.b;
                            jVar.f().X.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            jVar.f().X.setVisibility(0);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.f) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$1(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.p) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).F(((in.swiggy.android.mvvm.home.p) c1Var).f57600a);
                        } else if (c1Var instanceof z0) {
                            in.swiggy.android.mvvm.home.services.o oVar7 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar7.getClass();
                            in.swiggy.android.foodcartcommons.services.c.f0(oVar7);
                        } else if (c1Var instanceof u) {
                            t tVar2 = (t) aVar2.get();
                            u uVar = (u) c1Var;
                            boolean z6 = uVar.f57688a;
                            boolean z7 = uVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar8 = (in.swiggy.android.mvvm.home.services.o) tVar2;
                            AppCompatActivity appCompatActivity5 = oVar8.f57674a;
                            if (!oVar8.e1) {
                                oVar8.e1 = true;
                                if (z7) {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity5)) {
                                        FragmentManager supportFragmentManager = appCompatActivity5.getSupportFragmentManager();
                                        supportFragmentManager.getClass();
                                        AppUpdateFragment appUpdateFragmentO = in.swiggy.android.commonapp.navigator.e.o(!z6);
                                        if (in.swiggy.android.dodineoutwidgets.di.a.h(supportFragmentManager)) {
                                            try {
                                                q1 q1VarBeginTransaction2 = supportFragmentManager.beginTransaction();
                                                q1VarBeginTransaction2.getClass();
                                                q1VarBeginTransaction2.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, appUpdateFragmentO, "AppUpdateFragment", 1);
                                                ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                                                break;
                                            } catch (IllegalStateException unused) {
                                            }
                                        }
                                    }
                                } else {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    String str3 = ForceUpdateActivity.x;
                                    _COROUTINE.a.x(appCompatActivity5, z6);
                                    appCompatActivity5.finish();
                                }
                            }
                        } else if (c1Var instanceof o0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).e1 = false;
                        } else if (c1Var instanceof j0) {
                            in.swiggy.android.mvvm.home.services.o oVar9 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar9.n();
                            AppCompatActivity appCompatActivity6 = oVar9.f57674a;
                            appCompatActivity6.getClass();
                            int i14 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity6);
                        } else if (c1Var instanceof b0) {
                            t tVar3 = (t) aVar2.get();
                            Order order = ((b0) c1Var).f57558a;
                            in.swiggy.android.mvvm.home.services.o oVar10 = (in.swiggy.android.mvvm.home.services.o) tVar3;
                            oVar10.getClass();
                            int i15 = TrackOrderActivity.N;
                            in.swiggy.android.mxn.feature.floatingwidget.view.a.k(oVar10.f57674a, order.mOrderId, null, 12);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d) {
                            t tVar4 = (t) aVar2.get();
                            String str4 = ((in.swiggy.android.mvvm.home.d) c1Var).f57562a;
                            in.swiggy.android.mvvm.home.services.o oVar11 = (in.swiggy.android.mvvm.home.services.o) tVar4;
                            dagger.a aVar6 = oVar11.D;
                            if (aVar6 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            ((in.swiggy.android.feature.rating.b) ((in.swiggy.android.ratingkit.interfaces.a) aVar6.get())).a(oVar11.f57674a, str4 != null ? str4 : "");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.q) {
                            in.swiggy.android.mvvm.home.services.o oVar12 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar12.n();
                            AppCompatActivity appCompatActivity7 = oVar12.f57674a;
                            appCompatActivity7.getClass();
                            int i16 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity7);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.w) {
                            t tVar5 = (t) aVar2.get();
                            String str5 = ((in.swiggy.android.mvvm.home.w) c1Var).f57870a;
                            in.swiggy.android.mvvm.home.services.o oVar13 = (in.swiggy.android.mvvm.home.services.o) tVar5;
                            oVar13.getClass();
                            str5.getClass();
                            in.swiggy.android.foodcartcommons.services.c.I(oVar13, str5);
                        } else if (c1Var instanceof p0) {
                            p0 p0Var = (p0) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.p(p0Var.f57601a, p0Var.b);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.m) {
                            t tVar6 = (t) aVar2.get();
                            String str6 = ((in.swiggy.android.mvvm.home.m) c1Var).f57592a;
                            in.swiggy.android.mvvm.home.services.o oVar14 = (in.swiggy.android.mvvm.home.services.o) tVar6;
                            if (str6 != null) {
                                dagger.a aVar7 = oVar14.G;
                                if (aVar7 == null) {
                                    Intrinsics.l("deepLinkUrlUtils");
                                    throw null;
                                }
                                ((in.swiggy.android.apputils.e) aVar7.get()).a(oVar14.f57674a, str6);
                            } else {
                                oVar14.getClass();
                            }
                        } else if (c1Var instanceof v0) {
                            in.swiggy.android.mvvm.home.services.o oVar15 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar15.y();
                            AppCompatActivity appCompatActivity8 = oVar15.f57674a;
                            in.swiggy.android.repositories.interfaces.a aVar8 = oVar15.x;
                            if (aVar8 == null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            boolean zE0 = com.bumptech.glide.d.e0(((in.swiggy.android.repositories.saveablecontexts.f) aVar8).t());
                            in.swiggy.android.commons.utils.contextservice.c cVar = oVar15.H;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar).u();
                            String upperCase = Build.MANUFACTURER.toUpperCase();
                            upperCase.getClass();
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = oVar15.H;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u();
                            String strS = androidx.work.impl.model.z.s();
                            strS.getClass();
                            appCompatActivity8.getClass();
                            androidx.camera.core.impl.utils.executor.i.j0(appCompatActivity8, true, zE0, upperCase, strS);
                        } else if (c1Var instanceof r) {
                            in.swiggy.android.mvvm.home.services.o oVar16 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar16.y();
                            AppCompatActivity appCompatActivity9 = oVar16.f57674a;
                            oVar16.s();
                            Object obj4 = oVar16.l().get();
                            obj4.getClass();
                            appCompatActivity9.getClass();
                            Context applicationContext2 = appCompatActivity9.getApplicationContext();
                            applicationContext2.getClass();
                            String value = ((IFeatureFlags) obj4).getValue("use_remote_work");
                            boolean zO5 = com.facebook.appevents.j.O("true", true);
                            if (value == null) {
                                zO2 = zO5;
                            } else if (!StringsKt.T(value)) {
                                zO2 = com.facebook.appevents.j.O(value, zO5);
                            }
                            if (zO2) {
                                objE4 = androidx.work.multiprocess.p.c(applicationContext2);
                            } else {
                                objE4 = androidx.work.impl.q.e(applicationContext2);
                                objE4.getClass();
                            }
                            in.swiggy.android.commonapp.navigator.a.D(objE4);
                        } else if (c1Var instanceof c0) {
                            t tVar7 = (t) aVar2.get();
                            c0 c0Var = (c0) c1Var;
                            String str7 = c0Var.f57561a;
                            boolean z8 = c0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar17 = (in.swiggy.android.mvvm.home.services.o) tVar7;
                            oVar17.y();
                            AppCompatActivity appCompatActivity10 = oVar17.f57674a;
                            SharedPreferences sharedPreferencesS = oVar17.s();
                            Object obj5 = oVar17.l().get();
                            obj5.getClass();
                            appCompatActivity10.getClass();
                            in.swiggy.android.feature.egregiouscart.d.b0(appCompatActivity10, str7, sharedPreferencesS, z8, (IFeatureFlags) obj5);
                        } else if (c1Var instanceof h0) {
                            in.swiggy.android.mvvm.home.services.o oVar18 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar18.p1 = true;
                            in.swiggy.android.repositories.interfaces.b bVar3 = oVar18.u;
                            if (bVar3 == null) {
                                Intrinsics.l("xpExperimentContext");
                                throw null;
                            }
                            androidx.transition.o.w(bVar3);
                            if (g0.f30333f) {
                                g0.f30333f = false;
                                String string = oVar18.s().getString("FCM_KEY", "");
                                if (string == null || !com.google.android.play.core.appupdate.b.v0(string)) {
                                    FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new in.swiggy.android.menupage.provider.c(oVar18, 2)).d(new in.swiggy.android.docamerapaybill.fragments.a(24));
                                } else {
                                    in.swiggy.android.analytics.impl.a aVar9 = oVar18.f57683k;
                                    if (aVar9 == null) {
                                        Intrinsics.l("mSwiggyEventLogger");
                                        throw null;
                                    }
                                    aVar9.y(string);
                                    g0.f30334g = true;
                                }
                                in.swiggy.android.analytics.impl.a aVar10 = oVar18.f57683k;
                                if (aVar10 == null) {
                                    Intrinsics.l("mSwiggyEventLogger");
                                    throw null;
                                }
                                in.swiggy.android.repositories.interfaces.a aVar11 = oVar18.x;
                                if (aVar11 == null) {
                                    Intrinsics.l(LogSubCategory.Action.USER);
                                    throw null;
                                }
                                try {
                                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar11).T()) {
                                        g0.b = true;
                                    } else {
                                        String str8 = g0.f30336i;
                                        String str9 = g0.f30337j;
                                        try {
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).getClass();
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).h(str8, str9);
                                        } catch (Throwable th) {
                                            in.swiggy.android.analytics.impl.a.i(th);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    in.swiggy.android.commons.utils.w.l("EventLoggerSingleton", th2);
                                }
                            }
                            AppCompatActivity appCompatActivity11 = oVar18.f57674a;
                            if (oVar18.g1) {
                                oVar18.g1 = false;
                                dagger.a aVar12 = oVar18.J;
                                if (aVar12 == null) {
                                    Intrinsics.l("aggregatedLaunchLogger");
                                    throw null;
                                }
                                ((in.swiggy.android.feature.launch.a) aVar12.get()).c();
                                Context applicationContext3 = appCompatActivity11.getApplicationContext();
                                applicationContext3.getClass();
                                Object obj6 = oVar18.l().get();
                                obj6.getClass();
                                String value2 = ((IFeatureFlags) obj6).getValue("use_remote_work");
                                boolean zO6 = com.facebook.appevents.j.O("true", true);
                                if (value2 == null) {
                                    zO3 = zO6;
                                } else if (!StringsKt.T(value2)) {
                                    zO3 = com.facebook.appevents.j.O(value2, zO6);
                                }
                                if (zO3) {
                                    objE3 = androidx.work.multiprocess.p.c(applicationContext3);
                                } else {
                                    objE3 = androidx.work.impl.q.e(applicationContext3);
                                    objE3.getClass();
                                }
                                oVar18.y();
                                LayoutType layoutType = LayoutType.FOOD;
                                layoutType.getClass();
                                com.google.android.play.core.splitinstall.o.P(objE3, layoutType);
                                in.swiggy.android.foodcartcommons.services.c.f0(oVar18);
                                Context applicationContext4 = appCompatActivity11.getApplicationContext();
                                if (applicationContext4 != null && !new a1(applicationContext4).b.areNotificationsEnabled()) {
                                    in.swiggy.android.analytics.gtm.c cVarG = oVar18.o().g("pn", "pn-unsubscribe", "-", "-");
                                    cVarG.getClass();
                                    oVar18.o().d(cVarG);
                                }
                                com.facebook.internal.x.F(new androidx.work.impl.utils.g(oVar18, 13));
                            }
                            oVar18.H();
                            break;
                        } else if (c1Var instanceof u0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y0(((u0) c1Var).f57689a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.v) {
                            in.swiggy.android.mvvm.home.services.o oVar19 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity12 = oVar19.f57674a;
                            if (oVar19.s().getLong("image_cache_config", 0L) <= 0) {
                                Object obj7 = oVar19.l().get();
                                obj7.getClass();
                                String value3 = ((IFeatureFlags) obj7).getValue("use_remote_work");
                                boolean zO7 = com.facebook.appevents.j.O("true", true);
                                if (value3 == null) {
                                    zO4 = zO7;
                                } else if (!StringsKt.T(value3)) {
                                    zO4 = com.facebook.appevents.j.O(value3, zO7);
                                }
                                appCompatActivity12.getClass();
                                if (zO4) {
                                    objE2 = androidx.work.multiprocess.p.c(appCompatActivity12);
                                } else {
                                    objE2 = androidx.work.impl.q.e(appCompatActivity12);
                                    objE2.getClass();
                                }
                                oVar19.y();
                                try {
                                    kotlin.k kVar = Result.b;
                                    File cacheDir = appCompatActivity12.getCacheDir();
                                    com.facebook.appevents.iap.t.O(cacheDir != null ? new File[]{cacheDir} : null);
                                } catch (Throwable th3) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th3);
                                }
                                com.facebook.appevents.iap.t.Q(objE2);
                            }
                            break;
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.a1) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z0(((in.swiggy.android.mvvm.home.a1) c1Var).f57554a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.c) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$2(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.o) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).E();
                        } else if (c1Var instanceof q0) {
                            LifecycleOwner lifecycleOwnerC = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.c();
                            if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.e) {
                                ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwnerC)).u1()).h5();
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j) {
                                y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC)).B1();
                                Object objC = yVarB1 != null ? yVarB1.c() : null;
                                if (objC instanceof in.swiggy.android.discovery.interfaces.d) {
                                    ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) objC)).u1()).O6();
                                }
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.d) {
                                ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerC)).u1()).O6();
                            }
                        } else if (c1Var instanceof s) {
                            t tVar8 = (t) aVar2.get();
                            s sVar = (s) c1Var;
                            FeedbackLaunchItem feedbackLaunchItem = sVar.f57606a;
                            int i17 = sVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar20 = (in.swiggy.android.mvvm.home.services.o) tVar8;
                            oVar20.getClass();
                            if (feedbackLaunchItem != null) {
                                int i18 = DashActivity.n;
                                in.swiggy.android.widget.instamart.item.kit.marker.c.w(oVar20.f57674a, feedbackLaunchItem, Integer.valueOf(i17));
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.y) {
                            t tVar9 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.y yVar = (in.swiggy.android.mvvm.home.y) c1Var;
                            FeedbackOrder feedbackOrder = yVar.f57874a;
                            int i19 = yVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar21 = (in.swiggy.android.mvvm.home.services.o) tVar9;
                            dagger.a aVar13 = oVar21.D;
                            if (aVar13 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            Object obj8 = aVar13.get();
                            obj8.getClass();
                            in.swiggy.android.ratingkit.interfaces.a aVar14 = (in.swiggy.android.ratingkit.interfaces.a) obj8;
                            AppCompatActivity appCompatActivity13 = oVar21.f57674a;
                            String str10 = (feedbackOrder == null || (str = feedbackOrder.mOrderId) == null) ? "" : str;
                            EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
                            EdmRatingType edmRatingType = EdmRatingType.restaurant;
                            RatingSource ratingSource = RatingSource.HOME_CROUTON;
                            companion.getClass();
                            EdmRatingType.Companion.a(edmRatingType, ratingSource);
                            ((in.swiggy.android.feature.rating.b) aVar14).b(appCompatActivity13, str10, edmRatingType, i19, null);
                        } else if (c1Var instanceof k0) {
                            t tVar10 = (t) aVar2.get();
                            EdmPostableRating edmPostableRating = ((k0) c1Var).f57589a;
                            in.swiggy.android.mvvm.home.services.o oVar22 = (in.swiggy.android.mvvm.home.services.o) tVar10;
                            dagger.a aVar15 = oVar22.O;
                            if (aVar15 == null) {
                                Intrinsics.l("navigation");
                                throw null;
                            }
                            in.swiggy.android.navigation.a aVar16 = (in.swiggy.android.navigation.a) aVar15.get();
                            AppCompatActivity appCompatActivity14 = oVar22.f57674a;
                            edmPostableRating.getClass();
                            aVar16.getClass();
                            appCompatActivity14.getClass();
                            Context applicationContext5 = appCompatActivity14.getApplicationContext();
                            applicationContext5.getClass();
                            IFeatureFlags iFeatureFlags = aVar16.f60189j;
                            iFeatureFlags.getClass();
                            String value4 = iFeatureFlags.getValue("use_remote_work");
                            boolean zO8 = com.facebook.appevents.j.O("true", true);
                            if (value4 == null) {
                                zO = zO8;
                            } else if (!StringsKt.T(value4)) {
                                zO = com.facebook.appevents.j.O(value4, zO8);
                            }
                            if (zO) {
                                objE = androidx.work.multiprocess.p.c(applicationContext5);
                            } else {
                                objE = androidx.work.impl.q.e(applicationContext5);
                                objE.getClass();
                            }
                            in.swiggy.android.dodineoutwidgets.di.a.Q(objE, edmPostableRating);
                        } else if (c1Var instanceof i0) {
                            t tVar11 = (t) aVar2.get();
                            i0 i0Var = (i0) c1Var;
                            String str11 = i0Var.f57582a;
                            String str12 = i0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar23 = (in.swiggy.android.mvvm.home.services.o) tVar11;
                            dagger.a aVar17 = oVar23.o;
                            if (aVar17 == null) {
                                Intrinsics.l("paymentCartObjectService");
                                throw null;
                            }
                            ((in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar17.get())).a(str11, str12, "HomeActivityViewModel", "payment", oVar23.f57674a);
                        } else if (c1Var instanceof n0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z3();
                        } else if (c1Var instanceof m0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y1();
                        } else if (c1Var instanceof f0) {
                            ((in.swiggy.android.discovery.dynamicbottombar.c) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.u.getF87262a()).b(false);
                        } else if (c1Var instanceof l0) {
                            dagger.a aVar18 = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).V;
                            if (aVar18 == null) {
                                Intrinsics.l("instamartLottieLoaderHelper");
                                throw null;
                            }
                            ((in.swiggy.android.web.utility.a) aVar18.get()).a();
                        } else if (c1Var instanceof s0) {
                            in.swiggy.android.mvvm.home.services.o oVar24 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar24.i();
                            Object obj9 = oVar24.f57675c.get();
                            obj9.getClass();
                            SharedPreferences sharedPreferencesS2 = oVar24.s();
                            ChatBubbleService.y = (in.swiggy.android.tejas.apiServices.f) obj9;
                            ChatBubbleService.z = sharedPreferencesS2;
                            oVar24.i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
                        } else if (c1Var instanceof y0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.d(in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.i) {
                            in.swiggy.android.mvvm.home.services.o oVar25 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity15 = oVar25.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity15.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity = appCompatActivity15 instanceof HomeActivity ? (HomeActivity) appCompatActivity15 : null;
                                if (homeActivity != null && (fVar2 = (in.swiggy.android.payment.utility.placeorder.f) homeActivity.B1().get()) != null && (wVarW2 = oVar25.w()) != null) {
                                    dagger.a aVar19 = wVarW2.c1;
                                    if (aVar19 == null) {
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    }
                                    androidx.compose.ui.unit.a.s((SharedPreferences) aVar19.get(), "upi_payment_vpa_flow_started_time_v2");
                                    in.swiggy.android.mvvm.home.viewmodel.s sVar2 = wVarW2.F5;
                                    sVar2.getClass();
                                    fVar2.e(sVar2, "", kotlin.collections.p0.c(), null, null, "", null, false);
                                    wVarW2.S5("native", null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.j) {
                            t tVar12 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.j jVar2 = (in.swiggy.android.mvvm.home.j) c1Var;
                            String str13 = jVar2.f57583a;
                            HashMap map = jVar2.b;
                            PaymentPendingRequestPayload paymentPendingRequestPayload = jVar2.f57584c;
                            in.swiggy.android.mvvm.home.services.o oVar26 = (in.swiggy.android.mvvm.home.services.o) tVar12;
                            oVar26.getClass();
                            AppCompatActivity appCompatActivity16 = oVar26.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity16.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity2 = appCompatActivity16 instanceof HomeActivity ? (HomeActivity) appCompatActivity16 : null;
                                if (homeActivity2 != null && (fVar = (in.swiggy.android.payment.utility.placeorder.f) homeActivity2.B1().get()) != null && (wVarW = oVar26.w()) != null) {
                                    boolean zB = k.a.B(wVarW.L4());
                                    PendingPaymentRequestParams f65901d = paymentPendingRequestPayload.getF65901d();
                                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("paymentMethodName", paymentPendingRequestPayload.getF65899a()), new Pair("paymentRequestHost", paymentPendingRequestPayload.getF65901d().getB()), new Pair("paymentRequestEndpoint", paymentPendingRequestPayload.getF65901d().getF65904c()), new Pair("paymentRequestMethod", paymentPendingRequestPayload.getF65901d().getF65903a()), new Pair("paymentBusinessLine", paymentPendingRequestPayload.getB()), new Pair("paymentMarketplaceCategory", paymentPendingRequestPayload.getF65900c()));
                                    fVar.e(wVarW.F5, str13, f65901d.getF65906e(), map, f65901d.getF65907f(), f65901d.getF65903a(), linkedHashMapI, zB);
                                    wVarW.S5("web", linkedHashMapI);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.k(((in.swiggy.android.mvvm.home.g0) c1Var).f57576a);
                        } else if (c1Var instanceof e0) {
                            in.swiggy.android.mvvm.home.services.o oVar27 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar27.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar27.h().get()).c());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).m0("nux");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.l) {
                            t tVar13 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.l lVar = (in.swiggy.android.mvvm.home.l) c1Var;
                            String str14 = lVar.f57590a;
                            androidx.compose.foundation.lazy.b0 b0Var = lVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar28 = (in.swiggy.android.mvvm.home.services.o) tVar13;
                            oVar28.getClass();
                            b0Var.invoke(Boolean.valueOf(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar28.p().get())).a(oVar28.f57674a, str14)));
                            if (!com.bumptech.glide.e.E(str14)) {
                                in.swiggy.android.instamart_widgets.di.b.t();
                            }
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.b)) {
                            in.swiggy.android.mvvm.home.services.o oVar29 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar29.n();
                            AppCompatActivity appCompatActivity17 = oVar29.f57674a;
                            appCompatActivity17.getClass();
                            try {
                                int i110 = SystemCheckActivity.f66136k;
                                appCompatActivity17.startActivity(in.swiggy.android.widget.grid.rxcards.view.di.b.I(appCompatActivity17));
                                appCompatActivity17.finishAffinity();
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l("HomeActUICompService", e3);
                            }
                            break;
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.f57588a)) {
                            in.swiggy.android.tejas.apiServices.f fVar3 = (in.swiggy.android.tejas.apiServices.f) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57675c.get();
                            in.swiggy.android.tejas.oldapi.c cVar3 = new in.swiggy.android.tejas.oldapi.c(new in.swiggy.android.docamerapaybill.fragments.a(25), new in.swiggy.android.docamerapaybill.fragments.a(25));
                            in.swiggy.android.docamerapaybill.fragments.a aVar20 = new in.swiggy.android.docamerapaybill.fragments.a(26);
                            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarC = fVar3.k() ? fVar3.a().c(Collections.EMPTY_MAP) : null;
                            if (!fVar3.k()) {
                                dVarC = fVar3.a().c(Collections.EMPTY_MAP).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                            }
                            io.reactivex.d dVarJ = fVar3.j(dVarC);
                            in.swiggy.android.networkutils.e eVarI = fVar3.i(cVar3, aVar20, null);
                            dVarJ.a(eVarI);
                            fVar3.b().b(eVarI);
                        } else if (c1Var instanceof t0) {
                            in.swiggy.android.mvvm.home.services.o oVar30 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity18 = oVar30.f57674a;
                            Object obj10 = oVar30.l().get();
                            obj10.getClass();
                            in.swiggy.android.feature.fingerprint.e.t0(appCompatActivity18, (IFeatureFlags) obj10);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.e) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57674a.getWindow().setNavigationBarColor(((in.swiggy.android.mvvm.home.e) c1Var).f57566a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.n) {
                            Object obj11 = aVar2.get();
                            obj11.getClass();
                            in.swiggy.android.mvvm.home.n nVar3 = (in.swiggy.android.mvvm.home.n) c1Var;
                            in.swiggy.android.widget.clustercard.di.a.s((t) obj11, nVar3.b(), nVar3.a(), nVar3.c());
                        } else if (c1Var instanceof b1) {
                            b1 b1Var = (b1) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).B0(b1Var.a(), b1Var.b());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.t) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).P(((in.swiggy.android.mvvm.home.t) c1Var).a());
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                        eVar2.getClass();
                        in.swiggy.android.mvvm.home.services.o oVar31 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar31.getClass();
                        w wVarW3 = oVar31.w();
                        if (wVarW3 != null) {
                            skeletonTrigger = wVarW3.k4;
                            wVarW3.k4 = SkeletonTrigger.APP_STARTUP;
                            if (skeletonTrigger == null) {
                                skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                            }
                        } else {
                            skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                        }
                        LifecycleOwner lifecycleOwnerV = oVar31.v();
                        in.swiggy.android.bottombar.interfaces.f fVar4 = lifecycleOwnerV instanceof in.swiggy.android.bottombar.interfaces.f ? (in.swiggy.android.bottombar.interfaces.f) lifecycleOwnerV : null;
                        if (fVar4 != null ? ((LynxFragment) fVar4).Q1() : false) {
                            if (wVarW3 != null) {
                                wVarW3.r = true;
                            }
                            if (wVarW3 != null) {
                                skeletonTrigger.getClass();
                                wVarW3.k4 = skeletonTrigger;
                            }
                        } else {
                            in.swiggy.android.apputils.c0 c0Var2 = oVar31.c1;
                            if (c0Var2 == null) {
                                Intrinsics.l("swiggyDataSourceHandler");
                                throw null;
                            }
                            oVar31.A1 = c0Var2.h();
                            if (wVarW3 != null) {
                                in.swiggy.android.mvvm.home.viewmodel.y.a(wVarW3, eVar2, skeletonTrigger);
                            }
                        }
                        return Unit.f87273a;
                    case 2:
                        return a(obj);
                    case 3:
                        in.swiggy.android.mvvm.home.models.a aVar21 = (in.swiggy.android.mvvm.home.models.a) obj;
                        t tVar14 = (t) ((dagger.a) nVar2.b).get();
                        int iA = aVar21.a();
                        double dB = aVar21.b();
                        double dC = aVar21.c();
                        in.swiggy.android.mvvm.home.services.o oVar32 = (in.swiggy.android.mvvm.home.services.o) tVar14;
                        AppCompatActivity appCompatActivity19 = oVar32.f57674a;
                        if (oVar32.r == null) {
                            Intrinsics.l("buildConfigDataProvider");
                            throw null;
                        }
                        FragmentManager supportFragmentManager2 = appCompatActivity19.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        if (supportFragmentManager2.findFragmentByTag("cloned_app_screen") == null) {
                            ClonedAppDetectFragment clonedAppDetectFragmentC = in.swiggy.android.nux.loginlimit.h.C(iA, dB, dC);
                            if (oVar32.t().f64514f && (fragmentFindFragmentByTag = appCompatActivity19.getSupportFragmentManager().findFragmentByTag("location-splash-screen")) != null) {
                                q1 q1VarBeginTransaction3 = appCompatActivity19.getSupportFragmentManager().beginTransaction();
                                if (q1VarBeginTransaction3 != null) {
                                    q1VarBeginTransaction3.i(fragmentFindFragmentByTag);
                                    ((androidx.fragment.app.a) q1VarBeginTransaction3).p(true);
                                }
                                HomeActivity homeActivity3 = appCompatActivity19 instanceof HomeActivity ? (HomeActivity) appCompatActivity19 : null;
                                if (homeActivity3 != null && (fVarW1 = homeActivity3.w1()) != null && (frameLayout = fVarW1.U) != null) {
                                    frameLayout.removeAllViews();
                                }
                            }
                            q1 q1VarBeginTransaction4 = supportFragmentManager2.beginTransaction();
                            q1VarBeginTransaction4.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, clonedAppDetectFragmentC, "cloned_app_screen", 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction4).p(true);
                            oVar32.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar32.h().get()).c());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.mvvm.home.services.o oVar33 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar33.n();
                        AppCompatActivity appCompatActivity20 = oVar33.f57674a;
                        appCompatActivity20.getClass();
                        int i111 = IrctcActivity.I;
                        in.swiggy.android.nux.fragments.b.X(appCompatActivity20, (Bundle) obj);
                        return Unit.f87273a;
                    default:
                        ((in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get())).V((Bundle) obj);
                        return Unit.f87273a;
                }
            }
        }));
        final int i10 = 5;
        wVarV1.m4.observe(this, new androidx.navigation.fragment.j(i8, new Function1() { // from class: in.swiggy.android.mvvm.d
            private final Object a(Object obj) {
                String strC;
                ObservableBoolean observableBoolean;
                ObservableBoolean observableBoolean2;
                i1 i1Var = (i1) obj;
                i1Var.getClass();
                dagger.a aVar2 = (dagger.a) nVar.b;
                boolean z2 = false;
                if (i1Var instanceof h1) {
                    in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                    oVar.y1 = true;
                    w wVarW = oVar.w();
                    if (wVarW != null && (observableBoolean2 = wVarW.s) != null) {
                        z2 = observableBoolean2.b;
                    }
                    if (z2) {
                        oVar.b.s(true, oVar.A1);
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar.r().get())).B.a(in.swiggy.android.discovery.pageskeleton.datamanager.d.f42028a);
                    }
                } else {
                    if (!(i1Var instanceof g1)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    t tVar = (t) aVar2.get();
                    boolean zA = ((g1) i1Var).a();
                    in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) tVar;
                    oVar2.y1 = false;
                    oVar2.b.s(false, oVar2.A1);
                    if (((in.swiggy.android.overlay.handler.b) oVar2.q().get()).e()) {
                        Object obj2 = oVar2.q().get();
                        obj2.getClass();
                        ((in.swiggy.android.overlay.handler.b) obj2).a(in.swiggy.android.overlay.data.f.f61264a, false);
                    }
                    w wVarW2 = oVar2.w();
                    if (Intrinsics.e((wVarW2 == null || (observableBoolean = wVarW2.s) == null) ? null : Boolean.valueOf(observableBoolean.b), Boolean.TRUE)) {
                        if (((in.swiggy.android.apputils.bottombar.d) oVar2.h().get()).e() && !zA && v.t(oVar2.s(), "home_page_redirection", "true")) {
                            dagger.a aVar3 = oVar2.W;
                            if (aVar3 == null) {
                                Intrinsics.l("atsService");
                                throw null;
                            }
                            in.swiggy.android.mxn.swiggyats.c cVar = ((in.swiggy.android.swiggyats.a) aVar3.get()).f64714e;
                            String str = (cVar == null || (strC = cVar.c()) == null || strC.length() == 0) ? false : true ? ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).b : null;
                            if (str != null) {
                                oVar2.q0(null, str);
                            } else {
                                oVar2.n0();
                            }
                        } else {
                            oVar2.n0();
                        }
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) oVar2.r().get())).o();
                    }
                }
                return Unit.f87273a;
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0106  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.payment.utility.placeorder.f fVar;
                w wVarW;
                in.swiggy.android.payment.utility.placeorder.f fVar2;
                w wVarW2;
                Object objE;
                String str;
                Object objE2;
                Object objE3;
                Object objE4;
                Fragment fragmentX;
                SkeletonTrigger skeletonTrigger;
                Fragment fragmentFindFragmentByTag;
                in.swiggy.android.commonapp.databinding.f fVarW1;
                FrameLayout frameLayout;
                int i11 = i10;
                boolean zO = false;
                boolean zO2 = false;
                boolean zO3 = false;
                boolean zO4 = false;
                androidx.compose.foundation.text.input.internal.n nVar2 = nVar;
                switch (i11) {
                    case 0:
                        d0 d0Var = (d0) nVar2.f4810c;
                        dagger.a aVar2 = (dagger.a) nVar2.b;
                        c1 c1Var = (c1) obj;
                        c1Var.getClass();
                        in.swiggy.android.commons.utils.w.e("HomeActivityNavigator", "listenToEventHandler " + c1Var);
                        if (c1Var instanceof x) {
                            Object obj2 = aVar2.get();
                            obj2.getClass();
                            x xVar = (x) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) obj2)).W(xVar.f57872a, null, xVar.b, "ux4-home-page", null, null, null, null);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.x0) {
                            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            in.swiggy.android.commonapp.worker.a aVarY = oVar.y();
                            AppCompatActivity appCompatActivity = oVar.f57674a;
                            Object obj3 = oVar.l().get();
                            obj3.getClass();
                            aVarY.a(appCompatActivity, (IFeatureFlags) obj3);
                        } else if (c1Var instanceof z) {
                            in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            boolean z2 = oVar2.s().getBoolean("nuxLocationSetupInProgress", false);
                            boolean z3 = oVar2.s().getBoolean("signupGiftJourneyInProgress", false);
                            boolean z4 = oVar2.s().getBoolean("nuxGiftRevealSetupInProgress", false);
                            int i12 = LoginActivityV2.O;
                            AppCompatActivity appCompatActivity2 = oVar2.f57674a;
                            appCompatActivity2.getClass();
                            Intent intent = new Intent(appCompatActivity2, (Class<?>) LoginActivityV2.class);
                            intent.addFlags(Streams.DEFAULT_BUFFER_SIZE);
                            intent.putExtra("launchNuxLocationSetup", z2);
                            intent.putExtra("showSignupGiftJourney", z3);
                            intent.putExtra("showGiftReveal", z4);
                            appCompatActivity2.startActivity(intent);
                            appCompatActivity2.finishAffinity();
                        } else if (c1Var instanceof a0) {
                            t tVar = (t) aVar2.get();
                            String str2 = ((a0) c1Var).f57553a;
                            in.swiggy.android.mvvm.home.services.o oVar3 = (in.swiggy.android.mvvm.home.services.o) tVar;
                            oVar3.getClass();
                            str2.getClass();
                            AppCompatActivity appCompatActivity3 = oVar3.f57674a;
                            if (appCompatActivity3 instanceof HomeActivity) {
                                LynxData lynxData = new LynxData(str2, true, 1123, null, null, null, false, null, 248, null);
                                int requestCode = lynxData.getRequestCode();
                                Intent intent2 = new Intent(appCompatActivity3, (Class<?>) LynxActivity.class);
                                intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                                if (requestCode == -9) {
                                    appCompatActivity3.startActivity(intent2, null);
                                } else {
                                    appCompatActivity3.startActivityForResult(intent2, requestCode, null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f();
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.h) {
                            in.swiggy.android.mvvm.home.services.o oVar4 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            if (((in.swiggy.android.mvvm.home.h) c1Var).f57578a) {
                                Fragment fragmentFindFragmentByTag2 = oVar4.f57674a.getSupportFragmentManager().findFragmentByTag("AppUpdateFragment");
                                if (fragmentFindFragmentByTag2 instanceof AppUpdateFragment) {
                                    AppUpdateFragment appUpdateFragment = (AppUpdateFragment) fragmentFindFragmentByTag2;
                                    appUpdateFragment.U = false;
                                    appUpdateFragment.dismiss();
                                }
                            } else {
                                oVar4.getClass();
                            }
                        } else if (c1Var instanceof w0) {
                            in.swiggy.android.mvvm.home.services.o oVar5 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            Window window = oVar5.f57674a.getWindow();
                            window.getClass();
                            com.facebook.internal.x.N(window, new in.swiggy.android.mvvm.home.services.m(oVar5, zO ? 1 : 0));
                        } else if (c1Var instanceof r0) {
                            in.swiggy.android.mvvm.home.services.o oVar6 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar6.getClass();
                            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("actual-splash-time"));
                            oVar6.w0(false);
                            oVar6.n();
                            AppCompatActivity appCompatActivity4 = oVar6.f57674a;
                            in.swiggy.android.splashcommon.b bVarT = oVar6.t();
                            dagger.a aVar3 = oVar6.f57677e;
                            if (aVar3 == null) {
                                Intrinsics.l("splashTimeInstrumenter");
                                throw null;
                            }
                            in.swiggy.android.menupage.service.a aVar4 = new in.swiggy.android.menupage.service.a(oVar6, 6);
                            appCompatActivity4.getClass();
                            if (appCompatActivity4.getSupportFragmentManager().findFragmentByTag("location-splash-screen") == null) {
                                boolean z5 = bVarT.c() && appCompatActivity4.getSupportFragmentManager().findFragmentByTag("cloned_app_screen") == null;
                                if (z5) {
                                    int i13 = SplashLocationFragmentRevamped.C1;
                                    fragmentX = in.swiggy.android.orderdetails.utils.b.N();
                                } else {
                                    int i14 = SplashLocationFragment.c1;
                                    fragmentX = in.swiggy.android.menupage.fragment.g.x();
                                }
                                if (z5) {
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.OverallTime);
                                    ((in.swiggy.android.splashrevamped.b) aVar3.get()).e(SplashInstrumentationEvent.Inflation);
                                    bVarT.d(true);
                                }
                                q1 q1VarBeginTransaction = appCompatActivity4.getSupportFragmentManager().beginTransaction();
                                q1VarBeginTransaction.getClass();
                                if (!z5) {
                                    q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.fragment_fade_in, in.swiggy.android.commonapp.d.slide_down, 0, 0);
                                }
                                q1VarBeginTransaction.j(in.swiggy.android.commonapp.h.home_activity_controller_container, fragmentX, "location-splash-screen");
                                androidx.camera.camera2.interop.a aVar5 = new androidx.camera.camera2.interop.a(aVar4, z5, 7);
                                if (q1VarBeginTransaction.f10775g) {
                                    defpackage.e.f("This transaction is already being added to the back stack");
                                    return null;
                                }
                                q1VarBeginTransaction.f10776h = false;
                                if (q1VarBeginTransaction.q == null) {
                                    q1VarBeginTransaction.q = new ArrayList();
                                }
                                q1VarBeginTransaction.q.add(aVar5);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            } else {
                                aVar4.invoke(Boolean.FALSE);
                            }
                            in.swiggy.android.mvvm.home.services.j jVar = oVar6.b;
                            jVar.f().X.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            jVar.f().X.setVisibility(0);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.f) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$1(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.p) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).F(((in.swiggy.android.mvvm.home.p) c1Var).f57600a);
                        } else if (c1Var instanceof z0) {
                            in.swiggy.android.mvvm.home.services.o oVar7 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar7.getClass();
                            in.swiggy.android.foodcartcommons.services.c.f0(oVar7);
                        } else if (c1Var instanceof u) {
                            t tVar2 = (t) aVar2.get();
                            u uVar = (u) c1Var;
                            boolean z6 = uVar.f57688a;
                            boolean z7 = uVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar8 = (in.swiggy.android.mvvm.home.services.o) tVar2;
                            AppCompatActivity appCompatActivity5 = oVar8.f57674a;
                            if (!oVar8.e1) {
                                oVar8.e1 = true;
                                if (z7) {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity5)) {
                                        FragmentManager supportFragmentManager = appCompatActivity5.getSupportFragmentManager();
                                        supportFragmentManager.getClass();
                                        AppUpdateFragment appUpdateFragmentO = in.swiggy.android.commonapp.navigator.e.o(!z6);
                                        if (in.swiggy.android.dodineoutwidgets.di.a.h(supportFragmentManager)) {
                                            try {
                                                q1 q1VarBeginTransaction2 = supportFragmentManager.beginTransaction();
                                                q1VarBeginTransaction2.getClass();
                                                q1VarBeginTransaction2.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, appUpdateFragmentO, "AppUpdateFragment", 1);
                                                ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                                                break;
                                            } catch (IllegalStateException unused) {
                                            }
                                        }
                                    }
                                } else {
                                    oVar8.n();
                                    appCompatActivity5.getClass();
                                    String str3 = ForceUpdateActivity.x;
                                    _COROUTINE.a.x(appCompatActivity5, z6);
                                    appCompatActivity5.finish();
                                }
                            }
                        } else if (c1Var instanceof o0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).e1 = false;
                        } else if (c1Var instanceof j0) {
                            in.swiggy.android.mvvm.home.services.o oVar9 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar9.n();
                            AppCompatActivity appCompatActivity6 = oVar9.f57674a;
                            appCompatActivity6.getClass();
                            int i15 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity6);
                        } else if (c1Var instanceof b0) {
                            t tVar3 = (t) aVar2.get();
                            Order order = ((b0) c1Var).f57558a;
                            in.swiggy.android.mvvm.home.services.o oVar10 = (in.swiggy.android.mvvm.home.services.o) tVar3;
                            oVar10.getClass();
                            int i16 = TrackOrderActivity.N;
                            in.swiggy.android.mxn.feature.floatingwidget.view.a.k(oVar10.f57674a, order.mOrderId, null, 12);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d) {
                            t tVar4 = (t) aVar2.get();
                            String str4 = ((in.swiggy.android.mvvm.home.d) c1Var).f57562a;
                            in.swiggy.android.mvvm.home.services.o oVar11 = (in.swiggy.android.mvvm.home.services.o) tVar4;
                            dagger.a aVar6 = oVar11.D;
                            if (aVar6 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            ((in.swiggy.android.feature.rating.b) ((in.swiggy.android.ratingkit.interfaces.a) aVar6.get())).a(oVar11.f57674a, str4 != null ? str4 : "");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.q) {
                            in.swiggy.android.mvvm.home.services.o oVar12 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar12.n();
                            AppCompatActivity appCompatActivity7 = oVar12.f57674a;
                            appCompatActivity7.getClass();
                            int i17 = AccountContainerActivity.C;
                            in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity7);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.w) {
                            t tVar5 = (t) aVar2.get();
                            String str5 = ((in.swiggy.android.mvvm.home.w) c1Var).f57870a;
                            in.swiggy.android.mvvm.home.services.o oVar13 = (in.swiggy.android.mvvm.home.services.o) tVar5;
                            oVar13.getClass();
                            str5.getClass();
                            in.swiggy.android.foodcartcommons.services.c.I(oVar13, str5);
                        } else if (c1Var instanceof p0) {
                            p0 p0Var = (p0) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.p(p0Var.f57601a, p0Var.b);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.m) {
                            t tVar6 = (t) aVar2.get();
                            String str6 = ((in.swiggy.android.mvvm.home.m) c1Var).f57592a;
                            in.swiggy.android.mvvm.home.services.o oVar14 = (in.swiggy.android.mvvm.home.services.o) tVar6;
                            if (str6 != null) {
                                dagger.a aVar7 = oVar14.G;
                                if (aVar7 == null) {
                                    Intrinsics.l("deepLinkUrlUtils");
                                    throw null;
                                }
                                ((in.swiggy.android.apputils.e) aVar7.get()).a(oVar14.f57674a, str6);
                            } else {
                                oVar14.getClass();
                            }
                        } else if (c1Var instanceof v0) {
                            in.swiggy.android.mvvm.home.services.o oVar15 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar15.y();
                            AppCompatActivity appCompatActivity8 = oVar15.f57674a;
                            in.swiggy.android.repositories.interfaces.a aVar8 = oVar15.x;
                            if (aVar8 == null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            boolean zE0 = com.bumptech.glide.d.e0(((in.swiggy.android.repositories.saveablecontexts.f) aVar8).t());
                            in.swiggy.android.commons.utils.contextservice.c cVar = oVar15.H;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar).u();
                            String upperCase = Build.MANUFACTURER.toUpperCase();
                            upperCase.getClass();
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = oVar15.H;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u();
                            String strS = androidx.work.impl.model.z.s();
                            strS.getClass();
                            appCompatActivity8.getClass();
                            androidx.camera.core.impl.utils.executor.i.j0(appCompatActivity8, true, zE0, upperCase, strS);
                        } else if (c1Var instanceof r) {
                            in.swiggy.android.mvvm.home.services.o oVar16 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar16.y();
                            AppCompatActivity appCompatActivity9 = oVar16.f57674a;
                            oVar16.s();
                            Object obj4 = oVar16.l().get();
                            obj4.getClass();
                            appCompatActivity9.getClass();
                            Context applicationContext2 = appCompatActivity9.getApplicationContext();
                            applicationContext2.getClass();
                            String value = ((IFeatureFlags) obj4).getValue("use_remote_work");
                            boolean zO5 = com.facebook.appevents.j.O("true", true);
                            if (value == null) {
                                zO2 = zO5;
                            } else if (!StringsKt.T(value)) {
                                zO2 = com.facebook.appevents.j.O(value, zO5);
                            }
                            if (zO2) {
                                objE4 = androidx.work.multiprocess.p.c(applicationContext2);
                            } else {
                                objE4 = androidx.work.impl.q.e(applicationContext2);
                                objE4.getClass();
                            }
                            in.swiggy.android.commonapp.navigator.a.D(objE4);
                        } else if (c1Var instanceof c0) {
                            t tVar7 = (t) aVar2.get();
                            c0 c0Var = (c0) c1Var;
                            String str7 = c0Var.f57561a;
                            boolean z8 = c0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar17 = (in.swiggy.android.mvvm.home.services.o) tVar7;
                            oVar17.y();
                            AppCompatActivity appCompatActivity10 = oVar17.f57674a;
                            SharedPreferences sharedPreferencesS = oVar17.s();
                            Object obj5 = oVar17.l().get();
                            obj5.getClass();
                            appCompatActivity10.getClass();
                            in.swiggy.android.feature.egregiouscart.d.b0(appCompatActivity10, str7, sharedPreferencesS, z8, (IFeatureFlags) obj5);
                        } else if (c1Var instanceof h0) {
                            in.swiggy.android.mvvm.home.services.o oVar18 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar18.p1 = true;
                            in.swiggy.android.repositories.interfaces.b bVar3 = oVar18.u;
                            if (bVar3 == null) {
                                Intrinsics.l("xpExperimentContext");
                                throw null;
                            }
                            androidx.transition.o.w(bVar3);
                            if (g0.f30333f) {
                                g0.f30333f = false;
                                String string = oVar18.s().getString("FCM_KEY", "");
                                if (string == null || !com.google.android.play.core.appupdate.b.v0(string)) {
                                    FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new in.swiggy.android.menupage.provider.c(oVar18, 2)).d(new in.swiggy.android.docamerapaybill.fragments.a(24));
                                } else {
                                    in.swiggy.android.analytics.impl.a aVar9 = oVar18.f57683k;
                                    if (aVar9 == null) {
                                        Intrinsics.l("mSwiggyEventLogger");
                                        throw null;
                                    }
                                    aVar9.y(string);
                                    g0.f30334g = true;
                                }
                                in.swiggy.android.analytics.impl.a aVar10 = oVar18.f57683k;
                                if (aVar10 == null) {
                                    Intrinsics.l("mSwiggyEventLogger");
                                    throw null;
                                }
                                in.swiggy.android.repositories.interfaces.a aVar11 = oVar18.x;
                                if (aVar11 == null) {
                                    Intrinsics.l(LogSubCategory.Action.USER);
                                    throw null;
                                }
                                try {
                                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar11).T()) {
                                        g0.b = true;
                                    } else {
                                        String str8 = g0.f30336i;
                                        String str9 = g0.f30337j;
                                        try {
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).getClass();
                                            ((in.swiggy.android.analytics.thirdparty.a) aVar10.b()).h(str8, str9);
                                        } catch (Throwable th) {
                                            in.swiggy.android.analytics.impl.a.i(th);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    in.swiggy.android.commons.utils.w.l("EventLoggerSingleton", th2);
                                }
                            }
                            AppCompatActivity appCompatActivity11 = oVar18.f57674a;
                            if (oVar18.g1) {
                                oVar18.g1 = false;
                                dagger.a aVar12 = oVar18.J;
                                if (aVar12 == null) {
                                    Intrinsics.l("aggregatedLaunchLogger");
                                    throw null;
                                }
                                ((in.swiggy.android.feature.launch.a) aVar12.get()).c();
                                Context applicationContext3 = appCompatActivity11.getApplicationContext();
                                applicationContext3.getClass();
                                Object obj6 = oVar18.l().get();
                                obj6.getClass();
                                String value2 = ((IFeatureFlags) obj6).getValue("use_remote_work");
                                boolean zO6 = com.facebook.appevents.j.O("true", true);
                                if (value2 == null) {
                                    zO3 = zO6;
                                } else if (!StringsKt.T(value2)) {
                                    zO3 = com.facebook.appevents.j.O(value2, zO6);
                                }
                                if (zO3) {
                                    objE3 = androidx.work.multiprocess.p.c(applicationContext3);
                                } else {
                                    objE3 = androidx.work.impl.q.e(applicationContext3);
                                    objE3.getClass();
                                }
                                oVar18.y();
                                LayoutType layoutType = LayoutType.FOOD;
                                layoutType.getClass();
                                com.google.android.play.core.splitinstall.o.P(objE3, layoutType);
                                in.swiggy.android.foodcartcommons.services.c.f0(oVar18);
                                Context applicationContext4 = appCompatActivity11.getApplicationContext();
                                if (applicationContext4 != null && !new a1(applicationContext4).b.areNotificationsEnabled()) {
                                    in.swiggy.android.analytics.gtm.c cVarG = oVar18.o().g("pn", "pn-unsubscribe", "-", "-");
                                    cVarG.getClass();
                                    oVar18.o().d(cVarG);
                                }
                                com.facebook.internal.x.F(new androidx.work.impl.utils.g(oVar18, 13));
                            }
                            oVar18.H();
                            break;
                        } else if (c1Var instanceof u0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y0(((u0) c1Var).f57689a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.v) {
                            in.swiggy.android.mvvm.home.services.o oVar19 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity12 = oVar19.f57674a;
                            if (oVar19.s().getLong("image_cache_config", 0L) <= 0) {
                                Object obj7 = oVar19.l().get();
                                obj7.getClass();
                                String value3 = ((IFeatureFlags) obj7).getValue("use_remote_work");
                                boolean zO7 = com.facebook.appevents.j.O("true", true);
                                if (value3 == null) {
                                    zO4 = zO7;
                                } else if (!StringsKt.T(value3)) {
                                    zO4 = com.facebook.appevents.j.O(value3, zO7);
                                }
                                appCompatActivity12.getClass();
                                if (zO4) {
                                    objE2 = androidx.work.multiprocess.p.c(appCompatActivity12);
                                } else {
                                    objE2 = androidx.work.impl.q.e(appCompatActivity12);
                                    objE2.getClass();
                                }
                                oVar19.y();
                                try {
                                    kotlin.k kVar = Result.b;
                                    File cacheDir = appCompatActivity12.getCacheDir();
                                    com.facebook.appevents.iap.t.O(cacheDir != null ? new File[]{cacheDir} : null);
                                } catch (Throwable th3) {
                                    kotlin.k kVar2 = Result.b;
                                    new Result.Failure(th3);
                                }
                                com.facebook.appevents.iap.t.Q(objE2);
                            }
                            break;
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.a1) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z0(((in.swiggy.android.mvvm.home.a1) c1Var).f57554a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.c) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityNavigator$listenToEventHandler$1$2(nVar2, null), 3);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.o) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).E();
                        } else if (c1Var instanceof q0) {
                            LifecycleOwner lifecycleOwnerC = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.c();
                            if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.e) {
                                ((in.swiggy.android.discovery.pageviewmodels.c0) ((HomeDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.e) lifecycleOwnerC)).u1()).h5();
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j) {
                                y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC)).B1();
                                Object objC = yVarB1 != null ? yVarB1.c() : null;
                                if (objC instanceof in.swiggy.android.discovery.interfaces.d) {
                                    ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) objC)).u1()).O6();
                                }
                            } else if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.d) {
                                ((in.swiggy.android.food.pageviewmodels.y) ((FoodDiscoveryFragment) ((in.swiggy.android.discovery.interfaces.d) lifecycleOwnerC)).u1()).O6();
                            }
                        } else if (c1Var instanceof s) {
                            t tVar8 = (t) aVar2.get();
                            s sVar = (s) c1Var;
                            FeedbackLaunchItem feedbackLaunchItem = sVar.f57606a;
                            int i18 = sVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar20 = (in.swiggy.android.mvvm.home.services.o) tVar8;
                            oVar20.getClass();
                            if (feedbackLaunchItem != null) {
                                int i19 = DashActivity.n;
                                in.swiggy.android.widget.instamart.item.kit.marker.c.w(oVar20.f57674a, feedbackLaunchItem, Integer.valueOf(i18));
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.y) {
                            t tVar9 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.y yVar = (in.swiggy.android.mvvm.home.y) c1Var;
                            FeedbackOrder feedbackOrder = yVar.f57874a;
                            int i110 = yVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar21 = (in.swiggy.android.mvvm.home.services.o) tVar9;
                            dagger.a aVar13 = oVar21.D;
                            if (aVar13 == null) {
                                Intrinsics.l("ratingLauncherUtility");
                                throw null;
                            }
                            Object obj8 = aVar13.get();
                            obj8.getClass();
                            in.swiggy.android.ratingkit.interfaces.a aVar14 = (in.swiggy.android.ratingkit.interfaces.a) obj8;
                            AppCompatActivity appCompatActivity13 = oVar21.f57674a;
                            String str10 = (feedbackOrder == null || (str = feedbackOrder.mOrderId) == null) ? "" : str;
                            EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
                            EdmRatingType edmRatingType = EdmRatingType.restaurant;
                            RatingSource ratingSource = RatingSource.HOME_CROUTON;
                            companion.getClass();
                            EdmRatingType.Companion.a(edmRatingType, ratingSource);
                            ((in.swiggy.android.feature.rating.b) aVar14).b(appCompatActivity13, str10, edmRatingType, i110, null);
                        } else if (c1Var instanceof k0) {
                            t tVar10 = (t) aVar2.get();
                            EdmPostableRating edmPostableRating = ((k0) c1Var).f57589a;
                            in.swiggy.android.mvvm.home.services.o oVar22 = (in.swiggy.android.mvvm.home.services.o) tVar10;
                            dagger.a aVar15 = oVar22.O;
                            if (aVar15 == null) {
                                Intrinsics.l("navigation");
                                throw null;
                            }
                            in.swiggy.android.navigation.a aVar16 = (in.swiggy.android.navigation.a) aVar15.get();
                            AppCompatActivity appCompatActivity14 = oVar22.f57674a;
                            edmPostableRating.getClass();
                            aVar16.getClass();
                            appCompatActivity14.getClass();
                            Context applicationContext5 = appCompatActivity14.getApplicationContext();
                            applicationContext5.getClass();
                            IFeatureFlags iFeatureFlags = aVar16.f60189j;
                            iFeatureFlags.getClass();
                            String value4 = iFeatureFlags.getValue("use_remote_work");
                            boolean zO8 = com.facebook.appevents.j.O("true", true);
                            if (value4 == null) {
                                zO = zO8;
                            } else if (!StringsKt.T(value4)) {
                                zO = com.facebook.appevents.j.O(value4, zO8);
                            }
                            if (zO) {
                                objE = androidx.work.multiprocess.p.c(applicationContext5);
                            } else {
                                objE = androidx.work.impl.q.e(applicationContext5);
                                objE.getClass();
                            }
                            in.swiggy.android.dodineoutwidgets.di.a.Q(objE, edmPostableRating);
                        } else if (c1Var instanceof i0) {
                            t tVar11 = (t) aVar2.get();
                            i0 i0Var = (i0) c1Var;
                            String str11 = i0Var.f57582a;
                            String str12 = i0Var.b;
                            in.swiggy.android.mvvm.home.services.o oVar23 = (in.swiggy.android.mvvm.home.services.o) tVar11;
                            dagger.a aVar17 = oVar23.o;
                            if (aVar17 == null) {
                                Intrinsics.l("paymentCartObjectService");
                                throw null;
                            }
                            ((in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar17.get())).a(str11, str12, "HomeActivityViewModel", "payment", oVar23.f57674a);
                        } else if (c1Var instanceof n0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).z3();
                        } else if (c1Var instanceof m0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).y1();
                        } else if (c1Var instanceof f0) {
                            ((in.swiggy.android.discovery.dynamicbottombar.c) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.u.getF87262a()).b(false);
                        } else if (c1Var instanceof l0) {
                            dagger.a aVar18 = ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).V;
                            if (aVar18 == null) {
                                Intrinsics.l("instamartLottieLoaderHelper");
                                throw null;
                            }
                            ((in.swiggy.android.web.utility.a) aVar18.get()).a();
                        } else if (c1Var instanceof s0) {
                            in.swiggy.android.mvvm.home.services.o oVar24 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar24.i();
                            Object obj9 = oVar24.f57675c.get();
                            obj9.getClass();
                            SharedPreferences sharedPreferencesS2 = oVar24.s();
                            ChatBubbleService.y = (in.swiggy.android.tejas.apiServices.f) obj9;
                            ChatBubbleService.z = sharedPreferencesS2;
                            oVar24.i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
                        } else if (c1Var instanceof y0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).i();
                            in.swiggy.android.feature.chatbubble.v2.manager.b.d(in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.i) {
                            in.swiggy.android.mvvm.home.services.o oVar25 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity15 = oVar25.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity15.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity = appCompatActivity15 instanceof HomeActivity ? (HomeActivity) appCompatActivity15 : null;
                                if (homeActivity != null && (fVar2 = (in.swiggy.android.payment.utility.placeorder.f) homeActivity.B1().get()) != null && (wVarW2 = oVar25.w()) != null) {
                                    dagger.a aVar19 = wVarW2.c1;
                                    if (aVar19 == null) {
                                        Intrinsics.l("lynxSharedPreferences");
                                        throw null;
                                    }
                                    androidx.compose.ui.unit.a.s((SharedPreferences) aVar19.get(), "upi_payment_vpa_flow_started_time_v2");
                                    in.swiggy.android.mvvm.home.viewmodel.s sVar2 = wVarW2.F5;
                                    sVar2.getClass();
                                    fVar2.e(sVar2, "", kotlin.collections.p0.c(), null, null, "", null, false);
                                    wVarW2.S5("native", null);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.j) {
                            t tVar12 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.j jVar2 = (in.swiggy.android.mvvm.home.j) c1Var;
                            String str13 = jVar2.f57583a;
                            HashMap map = jVar2.b;
                            PaymentPendingRequestPayload paymentPendingRequestPayload = jVar2.f57584c;
                            in.swiggy.android.mvvm.home.services.o oVar26 = (in.swiggy.android.mvvm.home.services.o) tVar12;
                            oVar26.getClass();
                            AppCompatActivity appCompatActivity16 = oVar26.f57674a;
                            if (Boolean.valueOf(in.swiggy.android.utils.h.b(appCompatActivity16.getApplicationContext()).b).equals(Boolean.TRUE)) {
                                HomeActivity homeActivity2 = appCompatActivity16 instanceof HomeActivity ? (HomeActivity) appCompatActivity16 : null;
                                if (homeActivity2 != null && (fVar = (in.swiggy.android.payment.utility.placeorder.f) homeActivity2.B1().get()) != null && (wVarW = oVar26.w()) != null) {
                                    boolean zB = k.a.B(wVarW.L4());
                                    PendingPaymentRequestParams f65901d = paymentPendingRequestPayload.getF65901d();
                                    LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("paymentMethodName", paymentPendingRequestPayload.getF65899a()), new Pair("paymentRequestHost", paymentPendingRequestPayload.getF65901d().getB()), new Pair("paymentRequestEndpoint", paymentPendingRequestPayload.getF65901d().getF65904c()), new Pair("paymentRequestMethod", paymentPendingRequestPayload.getF65901d().getF65903a()), new Pair("paymentBusinessLine", paymentPendingRequestPayload.getB()), new Pair("paymentMarketplaceCategory", paymentPendingRequestPayload.getF65900c()));
                                    fVar.e(wVarW.F5, str13, f65901d.getF65906e(), map, f65901d.getF65907f(), f65901d.getF65903a(), linkedHashMapI, zB);
                                    wVarW.S5("web", linkedHashMapI);
                                }
                            }
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.g0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).b.k(((in.swiggy.android.mvvm.home.g0) c1Var).f57576a);
                        } else if (c1Var instanceof e0) {
                            in.swiggy.android.mvvm.home.services.o oVar27 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar27.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar27.h().get()).c());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.d0) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).m0("nux");
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.l) {
                            t tVar13 = (t) aVar2.get();
                            in.swiggy.android.mvvm.home.l lVar = (in.swiggy.android.mvvm.home.l) c1Var;
                            String str14 = lVar.f57590a;
                            androidx.compose.foundation.lazy.b0 b0Var = lVar.b;
                            in.swiggy.android.mvvm.home.services.o oVar28 = (in.swiggy.android.mvvm.home.services.o) tVar13;
                            oVar28.getClass();
                            b0Var.invoke(Boolean.valueOf(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar28.p().get())).a(oVar28.f57674a, str14)));
                            if (!com.bumptech.glide.e.E(str14)) {
                                in.swiggy.android.instamart_widgets.di.b.t();
                            }
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.b)) {
                            in.swiggy.android.mvvm.home.services.o oVar29 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            oVar29.n();
                            AppCompatActivity appCompatActivity17 = oVar29.f57674a;
                            appCompatActivity17.getClass();
                            try {
                                int i111 = SystemCheckActivity.f66136k;
                                appCompatActivity17.startActivity(in.swiggy.android.widget.grid.rxcards.view.di.b.I(appCompatActivity17));
                                appCompatActivity17.finishAffinity();
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l("HomeActUICompService", e3);
                            }
                            break;
                        } else if (c1Var.equals(in.swiggy.android.mvvm.home.k.f57588a)) {
                            in.swiggy.android.tejas.apiServices.f fVar3 = (in.swiggy.android.tejas.apiServices.f) ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57675c.get();
                            in.swiggy.android.tejas.oldapi.c cVar3 = new in.swiggy.android.tejas.oldapi.c(new in.swiggy.android.docamerapaybill.fragments.a(25), new in.swiggy.android.docamerapaybill.fragments.a(25));
                            in.swiggy.android.docamerapaybill.fragments.a aVar20 = new in.swiggy.android.docamerapaybill.fragments.a(26);
                            io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarC = fVar3.k() ? fVar3.a().c(Collections.EMPTY_MAP) : null;
                            if (!fVar3.k()) {
                                dVarC = fVar3.a().c(Collections.EMPTY_MAP).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                            }
                            io.reactivex.d dVarJ = fVar3.j(dVarC);
                            in.swiggy.android.networkutils.e eVarI = fVar3.i(cVar3, aVar20, null);
                            dVarJ.a(eVarI);
                            fVar3.b().b(eVarI);
                        } else if (c1Var instanceof t0) {
                            in.swiggy.android.mvvm.home.services.o oVar30 = (in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get());
                            AppCompatActivity appCompatActivity18 = oVar30.f57674a;
                            Object obj10 = oVar30.l().get();
                            obj10.getClass();
                            in.swiggy.android.feature.fingerprint.e.t0(appCompatActivity18, (IFeatureFlags) obj10);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.e) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).f57674a.getWindow().setNavigationBarColor(((in.swiggy.android.mvvm.home.e) c1Var).f57566a);
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.n) {
                            Object obj11 = aVar2.get();
                            obj11.getClass();
                            in.swiggy.android.mvvm.home.n nVar3 = (in.swiggy.android.mvvm.home.n) c1Var;
                            in.swiggy.android.widget.clustercard.di.a.s((t) obj11, nVar3.b(), nVar3.a(), nVar3.c());
                        } else if (c1Var instanceof b1) {
                            b1 b1Var = (b1) c1Var;
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).B0(b1Var.a(), b1Var.b());
                        } else if (c1Var instanceof in.swiggy.android.mvvm.home.t) {
                            ((in.swiggy.android.mvvm.home.services.o) ((t) aVar2.get())).P(((in.swiggy.android.mvvm.home.t) c1Var).a());
                        }
                        return Unit.f87273a;
                    case 1:
                        in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                        eVar2.getClass();
                        in.swiggy.android.mvvm.home.services.o oVar31 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar31.getClass();
                        w wVarW3 = oVar31.w();
                        if (wVarW3 != null) {
                            skeletonTrigger = wVarW3.k4;
                            wVarW3.k4 = SkeletonTrigger.APP_STARTUP;
                            if (skeletonTrigger == null) {
                                skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                            }
                        } else {
                            skeletonTrigger = SkeletonTrigger.APP_STARTUP;
                        }
                        LifecycleOwner lifecycleOwnerV = oVar31.v();
                        in.swiggy.android.bottombar.interfaces.f fVar4 = lifecycleOwnerV instanceof in.swiggy.android.bottombar.interfaces.f ? (in.swiggy.android.bottombar.interfaces.f) lifecycleOwnerV : null;
                        if (fVar4 != null ? ((LynxFragment) fVar4).Q1() : false) {
                            if (wVarW3 != null) {
                                wVarW3.r = true;
                            }
                            if (wVarW3 != null) {
                                skeletonTrigger.getClass();
                                wVarW3.k4 = skeletonTrigger;
                            }
                        } else {
                            in.swiggy.android.apputils.c0 c0Var2 = oVar31.c1;
                            if (c0Var2 == null) {
                                Intrinsics.l("swiggyDataSourceHandler");
                                throw null;
                            }
                            oVar31.A1 = c0Var2.h();
                            if (wVarW3 != null) {
                                in.swiggy.android.mvvm.home.viewmodel.y.a(wVarW3, eVar2, skeletonTrigger);
                            }
                        }
                        return Unit.f87273a;
                    case 2:
                        return a(obj);
                    case 3:
                        in.swiggy.android.mvvm.home.models.a aVar21 = (in.swiggy.android.mvvm.home.models.a) obj;
                        t tVar14 = (t) ((dagger.a) nVar2.b).get();
                        int iA = aVar21.a();
                        double dB = aVar21.b();
                        double dC = aVar21.c();
                        in.swiggy.android.mvvm.home.services.o oVar32 = (in.swiggy.android.mvvm.home.services.o) tVar14;
                        AppCompatActivity appCompatActivity19 = oVar32.f57674a;
                        if (oVar32.r == null) {
                            Intrinsics.l("buildConfigDataProvider");
                            throw null;
                        }
                        FragmentManager supportFragmentManager2 = appCompatActivity19.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        if (supportFragmentManager2.findFragmentByTag("cloned_app_screen") == null) {
                            ClonedAppDetectFragment clonedAppDetectFragmentC = in.swiggy.android.nux.loginlimit.h.C(iA, dB, dC);
                            if (oVar32.t().f64514f && (fragmentFindFragmentByTag = appCompatActivity19.getSupportFragmentManager().findFragmentByTag("location-splash-screen")) != null) {
                                q1 q1VarBeginTransaction3 = appCompatActivity19.getSupportFragmentManager().beginTransaction();
                                if (q1VarBeginTransaction3 != null) {
                                    q1VarBeginTransaction3.i(fragmentFindFragmentByTag);
                                    ((androidx.fragment.app.a) q1VarBeginTransaction3).p(true);
                                }
                                HomeActivity homeActivity3 = appCompatActivity19 instanceof HomeActivity ? (HomeActivity) appCompatActivity19 : null;
                                if (homeActivity3 != null && (fVarW1 = homeActivity3.w1()) != null && (frameLayout = fVarW1.U) != null) {
                                    frameLayout.removeAllViews();
                                }
                            }
                            q1 q1VarBeginTransaction4 = supportFragmentManager2.beginTransaction();
                            q1VarBeginTransaction4.g(in.swiggy.android.commonapp.h.full_screen_fragment_container, clonedAppDetectFragmentC, "cloned_app_screen", 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction4).p(true);
                            oVar32.q0(null, ((in.swiggy.android.apputils.bottombar.d) oVar32.h().get()).c());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.mvvm.home.services.o oVar33 = (in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get());
                        oVar33.n();
                        AppCompatActivity appCompatActivity20 = oVar33.f57674a;
                        appCompatActivity20.getClass();
                        int i112 = IrctcActivity.I;
                        in.swiggy.android.nux.fragments.b.X(appCompatActivity20, (Bundle) obj);
                        return Unit.f87273a;
                    default:
                        ((in.swiggy.android.mvvm.home.services.o) ((t) ((dagger.a) nVar2.b).get())).V((Bundle) obj);
                        return Unit.f87273a;
                }
            }
        }));
        v1().K3 = new HomeActivity$postCallSuperOnCreate$5(0, this, HomeActivity.class, "getActiveBottomBarViewModel", "getActiveBottomBarViewModel()Lin/swiggy/android/feature/bottombar/AsyncBottomBarViewModel;", 0);
        w1().Y.x.C.w.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i11 = i2;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i11) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i12 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i13 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i14 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i15 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i16 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i17 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i18 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i19 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        w1().N.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i11 = i10;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i11) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i12 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i13 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i14 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i15 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i16 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i17 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i18 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i19 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        final int i11 = 6;
        w1().Y.x.A.w.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i12 = i11;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i12) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i13 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i14 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i15 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i16 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i17 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i18 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i19 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        final int i12 = 7;
        w1().Y.y.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i13 = i12;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i13) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i14 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i15 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i16 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i17 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i18 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i19 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        if (com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f1().get())).a())) {
            final int i13 = 8;
            w1().Y.x.B.w.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub, View view) {
                    DLSLottieAnimationView dLSLottieAnimationView;
                    o2 o2Var;
                    androidx.compose.runtime.internal.b bVar2;
                    int i14 = i13;
                    fVarI = null;
                    in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                    Object obj = this;
                    switch (i14) {
                        case 0:
                            HomeActivity homeActivity = (HomeActivity) obj;
                            int i15 = HomeActivity.r2;
                            androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                            if (zVar != null) {
                                zVar.N(225, homeActivity.v1().i5());
                                zVar.J(homeActivity);
                            }
                            break;
                        case 1:
                            HomeActivity homeActivity2 = (HomeActivity) obj;
                            int i16 = HomeActivity.r2;
                            androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                            androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                            if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                                r6 r6Var = (r6) zVar3;
                                r6Var.J(homeActivity2);
                                s6 s6Var = (s6) zVar2;
                                SnowfallView snowfallView = s6Var.w;
                                s6Var.J(homeActivity2);
                                s6Var.N(225, homeActivity2.v1());
                                r6Var.N(225, homeActivity2.v1());
                                if (homeActivity2.w1().x1.m()) {
                                    snowfallView.setSnowCollectionView(r6Var.w);
                                    snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                                }
                                break;
                            }
                            break;
                        case 2:
                            HomeActivity homeActivity3 = (HomeActivity) obj;
                            int i17 = HomeActivity.r2;
                            androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                            u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                            if (u5Var != null) {
                                u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                                u5Var.j();
                            }
                            break;
                        case 3:
                            HomeActivity homeActivity4 = (HomeActivity) obj;
                            int i18 = HomeActivity.r2;
                            androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                            if (zVar5 instanceof z4) {
                                final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                                z4 z4Var = (z4) zVar5;
                                final ConstraintLayout constraintLayout = z4Var.A;
                                constraintLayout.getClass();
                                final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                                topNavigationTabBarV2.getClass();
                                final DlsTextView dlsTextView = z4Var.y;
                                dlsTextView.getClass();
                                final DlsTextView dlsTextView2 = z4Var.w;
                                dlsTextView2.getClass();
                                hVarX3.getClass();
                                final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                                topNavigationTabBarV2.setTranslationX(fD);
                                dlsTextView.setTranslationX(fD);
                                dlsTextView2.setTranslationX(fD);
                                constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                                topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        FrameLayout frameLayout = topNavigationTabBarV2;
                                        float f2 = fD;
                                        frameLayout.setTranslationX(f2);
                                        DlsTextView dlsTextView3 = dlsTextView;
                                        dlsTextView3.setTranslationX(f2);
                                        DlsTextView dlsTextView4 = dlsTextView2;
                                        dlsTextView4.setTranslationX(f2);
                                        View view2 = constraintLayout;
                                        view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        frameLayout.setVisibility(0);
                                        dlsTextView3.setVisibility(0);
                                        dlsTextView4.setVisibility(0);
                                        h hVar = hVarX3;
                                        AnimatorSet animatorSet = hVar.R;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        hVar.R = new AnimatorSet();
                                        in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                        valueAnimatorOfFloat.setDuration(800L);
                                        valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                        valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        valueAnimatorOfFloat2.setDuration(600L);
                                        valueAnimatorOfFloat2.setInterpolator(aVar2);
                                        valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        valueAnimatorOfFloat3.setDuration(600L);
                                        valueAnimatorOfFloat3.setInterpolator(aVar2);
                                        valueAnimatorOfFloat3.setStartDelay(50L);
                                        valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        valueAnimatorOfFloat4.setDuration(600L);
                                        valueAnimatorOfFloat4.setInterpolator(aVar2);
                                        valueAnimatorOfFloat4.setStartDelay(100L);
                                        valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                        AnimatorSet animatorSet2 = hVar.R;
                                        if (animatorSet2 != null) {
                                            animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                        }
                                        AnimatorSet animatorSet3 = hVar.R;
                                        if (animatorSet3 != null) {
                                            animatorSet3.setStartDelay(500L);
                                        }
                                        AnimatorSet animatorSet4 = hVar.R;
                                        if (animatorSet4 != null) {
                                            animatorSet4.start();
                                        }
                                        AnimatorSet animatorSet5 = hVar.R;
                                        if (animatorSet5 != null) {
                                            animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                        }
                                    }
                                });
                                z4Var.N(226, hVarX3);
                                z4Var.J(homeActivity4);
                            }
                            break;
                        case 4:
                            HomeActivity homeActivity5 = (HomeActivity) obj;
                            int i19 = HomeActivity.r2;
                            androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                            if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                                in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                                iVar.N(225, homeActivity5.v1().v5().C().p4());
                                iVar.J(homeActivity5);
                            }
                            break;
                        case 5:
                            HomeActivity homeActivity6 = (HomeActivity) obj;
                            int i110 = HomeActivity.r2;
                            androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                            if (zVar7 instanceof y2) {
                                y2 y2Var = (y2) zVar7;
                                y2Var.N(225, homeActivity6.v1());
                                y2Var.N(22, homeActivity6.v1().Y3);
                                y2Var.J(homeActivity6);
                                SwiggyRatingBar swiggyRatingBar = y2Var.x;
                                homeActivity6.g2 = swiggyRatingBar;
                                if (swiggyRatingBar != null) {
                                    swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                }
                            }
                            break;
                        case 6:
                            HomeActivity homeActivity7 = (HomeActivity) obj;
                            int i111 = HomeActivity.r2;
                            androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                            if (zVar8 instanceof n1) {
                                n1 n1Var = (n1) zVar8;
                                n1Var.N(225, homeActivity7.v1());
                                n1Var.J(homeActivity7);
                                CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                                homeActivity7.h2 = ratingBar;
                                if (ratingBar != null) {
                                    ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                }
                            }
                            break;
                        case 7:
                            HomeActivity homeActivity8 = (HomeActivity) obj;
                            int i112 = HomeActivity.r2;
                            androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                            if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                                in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                                bVar3.N(36, homeActivity8.v1().u5().b());
                                bVar3.J(homeActivity8);
                            }
                            break;
                        case 8:
                            HomeActivity homeActivity9 = (HomeActivity) obj;
                            int i20 = HomeActivity.r2;
                            androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                            in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                            if ((zVar10 instanceof j2) && cVarP4 != null) {
                                cVarP4.a();
                                ((j2) zVar10).J(homeActivity9);
                                break;
                            }
                            break;
                        case 9:
                            HomeActivity homeActivity10 = (HomeActivity) obj;
                            int i21 = HomeActivity.r2;
                            androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                            if (zVar11 != null) {
                                zVar11.N(225, homeActivity10.v1());
                                zVar11.J(homeActivity10);
                            }
                            break;
                        case 10:
                            HomeActivity homeActivity11 = (HomeActivity) obj;
                            int i22 = HomeActivity.r2;
                            androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                            if (zVar12 != null) {
                                zVar12.N(225, homeActivity11.v1().v5());
                                zVar12.J(homeActivity11);
                                in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                                if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                    fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                                }
                                homeActivity11.y = fVarI;
                            }
                            break;
                        case 11:
                            HomeActivity homeActivity12 = (HomeActivity) obj;
                            int i23 = HomeActivity.r2;
                            androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                            if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                                in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                                pVar.N(126, homeActivity12.v1().a4.b);
                                ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                                if (viewStub2 != null) {
                                    viewStub2.inflate();
                                }
                                pVar.J(homeActivity12);
                            }
                            break;
                        case 12:
                            HomeActivity homeActivity13 = (HomeActivity) obj;
                            int i24 = HomeActivity.r2;
                            androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                            if (zVar14 instanceof d2) {
                                in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                                ((d2) zVar14).J(homeActivity13);
                            }
                            break;
                        case 13:
                            HomeActivity homeActivity14 = (HomeActivity) obj;
                            int i25 = HomeActivity.r2;
                            org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                            break;
                        default:
                            in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                            in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                            androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                            p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                            in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                            HomeActivity homeActivity15 = cVar.f49250e;
                            if (p2Var != null && wVar != null && homeActivity15 != null) {
                                p2Var.N(225, wVar);
                                p2Var.J(homeActivity15);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        final int i14 = 9;
        w1().C1.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i15 = i14;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i15) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i16 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i17 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i18 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i19 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        final int i15 = 10;
        w1().G.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i16 = i15;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i16) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i17 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i18 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i19 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        final int i16 = 11;
        w1().D.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i17 = i16;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i17) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i18 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i19 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i115 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        final int i17 = 12;
        w1().T.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i18 = i17;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i18) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i19 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i115 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i116 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        final int i18 = 13;
        w1().F.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i19 = i18;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i19) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i115 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i116 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i117 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        w1().y1.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i19 = i8;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i19) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i115 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i116 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i117 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        w1().g1.o(new q());
        w1().Y.x.D.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar2;
                int i19 = i5;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj = this;
                switch (i19) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar2 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar2);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar2);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar2);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj;
                        int i115 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj;
                        int i116 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj;
                        int i117 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar3 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar3.N(36, homeActivity8.v1().u5().b());
                            bVar3.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub2 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar2 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar2.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        androidx.compose.runtime.internal.b bVar2 = w1().Y.x.y.w;
        bVar2.getClass();
        ViewStub viewStub = (ViewStub) bVar2.f6552a;
        if (viewStub != null) {
            dagger.a aVar2 = this.T;
            if (aVar2 == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            Object obj = aVar2.get();
            obj.getClass();
            viewStub.setLayoutInflater(LayoutInflater.from(new androidx.appcompat.view.d(this, ((in.swiggy.android.apputils.d0) obj).b())));
        }
        bVar2.o(new r(bVar2, this));
        w1().Q.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var;
                androidx.compose.runtime.internal.b bVar3;
                int i19 = i7;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj2 = this;
                switch (i19) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj2;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj2;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj2;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj2;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar3 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar3);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar3);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar3);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj2;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj2;
                        int i115 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj2;
                        int i116 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj2;
                        int i117 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar4 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar4.N(36, homeActivity8.v1().u5().b());
                            bVar4.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj2;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj2;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj2;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj2;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub3 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub3 != null) {
                                viewStub3.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj2;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj2;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) obj2;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var = fVar2.Y) == null || (bVar3 = o2Var.w) == null) ? null : (androidx.databinding.z) bVar3.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar.f49249d;
                        HomeActivity homeActivity15 = cVar.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        w1().f10142e.post(new n(this, i7));
        new in.swiggy.android.overlays.b(v1().u5().f61478j, LifecycleOwnerKt.getLifecycleScope(this), new t(this, i8));
        final in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) r1().get();
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        Lifecycle lifecycle = getLifecycle();
        in.swiggy.android.commonapp.databinding.f fVarW1 = w1();
        in.swiggy.android.mvvm.home.viewmodel.w wVarV2 = v1();
        boolean zG0 = com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) f1().get())).a());
        cVar.getClass();
        lifecycleScope.getClass();
        lifecycle.getClass();
        fVarW1.getClass();
        wVarV2.getClass();
        cVar.f49248c = fVarW1;
        cVar.f49249d = wVarV2;
        cVar.f49250e = this;
        o2 o2Var = fVarW1.Y;
        o2Var.w.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var2;
                androidx.compose.runtime.internal.b bVar3;
                int i19 = i4;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj2 = cVar;
                switch (i19) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj2;
                        int i110 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj2;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj2;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj2;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar3 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar3);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar3);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar3);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj2;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj2;
                        int i115 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj2;
                        int i116 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj2;
                        int i117 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar4 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar4.N(36, homeActivity8.v1().u5().b());
                            bVar4.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj2;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP4 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP4 != null) {
                            cVarP4.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj2;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj2;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj2;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub3 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub3 != null) {
                                viewStub3.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj2;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj2;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar2 = (in.swiggy.android.feature.landing.c) obj2;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar2.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var2 = fVar2.Y) == null || (bVar3 = o2Var2.w) == null) ? null : (androidx.databinding.z) bVar3.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar2.f49249d;
                        HomeActivity homeActivity15 = cVar2.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        r2 r2Var = o2Var.x;
        r2Var.getClass();
        com.google.android.material.shape.q qVar = new com.google.android.material.shape.q(lifecycleScope, lifecycle, new com.facebook.applinks.c(17, cVar, r2Var, fVarW1));
        kotlinx.coroutines.flow.q0 q0Var = wVarV2.v5().x1;
        kotlinx.coroutines.flow.q0 q0Var2 = wVarV2.i5().w;
        kotlinx.coroutines.flow.q0 q0Var3 = wVarV2.j5().f46798i;
        kotlinx.coroutines.flow.q0 q0Var4 = wVarV2.i5().y;
        kotlinx.coroutines.flow.q0 q0Var5 = wVarV2.n3;
        kotlinx.coroutines.flow.q0 q0Var6 = wVarV2.r4().n;
        kotlinx.coroutines.flow.q0 q0Var7 = wVarV2.v5().A1;
        if (!qVar.f22351a) {
            qVar.f22351a = true;
            qVar.f22354e = qVar.b(q0Var, CroutonType.FOOD_CART);
            qVar.f22355f = qVar.b(q0Var2, CroutonType.PAYMENT);
            qVar.f22356g = qVar.b(q0Var3, CroutonType.DO_PAYMENT_SUCCESS);
            qVar.f22357h = qVar.b(q0Var7, CroutonType.MRO_MULTI_CART_CROUTON);
            qVar.f22358i = qVar.b(q0Var4, CroutonType.REFUND);
            qVar.f22359j = qVar.b(q0Var5, CroutonType.FOOD_RATING);
            qVar.f22360k = qVar.b(q0Var6, CroutonType.BAD_FOOD_ORDER);
        }
        if (zG0 && ((in.swiggy.dls.componentkit.basecrouton.ui.j) qVar.f22361l) == null) {
            in.swiggy.android.feature.groupcart.c cVarP4 = wVarV2.P4();
            if (cVarP4 == null || (q0VarA = cVarP4.C) == null) {
                q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
            }
            qVar.f22361l = qVar.b(q0VarA, CroutonType.GROUP_ORDER);
        }
        cVar.f49247a = qVar;
        final int i19 = 4;
        w1().c1.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.activities.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                DLSLottieAnimationView dLSLottieAnimationView;
                o2 o2Var2;
                androidx.compose.runtime.internal.b bVar3;
                int i110 = i19;
                fVarI = null;
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVarI = null;
                Object obj2 = this;
                switch (i110) {
                    case 0:
                        HomeActivity homeActivity = (HomeActivity) obj2;
                        int i111 = HomeActivity.r2;
                        androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().Y.x.C.w.b;
                        if (zVar != null) {
                            zVar.N(225, homeActivity.v1().i5());
                            zVar.J(homeActivity);
                        }
                        break;
                    case 1:
                        HomeActivity homeActivity2 = (HomeActivity) obj2;
                        int i112 = HomeActivity.r2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) homeActivity2.w1().y1.b;
                        androidx.databinding.z zVar3 = (androidx.databinding.z) homeActivity2.w1().x1.b;
                        if ((zVar2 instanceof s6) && (zVar3 instanceof r6)) {
                            r6 r6Var = (r6) zVar3;
                            r6Var.J(homeActivity2);
                            s6 s6Var = (s6) zVar2;
                            SnowfallView snowfallView = s6Var.w;
                            s6Var.J(homeActivity2);
                            s6Var.N(225, homeActivity2.v1());
                            r6Var.N(225, homeActivity2.v1());
                            if (homeActivity2.w1().x1.m()) {
                                snowfallView.setSnowCollectionView(r6Var.w);
                                snowfallView.setButtonY(homeActivity2.w1().X.getY() + homeActivity2.C1().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                            }
                            break;
                        }
                        break;
                    case 2:
                        HomeActivity homeActivity3 = (HomeActivity) obj2;
                        int i113 = HomeActivity.r2;
                        androidx.databinding.z zVar4 = (androidx.databinding.z) homeActivity3.w1().Y.x.D.b;
                        u5 u5Var = zVar4 instanceof u5 ? (u5) zVar4 : null;
                        if (u5Var != null) {
                            u5Var.N(225, ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity3.D0()).j5());
                            u5Var.j();
                        }
                        break;
                    case 3:
                        HomeActivity homeActivity4 = (HomeActivity) obj2;
                        int i114 = HomeActivity.r2;
                        androidx.databinding.z zVar5 = (androidx.databinding.z) homeActivity4.w1().Q.b;
                        if (zVar5 instanceof z4) {
                            final in.swiggy.android.discovery.category.h hVarX3 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity4.D0()).T4().X3();
                            z4 z4Var = (z4) zVar5;
                            final ConstraintLayout constraintLayout = z4Var.A;
                            constraintLayout.getClass();
                            final TopNavigationTabBarV2 topNavigationTabBarV2 = z4Var.z;
                            topNavigationTabBarV2.getClass();
                            final DlsTextView dlsTextView = z4Var.y;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = z4Var.w;
                            dlsTextView2.getClass();
                            hVarX3.getClass();
                            final float fD = ((in.swiggy.android.commons.utils.contextservice.b) hVarX3.f41668j).b.d();
                            topNavigationTabBarV2.setTranslationX(fD);
                            dlsTextView.setTranslationX(fD);
                            dlsTextView2.setTranslationX(fD);
                            constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            topNavigationTabBarV2.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.discovery.category.g(topNavigationTabBarV2, fD, dlsTextView, dlsTextView2, constraintLayout));
                            topNavigationTabBarV2.post(new Runnable() { // from class: in.swiggy.android.discovery.category.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FrameLayout frameLayout = topNavigationTabBarV2;
                                    float f2 = fD;
                                    frameLayout.setTranslationX(f2);
                                    DlsTextView dlsTextView3 = dlsTextView;
                                    dlsTextView3.setTranslationX(f2);
                                    DlsTextView dlsTextView4 = dlsTextView2;
                                    dlsTextView4.setTranslationX(f2);
                                    View view2 = constraintLayout;
                                    view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    frameLayout.setVisibility(0);
                                    dlsTextView3.setVisibility(0);
                                    dlsTextView4.setVisibility(0);
                                    h hVar = hVarX3;
                                    AnimatorSet animatorSet = hVar.R;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                    }
                                    hVar.R = new AnimatorSet();
                                    in.swiggy.dls.componentkit.snackbar.helpers.a aVar3 = new in.swiggy.dls.componentkit.snackbar.helpers.a(0.22d, 1.28d, 0.4d);
                                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                                    valueAnimatorOfFloat.setDuration(800L);
                                    valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                                    valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view2, 5));
                                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat2.setDuration(600L);
                                    valueAnimatorOfFloat2.setInterpolator(aVar3);
                                    valueAnimatorOfFloat2.addUpdateListener(new d(frameLayout, 0));
                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat3.setDuration(600L);
                                    valueAnimatorOfFloat3.setInterpolator(aVar3);
                                    valueAnimatorOfFloat3.setStartDelay(50L);
                                    valueAnimatorOfFloat3.addUpdateListener(new e(0, dlsTextView3));
                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    valueAnimatorOfFloat4.setDuration(600L);
                                    valueAnimatorOfFloat4.setInterpolator(aVar3);
                                    valueAnimatorOfFloat4.setStartDelay(100L);
                                    valueAnimatorOfFloat4.addUpdateListener(new e(1, dlsTextView4));
                                    AnimatorSet animatorSet2 = hVar.R;
                                    if (animatorSet2 != null) {
                                        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                    }
                                    AnimatorSet animatorSet3 = hVar.R;
                                    if (animatorSet3 != null) {
                                        animatorSet3.setStartDelay(500L);
                                    }
                                    AnimatorSet animatorSet4 = hVar.R;
                                    if (animatorSet4 != null) {
                                        animatorSet4.start();
                                    }
                                    AnimatorSet animatorSet5 = hVar.R;
                                    if (animatorSet5 != null) {
                                        animatorSet5.addListener(new androidx.camera.view.n(hVar, 3));
                                    }
                                }
                            });
                            z4Var.N(226, hVarX3);
                            z4Var.J(homeActivity4);
                        }
                        break;
                    case 4:
                        HomeActivity homeActivity5 = (HomeActivity) obj2;
                        int i115 = HomeActivity.r2;
                        androidx.databinding.z zVar6 = (androidx.databinding.z) homeActivity5.w1().c1.b;
                        if (zVar6 instanceof in.swiggy.android.foodcartcommons.databinding.i) {
                            in.swiggy.android.foodcartcommons.databinding.i iVar = (in.swiggy.android.foodcartcommons.databinding.i) zVar6;
                            iVar.N(225, homeActivity5.v1().v5().C().p4());
                            iVar.J(homeActivity5);
                        }
                        break;
                    case 5:
                        HomeActivity homeActivity6 = (HomeActivity) obj2;
                        int i116 = HomeActivity.r2;
                        androidx.databinding.z zVar7 = (androidx.databinding.z) homeActivity6.w1().N.b;
                        if (zVar7 instanceof y2) {
                            y2 y2Var = (y2) zVar7;
                            y2Var.N(225, homeActivity6.v1());
                            y2Var.N(22, homeActivity6.v1().Y3);
                            y2Var.J(homeActivity6);
                            SwiggyRatingBar swiggyRatingBar = y2Var.x;
                            homeActivity6.g2 = swiggyRatingBar;
                            if (swiggyRatingBar != null) {
                                swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 6:
                        HomeActivity homeActivity7 = (HomeActivity) obj2;
                        int i117 = HomeActivity.r2;
                        androidx.databinding.z zVar8 = (androidx.databinding.z) homeActivity7.w1().Y.x.A.w.b;
                        if (zVar8 instanceof n1) {
                            n1 n1Var = (n1) zVar8;
                            n1Var.N(225, homeActivity7.v1());
                            n1Var.J(homeActivity7);
                            CustomRatingBar ratingBar = n1Var.w.getRatingBar();
                            homeActivity7.h2 = ratingBar;
                            if (ratingBar != null) {
                                ratingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            }
                        }
                        break;
                    case 7:
                        HomeActivity homeActivity8 = (HomeActivity) obj2;
                        int i118 = HomeActivity.r2;
                        androidx.databinding.z zVar9 = (androidx.databinding.z) homeActivity8.w1().Y.y.b;
                        if (zVar9 instanceof in.swiggy.android.overlays.databinding.b) {
                            in.swiggy.android.overlays.databinding.b bVar4 = (in.swiggy.android.overlays.databinding.b) zVar9;
                            bVar4.N(36, homeActivity8.v1().u5().b());
                            bVar4.J(homeActivity8);
                        }
                        break;
                    case 8:
                        HomeActivity homeActivity9 = (HomeActivity) obj2;
                        int i20 = HomeActivity.r2;
                        androidx.databinding.z zVar10 = (androidx.databinding.z) homeActivity9.w1().Y.x.B.w.b;
                        in.swiggy.android.feature.groupcart.c cVarP5 = homeActivity9.v1().P4();
                        if ((zVar10 instanceof j2) && cVarP5 != null) {
                            cVarP5.a();
                            ((j2) zVar10).J(homeActivity9);
                            break;
                        }
                        break;
                    case 9:
                        HomeActivity homeActivity10 = (HomeActivity) obj2;
                        int i21 = HomeActivity.r2;
                        androidx.databinding.z zVar11 = (androidx.databinding.z) homeActivity10.w1().C1.b;
                        if (zVar11 != null) {
                            zVar11.N(225, homeActivity10.v1());
                            zVar11.J(homeActivity10);
                        }
                        break;
                    case 10:
                        HomeActivity homeActivity11 = (HomeActivity) obj2;
                        int i22 = HomeActivity.r2;
                        androidx.databinding.z zVar12 = (androidx.databinding.z) homeActivity11.w1().G.b;
                        if (zVar12 != null) {
                            zVar12.N(225, homeActivity11.v1().v5());
                            zVar12.J(homeActivity11);
                            in.swiggy.android.commonapp.databinding.s sVar = zVar12 instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar12 : null;
                            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                                fVarI = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new u(homeActivity11, 2));
                            }
                            homeActivity11.y = fVarI;
                        }
                        break;
                    case 11:
                        HomeActivity homeActivity12 = (HomeActivity) obj2;
                        int i23 = HomeActivity.r2;
                        androidx.databinding.z zVar13 = (androidx.databinding.z) homeActivity12.w1().D.b;
                        if (zVar13 instanceof in.swiggy.android.commonapp.databinding.p) {
                            in.swiggy.android.commonapp.databinding.p pVar = (in.swiggy.android.commonapp.databinding.p) zVar13;
                            pVar.N(126, homeActivity12.v1().a4.b);
                            ViewStub viewStub3 = (ViewStub) homeActivity12.w1().A.f6552a;
                            if (viewStub3 != null) {
                                viewStub3.inflate();
                            }
                            pVar.J(homeActivity12);
                        }
                        break;
                    case 12:
                        HomeActivity homeActivity13 = (HomeActivity) obj2;
                        int i24 = HomeActivity.r2;
                        androidx.databinding.z zVar14 = (androidx.databinding.z) homeActivity13.w1().T.b;
                        if (zVar14 instanceof d2) {
                            in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = homeActivity13.v1().b4;
                            ((d2) zVar14).J(homeActivity13);
                        }
                        break;
                    case 13:
                        HomeActivity homeActivity14 = (HomeActivity) obj2;
                        int i25 = HomeActivity.r2;
                        org.slf4j.helpers.g.E(homeActivity14, (androidx.databinding.z) homeActivity14.w1().F.b, homeActivity14.v1(), (in.swiggy.android.crosspollination.feature.bottommediasheet.a) homeActivity14.u1().get());
                        break;
                    default:
                        in.swiggy.android.feature.landing.c cVar2 = (in.swiggy.android.feature.landing.c) obj2;
                        in.swiggy.android.commonapp.databinding.f fVar2 = cVar2.f49248c;
                        androidx.databinding.z zVar15 = (fVar2 == null || (o2Var2 = fVar2.Y) == null || (bVar3 = o2Var2.w) == null) ? null : (androidx.databinding.z) bVar3.b;
                        p2 p2Var = zVar15 instanceof p2 ? (p2) zVar15 : null;
                        in.swiggy.android.mvvm.home.viewmodel.w wVar = cVar2.f49249d;
                        HomeActivity homeActivity15 = cVar2.f49250e;
                        if (p2Var != null && wVar != null && homeActivity15 != null) {
                            p2Var.N(225, wVar);
                            p2Var.J(homeActivity15);
                            break;
                        }
                        break;
                }
            }
        });
        v1().v5().O2 = new o(this, 3);
        Object obj2 = N0().get();
        obj2.getClass();
        if (com.facebook.appevents.internal.e.L((IFeatureFlags) obj2)) {
            dagger.a aVar3 = this.Y1;
            if (aVar3 == null) {
                Intrinsics.l("pnPermissionHelper");
                throw null;
            }
            this.Z1 = new in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.d(this, aVar3, N0(), y1());
        }
        Object obj3 = A1().get();
        obj3.getClass();
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj3;
        bVar3.getClass();
        com.google.android.play.core.integrity.d dVar = new com.google.android.play.core.integrity.d();
        dVar.f22678a = bVar3;
        this.b2 = dVar;
        this.a2 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new HomeActivity$postCallSuperOnCreate$6(this, null), 3);
        Intent intent = (getIntent().getFlags() & 1048576) == 1048576 ? new Intent() : getIntent();
        in.swiggy.android.mvvm.home.viewmodel.w wVarV3 = v1();
        if (wVarV3.Z4().getInt("newrelic_random_number", 0) == 0) {
            wVarV3.Z4().edit().putInt("newrelic_random_number", (int) ((Math.random() * 100.0d) + 1.0d)).apply();
        }
        intent.putExtra("from_external_deeplink", true);
        onNewIntent(intent);
        in.swiggy.android.mvvm.home.viewmodel.w wVarV4 = v1();
        Bundle extras2 = intent.getExtras();
        if (!wVarV4.B2) {
            if (extras2 != null && extras2.containsKey("landingActivity")) {
                wVarV4.s.f(true);
                wVarV4.B4();
                in.swiggy.android.feature.chatbubble.v2.manager.b.f47913k = true;
                wVarV4.N4().f43143f = true;
                in.swiggy.android.feature.egregiouscart.d.n0(true);
                wVarV4.S4().f57126e = true;
                wVarV4.R4().a(new in.swiggy.android.mvvm.home.p(false));
                in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) wVarV4.h5().get())).x;
                if (eVar2 == null || (eVar2.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar2.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                    String string = extras2.getString("landingActivity");
                    if (Intrinsics.e(string, "restaurantList")) {
                        ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) wVarV4.d5().get())).b = "swiggy://restaurantList";
                    } else if (Intrinsics.e(string, "home")) {
                        ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) wVarV4.d5().get())).b = "swiggy://home";
                    } else {
                        ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) wVarV4.d5().get())).b = null;
                    }
                    wVarV4.B5(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVarV4.X4().get())).f85010f.getValue()).f84864a, SkeletonTrigger.DEEPLINK);
                }
            } else if (!((in.swiggy.android.commons.utils.contextservice.b) wVarV4.D4()).J() || "2G".equals(((in.swiggy.android.commons.utils.contextservice.b) wVarV4.D4()).D())) {
                wVarV4.z2 = true;
                wVarV4.v2 = Boolean.FALSE;
                wVarV4.b6();
            } else {
                wVarV4.z2 = false;
                u1 u1Var = wVarV4.u2;
                if ((u1Var == null || !u1Var.U()) && !wVarV4.n4().f33062f) {
                    wVarV4.v2 = Boolean.TRUE;
                } else {
                    wVarV4.w5((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVarV4.X4().get())).f85010f.getValue());
                }
            }
        }
        boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) N0().get()).getValue("juspay_anr_sequential_kill_switch_flag"), com.facebook.appevents.j.O("true", false));
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), coroutineContext, null, new HomeActivity$postCallSuperOnCreate$7(this, zO, null), 2);
        ((in.swiggy.android.commonapp.databinding.f) C0()).f10142e.post(new com.google.firebase.installations.a(zO, this));
        Window window = getWindow();
        if (window != null) {
            z = false;
            com.facebook.appevents.c.b0(window, false);
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
        } else {
            z = false;
        }
        getOnBackPressedDispatcher().b(new androidx.fragment.app.r0(this, z, 2), this);
        ((in.swiggy.android.commonapp.databinding.f) C0()).f10142e.post(new n(this, 4));
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.c("fn-onCreate-HomeActivity"));
        in.swiggy.android.perfmetrics.b bVar4 = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("extra-splash-time"));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        o2 o2Var;
        androidx.compose.runtime.internal.b bVar;
        DLSLottieAnimationView dLSLottieAnimationView;
        u1 u1Var = this.a2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.a2 = null;
        in.swiggy.android.commonsui.glide.preload.monitor.b.b = null;
        this.e2 = null;
        ((in.swiggy.android.mvvm.home.viewmodel.w) D0()).v = null;
        ((in.swiggy.android.mvvm.home.viewmodel.w) D0()).u = null;
        ((in.swiggy.android.mvvm.home.viewmodel.w) D0()).v5().O2 = null;
        in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVar = this.y;
        if (fVar != null) {
            androidx.databinding.z zVar = (androidx.databinding.z) w1().G.b;
            in.swiggy.android.commonapp.databinding.s sVar = zVar instanceof in.swiggy.android.commonapp.databinding.s ? (in.swiggy.android.commonapp.databinding.s) zVar : null;
            if (sVar != null && (dLSLottieAnimationView = sVar.x) != null) {
                dLSLottieAnimationView.l(fVar);
            }
        }
        this.y = null;
        in.swiggy.android.feature.landing.c cVar = (in.swiggy.android.feature.landing.c) r1().get();
        com.google.android.material.shape.q qVar = cVar.f49247a;
        if (qVar != null) {
            qVar.f22351a = false;
            qVar.f22354e = null;
            qVar.f22357h = null;
            qVar.f22355f = null;
            qVar.f22356g = null;
            qVar.f22358i = null;
            qVar.f22359j = null;
            qVar.f22360k = null;
            qVar.f22361l = null;
        }
        cVar.f49247a = null;
        in.swiggy.android.commonapp.databinding.f fVar2 = cVar.f49248c;
        if (fVar2 != null && (o2Var = fVar2.Y) != null && (bVar = o2Var.w) != null) {
            bVar.o(null);
        }
        cVar.f49248c = null;
        cVar.f49249d = null;
        cVar.f49250e = null;
        super.onDestroy();
        x1().edit().putBoolean("android_track_show_more_button_shown_in_this_session", false).apply();
        v1().F3.removeObservers(this);
        in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get());
        in.swiggy.android.mvvm.home.services.j jVar = oVar.b;
        in.swiggy.android.mvvm.home.services.d dVar = jVar.v;
        if (dVar != null) {
            jVar.f().X.removeOnLayoutChangeListener(dVar);
        }
        jVar.v = null;
        u1 u1Var2 = ((in.swiggy.android.feature.dbbpopup.provider.g) jVar.s.getF87262a()).f48371d;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        kotlinx.coroutines.n.h(oVar.C1, null);
        u1 u1Var3 = oVar.U1;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        u1 u1Var4 = oVar.V1;
        if (u1Var4 != null) {
            u1Var4.e(null);
        }
        dagger.a aVar = this.e1;
        if (aVar == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        ((in.swiggy.android.commonsui.rv.c) aVar.get()).a();
        v1().B4();
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a.a();
        d0 d0Var = this.z;
        if (d0Var != null) {
            ((in.swiggy.android.mvvm.home.viewmodel.w) D0()).T4().X3().T.y3(d0Var);
        }
        this.z = null;
        in.swiggy.android.feature.dineout.loyalty.g gVar = this.v;
        if (gVar != null) {
            gVar.f();
        }
        this.v = null;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x042a  */
    /* JADX WARN: Code duplicated, block: B:191:0x047d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0483  */
    /* JADX WARN: Code duplicated, block: B:213:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:228:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:230:0x0512  */
    /* JADX WARN: Code duplicated, block: B:232:0x051f  */
    /* JADX WARN: Code duplicated, block: B:233:0x0526  */
    /* JADX WARN: Code duplicated, block: B:235:0x053c  */
    /* JADX WARN: Code duplicated, block: B:250:0x0582  */
    /* JADX WARN: Code duplicated, block: B:35:0x0140  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        boolean z;
        boolean z2;
        boolean zEqualsIgnoreCase;
        Object failure;
        LifecycleOwner lifecycleOwnerV;
        boolean z3;
        Bundle extras;
        String string;
        boolean z4;
        in.swiggy.android.feature.bottombar.l1bottombar.a aVarE1;
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV2;
        SwiggyLynxWebView swiggyLynxWebViewV1;
        boolean z5;
        intent.getClass();
        super.onNewIntent(intent);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(intent, null);
        CoroutineContext coroutineContext = this.m2;
        int i2 = 2;
        kotlinx.coroutines.n.w(lifecycleScope, coroutineContext, null, anonymousClass1, 2);
        Bundle extras2 = intent.getExtras();
        if (extras2 != null && extras2.getBoolean("restartHome")) {
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), coroutineContext, null, new HomeActivity$checkAndForceRestartHome$1(this, null), 2);
            ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) v1().d5().get())).b = null;
            x1().edit().putBoolean("home_screen_force_refresh_flag", true).apply();
        }
        in.swiggy.android.feature.bottombar.f fVar = this.e2;
        if (fVar != null) {
            u1 u1Var = fVar.o;
            if (u1Var != null) {
                u1Var.e(null);
            }
            fVar.o = null;
        }
        LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(this);
        in.swiggy.android.mvvm.home.viewmodel.w wVarV3 = v1();
        WeakReference weakReference = new WeakReference(this);
        dagger.a aVarU1 = u1();
        dagger.a aVar = this.M;
        if (aVar == null) {
            Intrinsics.l("deeplinkPreProcessor");
            throw null;
        }
        this.e2 = new in.swiggy.android.feature.bottombar.f(lifecycleScope2, wVarV3, weakReference, aVarU1, aVar);
        Application application = getApplication();
        application.getClass();
        dagger.a aVar2 = ((SwiggyApplication) application).C0;
        if (aVar2 == null) {
            Intrinsics.l("injectService");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        in.swiggy.android.feature.bottombar.f fVar2 = this.e2;
        w1 w1Var = (w1) ((in.swiggy.android.mvvm.e) obj).f57536a;
        fVar2.f47774f = dagger.internal.b.a(w1Var.N);
        fVar2.f47775g = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        fVar2.f47776h = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        fVar2.f47777i = dagger.internal.b.a(w1Var.X7);
        fVar2.f47778j = dagger.internal.b.a(w1Var.Q2);
        fVar2.f47779k = dagger.internal.b.a(w1Var.V2);
        fVar2.f47780l = dagger.internal.b.a(w1Var.Y7);
        fVar2.f47781m = (IFeatureFlags) w1Var.f40463h.get();
        fVar2.n = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        in.swiggy.android.feature.bottombar.f fVar3 = this.e2;
        if (fVar3 != null) {
            fVar3.j();
        }
        if (intent.getExtras() == null) {
            z = false;
        } else {
            Bundle extras3 = intent.getExtras();
            Boolean boolValueOf = extras3 != null ? Boolean.valueOf(extras3.containsKey("landingActivity")) : null;
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.e(boolValueOf, bool)) {
                Bundle extras4 = intent.getExtras();
                if (!Intrinsics.e(extras4 != null ? Boolean.valueOf(extras4.getBoolean("deeplink")) : null, bool)) {
                    z = false;
                }
            }
            z = true;
        }
        intent.putExtra("launchedFromPN", intent.hasExtra("launchSource") && Intrinsics.e(intent.getStringExtra("launchSource"), "pn"));
        Bundle extras5 = intent.getExtras();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String strK = "direct";
        ref$ObjectRef.f87429a = "direct";
        String string2 = extras5 != null ? extras5.getString("landingActivity") : null;
        if (string2 != null && !StringsKt.T(string2)) {
            ref$ObjectRef.f87429a = in.swiggy.android.mvvm.home.viewmodel.y.b(string2);
        }
        String string3 = extras5 != null ? extras5.getString("deeplink_uri") : null;
        if (string3 != null && !StringsKt.T(string3)) {
            ref$ObjectRef.f87429a = in.swiggy.android.mvvm.home.viewmodel.y.b(string3);
        }
        if (Intrinsics.e(ref$ObjectRef.f87429a, "direct")) {
            com.facebook.appevents.j.M(D1().getString("app_launch_url", "-"), D1().getString("app_launch_source", "direct"), D1().getString("app_launch_referrer", "-"), new androidx.compose.foundation.text.input.internal.f(ref$ObjectRef, i2));
        }
        String str = (String) ref$ObjectRef.f87429a;
        in.swiggy.android.seo.a aVarX = com.google.android.play.core.appupdate.b.X(this, false, false);
        if (z) {
            if (!intent.hasExtra("launchSource")) {
                intent.putExtra("launchSource", "pn");
            }
            ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get())).F(false);
            boolean booleanExtra = intent.getBooleanExtra("from_external_deeplink", false);
            boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) N0().get()).getValue("android_disable_internal_deeplink_hc_prevention"), false);
            if (booleanExtra) {
                z5 = true;
                ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get())).v0(true);
            } else {
                z5 = true;
            }
            if (booleanExtra || !zO) {
                v1().Z4().edit().putBoolean("launched_from_deeplink", z5).apply();
            }
            in.swiggy.android.mvvm.home.viewmodel.w wVarV4 = v1();
            wVarV4.getClass();
            String stringExtra = intent.getDataString() == null ? intent.getStringExtra("deeplink") : intent.getDataString();
            in.swiggy.android.discovery.helpers.a aVarU4 = wVarV4.U4();
            if (stringExtra == null) {
                stringExtra = "";
            }
            aVarU4.c(stringExtra);
            in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) y1().get();
            String strValueOf = String.valueOf(intent.getData());
            Bundle extras6 = intent.getExtras();
            ((in.swiggy.android.analytics.interfaces.a) y1().get()).d(aVar3.f(0, "appsflyer", "appsflyer_home_deeplink_success", strValueOf, extras6 != null ? extras6.getString("landingActivity") : null));
            z2 = false;
        } else {
            z2 = false;
            v1().Z4().edit().putBoolean("launched_from_deeplink", false).apply();
        }
        if (intent.getBooleanExtra("deeplink_activity_processors_failed", z2)) {
            v1().s.f(true);
            ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) A1().get())).o();
            L1(true, true);
            in.swiggy.android.mvvm.home.services.o oVar = (in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get());
            String strD = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar.p().get())).b;
            dagger.a aVar4 = oVar.K;
            if (aVar4 == null) {
                Intrinsics.l("mapper");
                throw null;
            }
            in.swiggy.android.discovery.dynamicbottombar.d dVar = (in.swiggy.android.discovery.dynamicbottombar.d) aVar4.get();
            dVar.getClass();
            if (((strD == null || strD.length() == 0) ? null : dVar.f41808a.h(strD)) == null || strD == null) {
                strD = ((in.swiggy.android.apputils.bottombar.d) oVar.h().get()).d();
            }
            oVar.q0(null, strD);
        }
        setIntent(intent);
        if ("android.intent.action.VIEW".equals(intent.getAction()) && intent.getDataString() != null) {
            strK = "deeplink";
        } else if (intent.getExtras() != null && intent.hasExtra("launchSource") && Intrinsics.e(intent.getStringExtra("launchSource"), "pn")) {
            strK = defpackage.w.k("pn-", intent.getStringExtra("landingActivity"));
        } else if (getIntent() != null && getIntent().getExtras() != null && getIntent().hasExtra("launchSource") && Intrinsics.e(getIntent().getStringExtra("launchSource"), "ppn")) {
            strK = "ppn";
        }
        in.swiggy.android.analytics.gtm.b.f30014f = strK;
        if (in.swiggy.android.analytics.gtm.b.f30012d != null) {
            com.google.android.gms.measurement.internal.w.q(strK);
        }
        x1().edit().putString("launch_source", strK).apply();
        if (intent.hasExtra("shortcut-click")) {
            this.c2 = true;
            this.d2 = intent.getStringExtra("shortcut-destination");
        }
        if (intent.hasExtra("fromWebCart")) {
            F1();
        }
        in.swiggy.android.mvvm.home.services.o oVar2 = (in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) u1().get());
        in.swiggy.android.mvvm.home.services.j jVar = oVar2.b;
        AppCompatActivity appCompatActivity = oVar2.f57674a;
        Fragment fragmentC = jVar.c();
        if ((fragmentC instanceof LynxFragment) && (swiggyLynxWebViewV1 = ((LynxFragment) fragmentC).v1()) != null) {
            swiggyLynxWebViewV1.h(intent);
        }
        String stringExtra2 = intent.getDataString() == null ? intent.getStringExtra("deeplink") : intent.getDataString();
        if (Intrinsics.e(intent.getStringExtra("landingActivity"), "explore")) {
            zEqualsIgnoreCase = true;
        } else if (stringExtra2 == null || stringExtra2.length() == 0) {
            zEqualsIgnoreCase = false;
        } else {
            try {
                kotlin.k kVar = Result.b;
                failure = Uri.parse(stringExtra2).getHost();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            String str2 = (String) failure;
            if (str2 == null) {
                zEqualsIgnoreCase = false;
            } else {
                zEqualsIgnoreCase = str2.equalsIgnoreCase("explore");
            }
        }
        if (zEqualsIgnoreCase) {
            boolean z6 = (intent.getFlags() & 1048576) != 0;
            boolean z7 = appCompatActivity instanceof HomeActivity;
            HomeActivity homeActivity = z7 ? (HomeActivity) appCompatActivity : null;
            if (((homeActivity == null || (wVarV2 = homeActivity.v1()) == null || !wVarV2.z5) ? false : true) && z6) {
                z3 = true;
            } else {
                HomeActivity homeActivity2 = z7 ? (HomeActivity) appCompatActivity : null;
                if (homeActivity2 != null && (wVarV1 = homeActivity2.v1()) != null) {
                    wVarV1.z5 = true;
                }
                ArrayList arrayList = (ArrayList) intent.getSerializableExtra("parentData");
                lifecycleOwnerV = oVar2.v();
                if (stringExtra2 == null) {
                    oVar2.z(intent);
                    z3 = true;
                } else if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j) {
                    z3 = true;
                    if (((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).a(appCompatActivity, stringExtra2)) {
                        oVar2.A(intent, stringExtra2);
                        in.swiggy.android.analytics.interfaces.a aVarO = oVar2.o();
                        extras = intent.getExtras();
                        if (extras != null) {
                            string = extras.getString("landingActivity");
                        } else {
                            string = null;
                        }
                        oVar2.o().d(aVarO.f(0, "appsflyer", "appsflyer_home_deeplink_success", stringExtra2, string));
                    } else {
                        oVar2.z(intent);
                    }
                } else {
                    z3 = true;
                    if (((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).a(appCompatActivity, stringExtra2)) {
                        oVar2.A(intent, stringExtra2);
                        in.swiggy.android.analytics.interfaces.a aVarO2 = oVar2.o();
                        extras = intent.getExtras();
                        if (extras != null) {
                            string = extras.getString("landingActivity");
                        } else {
                            string = null;
                        }
                        oVar2.o().d(aVarO2.f(0, "appsflyer", "appsflyer_home_deeplink_success", stringExtra2, string));
                    } else {
                        oVar2.z(intent);
                    }
                }
            }
        } else {
            ArrayList arrayList2 = (ArrayList) intent.getSerializableExtra("parentData");
            lifecycleOwnerV = oVar2.v();
            if (stringExtra2 == null) {
                oVar2.z(intent);
                z3 = true;
            } else if ((lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j) || StringsKt.K(stringExtra2, "swiggy://home", false)) {
                z3 = true;
                if (((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).a(appCompatActivity, stringExtra2)) {
                    oVar2.A(intent, stringExtra2);
                    in.swiggy.android.analytics.interfaces.a aVarO3 = oVar2.o();
                    extras = intent.getExtras();
                    if (extras != null) {
                        string = extras.getString("landingActivity");
                    } else {
                        string = null;
                    }
                    oVar2.o().d(aVarO3.f(0, "appsflyer", "appsflyer_home_deeplink_success", stringExtra2, string));
                } else {
                    oVar2.z(intent);
                }
            } else {
                in.swiggy.android.discovery.services.y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV)).B1();
                if ((yVarB1 != null ? yVarB1.e() : null) == L1BottomBarState.Activated) {
                    LifecycleOwner lifecycleOwnerV2 = oVar2.v();
                    in.swiggy.android.discovery.interfaces.j jVar2 = lifecycleOwnerV2 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV2 : null;
                    if (jVar2 == null || (bVarC1 = ((DiscoveryWrapperFragment) jVar2).C1()) == null) {
                        z3 = true;
                    } else {
                        z3 = true;
                        z4 = bVarC1.a(stringExtra2);
                    }
                } else {
                    z3 = true;
                }
                if (z4) {
                    LifecycleOwner lifecycleOwnerV3 = oVar2.v();
                    in.swiggy.android.discovery.interfaces.j jVar3 = lifecycleOwnerV3 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV3 : null;
                    if (jVar3 != null && (aVarE1 = ((DiscoveryWrapperFragment) jVar3).E1()) != null) {
                        ((in.swiggy.android.feature.bottombar.l1bottombar.e) aVarE1).g(stringExtra2, arrayList2);
                    }
                } else if (((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar2.p().get())).a(appCompatActivity, stringExtra2)) {
                    oVar2.A(intent, stringExtra2);
                } else {
                    oVar2.z(intent);
                }
            }
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVarV5 = v1();
        wVarV5.getClass();
        if (!intent.getBooleanExtra("get_intent_from_other_launcher", false) && wVarV5.V4().b && !wVarV5.Z4().getBoolean("navigating_from_other_launcher_screens", false)) {
            String action = intent.getAction();
            Set<String> categories = intent.getCategories();
            if ("android.intent.action.MAIN".equals(action)) {
                if (!(categories != null ? categories.contains("android.intent.category.LAUNCHER") : false)) {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (z3) {
                wVarV5.V4().b = false;
                wVarV5.R4().a(in.swiggy.android.mvvm.home.e0.f57567a);
            }
        }
        com.facebook.appevents.internal.e.P(wVarV5.Z4(), "navigating_from_other_launcher_screens", Boolean.FALSE);
        in.swiggy.android.mvvm.home.viewmodel.w wVarV6 = v1();
        wVarV6.getClass();
        dagger.a aVar5 = wVarV6.O4;
        if (aVar5 == null) {
            Intrinsics.l("mSwiggyEventLogger");
            throw null;
        }
        in.swiggy.android.analytics.impl.a aVar6 = (in.swiggy.android.analytics.impl.a) aVar5.get();
        aVar6.getClass();
        try {
            if (aVar6.a().f29959f.b()) {
                aVar6.a().f29959f.b();
            }
        } catch (Throwable th2) {
            in.swiggy.android.analytics.impl.a.i(th2);
        }
        intent.removeExtra("from_external_deeplink");
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), coroutineContext, null, new AnonymousClass2(aVarX, str, null), 2);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        v1().v5().c0 = false;
        super.onPause();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        EdgeFadedRevealLayout edgeFadedRevealLayout;
        super.onResume();
        in.swiggy.android.feature.landing.viewmodel.k0 k0VarV5 = v1().v5();
        int i2 = 0;
        if (!k0VarV5.c0) {
            k0VarV5.c0 = true;
            if (k0VarV5.Z) {
                k0VarV5.m();
            }
            in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) k0VarV5.A1.getValue();
            cVar.getClass();
            if (cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) {
                k0VarV5.V = false;
                k0VarV5.T(false);
            } else {
                in.swiggy.dls.componentkit.basecrouton.ui.c cVar2 = (in.swiggy.dls.componentkit.basecrouton.ui.c) k0VarV5.x1.getValue();
                cVar2.getClass();
                if (cVar2 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) {
                    String strV = k0VarV5.v();
                    k0VarV5.K(strV);
                    k0VarV5.X = strV;
                }
            }
        }
        dagger.a aVar = this.A1;
        if (aVar == null) {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
        ((Boolean) ((in.swiggy.android.apputils.c0) aVar.get()).p.getF87262a()).booleanValue();
        n5 n5Var = ((in.swiggy.android.mvvm.home.services.j) t1().get()).o;
        if (n5Var != null && (edgeFadedRevealLayout = n5Var.w) != null) {
            edgeFadedRevealLayout.setVisibility(8);
        }
        if (this.o2) {
            AppInitializer.c(this);
            dagger.a aVar2 = this.g1;
            if (aVar2 == null) {
                Intrinsics.l("networkConfigUtils");
                throw null;
            }
            ((in.swiggy.android.tejas.network.retrofit.utils.d) aVar2.get()).getClass();
            this.o2 = false;
        }
        if (this.p2) {
            Window window = getWindow();
            window.getClass();
            com.facebook.internal.x.N(window, new o(this, i2));
            this.p2 = false;
        }
        SwiggyRatingBar swiggyRatingBar = this.g2;
        if (swiggyRatingBar != null) {
            swiggyRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        CustomRatingBar customRatingBar = this.h2;
        if (customRatingBar != null) {
            customRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        v1().U5();
        in.swiggy.android.commons.rxjava.d.f31917a.onNext(new in.swiggy.android.analytics.gtm.b(13));
        if (x1().getBoolean("refresh_home_after_super_payment", false)) {
            x1().edit().remove("refresh_home_after_super_payment").apply();
            dagger.a aVar3 = this.J;
            if (aVar3 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            H1(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar3.get())).f85010f.getValue()).f84864a);
            F1();
        }
        if (x1().getBoolean("home_screen_force_refresh_flag", false)) {
            x1().edit().remove("home_screen_force_refresh_flag").apply();
            dagger.a aVar4 = this.J;
            if (aVar4 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            H1(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar4.get())).f85010f.getValue()).f84864a);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(0);
        }
        Q1();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) N0().get()).getValue("wp_nux_skip_save_instance_state_kill_switch"), com.facebook.appevents.j.O("true", false));
        if (v1().n4().f33062f && !zO) {
            super.onSaveInstanceState(bundle);
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        if (lifecycle instanceof LifecycleRegistry) {
            ((LifecycleRegistry) lifecycle).setCurrentState(Lifecycle.State.CREATED);
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        dagger.a aVar = this.V;
        if (aVar == null) {
            Intrinsics.l("systemThemeTracker");
            throw null;
        }
        in.swiggy.android.application.h hVar = (in.swiggy.android.application.h) aVar.get();
        Application application = getApplication();
        application.getClass();
        hVar.getClass();
        Executor executor = hVar.f30196g;
        int i2 = 1;
        if (((Boolean) hVar.f30198i.getF87262a()).booleanValue() && hVar.f30197h.compareAndSet(false, true)) {
            androidx.compose.foundation.relocation.f fVar = new androidx.compose.foundation.relocation.f(5, hVar, application, executor);
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                fVar.invoke();
            } else {
                androidx.compose.ui.graphics.b.d(application).execute(new defpackage.i(fVar, 20));
            }
        }
        ((in.swiggy.android.commonapp.databinding.f) C0()).J.setOnUserTouchedListener(new e0(this));
        if (v1().f4()) {
            dagger.a aVar2 = this.K;
            if (aVar2 == null) {
                Intrinsics.l("appUpdateManager");
                throw null;
            }
            this.V1 = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(((in.swiggy.android.apputils.appUpdate.e) aVar2.get()).f30286d, new AnonymousClass3(null), 3), new AnonymousClass4(3, null), i2), LifecycleOwnerKt.getLifecycleScope(this));
        }
        ((in.swiggy.android.commonapp.databinding.f) C0()).f10142e.post(new n(this, i2));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        EdgeFadedRevealLayout edgeFadedRevealLayout;
        u1 u1Var;
        u1 u1Var2 = this.V1;
        if (u1Var2 != null && u1Var2.a() && (u1Var = this.V1) != null) {
            u1Var.e(null);
        }
        n5 n5Var = ((in.swiggy.android.mvvm.home.services.j) t1().get()).o;
        if (n5Var != null && (edgeFadedRevealLayout = n5Var.w) != null) {
            edgeFadedRevealLayout.setVisibility(8);
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        if (!this.f2) {
            this.f2 = true;
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.c("event-first-interact", new LinkedHashMap());
        }
        super.onUserInteraction();
    }

    public final dagger.a r1() {
        dagger.a aVar = this.C1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("croutonUseCase");
        throw null;
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        LifecycleOwner lifecycleOwnerC = ((in.swiggy.android.mvvm.home.services.j) t1().get()).c();
        return lifecycleOwnerC instanceof in.swiggy.android.apputils.interfaces.b ? ((in.swiggy.android.apputils.interfaces.b) lifecycleOwnerC).a1() : "-";
    }

    public final dagger.a t1() {
        dagger.a aVar = this.c1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("homeActivityBindingService");
        throw null;
    }

    public final dagger.a u1() {
        dagger.a aVar = this.X1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mHomeActivityService");
        throw null;
    }

    public final in.swiggy.android.mvvm.home.viewmodel.w v1() {
        return (in.swiggy.android.mvvm.home.viewmodel.w) this.U1.getF87262a();
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void w() {
    }

    public final in.swiggy.android.commonapp.databinding.f w1() {
        return (in.swiggy.android.commonapp.databinding.f) this.W1.getF87262a();
    }

    public final SharedPreferences x1() {
        SharedPreferences sharedPreferences = this.H;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final dagger.a y1() {
        dagger.a aVar = this.B;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final dagger.a z1() {
        dagger.a aVar = this.F;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }
}
