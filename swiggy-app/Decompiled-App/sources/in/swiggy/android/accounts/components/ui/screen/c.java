package in.swiggy.android.accounts.components.ui.screen;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.w;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commonsui.view.video.ExoPlayerVideoViewHandler;
import in.swiggy.android.databinding.r1;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodigitalmenu.viewmodel.l0;
import in.swiggy.android.dodigitalmenu.viewmodel.m0;
import in.swiggy.android.mxn.databinding.m2;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EdpEntityMastHeadWidgetItem;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.android.pnrscan.IrctcPnrScanErrorFragment;
import in.swiggy.android.pnrscan.x;
import in.swiggy.android.supertooltips.ToolTipRelativeLayout;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.view.DineoutScenesToolbar;
import in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetListItemComponent;
import in.swiggy.android.widget.instamart.item.component.BaseItemV4Component;
import in.swiggy.android.widget.instamart.item.component.FestiveYGTIComponent;
import in.swiggy.android.widget.instamart.item.component.ValuePerceptionItem;
import in.swiggy.android.widget.instamart.item.component.YGTIV2Component;
import in.swiggy.android.widget.instamart.item.component.c1;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget_item_dinersone_restaurant.view.DineoutRestaurantListingItemV2;
import in.swiggy.android.widget_item_dinersone_restaurant.view.featured.ui.FeaturedDineoutRXListingItem;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToing;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingBoldV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItem;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItemValueOffer;
import in.swiggy.dls.componentkit.menuitem.e0;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.ContentBlockV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import in.swiggy.dls.im.componentkit.items.n0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29500a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29501c;

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f29500a = i2;
        this.b = obj;
        this.f29501c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        in.swiggy.android.dinersone.ui.scenes.a aVar;
        AnalyticsData analyticsData;
        in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n nVar;
        AppCompatImageView appCompatImageView;
        int i2 = this.f29500a;
        String str2 = "";
        Object obj = this.f29501c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj2;
                Function0 function1 = (Function0) obj;
                if (function0 == null) {
                    function1.invoke();
                } else {
                    function0.invoke();
                }
                break;
            case 1:
                ExoPlayerVideoViewHandler.initFullScreenClickAction$lambda$0$0((ExoPlayerVideoViewHandler) obj, (Function0) obj2, view);
                break;
            case 2:
                in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVar2 = (in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a) obj;
                ((Function0) obj2).invoke();
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = aVar2.f39134h;
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar4 = ((in.swiggy.android.crosspollination.feature.bottommediasheet.e) aVar3.f73384d).f39141h;
                in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar5 = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) aVar3.f73383c;
                String id = aVar5.getId();
                String str3 = (String) aVar3.b;
                String strH = aVar5.h();
                String widgetId = aVar5.getWidgetId();
                String requestId = aVar5.getRequestId();
                requestId.getClass();
                in.swiggy.android.analytics.interfaces.a aVar6 = aVar4.f39125a;
                String string = new z(p0.g(new Pair("engagementId", kotlinx.serialization.json.m.c(str3)), new Pair("Event_type", kotlinx.serialization.json.m.c("Click_CTA")))).toString();
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                aVar4.f39125a.d(aVar6.s(strH, "click-animation", id, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
                aVar2.f39131e.invoke();
                break;
            case 3:
                ContentBlockV2 contentBlockV2 = (ContentBlockV2) obj2;
                Function2 function2 = (Function2) obj;
                String strM = w.m(contentBlockV2.f81594a.f79601a, " ", contentBlockV2.b.f79601a);
                CtaBlock ctaBlock = contentBlockV2.f81596d;
                if (ctaBlock != null && (str = ctaBlock.b) != null) {
                    str2 = str;
                }
                function2.invoke(str2, strM);
                break;
            case 4:
                Facet facet = (Facet) obj2;
                in.swiggy.android.dinersone.dineoutHalfCard.e eVar = (in.swiggy.android.dinersone.dineoutHalfCard.e) obj;
                if (facet != null && (aVar = (in.swiggy.android.dinersone.ui.scenes.a) eVar.f41545f) != null) {
                    aVar.invoke(facet);
                    break;
                }
                break;
            case 5:
                in.swiggy.android.dochatbot.adapter.b bVar = (in.swiggy.android.dochatbot.adapter.b) obj2;
                in.swiggy.android.dochatbot.model.d dVar = (in.swiggy.android.dochatbot.model.d) obj;
                DlsTextView dlsTextView = bVar.v.x;
                dlsTextView.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(dlsTextView, Haptic.Neutral);
                dVar.f45538c.invoke(dVar.f45537a, Integer.valueOf(bVar.u));
                break;
            case 6:
                in.swiggy.android.dodigitalmenu.adapters.a aVar7 = (in.swiggy.android.dodigitalmenu.adapters.a) obj2;
                in.swiggy.android.dodigitalmenu.model.m mVar = (in.swiggy.android.dodigitalmenu.model.m) obj;
                l0 l0Var = aVar7.w;
                if (l0Var != null && (analyticsData = mVar.o) != null) {
                    m0 m0Var = l0Var.f46444a;
                    try {
                        String context = analyticsData.getContext();
                        if (context == null) {
                            context = "{}";
                        }
                        String strA = m0.a(m0Var, context);
                        in.swiggy.android.analytics.interfaces.a aVar8 = m0Var.f46455f;
                        String screenName = analyticsData.getScreenName();
                        String clickObjectName = analyticsData.getClickObjectName();
                        String str4 = clickObjectName == null ? "" : clickObjectName;
                        String value = analyticsData.getValue();
                        if (value == null) {
                            value = mVar.b;
                        }
                        m0Var.f46455f.d(aVar8.f(mVar.p, screenName, str4, value, strA));
                        break;
                    } catch (Exception unused) {
                    }
                }
                aVar7.v.invoke(mVar.f45985d, mVar.f45983a);
                break;
            case 7:
                ((in.swiggy.android.dogallery.ui.d) ((in.swiggy.android.dogallery.ui.i) obj2).f47128i).invoke(Integer.valueOf(((in.swiggy.android.dogallery.ui.h) obj).p()));
                break;
            case 8:
                ((in.swiggy.android.supertooltips.b) obj2).b();
                ToolTipRelativeLayout toolTipRelativeLayout = ((in.swiggy.android.feature.collection.service.g) obj).a().Z1;
                toolTipRelativeLayout.setVisibility(8);
                toolTipRelativeLayout.setOnClickListener(null);
                break;
            case 9:
                ((in.swiggy.android.supertooltips.b) obj2).b();
                ((in.swiggy.android.food.services.a) obj).s();
                break;
            case 10:
                CTA cta = (CTA) obj;
                in.swiggy.android.fragments.actionButton.b bVar2 = (in.swiggy.android.fragments.actionButton.b) ((in.swiggy.android.dogallery.ui.i) obj2).f47128i;
                if (bVar2 != null) {
                    bVar2.invoke(cta);
                }
                break;
            case 11:
                io.reactivex.functions.b bVar3 = (io.reactivex.functions.b) obj2;
                View view2 = (View) obj;
                if (bVar3 != null) {
                    try {
                        bVar3.accept(view2);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                break;
            case 12:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = (in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) obj2;
                View view3 = (View) obj;
                if (gVar != null && (nVar = ((m2) gVar.b).H) != null) {
                    view3.getClass();
                    nVar.x1 = new WeakReference(view3);
                    nVar.d1();
                    break;
                }
                break;
            case 13:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e eVar2 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e) obj;
                in.swiggy.android.mxn.feature.home.video.f fVar = ((EdpEntityMastHeadWidgetItem) obj2).f58503e;
                if (fVar != null) {
                    fVar.e();
                }
                eVar2.invoke();
                break;
            case 14:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e eVar3 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.e) obj;
                in.swiggy.android.mxn.feature.home.video.f fVar2 = ((EntityMastHeadWidgetItem) obj2).videoViewModel;
                if (fVar2 != null) {
                    fVar2.e();
                }
                eVar3.invoke();
                break;
            case 15:
                IrctcPnrScanErrorFragment irctcPnrScanErrorFragment = (IrctcPnrScanErrorFragment) obj2;
                x xVar = (x) obj;
                boolean z = xVar instanceof in.swiggy.android.pnrscan.p;
                if (z || (xVar instanceof in.swiggy.android.pnrscan.r) || (xVar instanceof in.swiggy.android.pnrscan.s) || (xVar instanceof in.swiggy.android.pnrscan.w) || (xVar instanceof in.swiggy.android.pnrscan.m) || (xVar instanceof in.swiggy.android.pnrscan.u) || (xVar instanceof in.swiggy.android.pnrscan.t) || (xVar instanceof in.swiggy.android.pnrscan.n) || (xVar instanceof in.swiggy.android.pnrscan.l)) {
                    in.swiggy.android.pnrscan_kit.a aVarD1 = irctcPnrScanErrorFragment.D1();
                    if (aVarD1 != null) {
                        in.swiggy.android.pnrscan_kit.a.a(aVarD1, "upload_again");
                    }
                } else if ((xVar instanceof in.swiggy.android.pnrscan.o) || (xVar instanceof in.swiggy.android.pnrscan.v) || (xVar instanceof in.swiggy.android.pnrscan.q)) {
                    in.swiggy.android.pnrscan_kit.a aVarD2 = irctcPnrScanErrorFragment.D1();
                    if (aVarD2 != null) {
                        in.swiggy.android.pnrscan_kit.a.a(aVarD2, "system_settings");
                    }
                } else {
                    androidx.work.impl.model.p.j();
                }
                if (z || (xVar instanceof in.swiggy.android.pnrscan.r) || (xVar instanceof in.swiggy.android.pnrscan.s) || (xVar instanceof in.swiggy.android.pnrscan.w) || (xVar instanceof in.swiggy.android.pnrscan.m) || (xVar instanceof in.swiggy.android.pnrscan.u) || (xVar instanceof in.swiggy.android.pnrscan.t) || (xVar instanceof in.swiggy.android.pnrscan.n) || (xVar instanceof in.swiggy.android.pnrscan.l)) {
                    in.swiggy.android.pnrscan_kit.b bVarE1 = irctcPnrScanErrorFragment.E1();
                    if (bVarE1 != null) {
                        bVarE1.k();
                    }
                } else if ((xVar instanceof in.swiggy.android.pnrscan.o) || (xVar instanceof in.swiggy.android.pnrscan.v) || (xVar instanceof in.swiggy.android.pnrscan.q)) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, irctcPnrScanErrorFragment.requireContext().getPackageName(), null));
                    irctcPnrScanErrorFragment.startActivity(intent);
                } else {
                    androidx.work.impl.model.p.j();
                }
                irctcPnrScanErrorFragment.dismissAllowingStateLoss();
                break;
            case 16:
                Function0 function3 = (Function0) obj2;
                r1 r1Var = ((DineoutScenesToolbar) obj).U;
                if (r1Var != null && (appCompatImageView = r1Var.x) != null) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(appCompatImageView, Haptic.Strong);
                }
                if (function3 != null) {
                    function3.invoke();
                }
                break;
            case 17:
                in.swiggy.android.widget.clustercard.databinding.b bVar4 = (in.swiggy.android.widget.clustercard.databinding.b) obj;
                in.swiggy.android.widget.clustercard.itemwidget.j jVar = ((ItemWidgetListItemComponent) obj2).f69322c;
                if (jVar != null) {
                    in.swiggy.android.widget.clustercard.itemwidget.t tVar = jVar.f69377f;
                    View view4 = bVar4.f69272a;
                    view4.getClass();
                    tVar.invoke(view4);
                }
                break;
            case 18:
                BaseItemV4Component baseItemV4Component = (BaseItemV4Component) obj;
                int i3 = BaseItemV4Component.v;
                Function1 function4 = ((n0) obj2).s;
                if (function4 != null) {
                    function4.invoke(baseItemV4Component);
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int i4 = FestiveYGTIComponent.f73771c;
                ((Function1) obj2).invoke((FestiveYGTIComponent) obj);
                break;
            case 20:
                int i5 = ValuePerceptionItem.f73870d;
                ((c1) obj2).f73907k.invoke((ValuePerceptionItem) obj);
                break;
            case 21:
                YGTIV2Component yGTIV2Component = (YGTIV2Component) obj2;
                in.swiggy.android.widget.grid.meals.view.di.a.C(yGTIV2Component.b.f79072e, yGTIV2Component.f73873a);
                Function1 function5 = ((n0) obj).s;
                if (function5 != null) {
                    function5.invoke(yGTIV2Component);
                }
                break;
            case 22:
                DineoutRestaurantListingItemV2 dineoutRestaurantListingItemV2 = (DineoutRestaurantListingItemV2) obj2;
                View view5 = dineoutRestaurantListingItemV2.f79342f.f10142e;
                view5.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view5, dineoutRestaurantListingItemV2.b);
                ((in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a) obj).z.invoke();
                break;
            case 23:
                FeaturedDineoutRXListingItem featuredDineoutRXListingItem = (FeaturedDineoutRXListingItem) obj2;
                View view6 = featuredDineoutRXListingItem.f79353c.f10142e;
                view6.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view6, featuredDineoutRXListingItem.f79352a);
                ((in.swiggy.android.widget_item_dinersone_restaurant.h) obj).invoke();
                break;
            case 24:
                in.swiggy.android.dinersone.dineoutHalfCard.e eVar4 = (in.swiggy.android.dinersone.dineoutHalfCard.e) obj;
                int iP = ((in.swiggy.dls.common_component_kit.radialfilterwidget.adapter.a) obj2).p();
                if (iP != -1) {
                    a0 a0Var = (a0) eVar4.f41546g;
                    Object obj3 = ((ArrayList) eVar4.f41545f).get(iP);
                    obj3.getClass();
                    a0Var.invoke(obj3);
                }
                break;
            case 25:
                RecommendedDishFirstRevampedItemToing.l((RecommendedDishFirstRevampedItemToing) obj, (Function0) obj2);
                break;
            case 26:
                RecommendedDishFirstRevampedItemToingBoldV2.l((RecommendedDishFirstRevampedItemToingBoldV2) obj, (Function0) obj2);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                RecommendedDishFirstRevampedItemToingV2.l((RecommendedDishFirstRevampedItemToingV2) obj, (Function0) obj2);
                break;
            case 28:
                RecommendedMenuItem recommendedMenuItem = (RecommendedMenuItem) obj2;
                in.swiggy.android.widget.grid.meals.view.di.a.C(recommendedMenuItem.f80996a.y, recommendedMenuItem.f80998d);
                ((e0) obj).f81053d.invoke();
                break;
            default:
                RecommendedMenuItemValueOffer recommendedMenuItemValueOffer = (RecommendedMenuItemValueOffer) obj2;
                in.swiggy.android.widget.grid.meals.view.di.a.C(recommendedMenuItemValueOffer.f81000a.v, recommendedMenuItemValueOffer.f81002d);
                ((e0) obj).f81053d.invoke();
                break;
        }
    }

    public /* synthetic */ c(int i2, Object obj, Function0 function0) {
        this.f29500a = i2;
        this.f29501c = obj;
        this.b = function0;
    }
}
