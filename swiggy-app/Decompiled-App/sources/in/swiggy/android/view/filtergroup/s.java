package in.swiggy.android.view.filtergroup;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.camera.camera2.internal.f2;
import androidx.databinding.ObservableBoolean;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerEntity;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerLogoStyle;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Style;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.cart.crouton.compose.z;
import in.swiggy.android.widget.compose.kit.q0;
import in.swiggy.android.widget.instamart.item.component.BxGyFreebieComponent;
import in.swiggy.android.widget.instamart.item.component.ItemPassComponentPriceFirst;
import in.swiggy.android.widget.instamart.item.component.OpenItemV3CrossSellComponent;
import in.swiggy.android.widget.instamart.item.component.OpenItemV4ComponentPriceFirst;
import in.swiggy.android.widget.instamart.item.component.SwitchItemAnimationOverlayView;
import in.swiggy.android.widget.instamart.item.component.ThemedOpenItemV4ComponentPriceFirst;
import in.swiggy.android.widget.instamart.item.component.x0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.deals.datamodels.CtaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68255a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i2) {
        this.f68255a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Dimension width;
        Dimension height;
        int i2 = this.f68255a;
        boolean z = false;
        z = false;
        boolean z2 = false;
        z = false;
        in.swiggy.android.rive.j jVar = null;
        fValueOf = null;
        Float fValueOf = null;
        jVar = null;
        boolean zO = true;
        Object obj = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.menupage.widgetviewmodel.n nVar = (in.swiggy.android.menupage.widgetviewmodel.n) obj;
                Integer num = (Integer) nVar.b.b;
                if (num != null) {
                    nVar.a(num.intValue());
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.view.snowfall.d dVar = (in.swiggy.android.view.snowfall.d) obj;
                ObservableBoolean observableBoolean = dVar.f68333e;
                if (dVar.f68337i) {
                    observableBoolean.f(true);
                    observableBoolean.b();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.viewmodelfactoryutils.b bVar = (in.swiggy.android.viewmodelfactoryutils.b) obj;
                boolean zA = ((in.swiggy.android.config.c) bVar.f68370c).a("entity_instrumentation_xp_key", com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                boolean zG0 = com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) bVar.b).a());
                if (zA && zG0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                in.swiggy.android.viewmodelfactoryutils.d dVar2 = (in.swiggy.android.viewmodelfactoryutils.d) obj;
                dagger.a aVar = dVar2.f68382m;
                if (aVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                String string = ((in.swiggy.android.mvvm.services.k) aVar.get()).getString(in.swiggy.android.viewmodelfactoryutils.k.onboarding_login_with_phn_num);
                dagger.a aVar2 = dVar2.f68382m;
                if (aVar2 != null) {
                    return kotlinx.coroutines.flow.i.a(new in.swiggy.android.dlsutils.state.a(string, ((in.swiggy.android.mvvm.services.k) aVar2.get()).getString(in.swiggy.android.viewmodelfactoryutils.k.onboarding_login_with_phn_num), null, null, null, null, null, null, null, BusinessLine.Instamart, ThemeColorMode.InstamartLight, AppType.Instamart, ThemeType.INSTAMART_LIGHT, 69616));
                }
                Intrinsics.l("resourcesService");
                throw null;
            case 4:
                return Boolean.valueOf(((in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.g) obj).b);
            case 5:
                ((in.swiggy.android.composer.feature.remindNudge.d) obj).invoke("click-meal-item");
                return Unit.f87273a;
            case 6:
                in.swiggy.android.widget.background.layout.compose.factory.d dVar3 = (in.swiggy.android.widget.background.layout.compose.factory.d) obj;
                in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar = dVar3.v;
                if (eVar != null && (eVar.c() != null || eVar.b() != null || !eVar.d().isEmpty())) {
                    if (dVar3.w && dVar3.f68997m) {
                        z2 = true;
                    }
                    jVar = new in.swiggy.android.rive.j(z2, eVar.d(), new a0(dVar3, 7));
                }
                return jVar;
            case 7:
                return Boolean.valueOf(((z) obj).b.w());
            case 8:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar2 = (in.swiggy.android.widget.clustercard.itemwidget.factory.b) obj;
                dagger.a aVar3 = bVar2.f69364e;
                if (aVar3 == null) {
                    Intrinsics.l("imCart");
                    throw null;
                }
                Object obj2 = aVar3.get();
                obj2.getClass();
                y yVar = (y) obj2;
                dagger.a aVar4 = bVar2.f69365f;
                if (aVar4 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) aVar4.get();
                dagger.a aVar5 = bVar2.f69366g;
                if (aVar5 == null) {
                    Intrinsics.l("lynxSharedPreferences");
                    throw null;
                }
                Object obj3 = aVar5.get();
                obj3.getClass();
                return new in.swiggy.android.imCart.listeners.j(yVar, kVar, (SharedPreferences) obj3);
            case 9:
                return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(((in.swiggy.android.widget.clustercard.itemwidget.tab.b) obj).f69392c).f69592a);
            case 10:
                in.swiggy.android.widget.clustercard.itemwidget.tab.d dVar4 = (in.swiggy.android.widget.clustercard.itemwidget.tab.d) obj;
                in.swiggy.android.commonsui.utils.dls.j jVar2 = dVar4.f69397d;
                BusinessLine businessLine = BusinessLine.Instamart;
                in.swiggy.android.mvvm.services.k kVar2 = dVar4.f69396c;
                return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_28dp)), Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_28dp)), false, false, 994);
            case 11:
                SeparatorStyle separatorStyle = ((in.swiggy.android.widget.commons.i) obj).f69581a;
                return Boolean.valueOf((separatorStyle != null ? separatorStyle.getStyle() : null) == Style.DASHED);
            case 12:
                Set set = ((in.swiggy.android.widget.compose.factory.a) obj).f69833a;
                ArrayList<Map.Entry> arrayList = new ArrayList();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    f0.u(((q0) it.next()).b().entrySet(), arrayList);
                }
                int iA = o0.a(b0.q(arrayList, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Map.Entry entry : arrayList) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                return linkedHashMap;
            case 13:
                in.swiggy.android.widget.dynamic.banner.compose.factory.a aVar6 = (in.swiggy.android.widget.dynamic.banner.compose.factory.a) obj;
                DynamicBannerEntity dynamicBannerEntity = aVar6.f71083a;
                DynamicBannerLogoStyle logoStyle = dynamicBannerEntity.getLogoStyle();
                WidgetMargin margin = logoStyle != null ? logoStyle.getMargin() : null;
                DoTextInfoV2 doTextInfoV2C = g0.c(dynamicBannerEntity.getTitle());
                DoTextInfoV2 doTextInfoV2C2 = g0.c(dynamicBannerEntity.getText());
                DoTextInfoV2 doTextInfoV2C3 = g0.c(dynamicBannerEntity.getSubText());
                String iconUrl = dynamicBannerEntity.getIconUrl();
                if (iconUrl == null) {
                    iconUrl = "";
                }
                in.swiggy.android.dls.imageloading.e eVarG = aVar6.g(iconUrl);
                CTA action = dynamicBannerEntity.getAction();
                if (action != null) {
                    action.getText();
                    action.getLink();
                    CtaType.Primary.getClass();
                }
                String backgroundImageId = dynamicBannerEntity.getBackgroundImageId();
                if (backgroundImageId == null) {
                    backgroundImageId = "";
                }
                in.swiggy.android.dls.imageloading.e eVarG2 = aVar6.g(backgroundImageId);
                DoTextInfoV2 doTextInfoV2C4 = g0.c(dynamicBannerEntity.getFooter());
                LogoCtx logo = dynamicBannerEntity.getLogo();
                String logo2 = logo != null ? logo.getLogo() : null;
                in.swiggy.android.dls.imageloading.e eVarG3 = aVar6.g(logo2 != null ? logo2 : "");
                DynamicBannerLogoStyle logoStyle2 = dynamicBannerEntity.getLogoStyle();
                Float fValueOf2 = (logoStyle2 == null || (height = logoStyle2.getHeight()) == null) ? null : Float.valueOf(height.getValue());
                DynamicBannerLogoStyle logoStyle3 = dynamicBannerEntity.getLogoStyle();
                if (logoStyle3 != null && (width = logoStyle3.getWidth()) != null) {
                    fValueOf = Float.valueOf(width.getValue());
                }
                return new in.swiggy.dls.componentkit.eatapp.datamodel.a(doTextInfoV2C, doTextInfoV2C2, doTextInfoV2C3, eVarG, eVarG2, doTextInfoV2C4, eVarG3, new in.swiggy.dls.componentkit.eatapp.datamodel.b(fValueOf2, fValueOf, new in.swiggy.dls.common_component_kit.model.l(margin != null ? margin.getStart() : 0, margin != null ? margin.getTop() : 0, margin != null ? margin.getEnd() : 0, margin != null ? margin.getBottom() : 0)));
            case 14:
                try {
                    String value = ((in.swiggy.android.widget.grid.compose.factory.a) obj).f71582i.getValue("enable_cart_comparison_srw_logic");
                    if (value == null) {
                        value = "true";
                    }
                    zO = com.facebook.appevents.j.O(value, true);
                    break;
                } catch (Exception unused) {
                }
                return Boolean.valueOf(zO);
            case 15:
                int size = ((kotlinx.collections.immutable.b) obj).size();
                return Integer.valueOf(size >= 1 ? size : 1);
            case 16:
                return Boolean.valueOf(((in.swiggy.android.widget.grid.restaurant.collection.item.compose.factory.b) obj).b);
            case 17:
                return com.airbnb.lottie.compose.a.h(((in.swiggy.android.widget.grid.rxcards.factory.b) obj).f72944f, "fmp_rig_ads", false);
            case 18:
                return Boolean.valueOf(((in.swiggy.android.widget.grid.rxcards.favourite.d) obj).w);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.griddishfirst.e eVar2 = (in.swiggy.android.widget.griddishfirst.e) obj;
                in.swiggy.android.commonsui.utils.dls.i iVarK = eVar2.k();
                dagger.a aVar7 = eVar2.M;
                if (aVar7 == null) {
                    Intrinsics.l("dwBadgeImageUrlBuilder");
                    throw null;
                }
                Object obj4 = aVar7.get();
                obj4.getClass();
                in.swiggy.android.dynamicwidget.common.d dVar5 = (in.swiggy.android.dynamicwidget.common.d) obj4;
                dagger.a aVar8 = eVar2.N;
                if (aVar8 == null) {
                    Intrinsics.l("dwRelativeImageUrlBuilder");
                    throw null;
                }
                Object obj5 = aVar8.get();
                obj5.getClass();
                in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj5;
                dagger.a aVar9 = eVar2.O;
                if (aVar9 == null) {
                    Intrinsics.l("dwVideoUrlBuilder");
                    throw null;
                }
                Object obj6 = aVar9.get();
                obj6.getClass();
                in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj6;
                dagger.a aVar10 = eVar2.P;
                if (aVar10 == null) {
                    Intrinsics.l("dynamicWidgetRepository");
                    throw null;
                }
                Object obj7 = aVar10.get();
                obj7.getClass();
                in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj7;
                dagger.a aVar12 = eVar2.Q;
                if (aVar12 == null) {
                    Intrinsics.l("newRelic");
                    throw null;
                }
                Object obj8 = aVar12.get();
                obj8.getClass();
                in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj8;
                dagger.a aVar13 = eVar2.R;
                if (aVar13 == null) {
                    Intrinsics.l("dwVideoRequirementsProvider");
                    throw null;
                }
                Object obj9 = aVar13.get();
                obj9.getClass();
                in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj9;
                in.swiggy.android.analytics.interfaces.a aVar14 = eVar2.f73063f;
                in.swiggy.android.listingkit.interfaces.k kVarE = eVar2.e();
                dagger.a aVar15 = eVar2.S;
                if (aVar15 == null) {
                    Intrinsics.l("lottiePlaceholderLoader");
                    throw null;
                }
                Object obj10 = aVar15.get();
                obj10.getClass();
                in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj10;
                dagger.a aVar16 = eVar2.T;
                if (aVar16 == null) {
                    Intrinsics.l("analyticsDelegator");
                    throw null;
                }
                Object obj11 = aVar16.get();
                obj11.getClass();
                return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVarK, dVar5, bVar3, bVar4, aVar11, bVar5, hVar, aVar14, kVarE, cVar, (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj11, eVar2.n());
            case 20:
                return ((in.swiggy.android.widget.im.cross.sell.compose.factory.b) obj).f73465d;
            case 21:
                return Boolean.valueOf(in.swiggy.android.feature.home.bookinghud.f.q(((in.swiggy.android.widget.instamart.grid.viewModel.section.j) obj).n.b.f74126d).b);
            case 22:
                BxGyFreebieComponent bxGyFreebieComponent = (BxGyFreebieComponent) obj;
                int i3 = BxGyFreebieComponent.y;
                return bxGyFreebieComponent;
            case 23:
                int i4 = BxGyFreebieComponent.y;
                ((in.swiggy.dls.im.componentkit.items.b) obj).getClass();
                return Unit.f87273a;
            case 24:
                ItemPassComponentPriceFirst itemPassComponentPriceFirst = (ItemPassComponentPriceFirst) obj;
                int i5 = ItemPassComponentPriceFirst.A;
                return itemPassComponentPriceFirst;
            case 25:
                return OpenItemV3CrossSellComponent.l((OpenItemV3CrossSellComponent) obj);
            case 26:
                OpenItemV4ComponentPriceFirst openItemV4ComponentPriceFirst = (OpenItemV4ComponentPriceFirst) obj;
                int i6 = OpenItemV4ComponentPriceFirst.y;
                return openItemV4ComponentPriceFirst;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                int i7 = SwitchItemAnimationOverlayView.z;
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2 = ((x0) obj).f74117c;
                if (cVar2 != null) {
                    cVar2.b();
                }
                return Unit.f87273a;
            case 28:
                ThemedOpenItemV4ComponentPriceFirst themedOpenItemV4ComponentPriceFirst = (ThemedOpenItemV4ComponentPriceFirst) obj;
                int i8 = ThemedOpenItemV4ComponentPriceFirst.B;
                return themedOpenItemV4ComponentPriceFirst;
            default:
                return new in.swiggy.android.widget.instamart.item.component.h((Context) ((f2) obj).f1067a);
        }
    }
}
