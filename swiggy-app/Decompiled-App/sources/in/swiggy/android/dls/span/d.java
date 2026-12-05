package in.swiggy.android.dls.span;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.z;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.work.impl.model.p;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.j0;
import com.google.android.gms.measurement.internal.o2;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.clusterwidget.k;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.typography.TextAppearanceSpanCompat;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.j;
import in.swiggy.android.dodigitalmenu.viewmodel.b0;
import in.swiggy.android.dogallery.ui.DineoutGalleryFragment;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dogallery.views.DineoutToolbarV2;
import in.swiggy.android.feature.filters.viewmodel.h;
import in.swiggy.android.feature.fraudDetection.ClonedAppDetectFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.foodcommons.i;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.relevance.model.MenuToggleIdentifier;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.dls.common_component_kit.model.v;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45193a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45194c;

    public /* synthetic */ d(in.swiggy.android.fragments.scenesOnboarding.d dVar, f fVar, ApiSource apiSource) {
        this.f45193a = 16;
        this.b = dVar;
        this.f45194c = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:230:0x052a  */
    /* JADX WARN: Code duplicated, block: B:231:0x052e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0533  */
    /* JADX WARN: Code duplicated, block: B:240:0x054f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0556  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.discovery.viewmodels.e eVar;
        d1 layoutManager;
        View viewF;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        FragmentActivity activity;
        AppType appType;
        String string;
        String string2;
        in.swiggy.android.permission.gps.d dVar;
        int i2 = this.f45193a;
        int i3 = 3;
        boolean z = true;
        z = true;
        z = true;
        boolean z2 = true;
        Object obj2 = null;
        boolean z3 = false;
        Object obj3 = this.f45194c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                e eVar2 = (e) obj4;
                ((Context) obj).getClass();
                SpannableStringBuilder spannableStringBuilder = eVar2.b;
                eVar2.f45195a = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) obj3);
                return Unit.f87273a;
            case 1:
                e eVar3 = (e) obj4;
                Context context = (Context) obj;
                context.getClass();
                SpannableStringBuilder spannableStringBuilder2 = eVar3.b;
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{((TextStyle) obj3).getStyleAttr()});
                typedArrayObtainStyledAttributes.getClass();
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                spannableStringBuilder2.setSpan(new TextAppearanceSpanCompat(context, resourceId), eVar3.f45195a, spannableStringBuilder2.length(), 33);
                return Unit.f87273a;
            case 2:
                g gVar = (g) obj4;
                v vVar = (v) obj3;
                ((String) obj).getClass();
                String str = vVar.f79720c;
                List list = vVar.f79721d;
                in.swiggy.android.discovery.services.b bVar = gVar.o;
                if (bVar == null) {
                    Intrinsics.l("clickNavigatorService");
                    throw null;
                }
                if (list == null || !(!list.isEmpty())) {
                    bVar.a(str, null);
                } else {
                    bVar.f42381a.setValue(new l(new in.swiggy.android.mndutils.interfaces.d(list)));
                }
                gVar.U0(str, "menu-click");
                return Unit.f87273a;
            case 3:
                DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) obj4;
                Uri uri = (Uri) obj3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j jVar = DoDigitalMenuFragment.Companion;
                if (zBooleanValue) {
                    doDigitalMenuFragment.H1(uri);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                in.swiggy.android.dodigitalmenu.usecase.f fVar = (in.swiggy.android.dodigitalmenu.usecase.f) obj4;
                ((Boolean) obj).getClass();
                in.swiggy.android.analytics.interfaces.a aVar = fVar.f46251h;
                in.swiggy.android.analytics.gtm.c cVarI = fVar.f46251h.i("DO-QR-Menu-Page", "add-item", "cross-sell-item-collapse", String.valueOf(fVar.f46253j), fVar.d(((b0) obj3).f46378a.r4()), p0.c());
                cVarI.getClass();
                aVar.d(cVarI);
                return Unit.f87273a;
            case 5:
                ((in.swiggy.dls.componentkit.util.b) obj4).e((in.swiggy.android.dls.c) obj3, ((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case 6:
                in.swiggy.android.dochatbot.databinding.b bVar2 = (in.swiggy.android.dochatbot.databinding.b) obj4;
                DineoutGalleryFragment dineoutGalleryFragment = (DineoutGalleryFragment) obj3;
                final List list2 = (List) obj;
                final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = dineoutGalleryFragment.c0;
                if (aVar2 == null) {
                    Intrinsics.l("dineoutNavigator");
                    throw null;
                }
                in.swiggy.android.dogallery.viewmodel.c cVar = (in.swiggy.android.dogallery.viewmodel.c) dineoutGalleryFragment.u1();
                BusinessLine businessLineR3 = cVar.R3();
                d0 d0Var = cVar.f47150h;
                if (d0Var == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                final ThemeType themeTypeE = d0Var.e(businessLineR3, null, "DO-Gallery");
                themeTypeE.getClass();
                io.reactivex.functions.a aVar3 = new io.reactivex.functions.a() { // from class: in.swiggy.android.dogallery.navigator.a
                    @Override // io.reactivex.functions.a
                    public final void run() {
                        Collection arrayList;
                        FragmentActivity fragmentActivity;
                        List list3 = list2;
                        if (list3 != null) {
                            arrayList = new ArrayList();
                            Iterator it = list3.iterator();
                            while (it.hasNext()) {
                                List<Media> mediaFiles = ((MediaCardData) it.next()).getMediaFiles();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj5 : mediaFiles) {
                                    if (Intrinsics.e(((Media) obj5).getType(), "IMAGE")) {
                                        arrayList2.add(obj5);
                                    }
                                }
                                f0.u(arrayList2, arrayList);
                            }
                        } else {
                            arrayList = EmptyList.f87280a;
                        }
                        Collection collection = arrayList;
                        if (collection.isEmpty() || (fragmentActivity = (FragmentActivity) aVar2.f73384d) == null) {
                            return;
                        }
                        Intent intent = new Intent(fragmentActivity, (Class<?>) DineoutMenuActivity.class);
                        intent.putParcelableArrayListExtra("menu_images", new ArrayList<>(collection));
                        intent.putExtra("theme_type", themeTypeE);
                        intent.putExtra("start_index", 0);
                        intent.putExtra("skip_preview_page", true);
                        intent.putExtra("enableMenuSearch", true);
                        fragmentActivity.startActivity(intent);
                    }
                };
                DineoutToolbarV2 dineoutToolbarV2 = (DineoutToolbarV2) bVar2.b;
                DineoutToolbarV2 dineoutToolbarV3 = dineoutToolbarV2 != null ? dineoutToolbarV2 : null;
                if (dineoutToolbarV3 != null) {
                    dineoutToolbarV3.setViewMenuTVClickListener(aVar3);
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.feature.filters.viewmodel.a aVar4 = (in.swiggy.android.feature.filters.viewmodel.a) obj;
                aVar4.getClass();
                ((h) obj4).q4(aVar4, (in.swiggy.android.tejas.oldapi.models.listing.b) obj3, 0);
                return Unit.f87273a;
            case 8:
                ClonedAppDetectFragment clonedAppDetectFragment = (ClonedAppDetectFragment) obj4;
                String str2 = (String) obj;
                str2.getClass();
                in.swiggy.android.feature.fraudDetection.e eVar4 = (in.swiggy.android.feature.fraudDetection.e) clonedAppDetectFragment.S.getF87262a();
                Context context2 = ((ComposeView) obj3).getContext();
                context2.getClass();
                in.swiggy.android.commons.utils.a aVar5 = clonedAppDetectFragment.P;
                if (aVar5 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar5).a();
                in.swiggy.android.feature.fraudDetection.b bVar3 = new in.swiggy.android.feature.fraudDetection.b(clonedAppDetectFragment, z ? 1 : 0);
                IFeatureFlags iFeatureFlags = clonedAppDetectFragment.R;
                if (iFeatureFlags != null) {
                    eVar4.K3(h0.w(context2, appTypeA, bVar3, com.bumptech.glide.e.y(iFeatureFlags)), str2);
                    return Unit.f87273a;
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 9:
                in.swiggy.android.feature.rating.sampling.usecase.a aVar6 = (in.swiggy.android.feature.rating.sampling.usecase.a) obj4;
                k kVar = (k) obj3;
                in.swiggy.android.viewmodelfactoryutils.model.c cVar2 = (in.swiggy.android.viewmodelfactoryutils.model.c) obj;
                cVar2.getClass();
                if (cVar2 instanceof in.swiggy.android.viewmodelfactoryutils.model.b) {
                    aVar6.f49947d.invoke(kVar.x1, ((in.swiggy.android.viewmodelfactoryutils.model.b) cVar2).f68443a);
                } else {
                    if (!(cVar2 instanceof in.swiggy.android.viewmodelfactoryutils.model.a)) {
                        p.j();
                        return null;
                    }
                    kVar.N.f(new in.swiggy.android.clusterwidget.datamodel.g("Oops! The latest samples didn’t load.\nTry again to see what’s new!", "Retry", new in.swiggy.android.feature.landing.service.a(aVar6, 8)));
                    kVar.M.f(true);
                    kVar.L.f(false);
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.feature.rating.viewmodel.f fVar2 = (in.swiggy.android.feature.rating.viewmodel.f) obj4;
                String str3 = (String) obj;
                str3.getClass();
                fVar2.I.put(((in.swiggy.android.feature.rating.viewmodel.g) obj3).f50025a, str3);
                fVar2.a4();
                return Unit.f87273a;
            case 11:
                View view = (View) obj4;
                in.swiggy.android.feature.vegmode.l lVar = (in.swiggy.android.feature.vegmode.l) obj3;
                ((Boolean) obj).getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                String strC = lVar.f50597d.getText();
                view.announceForAccessibility(strC != null ? strC : "");
                lVar.f50603j.invoke();
                return Unit.f87273a;
            case 12:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj4;
                com.airbnb.lottie.network.f fVar3 = (com.airbnb.lottie.network.f) obj3;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                in.swiggy.android.commonapp.navigator.e eVar5 = VoiceSearchHalfCardFragment.m2;
                if (zBooleanValue2) {
                    in.swiggy.android.feature.voiceSearch.viewmodels.c cVar3 = (in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1();
                    cVar3.v = true;
                    cVar3.c4();
                    cVar3.X3(false);
                } else {
                    boolean zQ = fVar3.q();
                    SharedPreferences sharedPreferences = ((in.swiggy.android.feature.voiceSearch.viewmodels.c) voiceSearchHalfCardFragment.E1()).f50645d;
                    sharedPreferences.getClass();
                    sharedPreferences.edit().putBoolean("record_audio_permission_canbe_asked", zQ).apply();
                    voiceSearchHalfCardFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
            case 13:
                ComposeView composeView = (ComposeView) obj3;
                String str4 = (String) obj;
                int i4 = FoodDiscoveryFragment.m2;
                str4.getClass();
                t tVar = ((FoodDiscoveryFragment) obj4).U1;
                if (tVar != null) {
                    ((o) tVar).P(str4);
                }
                composeView.performHapticFeedback(3);
                return Unit.f87273a;
            case 14:
                y yVar = (y) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                if (((Boolean) obj).booleanValue()) {
                    yVar.o5().a();
                    yVar.z6();
                    in.swiggy.android.discovery.utils.j jVarW4 = yVar.w4();
                    ArrayList arrayList2 = yVar.k5().f62807h;
                    arrayList2.getClass();
                    jVarW4.f43205j = in.swiggy.android.mxn.feature.filters.a.f(arrayList2);
                    yVar.w4().f43208m = in.swiggy.android.mxn.feature.filters.a.b(yVar.k5().f62805f);
                    ArrayList arrayList3 = yVar.k5().f62805f;
                    arrayList3.getClass();
                    yVar.w4().f43202g.putAll(in.swiggy.android.mxn.feature.filters.a.g(arrayList, arrayList3));
                    yVar.R4 = false;
                    yVar.a6();
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.food.utils.k kVar2 = (in.swiggy.android.food.utils.k) obj4;
                RecyclerView recyclerView = (RecyclerView) obj3;
                int iIntValue = ((Integer) obj).intValue();
                y yVar2 = kVar2.f51094a;
                int i5 = yVar2.T4;
                if (i5 == -1 || i5 < 0) {
                    z2 = false;
                } else {
                    ObservableArrayList observableArrayList = yVar2.t3;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj5 : observableArrayList) {
                        if (obj5 instanceof in.swiggy.android.discovery.viewmodels.e) {
                            arrayList4.add(obj5);
                        }
                    }
                    for (Object obj6 : arrayList4) {
                        in.swiggy.android.tejas.feature.listing.facets.model.b bVar4 = ((in.swiggy.android.discovery.viewmodels.e) obj6).l2;
                        if (((bVar4 == null || (aVarA = bVar4.a()) == null) ? null : aVarA.o()) == UIType.SWIGGY_AI) {
                            obj2 = obj6;
                            eVar = (in.swiggy.android.discovery.viewmodels.e) obj2;
                            if (eVar == null) {
                                kVar2.c();
                            } else if (kVar2.f51099g != eVar) {
                                kVar2.c();
                                in.swiggy.android.controllerservices.impl.a aVar7 = new in.swiggy.android.controllerservices.impl.a(z ? 1 : 0, kVar2, recyclerView, eVar);
                                eVar.e2.z(aVar7);
                                kVar2.f51099g = eVar;
                                kVar2.f51098f = aVar7;
                            }
                            kVar2.f51100h = iIntValue;
                            if (iIntValue == -1 && (viewF = kVar2.f(recyclerView)) != null) {
                                z.a(viewF, new o2(viewF, kVar2, viewF, iIntValue, 2));
                            } else {
                                layoutManager = recyclerView.getLayoutManager();
                                if (layoutManager != null) {
                                    com.google.android.material.datepicker.z zVar = new com.google.android.material.datepicker.z(recyclerView.getContext(), i3);
                                    zVar.f11538a = i5;
                                    layoutManager.O0(zVar);
                                }
                            }
                        }
                    }
                    eVar = (in.swiggy.android.discovery.viewmodels.e) obj2;
                    if (eVar == null) {
                        kVar2.c();
                    } else if (kVar2.f51099g != eVar) {
                        kVar2.c();
                        in.swiggy.android.controllerservices.impl.a aVar8 = new in.swiggy.android.controllerservices.impl.a(z ? 1 : 0, kVar2, recyclerView, eVar);
                        eVar.e2.z(aVar8);
                        kVar2.f51099g = eVar;
                        kVar2.f51098f = aVar8;
                    }
                    kVar2.f51100h = iIntValue;
                    if (iIntValue == -1) {
                        layoutManager = recyclerView.getLayoutManager();
                        if (layoutManager != null) {
                            com.google.android.material.datepicker.z zVar2 = new com.google.android.material.datepicker.z(recyclerView.getContext(), i3);
                            zVar2.f11538a = i5;
                            layoutManager.O0(zVar2);
                        }
                    } else {
                        z.a(viewF, new o2(viewF, kVar2, viewF, iIntValue, 2));
                    }
                }
                return Boolean.valueOf(z2);
            case 16:
                in.swiggy.android.fragments.scenesOnboarding.d dVar2 = (in.swiggy.android.fragments.scenesOnboarding.d) obj4;
                f fVar4 = (f) obj3;
                if (((Boolean) obj).booleanValue()) {
                    dVar2.Y3((in.swiggy.android.tejas.h) fVar4);
                    dVar2.r.removeObserver(new com.moengage.sdk.debugger.e(29, new in.swiggy.android.fragments.j(6)));
                }
                return Unit.f87273a;
            case 17:
                in.swiggy.android.fragmentservices.impl.e eVar6 = (in.swiggy.android.fragmentservices.impl.e) obj4;
                in.swiggy.android.analytics.interfaces.a aVar9 = eVar6.b;
                BusinessLine businessLine = (BusinessLine) obj3;
                in.swiggy.android.permission.j jVar2 = (in.swiggy.android.permission.j) obj;
                jVar2.getClass();
                WeakReference weakReference = eVar6.f51555c;
                if (!(jVar2 instanceof in.swiggy.android.permission.g)) {
                    if (jVar2 instanceof in.swiggy.android.permission.h) {
                        if (eVar6.f51558f) {
                            businessLine.getClass();
                            Fragment fragment = (Fragment) weakReference.get();
                            if (fragment != null && (activity = fragment.getActivity()) != null) {
                                Context applicationContext = activity.getApplicationContext();
                                if ((applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
                                    appType = AppType.Swiggy;
                                }
                                if (androidx.compose.ui.graphics.b.a(activity, "android.permission.ACCESS_COARSE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(activity, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                                    string = activity.getString(m.turn_on_precise_location);
                                    string.getClass();
                                    string2 = activity.getString(m.turn_on_precise_location_description);
                                    string2.getClass();
                                } else {
                                    string = activity.getString(m.turn_on_location);
                                    string.getClass();
                                    string2 = activity.getString(m.turn_on_location_description);
                                    string2.getClass();
                                }
                                String str5 = string;
                                String str6 = string2;
                                String string3 = activity.getString(m.cta_settings);
                                String string4 = activity.getString(i.cancel);
                                appType.getClass();
                                CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(str5, str6, string3, string4, (com.bumptech.glide.d.c0(appType) || businessLine == BusinessLine.Instamart) ? ThemeType.INSTAMART_LIGHT : com.bumptech.glide.d.h0(appType) ? ThemeType.TOING : ThemeType.DEFAULT, 768);
                                try {
                                    in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, ((AppCompatActivity) activity).getSupportFragmentManager(), "LocationComponentServiceDIALOG", false);
                                    customDialogV4N.Q = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(activity, eVar6, z3, 19);
                                } catch (Exception e2) {
                                    w.l("LocationComponentService", e2);
                                }
                            }
                        }
                    } else if (jVar2 instanceof in.swiggy.android.permission.i) {
                        String str7 = eVar6.f51559g;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("location_permission", "deny");
                        aVar9.d(eVar6.b.f(9999, str7, "click-allow-location", "-", in.swiggy.android.network.interceptors.v.q(jSONObject)));
                        eVar6.f51557e.invoke();
                        Object obj7 = weakReference.get();
                        in.swiggy.android.discovery.fragment.y yVar3 = obj7 instanceof in.swiggy.android.discovery.fragment.y ? (in.swiggy.android.discovery.fragment.y) obj7 : null;
                        if (yVar3 != null) {
                            yVar3.W();
                        }
                    }
                    break;
                } else {
                    String str8 = eVar6.f51559g;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("location_permission", "allow");
                    aVar9.d(eVar6.b.f(9999, str8, "click-allow-location", "-", in.swiggy.android.network.interceptors.v.q(jSONObject2)));
                    WeakReference weakReference2 = eVar6.f51561i;
                    if (weakReference2 != null && (dVar = (in.swiggy.android.permission.gps.d) weakReference2.get()) != null) {
                        dVar.c();
                    }
                }
                return Unit.f87273a;
            case 18:
                com.airbnb.lottie.j jVar3 = (com.airbnb.lottie.j) obj4;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                lottieAnimationView.getClass();
                j0 j0Var = new j0(lottieAnimationView);
                for (Map.Entry entry : ((Map) obj3).entrySet()) {
                    j0Var.a((String) entry.getKey(), (String) entry.getValue());
                }
                lottieAnimationView.setTextDelegate(j0Var);
                if (jVar3 != null && lottieAnimationView.getComposition() != jVar3) {
                    lottieAnimationView.setComposition(jVar3);
                    lottieAnimationView.j();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                u uVar = (u) obj4;
                in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) obj3;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                if (uVar.f52940i.b == uVar.f52941j) {
                    hVar.C1.f(zBooleanValue3);
                    hVar.o4();
                    if (zBooleanValue3 && !hVar.T1) {
                        hVar.T1 = true;
                        uVar.k().a(uVar.k().s("store-item-view-instamart", "impression-egift-customize-pdp", "-", 9999, uVar.Y3(), uVar.Z3()));
                    }
                }
                return Unit.f87273a;
            case 20:
                String str9 = (String) obj;
                str9.getClass();
                in.swiggy.android.listingkit.interfaces.k.q(((in.swiggy.android.imshoppinglist.viewmodels.i) obj4).f53391g, "deeplink", str9, null, (ArrayList) obj3, 4);
                return Unit.f87273a;
            case 21:
                in.swiggy.android.menu.header.g gVar2 = (in.swiggy.android.menu.header.g) obj4;
                String str10 = (String) obj3;
                if (!((Boolean) obj).booleanValue() && gVar2.f55867g.b) {
                    in.swiggy.android.analytics.interfaces.a aVar10 = gVar2.w;
                    if (aVar10 == null) {
                        Intrinsics.l("mSwiggyEventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.gtm.c cVarS = aVar10.s("menu", "click-brand-page-info", gVar2.y, 0, str10, gVar2.u);
                    in.swiggy.android.analytics.interfaces.a aVar11 = gVar2.w;
                    if (aVar11 == null) {
                        Intrinsics.l("mSwiggyEventHandler");
                        throw null;
                    }
                    aVar11.d(cVarS);
                }
                return Unit.f87273a;
            case 22:
                in.swiggy.android.menu.header.t tVar2 = (in.swiggy.android.menu.header.t) obj4;
                String str11 = (String) obj;
                str11.getClass();
                tVar2.p.f(Html.fromHtml(str11));
                tVar2.r.f(Boolean.TRUE);
                IconData iconDataC = ((ExpectationNotifier) ((List) obj3).get(0)).getIcon();
                String imageId = iconDataC != null ? iconDataC.getImageId() : null;
                in.swiggy.android.analytics.interfaces.a aVarK = tVar2.k();
                in.swiggy.android.analytics.interfaces.a aVarK2 = tVar2.k();
                Restaurant restaurant = tVar2.f55997d;
                String str12 = restaurant.mId;
                RestaurantSla restaurantSla = restaurant.sla;
                String strValueOf = String.valueOf(restaurantSla != null ? Integer.valueOf(restaurantSla.deliveryTime) : null);
                RestaurantSla restaurantSla2 = restaurant.sla;
                aVarK.a(aVarK2.q("menu", "impression-pricing-comms", str12, "", in.swiggy.android.menu.header.t.S3(str11, strValueOf, String.valueOf(restaurantSla2 != null ? restaurantSla2.lastMileTravel : null), imageId)));
                return Unit.f87273a;
            case 23:
                in.swiggy.android.menu.header.j jVar4 = (in.swiggy.android.menu.header.j) obj4;
                in.swiggy.android.menu.header.h hVar2 = (in.swiggy.android.menu.header.h) obj3;
                long j2 = jVar4.A - 1;
                jVar4.A = j2;
                if (j2 <= 0) {
                    LambdaSubscriber lambdaSubscriber = jVar4.y;
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                    jVar4.z = false;
                } else {
                    hVar2.invoke(Long.valueOf((j2 % 3600) / 60));
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.menupage.provider.e eVar7 = (in.swiggy.android.menupage.provider.e) obj4;
                f fVar5 = (f) obj;
                fVar5.getClass();
                MenuToggleIdentifier menuToggleIdentifier = ((in.swiggy.android.listingkit.rvactions.a) obj3).f55455a;
                if (fVar5 instanceof in.swiggy.android.tejas.h) {
                    ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar5).c()).i());
                    if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.progressivebanner.b) {
                        in.swiggy.android.menu.impl.a aVar12 = eVar7.f56525j;
                        in.swiggy.android.tejas.feature.home.model.progressivebanner.b bVar5 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.b) listingCardEntity;
                        Banner bannerA = bVar5.a().a();
                        String strC2 = bVar5.a().c();
                        String str13 = strC2 != null ? strC2 : "";
                        String strName = menuToggleIdentifier.name();
                        bannerA.getClass();
                        strName.getClass();
                        aVar12.f56022a.setValue(new l(new in.swiggy.android.menucommons.datamodel.b0(bannerA, str13, strName)));
                    }
                }
                return Unit.f87273a;
            case 25:
                in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj4;
                in.swiggy.android.payment.utility.placeorder.f fVar6 = (in.swiggy.android.payment.utility.placeorder.f) obj3;
                if (((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T()) {
                    wVar.H5(true, fVar6);
                    ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).H = false;
                } else {
                    dagger.a aVar13 = wVar.G2;
                    if (aVar13 == null) {
                        Intrinsics.l("foodCredDataManager");
                        throw null;
                    }
                    if (in.swiggy.android.widget.instamart.grid.di.a.n(((in.swiggy.android.mvvm.services.cred.a) ((in.swiggy.android.payment.services.interfaces.a) aVar13.get())).f57909a).getCredEnabled()) {
                        ((in.swiggy.android.payment.services.eligibility.f) wVar.J4().get()).a();
                        dagger.a aVar14 = wVar.G2;
                        if (aVar14 == null) {
                            Intrinsics.l("foodCredDataManager");
                            throw null;
                        }
                        ((in.swiggy.android.mvvm.services.cred.a) ((in.swiggy.android.payment.services.interfaces.a) aVar14.get())).a();
                        dagger.a aVar15 = wVar.H2;
                        if (aVar15 == null) {
                            Intrinsics.l("imCredDataManager");
                            throw null;
                        }
                        ((in.swiggy.android.mvvm.services.cred.a) ((in.swiggy.android.payment.services.interfaces.a) aVar15.get())).a();
                    }
                }
                if (!((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T()) {
                    dagger.a aVar16 = wVar.I2;
                    if (aVar16 == null) {
                        Intrinsics.l("inAppUPIManager");
                        throw null;
                    }
                    if (((in.swiggy.android.feature.inAppUpi.e) ((in.swiggy.android.payment.utility.inappupi.a) aVar16.get())).d()) {
                        ((in.swiggy.android.payment.services.eligibility.f) wVar.J4().get()).a();
                    }
                }
                wVar.e6();
                return Unit.f87273a;
            case 26:
                ICartService iCartService = (ICartService) obj4;
                in.swiggy.android.mvvm.viewmodels.k kVar3 = (in.swiggy.android.mvvm.viewmodels.k) obj3;
                String str14 = (String) obj;
                str14.getClass();
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
                if (str14.equals(cart != null ? cart.g0() : null)) {
                    Restaurant restaurant2 = kVar3.e1;
                    if ((restaurant2 != null ? restaurant2.occasionDate : 0L) > 0) {
                        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService.getCart();
                        m0 m0VarO = cart2 != null ? cart2.o() : null;
                        Restaurant restaurant3 = kVar3.e1;
                        m0 m0VarA = m0.a(m0VarO, restaurant3 != null ? restaurant3.occasionDate : 0L);
                        in.swiggy.android.repositories.cart.interfaces.cart.a cart3 = iCartService.getCart();
                        if (cart3 != null) {
                            cart3.h(m0VarA);
                        }
                    }
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.mxn.relevance.a aVar17 = (in.swiggy.android.mxn.relevance.a) obj4;
                in.swiggy.android.apputils.relevance.interfaces.b bVar6 = aVar17.f60027c;
                f fVar7 = (f) obj;
                aVar17.g(false, (in.swiggy.android.mxn.feature.menu.model.a) obj3);
                fVar7.getClass();
                if (fVar7 instanceof in.swiggy.android.tejas.h) {
                    in.swiggy.android.tejas.h hVar3 = (in.swiggy.android.tejas.h) fVar7;
                    ListingCardEntity listingCardEntity2 = (ListingCardEntity) CollectionsKt.firstOrNull(((in.swiggy.android.tejas.feature.listing.l) hVar3.c()).i());
                    if (listingCardEntity2 != null) {
                        aVar17.f(listingCardEntity2, (in.swiggy.android.tejas.feature.listing.l) hVar3.c(), null);
                    }
                } else {
                    in.swiggy.android.apputils.relevance.interfaces.b.f(bVar6, aVar17.d(), null, 5);
                }
                bVar6.m();
                return Unit.f87273a;
            case 28:
                androidx.compose.animation.core.b bVar7 = (androidx.compose.animation.core.b) obj4;
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.b(((Number) bVar7.d()).floatValue());
                w0Var.G((1.0f - ((Number) bVar7.d()).floatValue()) * (-((androidx.compose.ui.unit.d) obj3).v0(in.swiggy.android.nudge.callout.compose.a.q)));
                return Unit.f87273a;
            default:
                Function1 function1 = (Function1) obj4;
                androidx.work.g gVar3 = (androidx.work.g) obj;
                gVar3.getClass();
                if (((in.swiggy.android.nux.onboarding.services.c) obj3).f60897d == null) {
                    Intrinsics.l("fetchIFetchUserProfileWorkerHelper");
                    throw null;
                }
                String strB = gVar3.b("worker_error_msg");
                function1.invoke(strB != null ? strB : "");
                return Unit.f87273a;
        }
    }

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f45193a = i2;
        this.b = obj;
        this.f45194c = obj2;
    }
}
