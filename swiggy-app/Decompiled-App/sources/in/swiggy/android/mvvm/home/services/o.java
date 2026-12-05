package in.swiggy.android.mvvm.home.services;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.impl.utils.p;
import androidx.compose.ui.node.c1;
import androidx.concurrent.futures.q;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.z;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.facebook.internal.x;
import com.google.common.collect.ImmutableMap;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.util.Streams;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.activities.SettingsActivity;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.IacPnPayload;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.apputils.EditAddressFormFieldsConfig;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.TouchConsumerConstraintLayout;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DashWebLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.SuperV2LinkProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.discovery.services.y;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.feature.chatbubble.FloatingBubbleService;
import in.swiggy.android.feature.collection.m0;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.fragments.GenericLoadingFragment;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.mndutils.enums.L1BottomBarState;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mndutils.navigation.x4;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.model.DeliveryRatingClickEventNavArgs;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.trackkit.models.TrackFTUEToolTipData;
import in.swiggy.android.trackkit.models.TrackOrderStatusPnData;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.serialization.json.r;
import okio.b0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class o implements t, in.swiggy.android.payment.behaviour.a {
    public static final /* synthetic */ int Y1 = 0;
    public dagger.a A;
    public in.swiggy.android.donetwork.repositories.a A0;
    public boolean A1;
    public dagger.a B;
    public dagger.a C;
    public in.swiggy.android.donetwork.repositories.b C0;
    public final q C1;
    public dagger.a D;
    public in.swiggy.android.apputils.bottombar.c E;
    public dagger.a F;
    public dagger.a G;
    public in.swiggy.android.commons.utils.contextservice.c H;
    public dagger.a I;
    public dagger.a J;
    public dagger.a K;
    public dagger.a L;
    public dagger.a M;
    public LocationManager N;
    public dagger.a O;
    public dagger.a P;
    public dagger.a Q;
    public dagger.a R;
    public SharedPreferences S;
    public dagger.a T;
    public final Lazy T1;
    public in.swiggy.android.analytics.newrelic.b U;
    public u1 U1;
    public dagger.a V;
    public u1 V1;
    public dagger.a W;
    public long W1;
    public dagger.a X;
    public final Lazy X1;
    public dagger.a Y;
    public in.swiggy.android.discovery.utils.k Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f57674a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f57675c;
    public dagger.a c0;
    public c0 c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.fragmentservices.impl.d f57676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f57677e;
    public boolean e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f57678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f57679g;
    public boolean g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f57680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c1 f57681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImmutableMap f57682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.impl.a f57683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commonapp.helper.a f57684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.splashcommon.b f57685m;
    public in.swiggy.android.differentialapps.b n;
    public dagger.a o;
    public in.swiggy.android.deeplink.interfaces.b p;
    public dagger.a p0;
    public boolean p1;
    public in.swiggy.android.apps.swiggy.a q;
    public in.swiggy.android.commoninterfaces.d r;
    public dagger.a s;
    public in.swiggy.android.commonapp.worker.a t;
    public in.swiggy.android.repositories.interfaces.b u;
    public io.reactivex.processors.a v;
    public dagger.a w;
    public in.swiggy.android.repositories.interfaces.a x;
    public boolean x1;
    public in.swiggy.android.commons.utils.a y;
    public boolean y1;
    public dagger.a z;

    public o(AppCompatActivity appCompatActivity, j jVar, dagger.a aVar, in.swiggy.android.fragmentservices.impl.d dVar) {
        appCompatActivity.getClass();
        jVar.getClass();
        aVar.getClass();
        dVar.getClass();
        this.f57674a = appCompatActivity;
        this.b = jVar;
        this.f57675c = aVar;
        this.f57676d = dVar;
        this.g1 = true;
        this.x1 = true;
        this.C1 = kotlinx.coroutines.n.a(new kotlinx.coroutines.c0("launch_headers"));
        this.T1 = LazyKt.lazy(new m(this, 1));
        this.X1 = LazyKt.lazy(new m(this, 2));
    }

    public static final void b(o oVar, GenericLoadingFragment genericLoadingFragment) {
        FragmentManager supportFragmentManager = oVar.f57674a.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (supportFragmentManager.isDestroyed() || !genericLoadingFragment.isAdded()) {
            return;
        }
        q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
        q1VarBeginTransaction.i(genericLoadingFragment);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
    }

    public final void A(Intent intent, String str) {
        if (intent.getBooleanExtra("from_external_deeplink", false)) {
            ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).o();
        }
        in.swiggy.android.deeplink.interfaces.a aVar = (in.swiggy.android.deeplink.interfaces.a) p().get();
        Bundle extras = intent.getExtras();
        in.swiggy.android.discovery.dynamicbottombar.b bVar = (in.swiggy.android.discovery.dynamicbottombar.b) aVar;
        bVar.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        if (bVar.a(appCompatActivity, str)) {
            appCompatActivity.getClass();
            ((o) ((t) ((HomeActivity) appCompatActivity).u1().get())).q0(extras, str);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final in.swiggy.android.bottombar.e A0(BusinessLine businessLine) {
        DynamicBottomBar dynamicBottomBarB;
        businessLine.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity != null) {
            int i2 = in.swiggy.android.activities.c0.f29834a[businessLine.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 && (dynamicBottomBarB = ((in.swiggy.android.discovery.dynamicbottombar.a) homeActivity.l2.getF87262a()).b()) != null) {
                    return dynamicBottomBarB.getDataModel();
                }
                return null;
            }
            DynamicBottomBar dynamicBottomBarB2 = homeActivity.i1().b();
            if (dynamicBottomBarB2 != null) {
                return dynamicBottomBarB2.getDataModel();
            }
        }
        return null;
    }

    public final boolean B() {
        DynamicBottomBar dynamicBottomBarE;
        String strE;
        y yVarB1;
        ObservableField observableField;
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4;
        in.swiggy.android.discovery.category.h hVarX3;
        ObservableBoolean observableBoolean;
        boolean z;
        AppCompatActivity appCompatActivity = this.f57674a;
        LifecycleOwner lifecycleOwnerFindFragmentById = appCompatActivity.getSupportFragmentManager().findFragmentById(in.swiggy.android.commonapp.h.video_fragment_container);
        int i2 = 1;
        if (lifecycleOwnerFindFragmentById instanceof in.swiggy.android.feature.home.fragments.interfaces.a) {
            FloatingVideoFragment floatingVideoFragment = (FloatingVideoFragment) ((in.swiggy.android.feature.home.fragments.interfaces.a) lifecycleOwnerFindFragmentById);
            if (floatingVideoFragment.I1().d4().b) {
                floatingVideoFragment.z1(true, VideoEndReason.BACK_PRESS);
                return true;
            }
            floatingVideoFragment.z1(false, VideoEndReason.NONE);
        }
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        w wVarV1 = homeActivity != null ? homeActivity.v1() : null;
        if (wVarV1 == null || (c0VarT4 = wVarV1.T4()) == null || (hVarX3 = c0VarT4.X3()) == null || !(z = (observableBoolean = hVarX3.T).b)) {
            if (wVarV1 != null && (observableField = wVarV1.a4) != null && (bVar = (in.swiggy.android.feature.dbbpopup.datamodel.b) observableField.b) != null) {
                ((in.swiggy.android.feature.dbbpopup.provider.a) bVar.a()).invoke(-1);
            }
            j jVar = this.b;
            LifecycleOwner lifecycleOwnerC = jVar.c();
            if (lifecycleOwnerC == null) {
                return false;
            }
            if (((in.swiggy.android.apputils.bottombar.d) h().get()).b().size() != 1 || !((in.swiggy.android.apputils.bottombar.d) h().get()).d().equals(((in.swiggy.android.apputils.bottombar.d) h().get()).c()) || !(lifecycleOwnerC instanceof LynxFragment)) {
                if (((in.swiggy.android.apputils.bottombar.d) h().get()).b().size() == 1) {
                    in.swiggy.android.commons.utils.a aVar = this.y;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (!com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
                        in.swiggy.android.commons.utils.a aVar2 = this.y;
                        if (aVar2 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        if (!com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar2).a()) && !((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).u()) {
                            return g(new l(this, 2));
                        }
                    }
                }
                if (lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.e) {
                    return g(new l(this, 3));
                }
                boolean z2 = lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j;
                if (z2) {
                    in.swiggy.android.discovery.interfaces.j jVar2 = (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC;
                    if (!((DiscoveryWrapperFragment) jVar2).m()) {
                        if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).u()) {
                            return F0();
                        }
                        if (!jVar.f().A.m() || (dynamicBottomBarE = jVar.e()) == null || dynamicBottomBarE.getVisibility() != 0 || com.facebook.appevents.cloudbridge.c.C(((in.swiggy.android.apputils.bottombar.d) h().get()).c())) {
                            return g(new l(this, i2));
                        }
                        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) p().get())).b;
                        if (str != null) {
                            in.swiggy.android.deeplink.interfaces.b bVar2 = this.p;
                            if (bVar2 == null) {
                                Intrinsics.l("deeplinkPreProcessor");
                                throw null;
                            }
                            strE = ((in.swiggy.android.deeplinks.a) bVar2).e(str);
                        } else {
                            strE = null;
                        }
                        if (!z2) {
                            jVar2 = null;
                        }
                        if ((jVar2 == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar2).B1()) == null) ? true : yVarB1.B(strE)) {
                            q0(null, ((in.swiggy.android.apputils.bottombar.d) h().get()).c());
                            return true;
                        }
                    }
                } else {
                    if (!(lifecycleOwnerC instanceof LynxFragment)) {
                        if (lifecycleOwnerC instanceof DiscoveryFragment) {
                            if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).u()) {
                                return F0();
                            }
                            q0(null, ((in.swiggy.android.apputils.bottombar.d) h().get()).c());
                            return true;
                        }
                        if (!(lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.b)) {
                            q0(null, ((in.swiggy.android.apputils.bottombar.d) h().get()).c());
                            return true;
                        }
                        if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).u()) {
                            return F0();
                        }
                        q0(null, ((in.swiggy.android.apputils.bottombar.d) h().get()).c());
                        return true;
                    }
                    if (!((LynxFragment) lifecycleOwnerC).J1()) {
                        q0(null, ((in.swiggy.android.apputils.bottombar.d) h().get()).c());
                    }
                }
            } else if (!((LynxFragment) lifecycleOwnerC).J1()) {
                q0(null, ((in.swiggy.android.apputils.bottombar.d) h().get()).c());
                jVar.f().B.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return true;
            }
        } else if (z && !hVarX3.c1) {
            hVarX3.c1 = true;
            MutableLiveData mutableLiveData = hVarX3.e1;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.setValue(bool);
            hVarX3.A0 = true;
            observableBoolean.f(false);
            in.swiggy.android.discovery.pageviewmodels.n.b = true;
            in.swiggy.android.discovery.pmm.a.f42307a.c(FoodPmmOrchestrator$PmmType.BL_FTUE);
            hVarX3.z.f(null);
            in.swiggy.android.deeplink.interfaces.b bVar3 = hVarX3.J;
            String str2 = ((in.swiggy.android.discovery.dynamicbottombar.b) hVarX3.Q).b;
            if (str2 == null) {
                str2 = "";
            }
            boolean zA = com.bumptech.glide.e.A(((in.swiggy.android.deeplinks.a) bVar3).e(str2));
            in.swiggy.android.mvvm.home.viewmodel.j jVar3 = hVarX3.P;
            if (zA) {
                jVar3.invoke(bool, bool);
            } else {
                Boolean bool2 = Boolean.FALSE;
                jVar3.invoke(bool2, bool2);
            }
            hVarX3.O.invoke(Float.valueOf(1.0f));
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    public final void B0(boolean z, boolean z2) {
        View view;
        View viewInflate;
        in.swiggy.android.mndutils.m mVar;
        int i2;
        int iIntValue;
        in.swiggy.android.feature.dineout.loyalty.e eVar;
        AppCompatActivity appCompatActivity = this.f57674a;
        in.swiggy.android.feature.dineout.loyalty.g gVar = null;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity != null) {
            if (homeActivity.w) {
                z = false;
            }
            in.swiggy.android.feature.dineout.loyalty.g gVar2 = homeActivity.v;
            if (z) {
                if (gVar2 == null) {
                    androidx.compose.runtime.internal.b bVar = ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).C1;
                    bVar.getClass();
                    if (bVar.m()) {
                        viewInflate = (View) bVar.f6553c;
                    } else {
                        ViewStub viewStub = (ViewStub) bVar.f6552a;
                        if (viewStub != null) {
                            viewInflate = viewStub.inflate();
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i2 = 1;
                            mVar = new in.swiggy.android.mndutils.m(new View[]{((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).I}, ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).U1);
                            Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) ((w) homeActivity.D0()).D4()).u().z();
                            numZ.getClass();
                            iIntValue = numZ.intValue();
                            eVar = homeActivity.D;
                            if (eVar != null) {
                                Intrinsics.l("loyaltyManager");
                                throw null;
                            }
                            homeActivity.v = new in.swiggy.android.feature.dineout.loyalty.g(view, iIntValue, mVar, eVar, ((w) homeActivity.D0()).T4(), new in.swiggy.android.activities.j(homeActivity, i2));
                            gVar = homeActivity.v;
                        }
                    }
                    view = viewInflate;
                    if (view != null) {
                        i2 = 1;
                        mVar = new in.swiggy.android.mndutils.m(new View[]{((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).I}, ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).U1);
                        Integer numZ2 = ((in.swiggy.android.commons.utils.contextservice.b) ((w) homeActivity.D0()).D4()).u().z();
                        numZ2.getClass();
                        iIntValue = numZ2.intValue();
                        eVar = homeActivity.D;
                        if (eVar != null) {
                            Intrinsics.l("loyaltyManager");
                            throw null;
                        }
                        homeActivity.v = new in.swiggy.android.feature.dineout.loyalty.g(view, iIntValue, mVar, eVar, ((w) homeActivity.D0()).T4(), new in.swiggy.android.activities.j(homeActivity, i2));
                        gVar = homeActivity.v;
                    }
                } else {
                    gVar = homeActivity.v;
                }
                gVar2 = gVar;
            }
            if (gVar2 != null) {
                gVar2.g(z, z2);
            }
        }
    }

    public final void C() {
        w wVarV1;
        ObservableBoolean observableBoolean;
        LifecycleOwner lifecycleOwnerC = this.b.c();
        if (!(lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j) || ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC)).J1()) {
            return;
        }
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null || (observableBoolean = wVarV1.U3) == null) {
            return;
        }
        observableBoolean.f(true);
    }

    public final void C0(String str, AddressFormConfiguration addressFormConfiguration, String str2) {
        n();
        Object obj = l().get();
        obj.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        in.swiggy.android.utils.c.m(appCompatActivity, null, new EditAddressFormFieldsConfig(addressFormConfiguration, str2), 148, null, str, null, null, 194);
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final L1BottomBarState D(BusinessLine businessLine) {
        ObservableField observableField;
        L1BottomBarState l1BottomBarState;
        businessLine.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        in.swiggy.android.feature.bottombar.a aVarQ4 = null;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        w wVarV1 = homeActivity != null ? homeActivity.v1() : null;
        int i2 = n.f57673a[businessLine.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            if (wVarV1 != null) {
                aVarQ4 = wVarV1.p4();
            }
        } else if (wVarV1 != null) {
            aVarQ4 = wVarV1.q4();
        }
        return (aVarQ4 == null || (observableField = aVarQ4.f47763e) == null || (l1BottomBarState = (L1BottomBarState) observableField.b) == null) ? L1BottomBarState.Deactivated : l1BottomBarState;
    }

    public final void D0(ThemeType themeType, BottomBarItemThemeConfig bottomBarItemThemeConfig, boolean z) {
        w wVarV1;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4;
        BottomBarBackgroundDetails selectedBackgroundDetails;
        BottomBarBackgroundDetails selectedBackgroundDetails2;
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.android.mndutils.theming.f fVarD4;
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null || (c0VarT4 = wVarV1.T4()) == null) {
            return;
        }
        boolean zI = I();
        LifecycleOwner lifecycleOwnerV = v();
        if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j) {
            y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV)).B1();
            lifecycleOwnerV = yVarB1 != null ? yVarB1.c() : null;
        }
        DiscoveryFragment discoveryFragment = lifecycleOwnerV instanceof DiscoveryFragment ? (DiscoveryFragment) lifecycleOwnerV : null;
        int iN = 0;
        boolean z2 = (discoveryFragment == null || (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) == null || (fVarD4 = kVar.D4()) == null || !fVarD4.c()) ? false : true;
        ObservableBoolean observableBoolean = c0VarT4.L;
        ObservableBoolean observableBoolean2 = c0VarT4.K;
        ObservableField observableField = c0VarT4.J;
        ObservableBoolean observableBoolean3 = c0VarT4.e2;
        BusinessLine businessLineT3 = c0VarT4.T3();
        BusinessLine businessLine = BusinessLine.Dineout;
        observableBoolean3.f(businessLineT3 == businessLine && c0VarT4.d4().i());
        com.airbnb.lottie.compose.a.B(themeType == ThemeType.THEME_TYPE_DARK, c0VarT4.F, null);
        c0VarT4.R.f(z2);
        c0VarT4.S3().C.f(z2);
        c0VarT4.S3().B.f(z && z2);
        c0VarT4.S3().z.f(bottomBarItemThemeConfig);
        if (!((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) c0VarT4.Y3().get())).D()) {
            observableBoolean2.f(false);
            observableField.f("#00FFFFFF");
            c0VarT4.c4().f(0);
            return;
        }
        if (!c0VarT4.S3().D.b) {
            if (z2) {
                observableBoolean2.f(true);
                observableBoolean.f(z);
                String color = (bottomBarItemThemeConfig == null || (selectedBackgroundDetails2 = bottomBarItemThemeConfig.getSelectedBackgroundDetails()) == null) ? null : selectedBackgroundDetails2.getColor();
                Integer numValueOf = c0VarT4.T3() == businessLine ? Integer.valueOf(c0VarT4.d4().b()) : null;
                if (numValueOf != null) {
                    color = in.swiggy.android.restaurantlistingpage.repeatitems.e.G(c0VarT4.Z3(), color, numValueOf.intValue());
                }
                if (color == null) {
                    color = "#00FFFFFF";
                }
                observableField.f(color);
            } else {
                observableBoolean2.f(false);
                observableBoolean.f(false);
                String backgroundOverlayColor = bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getBackgroundOverlayColor() : null;
                Integer numValueOf2 = c0VarT4.T3() == businessLine ? Integer.valueOf(c0VarT4.d4().b()) : null;
                if (numValueOf2 != null) {
                    backgroundOverlayColor = in.swiggy.android.restaurantlistingpage.repeatitems.e.G(c0VarT4.Z3(), backgroundOverlayColor, numValueOf2.intValue());
                }
                if (backgroundOverlayColor == null) {
                    backgroundOverlayColor = "#00FFFFFF";
                }
                observableField.f(backgroundOverlayColor);
            }
        }
        String color2 = (bottomBarItemThemeConfig == null || (selectedBackgroundDetails = bottomBarItemThemeConfig.getSelectedBackgroundDetails()) == null) ? null : selectedBackgroundDetails.getColor();
        Integer numValueOf3 = c0VarT4.T3() == businessLine ? Integer.valueOf(c0VarT4.d4().b()) : null;
        if (numValueOf3 != null) {
            iN = in.swiggy.android.restaurantlistingpage.repeatitems.e.F(c0VarT4.Z3(), color2, 0, numValueOf3.intValue());
        } else if (color2 != null) {
            iN = in.swiggy.android.foodcartcommons.services.c.N(color2, 0);
        }
        if (iN == in.swiggy.android.foodcartcommons.services.c.N("#00FFFFFF", 0)) {
            iN = -1;
        }
        c0VarT4.e4(c0VarT4.p.b, c0VarT4.f57829m, Integer.valueOf(iN), zI);
    }

    public final void E() {
        in.swiggy.android.feature.dbbpopup.provider.g gVar = (in.swiggy.android.feature.dbbpopup.provider.g) this.b.s.getF87262a();
        in.swiggy.android.commonapp.databinding.f fVar = gVar.f48369a;
        View view = fVar.f10142e;
        TouchConsumerConstraintLayout touchConsumerConstraintLayout = fVar.J;
        View viewFindViewById = view.findViewById(in.swiggy.android.commonapp.h.bottomBarPopup);
        if (viewFindViewById != null) {
            viewFindViewById.setOnApplyWindowInsetsListener(null);
            viewFindViewById.setVisibility(8);
            touchConsumerConstraintLayout.removeView(viewFindViewById);
        }
        ViewStub viewStub = (ViewStub) fVar.T.f6552a;
        if (viewStub != null) {
            viewStub.setVisibility(8);
            touchConsumerConstraintLayout.removeView(viewStub);
        }
        w wVar = gVar.f48370c;
        if (wVar != null) {
            wVar.a4.f(null);
        }
    }

    public final void E0(String str) {
        int i2;
        in.swiggy.android.overlay.handler.b bVar = (in.swiggy.android.overlay.handler.b) q().get();
        if (com.facebook.appevents.cloudbridge.c.D(str)) {
            bVar.getClass();
            i2 = 0;
        } else if (com.facebook.appevents.cloudbridge.c.C(str)) {
            bVar.getClass();
            i2 = 1;
        } else {
            j();
            if (in.swiggy.android.apputils.bottombar.c.a(str)) {
                bVar.getClass();
                i2 = 3;
            } else {
                j();
                if (in.swiggy.android.apputils.bottombar.c.b(str)) {
                    bVar.getClass();
                    i2 = 2;
                } else {
                    dagger.a aVar = this.T;
                    if (aVar == null) {
                        Intrinsics.l("dinersLinkResolver");
                        throw null;
                    }
                    if (((DinersLinkResolver) aVar.get()).resolve(str)) {
                        bVar.getClass();
                        i2 = 4;
                    } else {
                        i2 = -1;
                    }
                }
            }
        }
        bVar.a(new in.swiggy.android.overlay.data.e(i2), true);
    }

    public final void F(boolean z) {
        HomeActivity homeActivity = (HomeActivity) this.f57676d;
        if (!z) {
            homeActivity.c1();
            return;
        }
        FrameLayout frameLayout = ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).U;
        frameLayout.getClass();
        z.a(frameLayout, new com.google.common.util.concurrent.h(28, frameLayout, homeActivity));
    }

    public final boolean F0() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.W1;
        Lazy lazy = this.X1;
        int i2 = 1;
        if (jCurrentTimeMillis < ((a) lazy.getF87262a()).getCloseThreshold() || !((a) lazy.getF87262a()).getEnabled()) {
            return g(new l(this, i2));
        }
        this.W1 = System.currentTimeMillis();
        Context baseContext = this.f57674a.getBaseContext();
        baseContext.getClass();
        in.swiggy.android.orderdetails.utils.b.a0(baseContext, ((a) lazy.getF87262a()).getMessage(), 0);
        return true;
    }

    public final void G() {
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.f57674a), null, null, new HomeActivityUIComponentService$hideVideoPopup$1(this, null), 3);
    }

    public final void H() {
        if (!this.x1 || Intrinsics.e(s().getString("enable_juspay_init_while_oncreate", "true"), "true") || w() == null) {
            return;
        }
        this.x1 = false;
        w wVarW = w();
        if (wVarW != null) {
            dagger.a aVar = this.M;
            if (aVar != null) {
                wVarW.a6((in.swiggy.android.payment.utility.placeorder.f) aVar.get());
            } else {
                Intrinsics.l("placeOrderUtility");
                throw null;
            }
        }
    }

    public final boolean I() {
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.android.mndutils.theming.f fVarD4;
        LifecycleOwner lifecycleOwnerV = v();
        if (lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j) {
            y yVarB1 = ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV)).B1();
            lifecycleOwnerV = yVarB1 != null ? yVarB1.c() : null;
        }
        DiscoveryFragment discoveryFragment = lifecycleOwnerV instanceof DiscoveryFragment ? (DiscoveryFragment) lifecycleOwnerV : null;
        return (discoveryFragment == null || (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) == null || (fVarD4 = kVar.D4()) == null || !fVarD4.e()) ? false : true;
    }

    public final void J(String str, boolean z) {
        if (str != null) {
            Uri uri = Uri.parse(str);
            uri.getClass();
            boolean z2 = false;
            if (z && com.facebook.appevents.j.O(((IFeatureFlags) l().get()).getValue("is_in_app_browser_enabled"), true)) {
                in.swiggy.android.repositories.interfaces.b bVar = this.u;
                if (bVar == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                if (com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("show_in_app_browser", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
                    z2 = true;
                }
            }
            in.swiggy.android.commons.utils.c.K(this.f57674a, uri, z2);
        }
    }

    public final void K(Intent intent) {
        String string;
        String string2;
        H();
        n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        Bundle extras = intent.getExtras();
        String str = "";
        if (extras == null || (string = extras.getString("cartSource")) == null) {
            string = "";
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 != null && (string2 = extras2.getString("cartEntry")) != null) {
            str = string2;
        }
        if (com.google.android.play.core.appupdate.b.v0(string)) {
            ObservableField observableField = ViewCartLynxActivity.x1;
            in.swiggy.android.foodcart.h.d(appCompatActivity, string, str, intent, 16);
        } else {
            ObservableField observableField2 = ViewCartLynxActivity.x1;
            in.swiggy.android.foodcart.h.d(appCompatActivity, "PN", "PN", intent, 16);
        }
    }

    public final void L(String str, String str2, String str3) {
        c1 c1VarN = n();
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        dagger.a aVar = (dagger.a) c1VarN.f7786j;
        if (aVar == null) {
            Intrinsics.l("collectionLaunchService");
            throw null;
        }
        ((m0) aVar.get()).getClass();
        m0.b(appCompatActivity, str, str2, str3);
    }

    public final void M(String str, String str2, String str3, boolean z, boolean z2) {
        c1 c1VarN = n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        dagger.a aVar = (dagger.a) c1VarN.f7786j;
        if (aVar == null) {
            Intrinsics.l("collectionLaunchService");
            throw null;
        }
        m0 m0Var = (m0) aVar.get();
        if (str3 == null) {
            str3 = "";
        }
        m0Var.getClass();
        m0.c(appCompatActivity, str2, z, str3);
    }

    public final void N(Intent intent) {
        Intent intentProcess;
        c1 c1VarN = n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        if (intent.getData() == null) {
            intentProcess = new Intent(appCompatActivity, (Class<?>) DashActivity.class);
            intentProcess.putExtras(intent).getClass();
        } else {
            intentProcess = ((DashWebLinkProcessor) ((dagger.a) c1VarN.b).get()).process(intent);
        }
        appCompatActivity.startActivity(intentProcess);
    }

    public final void O(String str, String str2, String str3) {
        String str4 = str;
        AppCompatActivity appCompatActivity = this.f57674a;
        if (str2 == null || !str2.equalsIgnoreCase("Instamart")) {
            if (str2 == null || !str2.equalsIgnoreCase(OrderInfo.ORDER_TYPE_PUDO)) {
                int i2 = DashActivity.n;
                if (str4 == null) {
                    str4 = "";
                }
                in.swiggy.android.widget.instamart.item.kit.marker.c.v(appCompatActivity, 2, str4);
                return;
            }
            LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).z, str4), false, 0, null, null, null, false, null, 254, null);
            int requestCode = lynxData.getRequestCode();
            Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
            intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
            if (requestCode == -9) {
                appCompatActivity.startActivity(intent, null);
                return;
            } else {
                appCompatActivity.startActivityForResult(intent, requestCode, null);
                return;
            }
        }
        List listB = ((in.swiggy.android.apputils.bottombar.d) h().get()).b();
        if (((in.swiggy.android.apputils.bottombar.d) h().get()).g() && listB.size() >= 2 && !((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).w()) {
            LynxData lynxData2 = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).y, str4), false, 0, null, null, null, false, null, 254, null);
            Bundle bundle = new Bundle();
            bundle.putParcelable("lynxData", lynxData2);
            Uri uri = Uri.parse(lynxData2.getUrl());
            String strN = defpackage.w.n("swiggy://stores", uri.getPath(), "?", uri.getQuery());
            String str5 = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) p().get())).b;
            String str6 = str5 != null ? str5 : "";
            j();
            if (in.swiggy.android.apputils.bottombar.c.b(str6)) {
                q0(null, ((in.swiggy.android.apputils.bottombar.d) h().get()).c());
            }
            q0(bundle, strN);
            return;
        }
        if (com.facebook.appevents.j.O(((IFeatureFlags) l().get()).getValue("enable_track_convergence"), false)) {
            int i3 = TrackOrderActivity.N;
            in.swiggy.android.mxn.feature.floatingwidget.view.a.f(appCompatActivity, str4, str3);
            return;
        }
        LynxData lynxData3 = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).y, str4), false, 0, null, null, null, false, androidx.compose.ui.unit.a.p("showInAppRating", "true"), 126, null);
        int requestCode2 = lynxData3.getRequestCode();
        Intent intent2 = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData3, false, null, null, null, null, null, 126).b());
        if (requestCode2 == -9) {
            appCompatActivity.startActivity(intent2, null);
        } else {
            appCompatActivity.startActivityForResult(intent2, requestCode2, null);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final void O0(int i2, BusinessLine businessLine, boolean z) {
        businessLine.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity != null) {
            int i3 = in.swiggy.android.activities.c0.f29834a[businessLine.ordinal()];
            if (i3 == 1) {
                homeActivity.i1().f(i2, z);
            } else {
                if (i3 != 2) {
                    return;
                }
                ((in.swiggy.android.discovery.dynamicbottombar.a) homeActivity.l2.getF87262a()).f(i2, z);
            }
        }
    }

    public final void P(String str) {
        str.getClass();
        dagger.a aVar = this.f57679g;
        if (aVar == null) {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        ((in.swiggy.android.deeplink.c) obj).a(intent, this.f57674a, true);
    }

    public final void Q() {
        androidx.compose.foundation.text.input.internal.n nVar = ((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).f50666m;
        kotlin.reflect.k kVar = in.swiggy.android.feature.web.a.O[0];
        nVar.getClass();
        kVar.getClass();
        in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) nVar.f4810c;
        String str = (String) nVar.b;
        ((in.swiggy.android.differentialapps.c) bVar).getClass();
        LynxData lynxData = new LynxData(str.concat("/support"), false, 0, null, null, null, false, null, 254, null);
        int requestCode = lynxData.getRequestCode();
        AppCompatActivity appCompatActivity = this.f57674a;
        Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            appCompatActivity.startActivity(intent, null);
        } else {
            appCompatActivity.startActivityForResult(intent, requestCode, null);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final void R(String str, boolean z) {
        str.getClass();
        in.swiggy.android.discovery.utils.k kVar = this.Z;
        if (kVar == null) {
            Intrinsics.l("hideOverlayV2Utils");
            throw null;
        }
        boolean zA = kVar.a();
        j jVar = this.b;
        if (!zA) {
            if (this.Z == null) {
                Intrinsics.l("hideOverlayV2Utils");
                throw null;
            }
            if (str.equals("default")) {
                jVar.q(z, true);
                return;
            }
        }
        jVar.k(z);
        ConstraintLayout constraintLayout = jVar.f().X;
        constraintLayout.getClass();
        View rootView = constraintLayout.getRootView();
        rootView.getClass();
        ((ViewGroup) rootView).setClipChildren(true);
        int i2 = 2;
        if (((z && jVar.y == 2) || !z) && jVar.y == 1) {
            constraintLayout.animate().cancel();
        }
        jVar.f().z.setVisibility(8);
        if (z && constraintLayout.getTranslationY() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && jVar.f().B.getVisibility() == 0) {
            return;
        }
        if (z || jVar.f().B.getVisibility() != 8) {
            int i3 = 0;
            if (!z) {
                com.swiggy.gandalf.widgets.v2.h.g(constraintLayout.animate().translationY(constraintLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_60dp))).setListener(new h(i3, jVar, constraintLayout)).setDuration(300L);
                return;
            }
            jVar.f().B.setVisibility(0);
            constraintLayout.setTranslationY(constraintLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_60dp));
            com.swiggy.gandalf.widgets.v2.h.g(constraintLayout.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).setListener(new g(jVar, i2)).setDuration(300L);
        }
    }

    public final void S(String str) {
        LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).q, str), false, 0, null, null, null, false, null, 254, null);
        int requestCode = lynxData.getRequestCode();
        AppCompatActivity appCompatActivity = this.f57674a;
        Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            appCompatActivity.startActivity(intent, null);
        } else {
            appCompatActivity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final void T(String str) {
        LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).B, str), false, 0, null, null, null, false, null, 254, null);
        int requestCode = lynxData.getRequestCode();
        AppCompatActivity appCompatActivity = this.f57674a;
        Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            appCompatActivity.startActivity(intent, null);
        } else {
            appCompatActivity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final void U(String str) {
        LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).A, str), false, 0, null, null, null, false, null, 254, null);
        int requestCode = lynxData.getRequestCode();
        AppCompatActivity appCompatActivity = this.f57674a;
        Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            appCompatActivity.startActivity(intent, null);
        } else {
            appCompatActivity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final void V(Bundle bundle) {
        n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        int i2 = LoginActivityV2.O;
        Intent intent = new Intent(appCompatActivity, (Class<?>) LoginActivityV2.class);
        intent.addFlags(Streams.DEFAULT_BUFFER_SIZE);
        intent.putExtra("login_flow", true);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        appCompatActivity.startActivity(intent);
    }

    public final void W(String str, String str2, boolean z, String str3, String str4, String str5, String str6, HashMap map) {
        c1 c1VarN = n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        dagger.a aVar = (dagger.a) c1VarN.f7781e;
        if (aVar == null) {
            Intrinsics.l("menuLaunchService");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.menupage.d.e((in.swiggy.android.menupage.d) obj, appCompatActivity, str, Boolean.valueOf(z), str3 == null ? "" : str3, str4, str5, str6, map, 0L, null, null, 3584);
    }

    public final void X(HashMap map, String str, String str2) {
        c1 c1VarN = n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        dagger.a aVar = (dagger.a) c1VarN.f7781e;
        if (aVar == null) {
            Intrinsics.l("menuLaunchService");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.menupage.d dVar = (in.swiggy.android.menupage.d) obj;
        String str3 = str == null ? "" : str;
        String str4 = str2 == null ? "" : str2;
        String str5 = str3;
        String str6 = str4;
        if (dVar.b(appCompatActivity, new MenuRoute(null, null, null, str5, false, null, null, ((in.swiggy.android.repositories.saveablecontexts.f) dVar.f56207a).G(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str4, null, null, null, in.swiggy.android.menupage.d.a(map), null, false, in.swiggy.android.menupage.d.j(map), 0, null, in.swiggy.android.menupage.d.g(map), com.facebook.appevents.f.b, null, null, null, null, null, false, str4, in.swiggy.android.menupage.d.i(null, map), com.google.android.play.core.splitinstall.o.s(map), com.google.android.play.core.splitinstall.o.r(map), 2147483511, 63175095), 289)) {
            return;
        }
        int i2 = MenuV2Activity.C;
        in.swiggy.android.feature.egregiouscart.d.c0(appCompatActivity, new PostableMenuRequest(str5, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554430), str6, map);
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final void Y(L1BottomBarState l1BottomBarState, BusinessLine businessLine) {
        w wVarV1;
        in.swiggy.android.feature.bottombar.a aVarQ4;
        l1BottomBarState.getClass();
        businessLine.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity != null && (wVarV1 = homeActivity.v1()) != null) {
            l1BottomBarState.getClass();
            businessLine.getClass();
            int i2 = in.swiggy.android.mvvm.home.viewmodel.l.f57850a[businessLine.ordinal()];
            if (i2 == 1) {
                aVarQ4 = wVarV1.q4();
            } else if (i2 == 2) {
                aVarQ4 = wVarV1.p4();
            }
            aVarQ4.f47763e.f(l1BottomBarState);
        }
        this.b.t();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    public final void Z(Intent intent) {
        c1 c1VarN = n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        Intent intent2 = new Intent(appCompatActivity, (Class<?>) MenuV2Activity.class);
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        intent2.putExtras(extras);
        intent2.setData(intent.getData());
        String stringExtra = intent2.getStringExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
        Bundle extras2 = intent2.getExtras();
        PostableMenuRequest postableMenuRequest = extras2 != null ? (PostableMenuRequest) extras2.getParcelable("postable_data") : null;
        if (postableMenuRequest == null) {
            postableMenuRequest = null;
        }
        if (intent2.getBooleanExtra("is_seo_flow", false)) {
            in.swiggy.android.menucommons.instrumentation.b.c(intent2);
        } else {
            String strW = postableMenuRequest != null ? postableMenuRequest.getSlug() : null;
            if ((strW != null && strW.length() != 0) || stringExtra == null || StringsKt.T(stringExtra)) {
                in.swiggy.android.menucommons.instrumentation.b.c(intent2);
            } else {
                if (postableMenuRequest == null) {
                    postableMenuRequest = new PostableMenuRequest(null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431);
                }
                postableMenuRequest.N(intent2.getStringArrayExtra("category_tab"));
                long jUptimeMillis = SystemClock.uptimeMillis();
                in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", "MENU_CLICK restaurant=" + stringExtra + " uptime=" + jUptimeMillis);
                HashMap mapE = p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(intent2.getBooleanExtra(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, false))));
                Bundle extras3 = intent2.getExtras();
                Serializable serializable = extras3 != null ? extras3.getSerializable("nav_search_meta_map") : null;
                HashMap map = serializable instanceof HashMap ? (HashMap) serializable : null;
                if (map != null) {
                    mapE.put("nav_search_meta_map", map);
                }
                String stringExtra2 = intent2.getStringExtra("source-widget-id");
                if (stringExtra2 != null) {
                    if (!com.google.android.play.core.appupdate.b.v0(stringExtra2)) {
                        stringExtra2 = null;
                    }
                    if (stringExtra2 != null) {
                        mapE.put("source-widget-id", stringExtra2);
                    }
                }
                mapE.put("sourceWidgetCached", Boolean.valueOf(intent2.getBooleanExtra("sourceWidgetCached", false)));
                dagger.a aVar = (dagger.a) c1VarN.f7781e;
                if (aVar == null) {
                    Intrinsics.l("menuLaunchService");
                    throw null;
                }
                String strH = ((in.swiggy.android.menupage.d) aVar.get()).h(stringExtra, postableMenuRequest, intent2.getStringExtra("group_cart_id"), mapE);
                if (strH != null) {
                    intent2.putExtra("menu_prefetch_key", strH);
                }
                in.swiggy.android.menucommons.instrumentation.b.a(intent2, jUptimeMillis);
            }
        }
        appCompatActivity.startActivity(intent2);
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.a
    public final void a() {
        ((in.swiggy.android.crosspollination.feature.bottommediasheet.g) this.b.t.getF87262a()).c();
    }

    public final void a0(String str) {
        c1 c1VarN = n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        dagger.a aVar = (dagger.a) c1VarN.f7781e;
        if (aVar == null) {
            Intrinsics.l("menuLaunchService");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.menupage.d dVar = (in.swiggy.android.menupage.d) obj;
        if (dVar.b(appCompatActivity, new MenuRoute(str, null, null, null, false, null, null, ((in.swiggy.android.repositories.saveablecontexts.f) dVar.f56207a).G(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null, null, in.swiggy.android.menupage.d.a(null), null, false, in.swiggy.android.menupage.d.j(null), 0, null, in.swiggy.android.menupage.d.g(null), com.facebook.appevents.f.b, null, null, null, null, null, false, "", in.swiggy.android.menupage.d.i(null, null), com.google.android.play.core.splitinstall.o.s(null), com.google.android.play.core.splitinstall.o.r(null), 2147483518, 63175095), 289)) {
            return;
        }
        PostableMenuRequest postableMenuRequest = new PostableMenuRequest(null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431);
        dVar.c(appCompatActivity, str, postableMenuRequest, "", null, null, null, null, 0L, (880 & 512) != 0 ? postableMenuRequest.getFlowContext() : null);
    }

    public final void b0(String str, String str2) {
        i();
        if (in.swiggy.android.feature.chatbubble.v2.manager.b.f47910h) {
            i();
            in.swiggy.android.feature.chatbubble.v2.manager.b.d(in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a);
        } else {
            i();
            WindowManager windowManager = FloatingBubbleService.f47837l;
            com.facebook.appevents.internal.e.D();
        }
        LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.p(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).n, str, RemoteSettings.FORWARD_SLASH_STRING, str2), false, 0, null, null, null, false, null, 254, null);
        int requestCode = lynxData.getRequestCode();
        AppCompatActivity appCompatActivity = this.f57674a;
        Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            appCompatActivity.startActivity(intent, null);
        } else {
            appCompatActivity.startActivityForResult(intent, requestCode, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r8 == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ContinuationImpl continuationImpl) {
        HomeActivityUIComponentService$addLoggedInShortcuts$1 homeActivityUIComponentService$addLoggedInShortcuts$1;
        if (continuationImpl instanceof HomeActivityUIComponentService$addLoggedInShortcuts$1) {
            homeActivityUIComponentService$addLoggedInShortcuts$1 = (HomeActivityUIComponentService$addLoggedInShortcuts$1) continuationImpl;
            int i2 = homeActivityUIComponentService$addLoggedInShortcuts$1.f57629c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                homeActivityUIComponentService$addLoggedInShortcuts$1.f57629c = i2 - Integer.MIN_VALUE;
            } else {
                homeActivityUIComponentService$addLoggedInShortcuts$1 = new HomeActivityUIComponentService$addLoggedInShortcuts$1(this, continuationImpl);
            }
        } else {
            homeActivityUIComponentService$addLoggedInShortcuts$1 = new HomeActivityUIComponentService$addLoggedInShortcuts$1(this, continuationImpl);
        }
        Object obj = homeActivityUIComponentService$addLoggedInShortcuts$1.f57628a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = homeActivityUIComponentService$addLoggedInShortcuts$1.f57629c;
        AppCompatActivity appCompatActivity = this.f57674a;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (this.q == null) {
            Intrinsics.l("appShortCutUtilsWrapper");
            throw null;
        }
        SharedPreferences sharedPreferencesS = s();
        homeActivityUIComponentService$addLoggedInShortcuts$1.f57629c = 1;
        in.swiggy.android.utils.j jVar = in.swiggy.android.utils.j.f68037a;
        Object objI = in.swiggy.android.utils.j.i(sharedPreferencesS, appCompatActivity, homeActivityUIComponentService$addLoggedInShortcuts$1);
        if (objI != obj2) {
            objI = Unit.f87273a;
        }
        if (objI != obj2) {
        }
        return obj2;
        if (!((in.swiggy.android.apputils.bottombar.d) h().get()).g()) {
            return Unit.f87273a;
        }
        if (this.q == null) {
            Intrinsics.l("appShortCutUtilsWrapper");
            throw null;
        }
        homeActivityUIComponentService$addLoggedInShortcuts$1.f57629c = 2;
        in.swiggy.android.utils.j jVar2 = in.swiggy.android.utils.j.f68037a;
        Object objF = in.swiggy.android.utils.j.f(appCompatActivity, homeActivityUIComponentService$addLoggedInShortcuts$1);
        if (objF != obj2) {
            objF = Unit.f87273a;
        }
    }

    public final void c0() {
        c1 c1VarN = n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        in.swiggy.android.repositories.interfaces.b bVar = (in.swiggy.android.repositories.interfaces.b) c1VarN.f7782f;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) c1VarN.f7783g;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        dagger.a aVar = (dagger.a) c1VarN.f7784h;
        if (aVar == null) {
            Intrinsics.l("deepLinkUrlUtils");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.listingkit.e.J(bVar, sharedPreferences, (in.swiggy.android.apputils.e) obj, appCompatActivity, "deeplink");
    }

    public final void d() {
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.f57674a), in.swiggy.android.commons.utils.f.b().R0(), null, new HomeActivityUIComponentService$askRating$1(this, null), 2);
    }

    public final void d0(in.swiggy.android.feature.payment.a aVar) {
        dagger.a aVar2 = this.o;
        if (aVar2 == null) {
            Intrinsics.l("paymentCartObjectService");
            throw null;
        }
        in.swiggy.android.feature.payment.services.a aVar3 = (in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar2.get());
        aVar3.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        boolean zA = aVar.a();
        in.swiggy.android.commoninterfaces.l lVar = aVar3.f49700j;
        String string = zA ? Uri.parse(((in.swiggy.android.feature.web.a) lVar).M).buildUpon().appendQueryParameter("openInAppUpi", "true").build().toString() : ((in.swiggy.android.feature.web.a) lVar).M;
        string.getClass();
        LynxData lynxData = new LynxData(string, false, 0, null, x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData("payment")), null, false, null, 238, null);
        int requestCode = lynxData.getRequestCode();
        Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            appCompatActivity.startActivity(intent, null);
        } else {
            appCompatActivity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final void e(int i2) {
        Object systemService = this.f57674a.getSystemService("notification");
        systemService.getClass();
        ((NotificationManager) systemService).cancel(131);
    }

    public final void e0(Bundle bundle) {
        n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        int i2 = PrintActivity.v;
        p.M(appCompatActivity, bundle);
    }

    public final void f() {
        this.U1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this.f57674a), null, null, new HomeActivityUIComponentService$checkInAppUpdate$1(this, null), 3);
        ((in.swiggy.android.apputils.appUpdate.e) u().get()).b();
    }

    public final void f0(EdmRatingType edmRatingType, String str, int i2, DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs) {
        edmRatingType.getClass();
        dagger.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("ratingLauncherUtility");
            throw null;
        }
        in.swiggy.android.ratingkit.interfaces.a aVar2 = (in.swiggy.android.ratingkit.interfaces.a) aVar.get();
        if (str == null) {
            str = "";
        }
        ((in.swiggy.android.feature.rating.b) aVar2).b(this.f57674a, str, edmRatingType, i2, deliveryRatingClickEventNavArgs);
    }

    public final boolean g(Function0 function0) {
        boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) l().get()).getValue("android_move_task_to_back_on_home_exit_v2"), false);
        AppCompatActivity appCompatActivity = this.f57674a;
        if (in.swiggy.android.foodcartcommons.services.c.c0(zO, appCompatActivity.isTaskRoot()) && appCompatActivity.moveTaskToBack(true)) {
            return false;
        }
        function0.invoke();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(Intent intent, String str) {
        ImmutableMap immutableMap = this.f57682j;
        if (immutableMap == null) {
            Intrinsics.l("homeScreenLaunchers");
            throw null;
        }
        in.swiggy.android.docamerapaybill.navigation.a aVar = (in.swiggy.android.docamerapaybill.navigation.a) immutableMap.get(str);
        if (aVar != null) {
            int i2 = aVar.f45391a;
            AppCompatActivity appCompatActivity = this.f57674a;
            appCompatActivity.getClass();
            switch (i2) {
                case 0:
                    Intent intent2 = new Intent(appCompatActivity, (Class<?>) PayBillDineoutActivity.class);
                    int i3 = PayBillDineoutActivity.f45372m;
                    intent2.putExtras(k.a.s(intent.getExtras(), intent.getDataString()));
                    intent2.setData(intent.getData());
                    appCompatActivity.startActivity(intent2);
                    return;
                default:
                    Intent intent3 = new Intent(appCompatActivity, (Class<?>) CombinedInventoryActivity.class);
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    intent3.putExtras(extras);
                    intent3.setData(intent.getData());
                    intent3.addFlags(603979776);
                    appCompatActivity.startActivity(intent3);
                    return;
            }
        }
    }

    public final dagger.a h() {
        dagger.a aVar = this.L;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("bottomBarHelper");
        throw null;
    }

    public final void h0(Intent intent) {
        AppCompatActivity appCompatActivity = this.f57674a;
        if (appCompatActivity.isDestroyed() || appCompatActivity.isFinishing()) {
            return;
        }
        LifecycleOwner lifecycleOwnerV = v();
        in.swiggy.android.discovery.interfaces.j jVar = lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV : null;
        if (jVar != null) {
            Bundle extras = intent.getExtras();
            Fragment fragmentC = ((DiscoveryWrapperFragment) jVar).H1().c();
            if (fragmentC instanceof DiscoveryFragment) {
                ((in.swiggy.android.discovery.services.o) ((x4) ((DiscoveryFragment) fragmentC).D1().get()).b()).g0("store-menu-instamart", BusinessLine.Instamart, extras);
            }
        }
    }

    public final in.swiggy.android.commonapp.helper.a i() {
        in.swiggy.android.commonapp.helper.a aVar = this.f57684l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("chatBubbleHelper");
        throw null;
    }

    public final void i0(Boolean bool) {
        dagger.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
        String strValueOf = String.valueOf(eVar.f85061a);
        String strValueOf2 = String.valueOf(eVar.b);
        dagger.a aVar2 = this.F;
        if (aVar2 == null) {
            Intrinsics.l("apiBaseUrl");
            throw null;
        }
        ((in.swiggy.android.dependencyconfig.b) ((in.swiggy.android.tejas.api.a) aVar2.get())).b.getClass();
        LynxData lynxData = new LynxData(com.airbnb.lottie.compose.a.n("https://www.swiggy.com/swiggy-super/?v2=true&makePayment=" + bool, SuperV2LinkProcessor.LAT, strValueOf, SuperV2LinkProcessor.LNG, strValueOf2), true, 297, null, null, null, false, null, 248, null);
        int requestCode = lynxData.getRequestCode();
        AppCompatActivity appCompatActivity = this.f57674a;
        Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            appCompatActivity.startActivity(intent, null);
        } else {
            appCompatActivity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final in.swiggy.android.apputils.bottombar.c j() {
        in.swiggy.android.apputils.bottombar.c cVar = this.E;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("dashWebLinkProcessorUtils");
        throw null;
    }

    public final void j0(String str) {
        dagger.a aVar = this.P;
        if (aVar == null) {
            Intrinsics.l("swiggyMoneyWalletUtil");
            throw null;
        }
        LynxData lynxDataC = ((in.swiggy.android.apputils.swiggymoneywallet.d) aVar.get()).c(str);
        int requestCode = lynxDataC.getRequestCode();
        AppCompatActivity appCompatActivity = this.f57674a;
        Intent intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxDataC, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            appCompatActivity.startActivity(intent, null);
        } else {
            appCompatActivity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final in.swiggy.android.differentialapps.b k() {
        in.swiggy.android.differentialapps.b bVar = this.n;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    public final void k0(Intent intent) {
        LynxData lynxData;
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString("source_screen") : null;
        Bundle extras2 = intent.getExtras();
        boolean zE = Intrinsics.e(extras2 != null ? Boolean.valueOf(extras2.containsKey("lynxData")) : null, Boolean.TRUE);
        AppCompatActivity appCompatActivity = this.f57674a;
        if (!zE) {
            appCompatActivity.startActivity(new Intent(appCompatActivity, (Class<?>) LynxActivity.class), intent.getExtras());
            return;
        }
        Bundle extras3 = intent.getExtras();
        if (extras3 == null || (lynxData = (LynxData) extras3.getParcelable("lynxData")) == null) {
            return;
        }
        n();
        ObservableField observableField = ViewCartLynxActivity.x1;
        in.swiggy.android.foodcart.h.e(appCompatActivity, lynxData, string);
    }

    public final dagger.a l() {
        dagger.a aVar = this.Q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final void l0(String str, String str2, String str3, boolean z, String str4) {
        n();
        AppCompatActivity appCompatActivity = this.f57674a;
        appCompatActivity.getClass();
        if (!z) {
            int i2 = WebviewActivity.L;
            _COROUTINE.a.u(appCompatActivity, CallerContext.OTHER, str, str4);
            return;
        }
        int i3 = WebviewActivity.L;
        CallerContext callerContext = CallerContext.NPS;
        if (str == null) {
            str = "";
        }
        _COROUTINE.a.v(appCompatActivity, callerContext, str, str2, str3);
    }

    public final in.swiggy.android.mndutils.model.f m() {
        w wVarV1;
        in.swiggy.android.mvvm.home.viewmodel.c0 c0VarT4;
        e0 e0Var;
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null || (c0VarT4 = wVarV1.T4()) == null || (e0Var = c0VarT4.I) == null) {
            return null;
        }
        return (in.swiggy.android.mndutils.model.f) e0Var.f87960a.getValue();
    }

    public final void m0(String str) {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        if (com.facebook.appevents.cloudbridge.c.D(str)) {
            str = "ux4-home-page";
        } else if (com.facebook.appevents.cloudbridge.c.C(str)) {
            str = "food-page";
        } else if (str == null) {
            str = "";
        }
        LocationManager locationManager = this.N;
        if (locationManager != null) {
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.a(str, com.facebook.appevents.c.f(this.f57674a, locationManager), p0.i(new Pair("is_new_splash_enabled", Boolean.valueOf(t().c())))));
        } else {
            Intrinsics.l("locationManager");
            throw null;
        }
    }

    public final c1 n() {
        c1 c1Var = this.f57681i;
        if (c1Var != null) {
            return c1Var;
        }
        Intrinsics.l("homeActivityNavigatorService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    public final void n0() {
        CTA cta;
        String strD = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) p().get())).b;
        dagger.a aVar = this.K;
        if (aVar == null) {
            Intrinsics.l("mapper");
            throw null;
        }
        in.swiggy.android.discovery.dynamicbottombar.d dVar = (in.swiggy.android.discovery.dynamicbottombar.d) aVar.get();
        dVar.getClass();
        String strH = (strD == null || strD.length() == 0) ? null : dVar.f41808a.h(strD);
        BottomBarInfo bottomBarInfoA = ((in.swiggy.android.apputils.bottombar.d) h().get()).a();
        if (strD == null) {
            if (((bottomBarInfoA == null || (cta = bottomBarInfoA.getCta()) == null) ? null : cta.getLink()) != null) {
                strD = bottomBarInfoA.getCta().getLink();
            } else if (strH == null) {
                strD = ((in.swiggy.android.apputils.bottombar.d) h().get()).d();
            }
        } else if (strH == null) {
            strD = ((in.swiggy.android.apputils.bottombar.d) h().get()).d();
        }
        q0(null, strD);
    }

    public final in.swiggy.android.analytics.interfaces.a o() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f57680h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void o0() {
        n0();
        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).o();
    }

    public final dagger.a p() {
        dagger.a aVar = this.I;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("navigator");
        throw null;
    }

    public final dagger.a q() {
        dagger.a aVar = this.R;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("overlayUseCase");
        throw null;
    }

    public final void q0(Bundle bundle, String str) {
        w wVarV1;
        AppCompatActivity appCompatActivity = this.f57674a;
        try {
            HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity != null && (wVarV1 = homeActivity.v1()) != null) {
                wVarV1.X5();
            }
            E0(str);
            ((in.swiggy.android.overlay.handler.b) q().get()).d().f61333h = ((in.swiggy.android.apputils.bottombar.d) h().get()).e();
            if (!t().f64514f) {
                m0(str);
            }
            if (str != null && str.length() != 0) {
                ((in.swiggy.android.discovery.dynamicbottombar.c) this.b.u.getF87262a()).a(bundle, str);
            }
            w wVarW = w();
            if (wVarW != null) {
                if (wVarW.Z4().getBoolean("fire_launch_api_after_order_placed", false)) {
                    wVarW.E5();
                    wVarW.A5();
                }
                wVarW.Z5(0);
                wVarW.i4();
                wVarW.v4().b();
            }
            HomeActivity homeActivity2 = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity2 != null) {
                homeActivity2.Q1();
            }
        } catch (IllegalStateException e2) {
            in.swiggy.android.commons.utils.w.l("Initializer Crash", e2);
            q0(null, ((in.swiggy.android.apputils.bottombar.d) h().get()).c());
        }
    }

    public final dagger.a r() {
        dagger.a aVar = this.f57678f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final void r0(View view) {
        in.swiggy.android.commonapp.databinding.f fVarW1;
        FrameLayout frameLayout;
        view.getClass();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity == null || (fVarW1 = homeActivity.w1()) == null || (frameLayout = fVarW1.S) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public final SharedPreferences s() {
        SharedPreferences sharedPreferences = this.S;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final void s0(in.swiggy.android.bottombar.e eVar, BusinessLine businessLine, in.swiggy.android.compose.search.result.filters.v vVar) {
        in.swiggy.android.discovery.dynamicbottombar.a aVarI1;
        in.swiggy.android.feature.bottombar.a aVarQ4;
        businessLine.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity != null) {
            int[] iArr = in.swiggy.android.activities.c0.f29834a;
            int i2 = iArr[businessLine.ordinal()];
            if (i2 == 1) {
                aVarI1 = homeActivity.i1();
            } else if (i2 != 2) {
                return;
            } else {
                aVarI1 = (in.swiggy.android.discovery.dynamicbottombar.a) homeActivity.l2.getF87262a();
            }
            int i3 = iArr[businessLine.ordinal()];
            if (i3 == 1) {
                aVarQ4 = ((w) homeActivity.D0()).q4();
            } else if (i3 != 2) {
                return;
            } else {
                aVarQ4 = ((w) homeActivity.D0()).p4();
            }
            aVarI1.e(eVar, aVarQ4, vVar);
        }
    }

    public final in.swiggy.android.splashcommon.b t() {
        in.swiggy.android.splashcommon.b bVar = this.f57685m;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("splashRevampUseCase");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [in.swiggy.android.mvvm.home.services.d] */
    public final void t0(final Function1 function1) {
        function1.getClass();
        final j jVar = this.b;
        jVar.getClass();
        d dVar = jVar.v;
        if (dVar != null) {
            jVar.f().X.removeOnLayoutChangeListener(dVar);
        }
        jVar.v = new View.OnLayoutChangeListener() { // from class: in.swiggy.android.mvvm.home.services.d
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                j jVar2 = jVar;
                function1.invoke(Integer.valueOf(jVar2.f().X.getHeight()));
                HomeActivity homeActivity = jVar2.f57658a;
                in.swiggy.android.feature.dineout.loyalty.g gVar = homeActivity.v;
                MutableLiveData mutableLiveDataD = gVar != null ? gVar.d() : null;
                if (mutableLiveDataD != null) {
                    mutableLiveDataD.observe(homeActivity, new in.swiggy.android.imOverlay.ui.c(4, new in.swiggy.android.menupage.service.a(jVar2, 5)));
                }
            }
        };
        jVar.f().X.addOnLayoutChangeListener(jVar.v);
        function1.invoke(Integer.valueOf(jVar.f().X.getHeight()));
    }

    public final dagger.a u() {
        dagger.a aVar = this.B;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyAppUpdateManager");
        throw null;
    }

    public final void u0(Function1 function1) {
        function1.getClass();
        j jVar = this.b;
        jVar.getClass();
        function1.getClass();
        jVar.x = function1;
        function1.invoke(Float.valueOf(jVar.f().X.getTranslationY()));
    }

    public final Fragment v() {
        return this.b.c();
    }

    public final void v0(boolean z) {
        if (z) {
            in.swiggy.android.foodcartcommons.services.c.C(this);
        }
        if (z) {
            return;
        }
        if (!this.y1) {
            ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).o();
            return;
        }
        this.b.s(true, this.A1);
        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).B.a(in.swiggy.android.discovery.pageskeleton.datamanager.d.f42028a);
    }

    public final w w() {
        AppCompatActivity appCompatActivity = this.f57674a;
        if (appCompatActivity == null) {
            return null;
        }
        appCompatActivity.getClass();
        return ((HomeActivity) appCompatActivity).v1();
    }

    public final void w0(boolean z) {
        ObservableBoolean observableBoolean;
        w wVarW = w();
        if (wVarW != null && (observableBoolean = wVarW.s) != null) {
            observableBoolean.f(z);
        }
        i();
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47913k = z;
        if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) r().get())).q() && z) {
            this.b.s(true, this.A1);
        }
    }

    public final dagger.a x() {
        dagger.a aVar = this.w;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("webConstants");
        throw null;
    }

    public final void x0(View view) {
        in.swiggy.android.commonapp.databinding.f fVarW1;
        FrameLayout frameLayout;
        View viewFindViewWithTag;
        view.getClass();
        AppCompatActivity appCompatActivity = this.f57674a;
        HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
        if (homeActivity == null || (fVarW1 = homeActivity.w1()) == null || (frameLayout = fVarW1.S) == null) {
            return;
        }
        Object tag = view.getTag();
        if (tag != null && (viewFindViewWithTag = frameLayout.findViewWithTag(tag)) != null) {
            frameLayout.removeView(viewFindViewWithTag);
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        FrameLayout frameLayout2 = ((HomeActivity) appCompatActivity).w1().S;
        frameLayout2.getClass();
        frameLayout2.setVisibility(0);
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    public final in.swiggy.android.commonapp.worker.a y() {
        in.swiggy.android.commonapp.worker.a aVar = this.t;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("workerService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a0  */
    public final void y0(final d0 d0Var) {
        d0Var.getClass();
        y();
        AppCompatActivity appCompatActivity = this.f57674a;
        SharedPreferences sharedPreferencesS = s();
        Object obj = l().get();
        obj.getClass();
        appCompatActivity.getClass();
        p.S(appCompatActivity, sharedPreferencesS, (IFeatureFlags) obj);
        dagger.a aVar = this.Y;
        if (aVar == null) {
            Intrinsics.l("shimmerCommsUseCase");
            throw null;
        }
        ((in.swiggy.android.discovery.shimmercomms.d) aVar.get()).b();
        Object obj2 = l().get();
        obj2.getClass();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj2;
        String value = iFeatureFlags.getValue("android_enable_perf_profiling");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (com.facebook.appevents.j.O(value, false)) {
            in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
            in.swiggy.android.commons.utils.a aVar2 = this.y;
            if (aVar2 == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
            appTypeA.getClass();
            if (appTypeA == AppType.Swiggy && !com.facebook.appevents.j.O(iFeatureFlags.getValue("lite_listing_kill_switch"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && com.facebook.appevents.j.O(iFeatureFlags.getValue("xp_lite_listing"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && in.swiggy.android.commons.liteListing.g.a(iFeatureFlags).f31889d.f31900a) {
                Window window = appCompatActivity.getWindow();
                window.getClass();
                x.N(window, new Function0() { // from class: in.swiggy.android.mvvm.home.services.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityUIComponentService$startAssetPrecacheWorker$1$1(this, null), 3);
                        return Unit.f87273a;
                    }
                });
            } else {
                SharedPreferences sharedPreferencesS2 = s();
                in.swiggy.android.differentialapps.b bVarK = k();
                Object obj3 = l().get();
                obj3.getClass();
                new in.swiggy.android.mvvm.services.f(appCompatActivity, sharedPreferencesS2, bVarK, (IFeatureFlags) obj3).l();
            }
        } else {
            SharedPreferences sharedPreferencesS3 = s();
            in.swiggy.android.differentialapps.b bVarK2 = k();
            Object obj4 = l().get();
            obj4.getClass();
            new in.swiggy.android.mvvm.services.f(appCompatActivity, sharedPreferencesS3, bVarK2, (IFeatureFlags) obj4).l();
        }
        Object obj5 = l().get();
        obj5.getClass();
        kotlinx.coroutines.n.w(d0Var, null, null, new HomeActivityUIComponentService$startPeriodicWorkers$1(this, com.google.android.play.core.splitinstall.l.b0(appCompatActivity, (IFeatureFlags) obj5), null), 3);
        Object obj6 = l().get();
        obj6.getClass();
        in.swiggy.android.menupage.fragment.g.E(appCompatActivity, (IFeatureFlags) obj6);
        SharedPreferences sharedPreferencesS4 = s();
        Object obj7 = l().get();
        obj7.getClass();
        new io.ktor.client.plugins.api.c(appCompatActivity, sharedPreferencesS4, (IFeatureFlags) obj7).d0();
    }

    @Override // in.swiggy.android.crosspollination.b
    public final void y1() {
        LifecycleOwner lifecycleOwnerC = this.b.c();
        in.swiggy.android.swiggylynx.interfaces.a aVar = lifecycleOwnerC instanceof in.swiggy.android.swiggylynx.interfaces.a ? (in.swiggy.android.swiggylynx.interfaces.a) lifecycleOwnerC : null;
        if (aVar != null) {
            aVar.X0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:103:0x0300  */
    /* JADX WARN: Code duplicated, block: B:104:0x0305  */
    /* JADX WARN: Code duplicated, block: B:106:0x030b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0315  */
    /* JADX WARN: Code duplicated, block: B:129:0x0366  */
    /* JADX WARN: Code duplicated, block: B:136:0x0389  */
    /* JADX WARN: Code duplicated, block: B:137:0x0397  */
    /* JADX WARN: Code duplicated, block: B:139:0x039f  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:165:0x0404  */
    /* JADX WARN: Code duplicated, block: B:166:0x0411  */
    /* JADX WARN: Code duplicated, block: B:168:0x041a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0424  */
    /* JADX WARN: Code duplicated, block: B:176:0x0433 A[PHI: r0
  0x0433: PHI (r0v208 java.lang.String) = (r0v207 java.lang.String), (r0v210 java.lang.String) binds: [B:172:0x042a, B:174:0x0430] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:179:0x043a  */
    /* JADX WARN: Code duplicated, block: B:180:0x043f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0449  */
    /* JADX WARN: Code duplicated, block: B:184:0x0484  */
    /* JADX WARN: Code duplicated, block: B:187:0x048f  */
    /* JADX WARN: Code duplicated, block: B:189:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:195:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:197:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:199:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:202:0x0525  */
    /* JADX WARN: Code duplicated, block: B:204:0x0533  */
    /* JADX WARN: Code duplicated, block: B:211:0x056c  */
    /* JADX WARN: Code duplicated, block: B:214:0x0580 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x0582  */
    /* JADX WARN: Code duplicated, block: B:216:0x0588  */
    /* JADX WARN: Code duplicated, block: B:222:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:224:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:225:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:228:0x05be  */
    /* JADX WARN: Code duplicated, block: B:230:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:232:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:234:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:235:0x05de  */
    /* JADX WARN: Code duplicated, block: B:237:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:239:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:23:0x00d6 A[Catch: Exception -> 0x00f2, TRY_LEAVE, TryCatch #1 {Exception -> 0x00f2, blocks: (B:21:0x00d0, B:23:0x00d6), top: B:650:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x0604  */
    /* JADX WARN: Code duplicated, block: B:244:0x0625  */
    /* JADX WARN: Code duplicated, block: B:246:0x0628  */
    /* JADX WARN: Code duplicated, block: B:248:0x062b  */
    /* JADX WARN: Code duplicated, block: B:251:0x062f  */
    /* JADX WARN: Code duplicated, block: B:253:0x063a  */
    /* JADX WARN: Code duplicated, block: B:256:0x0645  */
    /* JADX WARN: Code duplicated, block: B:263:0x0662  */
    /* JADX WARN: Code duplicated, block: B:265:0x0670  */
    /* JADX WARN: Code duplicated, block: B:268:0x067b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0680  */
    /* JADX WARN: Code duplicated, block: B:273:0x0688  */
    /* JADX WARN: Code duplicated, block: B:275:0x0690  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:281:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:287:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:290:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:291:0x06db  */
    /* JADX WARN: Code duplicated, block: B:298:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:301:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:302:0x0737  */
    /* JADX WARN: Code duplicated, block: B:304:0x0740  */
    /* JADX WARN: Code duplicated, block: B:307:0x074b  */
    /* JADX WARN: Code duplicated, block: B:309:0x074f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:310:0x075d  */
    /* JADX WARN: Code duplicated, block: B:312:0x0765  */
    /* JADX WARN: Code duplicated, block: B:315:0x076f  */
    /* JADX WARN: Code duplicated, block: B:318:0x077e  */
    /* JADX WARN: Code duplicated, block: B:325:0x0797  */
    /* JADX WARN: Code duplicated, block: B:32:0x0102  */
    /* JADX WARN: Code duplicated, block: B:330:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:331:0x07a8 A[Catch: Exception -> 0x07c0, TRY_LEAVE, TryCatch #0 {Exception -> 0x07c0, blocks: (B:328:0x07a1, B:331:0x07a8), top: B:648:0x07a1 }] */
    /* JADX WARN: Code duplicated, block: B:335:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:338:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:340:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:343:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:345:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:346:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:35:0x010b  */
    /* JADX WARN: Code duplicated, block: B:363:0x083e  */
    /* JADX WARN: Code duplicated, block: B:366:0x0849  */
    /* JADX WARN: Code duplicated, block: B:367:0x0857  */
    /* JADX WARN: Code duplicated, block: B:370:0x0862  */
    /* JADX WARN: Code duplicated, block: B:371:0x0871  */
    /* JADX WARN: Code duplicated, block: B:374:0x087c  */
    /* JADX WARN: Code duplicated, block: B:375:0x0889  */
    /* JADX WARN: Code duplicated, block: B:378:0x0893  */
    /* JADX WARN: Code duplicated, block: B:381:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:386:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:387:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:389:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:38:0x015f  */
    /* JADX WARN: Code duplicated, block: B:390:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:393:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:395:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:398:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:400:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:401:0x0905  */
    /* JADX WARN: Code duplicated, block: B:404:0x0911  */
    /* JADX WARN: Code duplicated, block: B:406:0x0917  */
    /* JADX WARN: Code duplicated, block: B:409:0x0922  */
    /* JADX WARN: Code duplicated, block: B:411:0x0926  */
    /* JADX WARN: Code duplicated, block: B:418:0x0954  */
    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
    /* JADX WARN: Code duplicated, block: B:421:0x0960  */
    /* JADX WARN: Code duplicated, block: B:426:0x0980  */
    /* JADX WARN: Code duplicated, block: B:439:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:43:0x0179  */
    /* JADX WARN: Code duplicated, block: B:442:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:445:0x0abf  */
    /* JADX WARN: Code duplicated, block: B:446:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:452:0x0af4  */
    /* JADX WARN: Code duplicated, block: B:455:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:456:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:459:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:45:0x018d  */
    /* JADX WARN: Code duplicated, block: B:460:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:464:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:467:0x0b2d  */
    /* JADX WARN: Code duplicated, block: B:468:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:472:0x0b45  */
    /* JADX WARN: Code duplicated, block: B:475:0x0b50  */
    /* JADX WARN: Code duplicated, block: B:482:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:488:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0198  */
    /* JADX WARN: Code duplicated, block: B:495:0x0bba  */
    /* JADX WARN: Code duplicated, block: B:497:0x0bdb  */
    /* JADX WARN: Code duplicated, block: B:500:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:501:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:504:0x0bf8  */
    /* JADX WARN: Code duplicated, block: B:505:0x0c0a  */
    /* JADX WARN: Code duplicated, block: B:508:0x0c14  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:510:0x0c29  */
    /* JADX WARN: Code duplicated, block: B:512:0x0c3d  */
    /* JADX WARN: Code duplicated, block: B:515:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:516:0x0c56  */
    /* JADX WARN: Code duplicated, block: B:519:0x0c61  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:520:0x0c66  */
    /* JADX WARN: Code duplicated, block: B:527:0x0c92  */
    /* JADX WARN: Code duplicated, block: B:528:0x0cb4  */
    /* JADX WARN: Code duplicated, block: B:531:0x0cc2  */
    /* JADX WARN: Code duplicated, block: B:534:0x0cd6  */
    /* JADX WARN: Code duplicated, block: B:537:0x0cf5  */
    /* JADX WARN: Code duplicated, block: B:538:0x0cff  */
    /* JADX WARN: Code duplicated, block: B:541:0x0d0a  */
    /* JADX WARN: Code duplicated, block: B:542:0x0d0f  */
    /* JADX WARN: Code duplicated, block: B:545:0x0d1b  */
    /* JADX WARN: Code duplicated, block: B:546:0x0d21  */
    /* JADX WARN: Code duplicated, block: B:549:0x0d2d  */
    /* JADX WARN: Code duplicated, block: B:550:0x0d31  */
    /* JADX WARN: Code duplicated, block: B:553:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:554:0x0d54  */
    /* JADX WARN: Code duplicated, block: B:557:0x0d61  */
    /* JADX WARN: Code duplicated, block: B:564:0x0d8c  */
    /* JADX WARN: Code duplicated, block: B:565:0x0d93  */
    /* JADX WARN: Code duplicated, block: B:568:0x0d9e  */
    /* JADX WARN: Code duplicated, block: B:569:0x0da3  */
    /* JADX WARN: Code duplicated, block: B:574:0x0dc3  */
    /* JADX WARN: Code duplicated, block: B:589:0x0dfb  */
    /* JADX WARN: Code duplicated, block: B:596:0x0e24  */
    /* JADX WARN: Code duplicated, block: B:597:0x0e29  */
    /* JADX WARN: Code duplicated, block: B:599:0x0e2f  */
    /* JADX WARN: Code duplicated, block: B:600:0x0e34  */
    /* JADX WARN: Code duplicated, block: B:601:0x0e39  */
    /* JADX WARN: Code duplicated, block: B:604:0x0e46  */
    /* JADX WARN: Code duplicated, block: B:606:0x0e4e  */
    /* JADX WARN: Code duplicated, block: B:609:0x0e55  */
    /* JADX WARN: Code duplicated, block: B:612:0x0e59  */
    /* JADX WARN: Code duplicated, block: B:614:0x0e5f  */
    /* JADX WARN: Code duplicated, block: B:617:0x0e66  */
    /* JADX WARN: Code duplicated, block: B:625:0x0e89  */
    /* JADX WARN: Code duplicated, block: B:637:0x0eb3  */
    /* JADX WARN: Code duplicated, block: B:642:0x0ed0  */
    /* JADX WARN: Code duplicated, block: B:648:0x07a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x08c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:690:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x020a  */
    /* JADX WARN: Code duplicated, block: B:73:0x022b  */
    /* JADX WARN: Code duplicated, block: B:744:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x023a  */
    /* JADX WARN: Code duplicated, block: B:751:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:754:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0243  */
    /* JADX WARN: Code duplicated, block: B:770:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:771:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:772:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:775:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:776:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:779:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:782:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:787:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:788:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:789:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:790:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:791:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:792:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:793:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:794:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:797:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:799:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x024e  */
    /* JADX WARN: Code duplicated, block: B:800:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:801:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:802:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:803:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:807:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:808:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:809:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:810:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:811:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:812:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:813:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:814:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:815:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:817:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:818:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:819:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0264  */
    /* JADX WARN: Code duplicated, block: B:820:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:821:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:822:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:825:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:826:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:827:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:828:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:829:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:831:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:832:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:833:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:834:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:835:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:836:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:837:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:838:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:841:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:842:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:94:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:96:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f0  */
    public final void z(Intent intent) {
        String string;
        long jLongValue;
        String string2;
        int iHashCode;
        AppCompatActivity appCompatActivity;
        boolean z;
        String string3;
        String string4;
        String str;
        String string5;
        String string6;
        EdmRatingType edmRatingType;
        String string7;
        int i2;
        DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs;
        String string8;
        String string9;
        Bundle extras;
        String string10;
        boolean z2;
        String string11;
        String dataString;
        dagger.a aVar;
        String strD;
        String string12;
        in.swiggy.android.apputils.bottombar.d dVarW4;
        Iterator it;
        Object next;
        boolean z3;
        String link;
        in.swiggy.android.apputils.deeplink.a aVar2;
        String strA;
        boolean z4;
        TrackOrderStatusPnData trackOrderStatusPnData;
        String string13;
        TrackFTUEToolTipData trackFTUEToolTipData;
        dagger.a aVar3;
        IacPnPayload iacPnPayload;
        in.swiggy.android.repositories.interfaces.a aVar4;
        String string14;
        boolean z5;
        TrackOrderStatusPnData trackOrderStatusPnData2;
        String string15;
        String string16;
        String string17;
        String str2;
        String string18;
        EdmRatingType edmRatingType2;
        dagger.a aVar5;
        String str3;
        String string19;
        String string20;
        boolean z6;
        String string21;
        String string22;
        String string23;
        String string24;
        io.reactivex.disposables.a aVar6;
        dagger.a aVar7;
        dagger.a aVar8;
        String stringExtra;
        String string25;
        dagger.a aVar9;
        String string26;
        Fragment fragmentV;
        FragmentActivity activity;
        String string27;
        dagger.a aVar10;
        String string28;
        CallerContext callerContext;
        dagger.a aVar11;
        in.swiggy.android.apputils.deeplink.a aVar12;
        String strA2;
        Bundle extras2;
        AppCompatActivity appCompatActivity2 = this.f57674a;
        appCompatActivity2.getClass();
        w wVarV1 = ((HomeActivity) appCompatActivity2).v1();
        SharedPreferences sharedPreferencesS = s();
        io.reactivex.processors.a aVar13 = this.v;
        if (aVar13 == null) {
            Intrinsics.l("deepLinkProcessor");
            throw null;
        }
        c0 c0Var = this.c1;
        if (c0Var == null) {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
        boolean zF = c0Var.f();
        wVarV1.getClass();
        Bundle extras3 = intent.getExtras();
        if (in.swiggy.android.mvvm.home.viewmodel.y.c(wVarV1) || extras3 == null || !extras3.containsKey("landingActivity")) {
            return;
        }
        g0.f30336i = extras3.getString("landingActivity", "");
        Object obj = extras3.get("notificationType");
        try {
            if (!Intrinsics.e(obj, "NPS")) {
                if (Intrinsics.e(obj, "NI")) {
                    String string29 = obj.toString();
                    String strValueOf = String.valueOf(extras3.get("orderJobId"));
                    String strValueOf2 = String.valueOf(extras3.get("triggerId"));
                    Object obj2 = wVarV1.a5().get();
                    obj2.getClass();
                    com.google.android.play.core.splitinstall.l.T((in.swiggy.android.analytics.interfaces.a) obj2, string29, strValueOf, strValueOf2);
                }
                string = extras3.getString("metaInfo");
                if (TextUtils.isEmpty(string)) {
                    jLongValue = 0;
                } else {
                    Long lValueOf = Long.valueOf(new JSONObject(string).optString("campaignId", "0"));
                    lValueOf.getClass();
                    jLongValue = lValueOf.longValue();
                }
                if (jLongValue != 0) {
                    wVarV1.V5(jLongValue);
                }
                if (jLongValue != 0) {
                    wVarV1.V5(jLongValue);
                }
                string2 = extras3.getString("landingActivity", "");
                if (string2 != null) {
                    iHashCode = string2.hashCode();
                    appCompatActivity = this.f57674a;
                    switch (iHashCode) {
                        case -2119691832:
                            z = false;
                            if (!string2.equals("swiggyMoneyV2")) {
                                return;
                            }
                            j0(extras3.getString(PaymentConstants.URL));
                            if (intent.getBooleanExtra("fromCashback", z)) {
                                e(131);
                                return;
                            }
                            return;
                        case -2076650431:
                            if (string2.equals("timeline")) {
                                string3 = extras3.getString("orderJobId");
                                if (string3 == null) {
                                    string3 = extras3.getString("orderId");
                                    if (string3 != null || string3.length() <= 0) {
                                        string3 = null;
                                    }
                                } else {
                                    if (string3.length() <= 0) {
                                        string3 = null;
                                    }
                                    if (string3 == null) {
                                        string3 = extras3.getString("orderId");
                                        if (string3 != null) {
                                            string3 = null;
                                        } else {
                                            string3 = null;
                                        }
                                    }
                                }
                                String string30 = extras3.getString("orderJobType");
                                string4 = extras3.getString("returnId");
                                if (string4 != null || (string5 = StringsKt.u0(string4).toString()) == null || string5.length() <= 0) {
                                    str = null;
                                } else {
                                    str = string5;
                                }
                                if (com.bumptech.glide.d.e0(string3) || !com.bumptech.glide.d.e0(string30)) {
                                    return;
                                }
                                if (kotlin.text.x.q(string30, "Instamax", true)) {
                                    U(string3);
                                    return;
                                } else if (kotlin.text.x.q(string30, "Insanelygood", true)) {
                                    T(string3);
                                    return;
                                } else {
                                    O(string3, string30, str);
                                    return;
                                }
                            }
                            return;
                        case -1854767153:
                            if (!string2.equals("support") && ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                string6 = extras3.getString("orderId");
                                if (com.bumptech.glide.d.e0(extras3.getString("conversationId"))) {
                                    com.facebook.appevents.cloudbridge.c.K(this, extras3);
                                    return;
                                } else if (com.bumptech.glide.d.e0(string6)) {
                                    S(string6);
                                    return;
                                } else {
                                    Q();
                                    return;
                                }
                            }
                            return;
                        case -1741312354:
                            if (!string2.equals("collection")) {
                                return;
                            }
                            String string31 = extras3.getString(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME);
                            string25 = extras3.getString("collection_id");
                            String string32 = extras3.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
                            String string33 = extras3.getString("launchReferrer");
                            if (string25 != null || string25.length() == 0) {
                                return;
                            }
                            if (string32 != null && string32.length() != 0) {
                                L(string25, string32, string33);
                                return;
                            }
                            Bundle extras4 = intent.getExtras();
                            String string34 = extras4 != null ? extras4.getString("collection_deeplink") : null;
                            if (string34 != null) {
                                P(string34);
                                return;
                            } else {
                                M(string25, string31, string33, false, Intrinsics.e(string2, "collectionV2"));
                                return;
                            }
                        case -1596502430:
                            if (string2.equals("print-config")) {
                                e0(extras3);
                                return;
                            }
                            return;
                        case -1540508505:
                            if (string2.equals("swiggy-money")) {
                                if (extras3.containsKey("pushType") && kotlin.text.x.q(extras3.getString("pushType", ""), "WalletCreateSuccess", true)) {
                                    ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).m();
                                }
                                j0(null);
                                if (intent.getBooleanExtra("fromCashback", false)) {
                                    e(131);
                                    return;
                                }
                                return;
                            }
                            return;
                        case -1309148525:
                            if (string2.equals("explore")) {
                                wVarV1.K4();
                                ((in.swiggy.android.repositories.saveablecontexts.d) wVarV1.Y4().get()).k(in.swiggy.android.analytics.gtm.b.a(extras3));
                                in.swiggy.android.foodcartcommons.services.c.B(this, extras3);
                                return;
                            }
                            return;
                        case -1285945623:
                            z = false;
                            if (string2.equals("swiggyMoneyKyc")) {
                                j0(extras3.getString(PaymentConstants.URL));
                                if (intent.getBooleanExtra("fromCashback", z)) {
                                    e(131);
                                    return;
                                }
                                return;
                            }
                            return;
                        case -1274492040:
                            if (string2.equals("filter")) {
                                q0(null, "swiggy://restaurantList");
                                return;
                            }
                            return;
                        case -1019793001:
                            if (string2.equals("offers")) {
                                c0();
                                return;
                            }
                            return;
                        case -938102371:
                            if (string2.equals("rating")) {
                                edmRatingType = EdmRatingType.delivery;
                                if (!edmRatingType.toString().equals(extras3.getString("rating_type"))) {
                                    edmRatingType = EdmRatingType.restaurant;
                                }
                                string7 = extras3.getString("order_id");
                                String string35 = extras3.getString(EntityTileTextContainer.TITLE);
                                i2 = extras3.getInt("ratingValue", 0);
                                deliveryRatingClickEventNavArgs = new DeliveryRatingClickEventNavArgs("pn", string35, string7);
                                if (TextUtils.isEmpty(string7)) {
                                    return;
                                }
                                f0(edmRatingType, string7, i2, deliveryRatingClickEventNavArgs);
                                e(131);
                                return;
                            }
                            return;
                        case -895559223:
                            if (!string2.equals("delivery-instruction-edit-address") && ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                string8 = extras3.getString("address", "");
                                string9 = extras3.getString("source", "");
                                string8.getClass();
                                if (string8.length() > 0) {
                                    AddressFormConfiguration addressFormConfiguration = new AddressFormConfiguration(false, false, true, false, true, false, false, false, false, false, false, false, false, in.swiggy.android.commonapp.e.add_address_color_disabled, 5896, null);
                                    string9.getClass();
                                    C0(string8, addressFormConfiguration, string9);
                                    return;
                                }
                                return;
                            }
                            return;
                        case -892066894:
                            if (string2.equals("stores")) {
                                N(intent);
                                return;
                            }
                            return;
                        case -858742088:
                            if (string2.equals("file_storage")) {
                                n();
                                appCompatActivity.getClass();
                                int i3 = FileStorageListingActivity.D;
                                s.z(appCompatActivity);
                                return;
                            }
                            return;
                        case -605959079:
                            if (string2.equals("contextualSearch")) {
                                n();
                                appCompatActivity.getClass();
                                Intent intent2 = new Intent(appCompatActivity, (Class<?>) SuggesterActivity.class);
                                extras = intent.getExtras();
                                if (extras == null) {
                                    extras = new Bundle();
                                }
                                intent2.putExtras(extras);
                                intent2.setData(intent.getData());
                                appCompatActivity.startActivity(intent2);
                                return;
                            }
                            return;
                        case -604100947:
                            if (string2.equals("menuInfo")) {
                                String string36 = extras3.getString("restId");
                                extras3.getString("menuTab");
                                extras3.getString("launchReferrer", "");
                                a0(string36);
                                return;
                            }
                            return;
                        case -578687638:
                            if (string2.equals("imShoppingList")) {
                                h0(intent);
                                return;
                            }
                            return;
                        case -513725238:
                            if (!string2.equals("paymentModes") && ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                string10 = extras3.getString("triggeredFrom", "");
                                z2 = extras3.getBoolean("from_notification", false);
                                boolean z7 = extras3.getBoolean("openInAppUpi", false);
                                if (z2) {
                                    string10 = "pn-referred";
                                }
                                boolean zO = com.facebook.appevents.j.O(extras3.getString("showBottomSheet"), false);
                                string10.getClass();
                                d0(new in.swiggy.android.feature.payment.a(string10, zO, extras3.getBoolean("closeAfterTxn", false), z7));
                                return;
                            }
                            return;
                        case -358586897:
                            if (!string2.equals("externalWidget") && in.swiggy.android.network.interceptors.v.t(sharedPreferencesS, "android_page_load_external_widget_popup_enabled", "true")) {
                                com.facebook.appevents.cloudbridge.c.I(intent, this);
                                return;
                            }
                            return;
                        case -309425751:
                            if (string2.equals("profile")) {
                                string11 = extras3.getString("swiggy_money_weburl");
                                if (string11 == null && string11.length() != 0) {
                                    j0(string11);
                                    return;
                                }
                                n();
                                appCompatActivity2.getClass();
                                int i4 = AccountContainerActivity.C;
                                in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity2);
                                return;
                            }
                            return;
                        case -149148587:
                            if (!string2.equals("webviewV2")) {
                                return;
                            }
                            k0(intent);
                            return;
                        case -37975685:
                            if (string2.equals("restaurantList")) {
                                q0(null, "swiggy://restaurantList");
                                return;
                            }
                            return;
                        case 110760:
                            if (!string2.equals("pay")) {
                                return;
                            }
                            g0(intent, string2);
                            return;
                        case 3046176:
                            if (string2.equals("cart")) {
                                K(intent);
                                return;
                            }
                            return;
                        case 3053931:
                            if (string2.equals(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)) {
                                Z(intent);
                                return;
                            }
                            return;
                        case 3079350:
                            if (!string2.equals("decx") && ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                b0(extras3.getString("conversationType"), extras3.getString("conversationId"));
                                return;
                            }
                            return;
                        case 3208415:
                            if (string2.equals("home")) {
                                q0(null, wVarV1.w4().c());
                                return;
                            }
                            return;
                        case 3337239:
                            if (!string2.equals("lynx")) {
                                return;
                            }
                            k0(intent);
                            return;
                        case 3347807:
                            if (!string2.equals("menu")) {
                                return;
                            }
                            if (!extras3.containsKey("restId") || extras3.containsKey("uuid")) {
                                W(extras3.getString("restId"), extras3.getString("uuid"), extras3.getBoolean("isSld"), extras3.getString("launchReferrer", str2), extras3.getString("source", null), extras3.getString("group_cart_id", null), extras3.getString("host_name", null), p0.e(x.I0(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(extras3.getBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED))), x.I0("restaurant_meta_data", Boolean.valueOf(extras3.getBoolean("restaurant_meta_data")))));
                                return;
                            }
                            if (extras3.containsKey(CollectionLinkProcessor.QUERY_PARAM_REST_ID)) {
                                W(extras3.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID), extras3.getString("uuid"), extras3.getBoolean("isSld"), extras3.getString("launchReferrer", ""), extras3.getString("source", null), extras3.getString("group_cart_id", null), extras3.getString("host_name", null), p0.e(x.I0(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(extras3.getBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED))), x.I0("restaurant_meta_data", Boolean.valueOf(extras3.getBoolean("restaurant_meta_data")))));
                                return;
                            } else if (extras3.containsKey("restSlug")) {
                                X(p0.e(x.I0(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(extras3.getBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED))), x.I0("restaurant_meta_data", Boolean.valueOf(extras3.getBoolean("restaurant_meta_data")))), extras3.getString("restSlug"), extras3.getString("launchReferrer", str2));
                                return;
                            } else {
                                if (extras3.containsKey(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID)) {
                                    W(extras3.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID), null, extras3.getBoolean("isSld"), extras3.getString("launchReferrer", str2), extras3.getString("source", null), extras3.getString("group_cart_id", null), extras3.getString("host_name", null), p0.e(x.I0(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(extras3.getBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED))), x.I0("restaurant_meta_data", Boolean.valueOf(extras3.getBoolean("restaurant_meta_data")))));
                                    return;
                                }
                                return;
                            }
                        case 29066289:
                            if (string2.equals("instamart")) {
                                dataString = intent.getDataString();
                                if (dataString == null) {
                                    dataString = "";
                                }
                                if (wVarV1.w4().g()) {
                                    aVar = wVarV1.J;
                                    if (aVar != null) {
                                        Intrinsics.l("dashWebLinkProcessorUtils");
                                        throw null;
                                    }
                                    ((in.swiggy.android.apputils.bottombar.c) aVar.get()).getClass();
                                    strD = in.swiggy.android.apputils.bottombar.c.d(dataString);
                                    if (strD != null && kotlin.text.x.p(strD, "instamart", false) && ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) wVarV1.h5().get())).w()) {
                                        q0(null, dataString);
                                        return;
                                    }
                                }
                                k0(intent);
                                return;
                            }
                            return;
                        case 95346201:
                            if (string2.equals("daily")) {
                                string12 = extras3.getString("path", "");
                                if (TextUtils.isEmpty(string12)) {
                                    return;
                                }
                                l0(string12, "", "", false, null);
                                return;
                            }
                            return;
                        case 98240620:
                            if (string2.equals("genie")) {
                                dVarW4 = wVarV1.w4();
                                it = dVarW4.b().iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        in.swiggy.android.apputils.bottombar.c cVar = (in.swiggy.android.apputils.bottombar.c) dVarW4.f30293c.get();
                                        link = ((BottomBarInfo) next).getCta().getLink();
                                        cVar.getClass();
                                    } else {
                                        next = null;
                                    }
                                    if (next != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        k0(intent);
                                        return;
                                    } else {
                                        String dataString2 = intent.getDataString();
                                        q0(null, dataString2 != null ? dataString2 : "");
                                        return;
                                    }
                                } while (!in.swiggy.android.apputils.bottombar.c.a(link));
                                if (next != null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (!z3) {
                                    k0(intent);
                                    return;
                                } else {
                                    String dataString3 = intent.getDataString();
                                    q0(null, dataString3 != null ? dataString3 : "");
                                    return;
                                }
                            }
                            return;
                        case 106006350:
                            if (string2.equals("order")) {
                                n();
                                appCompatActivity2.getClass();
                                int i5 = AccountContainerActivity.C;
                                in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity2);
                                return;
                            }
                            return;
                        case 109801339:
                            if (string2.equals("super")) {
                                i0(Boolean.valueOf(extras3.getBoolean("deeplink-make-payment-superv2")));
                                return;
                            }
                            return;
                        case 110621003:
                            if (string2.equals("track")) {
                                String string37 = extras3.getString("ordKey");
                                int i6 = TrackOrderActivity.N;
                                in.swiggy.android.mxn.feature.floatingwidget.view.a.l(appCompatActivity2, string37);
                                return;
                            }
                            return;
                        case 156303701:
                            if (string2.equals("toing_referral")) {
                                aVar2 = (in.swiggy.android.apputils.deeplink.a) aVar13.s();
                                if (aVar2 != null) {
                                    strA = aVar2.a();
                                } else {
                                    strA = null;
                                }
                                if (strA != null || strA.length() == 0) {
                                    return;
                                }
                                Uri uri = Uri.parse(strA);
                                String queryParameter = uri.getQueryParameter("referral_code");
                                String queryParameter2 = uri.getQueryParameter(FirebaseAnalytics.Param.CAMPAIGN_ID);
                                if (queryParameter == null || queryParameter.length() == 0 || queryParameter2 == null || queryParameter2.length() == 0) {
                                    return;
                                }
                                in.swiggy.android.feature.fingerprint.e.p0(queryParameter2);
                                in.swiggy.android.feature.fingerprint.e.r0(queryParameter);
                                if (((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                    return;
                                }
                                V(null);
                                return;
                            }
                            return;
                        case 162408524:
                            if (string2.equals("track-order")) {
                                z4 = extras3.getBoolean("track_order_status_pn");
                                String string38 = extras3.getString(EntityTileTextContainer.TITLE);
                                if (z4 || string38 == null || StringsKt.T(string38)) {
                                    trackOrderStatusPnData = null;
                                } else {
                                    trackOrderStatusPnData = new TrackOrderStatusPnData(z4, string38);
                                }
                                string13 = extras3.getString("toolTipData");
                                if (string13 == null) {
                                    try {
                                        if (string13.length() == 0) {
                                            trackFTUEToolTipData = null;
                                        } else {
                                            r rVar = in.swiggy.android.commons.utils.t.f32023a;
                                            trackFTUEToolTipData = (TrackFTUEToolTipData) rVar.b(string13, b0.c(rVar.b, kotlin.jvm.internal.q.a(TrackFTUEToolTipData.class)));
                                        }
                                    } catch (Exception e2) {
                                        in.swiggy.android.commons.utils.w.l("HomeDeepLinkHandler", e2);
                                    }
                                } else {
                                    trackFTUEToolTipData = null;
                                }
                                if (intent.getBooleanExtra("fromAutoPay", false)) {
                                    wVarV1.T5("click-autopay-track-pn");
                                    e(131);
                                }
                                t.p0(this, extras3.getString("order_id"), trackOrderStatusPnData, trackFTUEToolTipData);
                                return;
                            }
                            return;
                        case 245483506:
                            if (!string2.equals("buydeal")) {
                                return;
                            }
                            g0(intent, string2);
                            return;
                        case 469026300:
                            if (string2.equals("refundHistory")) {
                                aVar3 = this.G;
                                if (aVar3 != null) {
                                    ((in.swiggy.android.apputils.e) aVar3.get()).a(appCompatActivity2, "swiggy://refundHistory");
                                    return;
                                } else {
                                    Intrinsics.l("deepLinkUrlUtils");
                                    throw null;
                                }
                            }
                            return;
                        case 494879200:
                            if (string2.equals("edit-address-form") || (iacPnPayload = (IacPnPayload) extras3.getParcelable("iac_address_edit_payload")) == null) {
                                return;
                            }
                            aVar4 = this.x;
                            if (aVar4 != null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            if (((in.swiggy.android.repositories.saveablecontexts.f) aVar4).T()) {
                                n();
                                Object obj3 = l().get();
                                obj3.getClass();
                                appCompatActivity2.getClass();
                                in.swiggy.android.utils.c.m(appCompatActivity2, null, new AddressTwoStepScreen1Configuration(false, true, false, defpackage.w.k("pn-", iacPnPayload.getTriggerName()), null, null, 1008), 146, iacPnPayload.getAddressId(), null, null, null, 194);
                                return;
                            }
                            return;
                        case 506352699:
                            if (string2.equals("print-document")) {
                                n().b0(appCompatActivity2, null);
                                return;
                            }
                            return;
                        case 586052842:
                            if (!string2.equals(CTAData.TYPE_FAVORITES) && ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                M(null, null, extras3.getString("launchReferrer", ""), true, false);
                                return;
                            }
                            return;
                        case 629233382:
                            if (string2.equals("deeplink")) {
                                string14 = extras3.getString("deeplink_url");
                                if (string14 == null) {
                                    string14 = extras3.getString("deeplink");
                                }
                                if (string14 != null || string14.length() == 0) {
                                    return;
                                }
                                P(string14);
                                return;
                            }
                            return;
                        case 888085718:
                            if (string2.equals("restaurants")) {
                                if (extras3.containsKey("restId")) {
                                    break;
                                }
                                W(extras3.getString("restId"), extras3.getString("uuid"), extras3.getBoolean("isSld"), extras3.getString("launchReferrer", str2), extras3.getString("source", null), extras3.getString("group_cart_id", null), extras3.getString("host_name", null), p0.e(x.I0(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(extras3.getBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED))), x.I0("restaurant_meta_data", Boolean.valueOf(extras3.getBoolean("restaurant_meta_data")))));
                                return;
                            }
                            return;
                        case 964223040:
                            if (string2.equals("track_with_id")) {
                                z5 = extras3.getBoolean("track_order_status_pn");
                                String string39 = extras3.getString(EntityTileTextContainer.TITLE);
                                if (z5 || string39 == null || StringsKt.T(string39)) {
                                    trackOrderStatusPnData2 = null;
                                } else {
                                    trackOrderStatusPnData2 = new TrackOrderStatusPnData(z5, string39);
                                }
                                t.p0(this, extras3.getString("ordId"), trackOrderStatusPnData2, null);
                                return;
                            }
                            return;
                        case 983435553:
                            if (string2.equals("rateApp")) {
                                string15 = extras3.getString("rate_title");
                                string16 = extras3.getString("rate_subtitle");
                                string17 = extras3.getString("rate_button_title");
                                String string40 = extras3.getString("rate_skip_title");
                                n();
                                if (string15 == null) {
                                    string15 = "";
                                }
                                if (string16 == null) {
                                    string16 = "";
                                }
                                if (string17 == null) {
                                    string17 = "";
                                }
                                str2 = string40 != null ? string40 : "";
                                appCompatActivity2.getClass();
                                int i7 = RatingActivity.D;
                                s.y(appCompatActivity2, string15, string16, string17, str2);
                                return;
                            }
                            return;
                        case 983597686:
                            if (string2.equals("ratings")) {
                                string18 = extras3.getString("order_id");
                                if (TextUtils.isEmpty(string18)) {
                                    return;
                                }
                                edmRatingType2 = EdmRatingType.delivery;
                                edmRatingType2.getClass();
                                aVar5 = this.D;
                                if (aVar5 != null) {
                                    Intrinsics.l("ratingLauncherUtility");
                                    throw null;
                                }
                                Object obj4 = aVar5.get();
                                obj4.getClass();
                                in.swiggy.android.ratingkit.interfaces.a aVar14 = (in.swiggy.android.ratingkit.interfaces.a) obj4;
                                if (string18 == null) {
                                    str3 = "";
                                } else {
                                    str3 = string18;
                                }
                                ((in.swiggy.android.feature.rating.b) aVar14).b(this.f57674a, str3, edmRatingType2, 0, null);
                                e(131);
                                return;
                            }
                            return;
                        case 1224424441:
                            if (string2.equals(Labels.Android.WEBVIEW)) {
                                string19 = extras3.getString("webview_url", "");
                                if (kotlin.text.x.q(extras3.getString("is_moneta_order", ""), "true", true)) {
                                    string23 = extras3.getString("order_id");
                                    string24 = extras3.getString("status_update_endpoint");
                                    if (!TextUtils.isEmpty(string23) && !TextUtils.isEmpty(string24)) {
                                        aVar6 = wVarV1.V3;
                                        aVar7 = wVarV1.g1;
                                        if (aVar7 != null) {
                                            Intrinsics.l("monetaOrderManager");
                                            throw null;
                                        }
                                        in.swiggy.android.tejas.feature.moneta.a aVar15 = (in.swiggy.android.tejas.feature.moneta.a) aVar7.get();
                                        if (string24 == null) {
                                            string24 = "";
                                        }
                                        io.reactivex.internal.operators.single.d dVarE = aVar15.a(string24, new in.swiggy.android.tejas.feature.moneta.model.a(string23)).e(io.reactivex.schedulers.f.f86927c);
                                        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new com.google.gson.internal.c(new in.swiggy.android.analytics.newrelic.h(10)), io.reactivex.internal.functions.c.f86443e);
                                        dVarE.c(consumerSingleObserver);
                                        aVar6.b(consumerSingleObserver);
                                    }
                                    ((in.swiggy.android.analytics.interfaces.a) wVarV1.a5().get()).d(((in.swiggy.android.analytics.interfaces.a) wVarV1.a5().get()).f(9999, "pn", "click-pn", "pn-moneta", string23));
                                } else if (Intrinsics.e(extras3.get("notificationType"), "NPS")) {
                                    l0(string19, (String) extras3.get("messageId"), (String) extras3.get("orderId"), true, null);
                                    return;
                                }
                                string20 = extras3.getString("is_external", "");
                                boolean z8 = extras3.getBoolean("is_external", false);
                                if (!extras3.getBoolean("is_in_app_browser", false) || com.facebook.appevents.j.O(extras3.getString("is_in_app_browser", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                string21 = extras3.getString("WebviewActivity.loadUrl", "");
                                string22 = extras3.getString("source_screen");
                                if (!TextUtils.isEmpty(string19)) {
                                    if (TextUtils.isEmpty(string21)) {
                                        return;
                                    }
                                    l0(string21, "", "", false, string22);
                                    return;
                                } else if (z6) {
                                    J(string19, true);
                                    return;
                                } else if (!Intrinsics.e(string20, "true") || z8) {
                                    J(string19, false);
                                    return;
                                } else {
                                    l0(string19, "", "", false, null);
                                    return;
                                }
                            }
                            return;
                        case 1225185181:
                            if (string2.equals("in-app-update")) {
                                n();
                                GenericLoadingFragment genericLoadingFragmentV = com.facebook.appevents.codeless.i.v();
                                q1 q1VarBeginTransaction = appCompatActivity2.getSupportFragmentManager().beginTransaction();
                                q1VarBeginTransaction.g(in.swiggy.android.commonapp.h.content, genericLoadingFragmentV, null, 1);
                                ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
                                this.V1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity2), null, null, new HomeActivityUIComponentService$showInAppUpdateGoogleView$1(this, genericLoadingFragmentV, null), 3);
                                ((in.swiggy.android.apputils.appUpdate.e) u().get()).b();
                                return;
                            }
                            return;
                        case 1349252257:
                            if (string2.equals("imNativePDP")) {
                                String string41 = extras3.getString("deeplink_uri");
                                str2 = (string41 == null || (string41 = intent.getDataString()) != null) ? string41 : "";
                                if (str2.length() > 0) {
                                    P(str2);
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1382682413:
                            if (!string2.equals("payments") && ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                aVar8 = this.o;
                                if (aVar8 != null) {
                                    ((in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar8.get())).g(appCompatActivity2);
                                    return;
                                } else {
                                    Intrinsics.l("paymentCartObjectService");
                                    throw null;
                                }
                            }
                            return;
                        case 1434631203:
                            if (!string2.equals("settings") && ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                n();
                                int i8 = SettingsActivity.G;
                                androidx.camera.core.c.y(appCompatActivity2);
                                return;
                            }
                            return;
                        case 1570377869:
                            if (string2.equals("discovery_collection") || (stringExtra = intent.getStringExtra("deeplink")) == null || stringExtra.length() == 0) {
                                return;
                            }
                            P(stringExtra);
                            return;
                        case 1636075962:
                            if (string2.equals("collectionV2")) {
                                String string310 = extras3.getString(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME);
                                string25 = extras3.getString("collection_id");
                                String string311 = extras3.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
                                String string312 = extras3.getString("launchReferrer");
                                if (string25 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        case 1671642405:
                            if (!string2.equals(CTAData.TYPE_HIDDEN) && ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                c1 c1VarN = n();
                                appCompatActivity2.getClass();
                                aVar9 = (dagger.a) c1VarN.f7786j;
                                if (aVar9 != null) {
                                    Intrinsics.l("collectionLaunchService");
                                    throw null;
                                }
                                ((m0) aVar9.get()).getClass();
                                m0.a(appCompatActivity2);
                                return;
                            }
                            return;
                        case 1737737550:
                            if (string2.equals("fusion-landing")) {
                                String string42 = extras3.getString("show_location", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                                String string43 = extras3.getString("header_title", "");
                                String string44 = extras3.getString("collection_id", "");
                                string26 = extras3.getString("id", "");
                                String string45 = extras3.getString("launchReferrer", "");
                                if (string26 != null || StringsKt.T(string26)) {
                                    return;
                                }
                                if (zF) {
                                    M(string26, string44, string45, false, true);
                                    return;
                                }
                                n();
                                if (string42 == null) {
                                    string42 = "";
                                }
                                String str4 = string43 == null ? "" : string43;
                                String str5 = string45 == null ? "" : string45;
                                String str6 = string44 == null ? "" : string44;
                                appCompatActivity2.getClass();
                                int i9 = LandingCollectionListingActivity.F;
                                in.swiggy.android.utils.toolargetool.d.t(appCompatActivity2, string42, str4, str5, str6, string26);
                                return;
                            }
                            return;
                        case 1768899832:
                            if (string2.equals("referrerLanding")) {
                                if (((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                    int i10 = LoginActivity.I;
                                    fragmentV = v();
                                    if (fragmentV != null) {
                                        activity = fragmentV.getActivity();
                                    } else {
                                        activity = null;
                                    }
                                    in.swiggy.android.mxn_common.helpers.b.d(activity, "deeplink", false);
                                    return;
                                }
                                string27 = extras3.getString("launchReferrer", "");
                                string27.getClass();
                                c1 c1VarN2 = n();
                                appCompatActivity2.getClass();
                                aVar10 = (dagger.a) c1VarN2.f7787k;
                                if (aVar10 != null) {
                                    Intrinsics.l("differentialAppExperienceProvider");
                                    throw null;
                                }
                                ((in.swiggy.android.differentialapps.b) aVar10.get()).getClass();
                                int i11 = ReferralActivity.I;
                                in.swiggy.android.notificationkit.processors.b.w(appCompatActivity2, string27);
                                return;
                            }
                            return;
                        case 1831619725:
                            if (string2.equals("web-payment")) {
                                wVarV1.T5("click-autopay-payment-pn");
                                e(131);
                                if (((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                    Context applicationContext = appCompatActivity2.getApplicationContext();
                                    applicationContext.getClass();
                                    init(applicationContext);
                                    string28 = extras3.getString("order_id");
                                    if (string28 != null || string28.length() == 0 || appCompatActivity2 == null) {
                                        return;
                                    }
                                    LynxData lynxDataA = in.swiggy.android.track.payOnDelivery.a.a(s(), string28, 307, "", false);
                                    int requestCode = lynxDataA.getRequestCode();
                                    Intent intent3 = new Intent(appCompatActivity2, (Class<?>) LynxActivity.class);
                                    intent3.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxDataA, false, null, null, null, null, null, 126).b());
                                    if (requestCode == -9) {
                                        appCompatActivity2.startActivity(intent3, null);
                                        return;
                                    } else {
                                        appCompatActivity2.startActivityForResult(intent3, requestCode, null);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        case 1946608069:
                            if (string2.equals("super-landing")) {
                                c1 c1VarN3 = n();
                                in.swiggy.android.apputils.web.a aVar16 = CallerContext.Companion;
                                String str7 = ((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).f50659f;
                                appCompatActivity2.getClass();
                                int i12 = WebviewActivity.L;
                                callerContext = CallerContext.SUPER_LANDING;
                                aVar11 = (dagger.a) c1VarN3.f7785i;
                                if (aVar11 != null) {
                                    _COROUTINE.a.t(appCompatActivity2, callerContext, ((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) aVar11.get())).f50659f);
                                    return;
                                } else {
                                    Intrinsics.l("webConstants");
                                    throw null;
                                }
                            }
                            return;
                        case 1963382620:
                            if (string2.equals("new_referral")) {
                                aVar12 = (in.swiggy.android.apputils.deeplink.a) aVar13.s();
                                if (aVar12 != null) {
                                    strA2 = aVar12.a();
                                } else {
                                    strA2 = null;
                                }
                                if (strA2 != null || strA2.length() <= 0) {
                                    return;
                                }
                                Uri uri2 = Uri.parse(strA2);
                                String queryParameter3 = uri2.getQueryParameter("referral_code");
                                String queryParameter4 = uri2.getQueryParameter(FirebaseAnalytics.Param.CAMPAIGN_ID);
                                if (queryParameter3 == null || queryParameter3.length() == 0 || queryParameter4 == null || queryParameter4.length() == 0) {
                                    return;
                                }
                                if (!((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                                    V(null);
                                    return;
                                }
                                n();
                                appCompatActivity2.getClass();
                                int i13 = LoginActivityV2.O;
                                Intent intent4 = new Intent(appCompatActivity2, (Class<?>) LoginActivityV2.class);
                                intent4.addFlags(Streams.DEFAULT_BUFFER_SIZE);
                                intent4.putExtra("referral_code", queryParameter3);
                                intent4.putExtra(FirebaseAnalytics.Param.CAMPAIGN_ID, queryParameter4);
                                appCompatActivity2.startActivity(intent4);
                                return;
                            }
                            return;
                        case 2005271354:
                            if (string2.equals("bookings")) {
                                n();
                                Intent intent5 = new Intent(appCompatActivity2, (Class<?>) BookingCardListActivity.class);
                                extras2 = intent.getExtras();
                                if (extras2 == null) {
                                    extras2 = new Bundle();
                                }
                                intent5.putExtras(extras2);
                                intent5.setData(intent.getData());
                                appCompatActivity2.startActivity(intent5);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
            }
            ((in.swiggy.android.analytics.interfaces.a) wVarV1.a5().get()).d(((in.swiggy.android.analytics.interfaces.a) wVarV1.a5().get()).q("nps", "click-nps-notification-clicked", extras3.getString("messageId"), extras3.getString("orderId"), "-"));
            if (TextUtils.isEmpty(string)) {
                Long lValueOf2 = Long.valueOf(new JSONObject(string).optString("campaignId", "0"));
                lValueOf2.getClass();
                jLongValue = lValueOf2.longValue();
            } else {
                jLongValue = 0;
            }
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("HomeDeepLinkHandler", e3);
        }
        string = extras3.getString("metaInfo");
        if (jLongValue != 0) {
            wVarV1.V5(jLongValue);
        }
        if (jLongValue != 0) {
            wVarV1.V5(jLongValue);
        }
        string2 = extras3.getString("landingActivity", "");
        if (string2 != null) {
            iHashCode = string2.hashCode();
            appCompatActivity = this.f57674a;
            switch (iHashCode) {
                case -2119691832:
                    z = false;
                    if (!string2.equals("swiggyMoneyV2")) {
                        return;
                    }
                    j0(extras3.getString(PaymentConstants.URL));
                    if (intent.getBooleanExtra("fromCashback", z)) {
                        e(131);
                        return;
                    }
                    return;
                case -2076650431:
                    if (string2.equals("timeline")) {
                        return;
                    }
                    string3 = extras3.getString("orderJobId");
                    if (string3 == null) {
                        string3 = extras3.getString("orderId");
                        if (string3 != null) {
                            string3 = null;
                        } else {
                            string3 = null;
                        }
                    } else {
                        if (string3.length() <= 0) {
                            string3 = null;
                        }
                        if (string3 == null) {
                            string3 = extras3.getString("orderId");
                            if (string3 != null) {
                                string3 = null;
                            } else {
                                string3 = null;
                            }
                        }
                    }
                    String string313 = extras3.getString("orderJobType");
                    string4 = extras3.getString("returnId");
                    if (string4 != null) {
                        str = null;
                    } else {
                        str = null;
                    }
                    if (com.bumptech.glide.d.e0(string3)) {
                        return;
                    } else {
                        return;
                    }
                case -1854767153:
                    if (string2.equals("support")) {
                        return;
                    }
                    string6 = extras3.getString("orderId");
                    if (com.bumptech.glide.d.e0(extras3.getString("conversationId"))) {
                        com.facebook.appevents.cloudbridge.c.K(this, extras3);
                        return;
                    } else if (com.bumptech.glide.d.e0(string6)) {
                        S(string6);
                        return;
                    } else {
                        Q();
                        return;
                    }
                case -1741312354:
                    if (!string2.equals("collection")) {
                        return;
                    }
                    String string314 = extras3.getString(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME);
                    string25 = extras3.getString("collection_id");
                    String string315 = extras3.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
                    String string316 = extras3.getString("launchReferrer");
                    if (string25 != null) {
                        return;
                    } else {
                        return;
                    }
                case -1596502430:
                    if (string2.equals("print-config")) {
                        return;
                    }
                    e0(extras3);
                    return;
                case -1540508505:
                    if (string2.equals("swiggy-money")) {
                        return;
                    }
                    if (extras3.containsKey("pushType")) {
                        ((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).m();
                    }
                    j0(null);
                    if (intent.getBooleanExtra("fromCashback", false)) {
                        e(131);
                        return;
                    }
                    return;
                case -1309148525:
                    if (string2.equals("explore")) {
                        return;
                    }
                    wVarV1.K4();
                    ((in.swiggy.android.repositories.saveablecontexts.d) wVarV1.Y4().get()).k(in.swiggy.android.analytics.gtm.b.a(extras3));
                    in.swiggy.android.foodcartcommons.services.c.B(this, extras3);
                    return;
                case -1285945623:
                    z = false;
                    if (string2.equals("swiggyMoneyKyc")) {
                        return;
                    }
                    j0(extras3.getString(PaymentConstants.URL));
                    if (intent.getBooleanExtra("fromCashback", z)) {
                        e(131);
                        return;
                    }
                    return;
                case -1274492040:
                    if (string2.equals("filter")) {
                        return;
                    }
                    q0(null, "swiggy://restaurantList");
                    return;
                case -1019793001:
                    if (string2.equals("offers")) {
                        return;
                    }
                    c0();
                    return;
                case -938102371:
                    if (string2.equals("rating")) {
                        return;
                    }
                    edmRatingType = EdmRatingType.delivery;
                    if (!edmRatingType.toString().equals(extras3.getString("rating_type"))) {
                        edmRatingType = EdmRatingType.restaurant;
                    }
                    string7 = extras3.getString("order_id");
                    String string317 = extras3.getString(EntityTileTextContainer.TITLE);
                    i2 = extras3.getInt("ratingValue", 0);
                    deliveryRatingClickEventNavArgs = new DeliveryRatingClickEventNavArgs("pn", string317, string7);
                    if (TextUtils.isEmpty(string7)) {
                        f0(edmRatingType, string7, i2, deliveryRatingClickEventNavArgs);
                        e(131);
                        return;
                    }
                    return;
                case -895559223:
                    if (string2.equals("delivery-instruction-edit-address")) {
                        return;
                    }
                    string8 = extras3.getString("address", "");
                    string9 = extras3.getString("source", "");
                    string8.getClass();
                    if (string8.length() > 0) {
                        AddressFormConfiguration addressFormConfiguration2 = new AddressFormConfiguration(false, false, true, false, true, false, false, false, false, false, false, false, false, in.swiggy.android.commonapp.e.add_address_color_disabled, 5896, null);
                        string9.getClass();
                        C0(string8, addressFormConfiguration2, string9);
                        return;
                    }
                    return;
                case -892066894:
                    if (string2.equals("stores")) {
                        return;
                    }
                    N(intent);
                    return;
                case -858742088:
                    if (string2.equals("file_storage")) {
                        return;
                    }
                    n();
                    appCompatActivity.getClass();
                    int i14 = FileStorageListingActivity.D;
                    s.z(appCompatActivity);
                    return;
                case -605959079:
                    if (string2.equals("contextualSearch")) {
                        return;
                    }
                    n();
                    appCompatActivity.getClass();
                    Intent intent6 = new Intent(appCompatActivity, (Class<?>) SuggesterActivity.class);
                    extras = intent.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    intent6.putExtras(extras);
                    intent6.setData(intent.getData());
                    appCompatActivity.startActivity(intent6);
                    return;
                case -604100947:
                    if (string2.equals("menuInfo")) {
                        return;
                    }
                    String string318 = extras3.getString("restId");
                    extras3.getString("menuTab");
                    extras3.getString("launchReferrer", "");
                    a0(string318);
                    return;
                case -578687638:
                    if (string2.equals("imShoppingList")) {
                        return;
                    }
                    h0(intent);
                    return;
                case -513725238:
                    if (string2.equals("paymentModes")) {
                        return;
                    }
                    string10 = extras3.getString("triggeredFrom", "");
                    z2 = extras3.getBoolean("from_notification", false);
                    boolean z9 = extras3.getBoolean("openInAppUpi", false);
                    if (z2) {
                        string10 = "pn-referred";
                    }
                    boolean zO2 = com.facebook.appevents.j.O(extras3.getString("showBottomSheet"), false);
                    string10.getClass();
                    d0(new in.swiggy.android.feature.payment.a(string10, zO2, extras3.getBoolean("closeAfterTxn", false), z9));
                    return;
                case -358586897:
                    if (string2.equals("externalWidget")) {
                        return;
                    }
                    com.facebook.appevents.cloudbridge.c.I(intent, this);
                    return;
                case -309425751:
                    if (string2.equals("profile")) {
                        return;
                    }
                    string11 = extras3.getString("swiggy_money_weburl");
                    if (string11 == null) {
                        break;
                    }
                    n();
                    appCompatActivity2.getClass();
                    int i15 = AccountContainerActivity.C;
                    in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity2);
                    return;
                case -149148587:
                    if (!string2.equals("webviewV2")) {
                        return;
                    }
                    k0(intent);
                    return;
                case -37975685:
                    if (string2.equals("restaurantList")) {
                        return;
                    }
                    q0(null, "swiggy://restaurantList");
                    return;
                case 110760:
                    if (!string2.equals("pay")) {
                        return;
                    }
                    g0(intent, string2);
                    return;
                case 3046176:
                    if (string2.equals("cart")) {
                        return;
                    }
                    K(intent);
                    return;
                case 3053931:
                    if (string2.equals(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)) {
                        return;
                    }
                    Z(intent);
                    return;
                case 3079350:
                    if (string2.equals("decx")) {
                        return;
                    }
                    b0(extras3.getString("conversationType"), extras3.getString("conversationId"));
                    return;
                case 3208415:
                    if (string2.equals("home")) {
                        return;
                    }
                    q0(null, wVarV1.w4().c());
                    return;
                case 3337239:
                    if (!string2.equals("lynx")) {
                        return;
                    }
                    k0(intent);
                    return;
                case 3347807:
                    if (!string2.equals("menu")) {
                        return;
                    }
                    if (extras3.containsKey("restId")) {
                        break;
                    }
                    W(extras3.getString("restId"), extras3.getString("uuid"), extras3.getBoolean("isSld"), extras3.getString("launchReferrer", str2), extras3.getString("source", null), extras3.getString("group_cart_id", null), extras3.getString("host_name", null), p0.e(x.I0(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(extras3.getBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED))), x.I0("restaurant_meta_data", Boolean.valueOf(extras3.getBoolean("restaurant_meta_data")))));
                    return;
                case 29066289:
                    if (string2.equals("instamart")) {
                        return;
                    }
                    dataString = intent.getDataString();
                    if (dataString == null) {
                        dataString = "";
                    }
                    if (wVarV1.w4().g()) {
                        aVar = wVarV1.J;
                        if (aVar != null) {
                            Intrinsics.l("dashWebLinkProcessorUtils");
                            throw null;
                        }
                        ((in.swiggy.android.apputils.bottombar.c) aVar.get()).getClass();
                        strD = in.swiggy.android.apputils.bottombar.c.d(dataString);
                        if (strD != null) {
                            q0(null, dataString);
                            return;
                        }
                    }
                    k0(intent);
                    return;
                case 95346201:
                    if (string2.equals("daily")) {
                        return;
                    }
                    string12 = extras3.getString("path", "");
                    if (TextUtils.isEmpty(string12)) {
                        l0(string12, "", "", false, null);
                        return;
                    }
                    return;
                case 98240620:
                    if (string2.equals("genie")) {
                        return;
                    }
                    dVarW4 = wVarV1.w4();
                    it = dVarW4.b().iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                            in.swiggy.android.apputils.bottombar.c cVar2 = (in.swiggy.android.apputils.bottombar.c) dVarW4.f30293c.get();
                            link = ((BottomBarInfo) next).getCta().getLink();
                            cVar2.getClass();
                        } else {
                            next = null;
                        }
                        if (next != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            k0(intent);
                            return;
                        } else {
                            String dataString4 = intent.getDataString();
                            q0(null, dataString4 != null ? dataString4 : "");
                            return;
                        }
                    } while (!in.swiggy.android.apputils.bottombar.c.a(link));
                    if (next != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        k0(intent);
                        return;
                    } else {
                        String dataString5 = intent.getDataString();
                        q0(null, dataString5 != null ? dataString5 : "");
                        return;
                    }
                case 106006350:
                    if (string2.equals("order")) {
                        return;
                    }
                    n();
                    appCompatActivity2.getClass();
                    int i16 = AccountContainerActivity.C;
                    in.swiggy.android.widget.instamart.grid.di.a.q(appCompatActivity2);
                    return;
                case 109801339:
                    if (string2.equals("super")) {
                        return;
                    }
                    i0(Boolean.valueOf(extras3.getBoolean("deeplink-make-payment-superv2")));
                    return;
                case 110621003:
                    if (string2.equals("track")) {
                        return;
                    }
                    String string319 = extras3.getString("ordKey");
                    int i17 = TrackOrderActivity.N;
                    in.swiggy.android.mxn.feature.floatingwidget.view.a.l(appCompatActivity2, string319);
                    return;
                case 156303701:
                    if (string2.equals("toing_referral")) {
                        return;
                    }
                    aVar2 = (in.swiggy.android.apputils.deeplink.a) aVar13.s();
                    if (aVar2 != null) {
                        strA = aVar2.a();
                    } else {
                        strA = null;
                    }
                    if (strA != null) {
                        return;
                    } else {
                        return;
                    }
                case 162408524:
                    if (string2.equals("track-order")) {
                        return;
                    }
                    z4 = extras3.getBoolean("track_order_status_pn");
                    String string320 = extras3.getString(EntityTileTextContainer.TITLE);
                    if (z4) {
                        trackOrderStatusPnData = null;
                    } else {
                        trackOrderStatusPnData = null;
                    }
                    string13 = extras3.getString("toolTipData");
                    if (string13 == null) {
                        trackFTUEToolTipData = null;
                    } else if (string13.length() == 0) {
                        trackFTUEToolTipData = null;
                    } else {
                        r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                        trackFTUEToolTipData = (TrackFTUEToolTipData) rVar2.b(string13, b0.c(rVar2.b, kotlin.jvm.internal.q.a(TrackFTUEToolTipData.class)));
                    }
                    if (intent.getBooleanExtra("fromAutoPay", false)) {
                        wVarV1.T5("click-autopay-track-pn");
                        e(131);
                    }
                    t.p0(this, extras3.getString("order_id"), trackOrderStatusPnData, trackFTUEToolTipData);
                    return;
                case 245483506:
                    if (!string2.equals("buydeal")) {
                        return;
                    }
                    g0(intent, string2);
                    return;
                case 469026300:
                    if (string2.equals("refundHistory")) {
                        return;
                    }
                    aVar3 = this.G;
                    if (aVar3 != null) {
                        ((in.swiggy.android.apputils.e) aVar3.get()).a(appCompatActivity2, "swiggy://refundHistory");
                        return;
                    } else {
                        Intrinsics.l("deepLinkUrlUtils");
                        throw null;
                    }
                case 494879200:
                    if (string2.equals("edit-address-form")) {
                        return;
                    }
                    aVar4 = this.x;
                    if (aVar4 != null) {
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    }
                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar4).T()) {
                        return;
                    }
                    n();
                    Object obj5 = l().get();
                    obj5.getClass();
                    appCompatActivity2.getClass();
                    in.swiggy.android.utils.c.m(appCompatActivity2, null, new AddressTwoStepScreen1Configuration(false, true, false, defpackage.w.k("pn-", iacPnPayload.getTriggerName()), null, null, 1008), 146, iacPnPayload.getAddressId(), null, null, null, 194);
                    return;
                case 506352699:
                    if (string2.equals("print-document")) {
                        return;
                    }
                    n().b0(appCompatActivity2, null);
                    return;
                case 586052842:
                    if (string2.equals(CTAData.TYPE_FAVORITES)) {
                        return;
                    }
                    M(null, null, extras3.getString("launchReferrer", ""), true, false);
                    return;
                case 629233382:
                    if (string2.equals("deeplink")) {
                        return;
                    }
                    string14 = extras3.getString("deeplink_url");
                    if (string14 == null) {
                        string14 = extras3.getString("deeplink");
                    }
                    if (string14 != null) {
                        return;
                    } else {
                        return;
                    }
                case 888085718:
                    if (string2.equals("restaurants")) {
                        return;
                    }
                    if (extras3.containsKey("restId")) {
                        break;
                    }
                    W(extras3.getString("restId"), extras3.getString("uuid"), extras3.getBoolean("isSld"), extras3.getString("launchReferrer", str2), extras3.getString("source", null), extras3.getString("group_cart_id", null), extras3.getString("host_name", null), p0.e(x.I0(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(extras3.getBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED))), x.I0("restaurant_meta_data", Boolean.valueOf(extras3.getBoolean("restaurant_meta_data")))));
                    return;
                case 964223040:
                    if (string2.equals("track_with_id")) {
                        return;
                    }
                    z5 = extras3.getBoolean("track_order_status_pn");
                    String string321 = extras3.getString(EntityTileTextContainer.TITLE);
                    if (z5) {
                        trackOrderStatusPnData2 = null;
                    } else {
                        trackOrderStatusPnData2 = null;
                    }
                    t.p0(this, extras3.getString("ordId"), trackOrderStatusPnData2, null);
                    return;
                case 983435553:
                    if (string2.equals("rateApp")) {
                        return;
                    }
                    string15 = extras3.getString("rate_title");
                    string16 = extras3.getString("rate_subtitle");
                    string17 = extras3.getString("rate_button_title");
                    String string46 = extras3.getString("rate_skip_title");
                    n();
                    if (string15 == null) {
                        string15 = "";
                    }
                    if (string16 == null) {
                        string16 = "";
                    }
                    if (string17 == null) {
                        string17 = "";
                    }
                    if (string46 != null) {
                    }
                    appCompatActivity2.getClass();
                    int i18 = RatingActivity.D;
                    s.y(appCompatActivity2, string15, string16, string17, str2);
                    return;
                case 983597686:
                    if (string2.equals("ratings")) {
                        return;
                    }
                    string18 = extras3.getString("order_id");
                    if (TextUtils.isEmpty(string18)) {
                        edmRatingType2 = EdmRatingType.delivery;
                        edmRatingType2.getClass();
                        aVar5 = this.D;
                        if (aVar5 != null) {
                            Intrinsics.l("ratingLauncherUtility");
                            throw null;
                        }
                        Object obj6 = aVar5.get();
                        obj6.getClass();
                        in.swiggy.android.ratingkit.interfaces.a aVar17 = (in.swiggy.android.ratingkit.interfaces.a) obj6;
                        if (string18 == null) {
                            str3 = "";
                        } else {
                            str3 = string18;
                        }
                        ((in.swiggy.android.feature.rating.b) aVar17).b(this.f57674a, str3, edmRatingType2, 0, null);
                        e(131);
                        return;
                    }
                    return;
                case 1224424441:
                    if (string2.equals(Labels.Android.WEBVIEW)) {
                        return;
                    }
                    string19 = extras3.getString("webview_url", "");
                    if (kotlin.text.x.q(extras3.getString("is_moneta_order", ""), "true", true)) {
                        string23 = extras3.getString("order_id");
                        string24 = extras3.getString("status_update_endpoint");
                        if (!TextUtils.isEmpty(string23)) {
                            aVar6 = wVarV1.V3;
                            aVar7 = wVarV1.g1;
                            if (aVar7 != null) {
                                Intrinsics.l("monetaOrderManager");
                                throw null;
                            }
                            in.swiggy.android.tejas.feature.moneta.a aVar18 = (in.swiggy.android.tejas.feature.moneta.a) aVar7.get();
                            if (string24 == null) {
                                string24 = "";
                            }
                            io.reactivex.internal.operators.single.d dVarE2 = aVar18.a(string24, new in.swiggy.android.tejas.feature.moneta.model.a(string23)).e(io.reactivex.schedulers.f.f86927c);
                            ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new com.google.gson.internal.c(new in.swiggy.android.analytics.newrelic.h(10)), io.reactivex.internal.functions.c.f86443e);
                            dVarE2.c(consumerSingleObserver2);
                            aVar6.b(consumerSingleObserver2);
                        }
                        ((in.swiggy.android.analytics.interfaces.a) wVarV1.a5().get()).d(((in.swiggy.android.analytics.interfaces.a) wVarV1.a5().get()).f(9999, "pn", "click-pn", "pn-moneta", string23));
                    } else if (Intrinsics.e(extras3.get("notificationType"), "NPS")) {
                        l0(string19, (String) extras3.get("messageId"), (String) extras3.get("orderId"), true, null);
                        return;
                    }
                    string20 = extras3.getString("is_external", "");
                    boolean z10 = extras3.getBoolean("is_external", false);
                    if (extras3.getBoolean("is_in_app_browser", false)) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    string21 = extras3.getString("WebviewActivity.loadUrl", "");
                    string22 = extras3.getString("source_screen");
                    if (!TextUtils.isEmpty(string19)) {
                        if (TextUtils.isEmpty(string21)) {
                            l0(string21, "", "", false, string22);
                            return;
                        }
                        return;
                    } else if (z6) {
                        J(string19, true);
                        return;
                    } else {
                        if (Intrinsics.e(string20, "true")) {
                        }
                        J(string19, false);
                        return;
                    }
                case 1225185181:
                    if (string2.equals("in-app-update")) {
                        return;
                    }
                    n();
                    GenericLoadingFragment genericLoadingFragmentV2 = com.facebook.appevents.codeless.i.v();
                    q1 q1VarBeginTransaction2 = appCompatActivity2.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction2.g(in.swiggy.android.commonapp.h.content, genericLoadingFragmentV2, null, 1);
                    ((androidx.fragment.app.a) q1VarBeginTransaction2).p(false);
                    this.V1 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity2), null, null, new HomeActivityUIComponentService$showInAppUpdateGoogleView$1(this, genericLoadingFragmentV2, null), 3);
                    ((in.swiggy.android.apputils.appUpdate.e) u().get()).b();
                    return;
                case 1349252257:
                    if (string2.equals("imNativePDP")) {
                        return;
                    }
                    String string47 = extras3.getString("deeplink_uri");
                    if (string47 == null) {
                    }
                    if (str2.length() > 0) {
                        P(str2);
                        return;
                    }
                    return;
                case 1382682413:
                    if (string2.equals("payments")) {
                        return;
                    }
                    aVar8 = this.o;
                    if (aVar8 != null) {
                        ((in.swiggy.android.feature.payment.services.a) ((in.swiggy.android.feature.payment.services.interfaces.a) aVar8.get())).g(appCompatActivity2);
                        return;
                    } else {
                        Intrinsics.l("paymentCartObjectService");
                        throw null;
                    }
                case 1434631203:
                    if (string2.equals("settings")) {
                        return;
                    }
                    n();
                    int i19 = SettingsActivity.G;
                    androidx.camera.core.c.y(appCompatActivity2);
                    return;
                case 1570377869:
                    if (string2.equals("discovery_collection")) {
                        return;
                    }
                    P(stringExtra);
                    return;
                case 1636075962:
                    if (string2.equals("collectionV2")) {
                        return;
                    }
                    String string3110 = extras3.getString(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME);
                    string25 = extras3.getString("collection_id");
                    String string3111 = extras3.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
                    String string3112 = extras3.getString("launchReferrer");
                    if (string25 != null) {
                        return;
                    } else {
                        return;
                    }
                case 1671642405:
                    if (string2.equals(CTAData.TYPE_HIDDEN)) {
                        return;
                    }
                    c1 c1VarN4 = n();
                    appCompatActivity2.getClass();
                    aVar9 = (dagger.a) c1VarN4.f7786j;
                    if (aVar9 != null) {
                        Intrinsics.l("collectionLaunchService");
                        throw null;
                    }
                    ((m0) aVar9.get()).getClass();
                    m0.a(appCompatActivity2);
                    return;
                case 1737737550:
                    if (string2.equals("fusion-landing")) {
                        return;
                    }
                    String string48 = extras3.getString("show_location", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                    String string49 = extras3.getString("header_title", "");
                    String string410 = extras3.getString("collection_id", "");
                    string26 = extras3.getString("id", "");
                    String string411 = extras3.getString("launchReferrer", "");
                    if (string26 != null) {
                        return;
                    } else {
                        return;
                    }
                case 1768899832:
                    if (string2.equals("referrerLanding")) {
                        return;
                    }
                    if (((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                        int i110 = LoginActivity.I;
                        fragmentV = v();
                        if (fragmentV != null) {
                            activity = fragmentV.getActivity();
                        } else {
                            activity = null;
                        }
                        in.swiggy.android.mxn_common.helpers.b.d(activity, "deeplink", false);
                        return;
                    }
                    string27 = extras3.getString("launchReferrer", "");
                    string27.getClass();
                    c1 c1VarN5 = n();
                    appCompatActivity2.getClass();
                    aVar10 = (dagger.a) c1VarN5.f7787k;
                    if (aVar10 != null) {
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                    }
                    ((in.swiggy.android.differentialapps.b) aVar10.get()).getClass();
                    int i111 = ReferralActivity.I;
                    in.swiggy.android.notificationkit.processors.b.w(appCompatActivity2, string27);
                    return;
                case 1831619725:
                    if (string2.equals("web-payment")) {
                        return;
                    }
                    wVarV1.T5("click-autopay-payment-pn");
                    e(131);
                    if (((in.swiggy.android.repositories.saveablecontexts.f) wVarV1.b5()).T()) {
                        Context applicationContext2 = appCompatActivity2.getApplicationContext();
                        applicationContext2.getClass();
                        init(applicationContext2);
                        string28 = extras3.getString("order_id");
                        if (string28 != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                case 1946608069:
                    if (string2.equals("super-landing")) {
                        return;
                    }
                    c1 c1VarN6 = n();
                    in.swiggy.android.apputils.web.a aVar19 = CallerContext.Companion;
                    String str8 = ((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) x().get())).f50659f;
                    appCompatActivity2.getClass();
                    int i112 = WebviewActivity.L;
                    callerContext = CallerContext.SUPER_LANDING;
                    aVar11 = (dagger.a) c1VarN6.f7785i;
                    if (aVar11 != null) {
                        _COROUTINE.a.t(appCompatActivity2, callerContext, ((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) aVar11.get())).f50659f);
                        return;
                    } else {
                        Intrinsics.l("webConstants");
                        throw null;
                    }
                case 1963382620:
                    if (string2.equals("new_referral")) {
                        return;
                    }
                    aVar12 = (in.swiggy.android.apputils.deeplink.a) aVar13.s();
                    if (aVar12 != null) {
                        strA2 = aVar12.a();
                    } else {
                        strA2 = null;
                    }
                    if (strA2 != null) {
                        return;
                    } else {
                        return;
                    }
                case 2005271354:
                    if (string2.equals("bookings")) {
                        return;
                    }
                    n();
                    Intent intent7 = new Intent(appCompatActivity2, (Class<?>) BookingCardListActivity.class);
                    extras2 = intent.getExtras();
                    if (extras2 == null) {
                        extras2 = new Bundle();
                    }
                    intent7.putExtras(extras2);
                    intent7.setData(intent.getData());
                    appCompatActivity2.startActivity(intent7);
                    return;
                default:
                    return;
            }
        }
    }

    public final void z0(d0 d0Var) {
        d0Var.getClass();
        HashMap map = new HashMap();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.H;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        map.put("is_accessible_session", Boolean.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).H()));
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.H;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        map.put("accessibility_package_names", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar2).q()));
        try {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityUIComponentService$trackAccessibilitySession$1(this, map, null), 2);
        } catch (Exception e2) {
            in.swiggy.android.analytics.newrelic.b bVar = this.U;
            if (bVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            bVar.a("accessibility", map);
            in.swiggy.android.commons.utils.w.l("HomeActUICompService", new Throwable(defpackage.w.k("trackAccessibilitySession() Exception ", e2.getMessage())));
        }
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.b
    public final void z3() {
        ((in.swiggy.android.crosspollination.feature.bottommediasheet.g) this.b.t.getF87262a()).b();
    }
}
