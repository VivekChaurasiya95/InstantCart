package in.swiggy.android.dataencryption;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.activity.i0;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.google.mlkit.genai.common.GenAiException;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.databinding.f0;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dinersone.dineoutHalfCard.h;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.pageviewmodels.k;
import in.swiggy.android.discovery.services.a0;
import in.swiggy.android.discovery.services.e;
import in.swiggy.android.discovery.services.j;
import in.swiggy.android.discovery.usecases.u1;
import in.swiggy.android.discovery.viewmodels.o;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.i;
import in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.compose.tooltip.DismissType;
import in.swiggy.android.dls.filterchip.dropdown.DropdownChip;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dochatbot.viewmodels.x;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryFragment;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.feature.collection.n;
import in.swiggy.android.feature.collection.navigation.q;
import in.swiggy.android.feature.home.bookinghud.f;
import in.swiggy.android.header_widget.tooltip_manager.DiscoveryTooltipType;
import in.swiggy.android.mndutils.navigation.y1;
import in.swiggy.android.mndutils.navigation.z;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41380a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f41380a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string;
        ThemeType themeType;
        ThemeType themeType2;
        Resources resources;
        DisplayMetrics displayMetrics;
        i0 onBackPressedDispatcher;
        int i2 = this.f41380a;
        int i3 = 6;
        int i4 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new a((in.swiggy.android.analytics.newrelic.b) obj);
            case 1:
                h hVar = (h) obj;
                hVar.f41552g.setValue(Boolean.TRUE);
                hVar.T3();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.discovery.analytics.a aVar = (in.swiggy.android.discovery.analytics.a) obj;
                DiscoveryFragment discoveryFragment = (DiscoveryFragment) aVar.b.get();
                return discoveryFragment == null ? aVar.f41631a : ((k) discoveryFragment.u1()).t4().H3;
            case 3:
                return Boolean.valueOf(!f.q(((in.swiggy.android.discovery.loader.a) obj).f42008a).f69592a);
            case 4:
                return (z0) ((e) obj).f42391a.t1();
            case 5:
                q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                in.swiggy.android.header_widget.tooltip_manager.b.a(DiscoveryTooltipType.LAT_LNG_CORRECTION);
                ((j) obj).invoke();
                return Unit.f87273a;
            case 6:
                return (f0) ((a0) obj).f42377a.t1();
            case 7:
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = (in.swiggy.android.accounts.fragmentservices.impl.e) obj;
                Object obj2 = ((dagger.a) eVar.f29599d).get();
                obj2.getClass();
                return kotlin.collections.a0.j((in.swiggy.android.discovery.tabs.transformers.a) eVar.b, (in.swiggy.android.discovery.tabs.transformers.a) eVar.f29598c, obj2);
            case 8:
                ConstraintLayout constraintLayout = (ConstraintLayout) obj;
                ComposeView composeView = in.swiggy.android.widget.grid.rxcards.view.di.b.f73033a;
                if (composeView != null) {
                    constraintLayout.post(new in.swiggy.android.commonsui.bindingadapters.b(9, composeView, constraintLayout));
                }
                return Unit.f87273a;
            case 9:
                return new in.swiggy.android.discovery.utils.j(new in.swiggy.android.pagination.d(new ArrayList(), BusinessLine.Food, new in.swiggy.android.discovery.fragment.c(29), new in.swiggy.android.discovery.utils.cache.c(i4), null), new com.mixpanel.android.util.b(((in.swiggy.android.discovery.utils.cache.d) obj).f43133h.f43177a), new u1(new androidx.compose.animation.graphics.res.e(i3)));
            case 10:
                return (AnalyticsData) obj;
            case 11:
                o oVar = (o) obj;
                in.swiggy.android.analytics.interfaces.a aVar2 = oVar.f43279d;
                MutableLiveData mutableLiveData = oVar.q;
                in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(oVar.s, "click-back-button", "-", 9999, "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, ""), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, oVar.f43283h), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "null")));
                if (cVarS != null) {
                    oVar.f43279d.d(cVarS);
                }
                boolean z = oVar.f43282g;
                MutableLiveData mutableLiveData2 = oVar.o;
                if (z) {
                    mutableLiveData2.setValue(new l(in.swiggy.android.feature.collection.navigation.e.f48093a));
                    mutableLiveData.setValue(new l(z.f57434a));
                } else {
                    mutableLiveData2.setValue(new l(q.f48117a));
                    mutableLiveData.setValue(new l(y1.f57429a));
                }
                return Unit.f87273a;
            case 12:
                SingleStepCustomizationFragment singleStepCustomizationFragment = (SingleStepCustomizationFragment) obj;
                Bundle bundle = singleStepCustomizationFragment.Z1;
                if (bundle != null) {
                    String str = SingleStepCustomizationFragment.r2;
                    string = bundle.getString("SingleStepCustomizationFragment.resThemeId");
                } else {
                    string = null;
                }
                if (Intrinsics.e(string, "GOURMET_DARK")) {
                    return ThemeType.GOURMET_DARK;
                }
                Object context = singleStepCustomizationFragment.getF30397e();
                in.swiggy.android.mxn_common.interfaces.c cVar = context instanceof in.swiggy.android.mxn_common.interfaces.c ? (in.swiggy.android.mxn_common.interfaces.c) context : null;
                String strH0 = cVar != null ? ((DoDigitalMenuActivity) cVar).H0() : null;
                in.swiggy.android.commons.utils.a aVar3 = singleStepCustomizationFragment.h2;
                if (aVar3 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar3).a();
                appTypeA.getClass();
                int i5 = in.swiggy.android.apputils.b.f30287a[appTypeA.ordinal()];
                if (i5 != 1) {
                    themeType = i5 != 2 ? ThemeType.DEFAULT : ThemeType.TOING;
                } else {
                    themeType = ThemeType.INSTAMART_LIGHT;
                }
                return in.swiggy.android.apputils.c.a(strH0, themeType);
            case 13:
                V2CustomizationHalfFragment v2CustomizationHalfFragment = (V2CustomizationHalfFragment) obj;
                Bundle bundle2 = v2CustomizationHalfFragment.Z1;
                if (Intrinsics.e(bundle2 != null ? bundle2.getString(V2CustomizationHalfFragment.r2) : null, "GOURMET_DARK")) {
                    return ThemeType.GOURMET_DARK;
                }
                Object context2 = v2CustomizationHalfFragment.getF30397e();
                in.swiggy.android.mxn_common.interfaces.c cVar2 = context2 instanceof in.swiggy.android.mxn_common.interfaces.c ? (in.swiggy.android.mxn_common.interfaces.c) context2 : null;
                String strH1 = cVar2 != null ? ((DoDigitalMenuActivity) cVar2).H0() : null;
                in.swiggy.android.commons.utils.a aVar4 = v2CustomizationHalfFragment.f2;
                if (aVar4 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar4).a();
                appTypeA2.getClass();
                int i6 = in.swiggy.android.apputils.b.f30287a[appTypeA2.ordinal()];
                if (i6 != 1) {
                    themeType2 = i6 != 2 ? ThemeType.DEFAULT : ThemeType.TOING;
                } else {
                    themeType2 = ThemeType.INSTAMART_LIGHT;
                }
                return in.swiggy.android.apputils.c.a(strH1, themeType2);
            case 14:
                in.swiggy.android.dish.reorder.a aVar5 = (in.swiggy.android.dish.reorder.a) obj;
                ButtonType buttonType = ButtonType.Tertiary;
                in.swiggy.android.mvvm.services.k kVar = aVar5.f43797g;
                if (kVar != null) {
                    return new in.swiggy.android.dls.button.c(buttonType, kVar.j(i.view_more_dishes_plural, aVar5.f43794d.f43734a), null, null, true, null, 224);
                }
                Intrinsics.l("resourcesService");
                throw null;
            case 15:
                in.swiggy.android.dish.search.d dVar = (in.swiggy.android.dish.search.d) obj;
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) dVar.f43823d).b.d();
                in.swiggy.android.mvvm.services.k kVar2 = dVar.f43824e;
                return Integer.valueOf(((iD - (kVar2.n(g.dimen_16dp) * 2)) - (kVar2.n(g.dimen_12dp) * 2)) / 3);
            case 16:
                in.swiggy.android.dish.search.e eVar2 = (in.swiggy.android.dish.search.e) obj;
                int iD2 = ((in.swiggy.android.commons.utils.contextservice.b) eVar2.f43829d).b.d() - (eVar2.f43830e.n(g.dimen_16dp) * 2);
                eVar2.f43832g.f((int) (((double) iD2) / 1.5d));
                return Integer.valueOf(iD2);
            case 17:
                Context context3 = ((DlsBottomHalfCard) obj).getF30397e();
                if (context3 != null && (resources = context3.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    i4 = displayMetrics.heightPixels;
                }
                return Integer.valueOf(i4);
            case 18:
                in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar2 = ((in.swiggy.android.dls.compose.inputfield.model.a) obj).f44393d;
                in.swiggy.android.dls.compose.inputfield.model.j jVar = hVar2 instanceof in.swiggy.android.dls.compose.inputfield.model.j ? (in.swiggy.android.dls.compose.inputfield.model.j) hVar2 : null;
                return Boolean.valueOf((jVar != null ? Integer.valueOf(jVar.f44401a) : null) != null);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.dls.compose.tooltip.i) obj).f44930j.invoke(DismissType.OUTSIDE_DISMISS);
                return Unit.f87273a;
            case 20:
                DropdownChip dropdownChip = (DropdownChip) obj;
                int i7 = DropdownChip.f45038k;
                dropdownChip.measure(0, 0);
                DropdownChip.l(dropdownChip, dropdownChip, dropdownChip.getMeasuredWidth());
                return Unit.f87273a;
            case 21:
                Function0 function0 = ((in.swiggy.android.dls.titleBar.state.j) obj).f45304d;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 22:
                ((n) obj).invoke(Boolean.TRUE);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.dobookinglist.viewmodels.a aVar6 = (in.swiggy.android.dobookinglist.viewmodels.a) obj;
                String str2 = aVar6.f45360d;
                str2.getClass();
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("-", str2);
                aVar6.f45365i.f(false);
                aVar6.R3();
                return Unit.f87273a;
            case 24:
                ((x) obj).R.f(false);
                return Unit.f87273a;
            case 25:
                CombinedInventoryFragment combinedInventoryFragment = (CombinedInventoryFragment) obj;
                int i8 = CombinedInventoryFragment.e1;
                in.swiggy.android.docombinedinventory.viewmodels.a aVar7 = (in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment.u1();
                in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f45748i;
                if (aVar8 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                in.swiggy.android.commons.utils.gson.c cVar3 = aVar7.f45752m;
                if (cVar3 == null) {
                    Intrinsics.l("gson");
                    throw null;
                }
                aVar8.d(aVar8.s(aVar7.j(), "go-back", "back-click", 9999, cVar3.c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, aVar7.u))), ((in.swiggy.android.docombinedinventory.factories.a) aVar7.W3().get()).d()));
                FragmentActivity activity = combinedInventoryFragment.getActivity();
                if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher.c();
                }
                return Unit.f87273a;
            case 26:
                in.swiggy.android.docombinedinventory.viewmodels.a aVar9 = (in.swiggy.android.docombinedinventory.viewmodels.a) obj;
                in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("-", "DO-DealSelection");
                aVar9.J.f(false);
                aVar9.b4();
                aVar9.R3();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.docombinedinventory.viewmodels.a aVar10 = ((in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) obj).f45778h;
                if (aVar10 != null) {
                    ObservableInt observableInt = aVar10.U;
                    observableInt.f(aVar10.G);
                    observableInt.b();
                }
                return Unit.f87273a;
            case 28:
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g gVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g) obj;
                in.swiggy.android.analytics.newrelic.b bVar3 = gVar.f45760c;
                if (bVar3 != null) {
                    bVar3.a("combined_inv_empty_offer_error", gVar.P0());
                    return Unit.f87273a;
                }
                Intrinsics.l("newrelicUtils");
                throw null;
            default:
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k kVar3 = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) obj;
                CTA ctaB = kVar3.f45807d.a().b();
                in.swiggy.android.repositories.interfaces.a aVar11 = kVar3.f45810g;
                if (aVar11 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                if (((in.swiggy.android.repositories.saveablecontexts.f) aVar11).T()) {
                    String link = ctaB != null ? ctaB.getLink() : null;
                    if (link != null && !StringsKt.T(link)) {
                        in.swiggy.android.listingkit.interfaces.k kVar4 = kVar3.f45812i;
                        if (kVar4 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k.v(kVar4, ctaB.getType(), ctaB.getLink(), null, 4);
                        kVar3.R3((Pair) in.swiggy.android.docombinedinventory.usecase.a.b.f87960a.getValue(), false);
                    }
                } else {
                    in.swiggy.android.listingkit.interfaces.k kVar5 = kVar3.f45812i;
                    if (kVar5 == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    in.swiggy.android.listingkit.interfaces.k.v(kVar5, "login", null, null, 6);
                }
                return Unit.f87273a;
        }
    }
}
