package in.swiggy.address.v5.ui.map;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.y2;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.ads.internal.client.b2;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.juspay.hypersdk.core.Constants;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.feature.search.e0;
import in.swiggy.android.referral.ContactPermissionState;
import in.swiggy.grouporder.states.InteractionType;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29172a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29174d;

    public /* synthetic */ j(Object obj, Object obj2, boolean z, int i2) {
        this.f29172a = i2;
        this.f29173c = obj;
        this.f29174d = obj2;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x02cf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ObservableBoolean observableBoolean;
        AppType appType;
        int i2 = this.f29172a;
        String str = "";
        boolean z = false;
        z = false;
        boolean z2 = false;
        z = false;
        int i3 = 1;
        Object obj = this.f29174d;
        Object obj2 = this.f29173c;
        boolean z3 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.address.v5.actionHandler.a aVar = (in.swiggy.address.v5.actionHandler.a) obj2;
                Context context = (Context) obj;
                if (z3) {
                    in.swiggy.address.ui.addAddress.b bVarB = in.swiggy.android.widget.griddishfirst.view.di.a.B(context);
                    aVar.getClass();
                    in.swiggy.address.v5.e eVar = aVar.f28941a;
                    eVar.d4(bVarB);
                    eVar.Z3(aVar.b);
                }
                return Unit.f87273a;
            case 1:
                DeepLinkActivity deepLinkActivity = (DeepLinkActivity) obj2;
                String str2 = (String) obj;
                int i4 = DeepLinkActivity.P;
                in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) deepLinkActivity.W0()).f85010f.getValue()).f84864a;
                eVar2.getClass();
                if (eVar2.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar2.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    deepLinkActivity.r1();
                } else {
                    Object obj3 = deepLinkActivity.N0().get();
                    obj3.getClass();
                    if (g0.b((IFeatureFlags) obj3) && DeepLinkActivity.i1(str2)) {
                        if (z3) {
                            LocationManager locationManager = deepLinkActivity.C;
                            if (locationManager == null) {
                                Intrinsics.l("locationManager");
                                throw null;
                            }
                            if (com.facebook.appevents.c.f(deepLinkActivity, locationManager)) {
                                ((in.swiggy.android.mvvm.viewmodels.o) deepLinkActivity.D0()).b4();
                                ((in.swiggy.android.mvvm.viewmodels.o) deepLinkActivity.D0()).R.observe(deepLinkActivity, new in.swiggy.android.activities.h(deepLinkActivity, z ? 1 : 0));
                            } else {
                                deepLinkActivity.r1();
                            }
                        } else {
                            deepLinkActivity.r1();
                        }
                        ((in.swiggy.android.mvvm.viewmodels.o) deepLinkActivity.D0()).S3();
                    } else {
                        if (DeepLinkActivity.i1(str2)) {
                            Object obj4 = deepLinkActivity.N0().get();
                            obj4.getClass();
                            String value = ((IFeatureFlags) obj4).getValue("david_skeleton_loader");
                            if (value == null) {
                                value = "control";
                            }
                            if (value.equals("test_add_loader")) {
                                in.swiggy.android.mvvm.viewmodels.o oVar = (in.swiggy.android.mvvm.viewmodels.o) deepLinkActivity.D0();
                                ObservableBoolean observableBoolean2 = oVar.L;
                                ObservableBoolean observableBoolean3 = oVar.K;
                                ObservableField observableField = oVar.N;
                                String value2 = ((IFeatureFlags) oVar.f58181f.get()).getValue("deeplink_activity_lottie");
                                if (value2 == null) {
                                    value2 = "https://media-assets.swiggy.com/android/static-assets/others/delGuyDefaultPreloader.lottie";
                                }
                                observableField.f(value2);
                                androidx.databinding.m mVar = oVar.P;
                                if (mVar != null) {
                                    observableBoolean3.y3(mVar);
                                    observableBoolean2.y3(mVar);
                                }
                                in.swiggy.android.mvvm.viewmodels.j jVar = new in.swiggy.android.mvvm.viewmodels.j(oVar, i3);
                                oVar.P = jVar;
                                observableBoolean3.z(jVar);
                                observableBoolean2.z(jVar);
                                if (!observableBoolean3.b && !observableBoolean2.b) {
                                    z = true;
                                }
                                oVar.M.f(z);
                            }
                        }
                        ((in.swiggy.android.mvvm.viewmodels.o) deepLinkActivity.D0()).X3(eVar2, SkeletonTrigger.DEEPLINK, new androidx.compose.foundation.contextmenu.j(z3, deepLinkActivity, 6));
                    }
                }
                return Unit.f87273a;
            case 2:
                Function0 function0 = (Function0) obj2;
                Function0 function1 = (Function0) obj;
                if (z3) {
                    function0.invoke();
                } else {
                    function1.invoke();
                }
                return Unit.f87273a;
            case 3:
                ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) obj2).p((in.swiggy.android.contextualtriggerkit.models.a) obj, z3);
                return Unit.f87273a;
            case 4:
                ((in.swiggy.android.dls.compose.filterchip.model.d) obj2).f44276e.invoke(Boolean.valueOf(!z3));
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj, Haptic.Weak);
                return Unit.f87273a;
            case 5:
                b2 b2Var = (b2) obj2;
                com.airbnb.lottie.network.f fVar = (com.airbnb.lottie.network.f) obj;
                LinkedHashMap linkedHashMapA = b2Var.a();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) b2Var.f20064f;
                String str3 = b2Var.f20060a;
                ((in.swiggy.android.mxn.feature.floatingwidget.view.a) b2Var.f20061c).getClass();
                in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(str3, "click-microphone-permission-card", "allow", 9999, in.swiggy.android.searchutils.c.k(null, null), linkedHashMapA);
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) b2Var.f20064f;
                aVar3.d(cVarS);
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) b2Var.f20064f;
                String str4 = b2Var.f20060a;
                if (z3) {
                    aVar3.d(aVar4.s(str4, "click-microphone-os-permission-card", in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE, 9999, in.swiggy.android.searchutils.c.k(null, null), linkedHashMapA));
                    b2Var.d();
                } else {
                    aVar3.d(aVar4.s(str4, "click-microphone-os-permission-card", "Don't allow", 9999, in.swiggy.android.searchutils.c.k(null, null), linkedHashMapA));
                    boolean zQ = fVar.q();
                    SharedPreferences sharedPreferences = (SharedPreferences) b2Var.f20065g;
                    sharedPreferences.getClass();
                    sharedPreferences.edit().putBoolean("record_audio_permission_canbe_asked", zQ).apply();
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.feature.search.j jVar2 = (in.swiggy.android.feature.search.j) obj2;
                e0 e0Var = (e0) obj;
                if (z3) {
                    jVar2.f50428i.f(1.0f);
                    jVar2.f50427h.f(jVar2.f50430k);
                    in.swiggy.android.smart_filters.localsearch.c cVar = e0Var.l().w;
                    if (cVar != null && (observableBoolean = cVar.f64494m) != null) {
                        observableBoolean.f(true);
                    }
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.feature.voiceSearch.viewmodels.c cVar2 = (in.swiggy.android.feature.voiceSearch.viewmodels.c) obj2;
                cVar2.W3((String) obj, cVar2.o, false, z3);
                return Unit.f87273a;
            case 8:
                Function1 function2 = (Function1) obj2;
                Function0 function3 = (Function0) obj;
                if (z3) {
                    function2.invoke(CollapseReason.USER_DISMISS);
                } else {
                    function3.invoke();
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.referral.l lVar = (in.swiggy.android.referral.l) obj2;
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj;
                lVar.getClass();
                boolean zY = androidx.core.app.d.y(appCompatActivity, "android.permission.READ_CONTACTS");
                if (!z3 && !zY) {
                    SharedPreferences sharedPreferences2 = lVar.f62619c;
                    if (sharedPreferences2 == null) {
                        Intrinsics.l(Constants.KEY_ORIGIN_SHARED_PREF);
                        throw null;
                    }
                    if (sharedPreferences2.getBoolean("contact_denied_once", false)) {
                        try {
                            Context applicationContext = appCompatActivity.getApplicationContext();
                            if ((applicationContext instanceof in.swiggy.android.commoninterfaces.n ? (in.swiggy.android.commoninterfaces.n) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
                                appType = AppType.Swiggy;
                            }
                            CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(appCompatActivity.getResources().getString(in.swiggy.android.referral.g.allow_access_to_contact_title), appCompatActivity.getResources().getString(in.swiggy.android.referral.g.allow_access_to_contact_permanent_denied_msg), appCompatActivity.getResources().getString(in.swiggy.android.referral.g.go_to_settings), appCompatActivity.getResources().getString(in.swiggy.android.referral.g.cancel), in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(appType), 768);
                            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                            String str5 = in.swiggy.android.referral.m.f62633a;
                            if (str5 != null) {
                                str = str5;
                            }
                            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, supportFragmentManager, str, false);
                            customDialogV4N.Q = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(20, customDialogV4N, appCompatActivity);
                        } catch (Exception e2) {
                            w.l("ReferralContactPermissionHandlerImpl", e2);
                        }
                    }
                    break;
                } else {
                    SharedPreferences sharedPreferences3 = lVar.f62619c;
                    if (sharedPreferences3 == null) {
                        Intrinsics.l(Constants.KEY_ORIGIN_SHARED_PREF);
                        throw null;
                    }
                    com.facebook.appevents.internal.e.P(sharedPreferences3, "contact_denied_once", Boolean.TRUE);
                    Function2 function4 = lVar.b;
                    if (function4 == null) {
                        Intrinsics.l("phoneNoListenableCallback");
                        throw null;
                    }
                    function4.invoke(ContactPermissionState.DENIED, null);
                }
                return Unit.f87273a;
            case 10:
                y2 y2Var = (y2) obj;
                Integer numValueOf = Integer.valueOf(((androidx.compose.foundation.pager.c) obj2).q());
                if (z3 && ((Boolean) y2Var.getValue()).booleanValue()) {
                    z2 = true;
                }
                return new Pair(numValueOf, Boolean.valueOf(z2));
            case 11:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj2;
                Integer num = (Integer) obj;
                int iN = kVar.n(in.swiggy.android.widgetitem.dishfirst.w.recommended_menu_item_immersive_compact_image_card_height);
                if (z3) {
                    iN += kVar.n(in.swiggy.android.commonsui.ui.g.dimen_25dp);
                }
                if (num != null) {
                    iN = num.intValue();
                }
                return Integer.valueOf(iN);
            default:
                in.swiggy.grouporder.k kVar2 = (in.swiggy.grouporder.k) obj2;
                in.swiggy.grouporder.m mVar2 = kVar2.f84518g;
                in.swiggy.grouporder.analytics.a aVar5 = kVar2.f84520i;
                InteractionType interactionType = (InteractionType) obj;
                if (z3) {
                    String str6 = mVar2.s;
                    str = str6 != null ? str6 : "";
                    aVar5.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar6 = aVar5.f84381a;
                    aVar6.d(aVar6.i("menu", "click-host-end-grp-cart-half-card", "close-button", "-", in.swiggy.grouporder.analytics.a.b(aVar5, str), aVar5.c()));
                } else if (interactionType == InteractionType.DELETE) {
                    String str7 = mVar2.s;
                    str = str7 != null ? str7 : "";
                    aVar5.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar7 = aVar5.f84381a;
                    aVar7.d(aVar7.i("menu", "click-end-grp-cart-half-card", "close-button", "-", in.swiggy.grouporder.analytics.a.b(aVar5, str), aVar5.c()));
                } else if (interactionType == InteractionType.CREATE) {
                    String str8 = kVar2.f84523l;
                    str = str8 != null ? str8 : "";
                    aVar5.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar8 = aVar5.f84381a;
                    aVar8.d(aVar8.q("menu", "click-grp-order-half-card-item", "close-error-loading-qr-code", "-", in.swiggy.grouporder.analytics.a.b(aVar5, str)));
                }
                kVar2.L3();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ j(Object obj, boolean z, Object obj2, int i2) {
        this.f29172a = i2;
        this.f29173c = obj;
        this.b = z;
        this.f29174d = obj2;
    }

    public /* synthetic */ j(boolean z, Object obj, Object obj2, int i2) {
        this.f29172a = i2;
        this.b = z;
        this.f29173c = obj;
        this.f29174d = obj2;
    }
}
