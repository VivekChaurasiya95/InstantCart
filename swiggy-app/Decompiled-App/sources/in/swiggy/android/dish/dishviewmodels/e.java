package in.swiggy.android.dish.dishviewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.MastheadV2Item;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.TitleFontItem;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43534a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f43534a = i2;
        this.b = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.dls.imageloading.e eVar;
        in.swiggy.android.dls.imageloading.e eVar2;
        in.swiggy.android.listingkit.utils.c cVar;
        ArrayList mediaCardList;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.b bVar;
        ContainerStyleV2 containerStyleV2;
        CornerRadius cornerRadius;
        ContainerStyleV2 containerStyleV3;
        FavouriteItemStyle dimension;
        int i2 = this.f43534a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = fVar.o;
                Lazy lazy2 = fVar.n;
                in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVar = fVar.f43547a;
                TitleFontItem titleFontItemF = aVar.f();
                if (titleFontItemF != null) {
                    eVar = titleFontItemF.getFontImageUrl().length() > 0 ? new in.swiggy.android.dls.imageloading.e(titleFontItemF.getFontImageUrl(), (in.swiggy.android.dls.imageloading.h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a()) : null;
                } else {
                    eVar = null;
                }
                MastheadV2Item mastheadV2ItemE = aVar.e();
                if (mastheadV2ItemE != null) {
                    in.swiggy.android.tejas.feature.menu.itemcategory.models.b bVar2 = (in.swiggy.android.tejas.feature.menu.itemcategory.models.b) CollectionsKt.firstOrNull(mastheadV2ItemE.getMediaCardList());
                    eVar2 = bVar2 != null ? new in.swiggy.android.dls.imageloading.e(bVar2.c(), (in.swiggy.android.dls.imageloading.h) lazy2.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a()) : null;
                } else {
                    eVar2 = null;
                }
                MastheadV2Item mastheadV2ItemE2 = aVar.e();
                if (mastheadV2ItemE2 == null || (containerStyleV3 = mastheadV2ItemE2.getContainerStyleV2()) == null || (dimension = containerStyleV3.getDimension()) == null) {
                    cVar = null;
                } else {
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.f43553h;
                    if (cVar2 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    cVar = new in.swiggy.android.listingkit.utils.c(cVar2, dimension.getWidth(), dimension.getHeight(), new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                }
                MastheadV2Item mastheadV2ItemE3 = aVar.e();
                in.swiggy.dls.common_component_kit.model.CornerRadius cornerRadius2 = (mastheadV2ItemE3 == null || (containerStyleV2 = mastheadV2ItemE3.getContainerStyleV2()) == null || (cornerRadius = containerStyleV2.getCornerRadius()) == null) ? null : new in.swiggy.dls.common_component_kit.model.CornerRadius(Float.valueOf(cornerRadius.getTopLeft()), Float.valueOf(cornerRadius.getTopRight()), Float.valueOf(cornerRadius.getBottomLeft()), Float.valueOf(cornerRadius.getBottomRight()));
                float fC = cVar != null ? cVar.c() : 30;
                Boolean bool = (Boolean) kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new DigitalMenuMastHeadViewModel$createDataModel$isMxNView$1(fVar, null));
                bool.getClass();
                MastheadV2Item mastheadV2ItemE4 = aVar.e();
                fVar.q = (mastheadV2ItemE4 == null || (mediaCardList = mastheadV2ItemE4.getMediaCardList()) == null || (bVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.b) CollectionsKt.firstOrNull(mediaCardList)) == null) ? null : bVar.b();
                String strC = aVar.c();
                in.swiggy.android.listingkit.utils.c cVar3 = cVar;
                int iD = cVar3 != null ? cVar3.d() : 0;
                in.swiggy.android.commons.utils.contextservice.c cVar4 = fVar.f43553h;
                if (cVar4 != null) {
                    return new in.swiggy.dls.common_component_kit.model.j(strC, eVar, aVar.g(), eVar2, new in.swiggy.dls.common_component_kit.model.g(iD, (int) in.swiggy.android.utils.k.d(fC, cVar4)), cornerRadius2, bool, Boolean.FALSE, 224);
                }
                Intrinsics.l("contextService");
                throw null;
            case 1:
                if (fVar.f43551f != null) {
                    return Unit.f87273a;
                }
                return null;
            case 2:
                in.swiggy.android.commonsui.utils.dls.j jVar = fVar.f43554i;
                if (jVar != null) {
                    return in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Food, null, null, false, false, 1022);
                }
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            case 3:
                in.swiggy.android.commonsui.utils.dls.i iVar = fVar.f43555j;
                if (iVar != null) {
                    return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 30);
                }
                Intrinsics.l("dlsImageLoader");
                throw null;
            default:
                CTA cta = fVar.q;
                if (cta == null) {
                    return null;
                }
                String link = cta.getLink();
                if (link != null && link.length() != 0) {
                    AnalyticsData analyticsDataI0 = fVar.I0();
                    if (analyticsDataI0 != null) {
                        in.swiggy.android.analytics.interfaces.a aVar2 = fVar.f43556k;
                        if (aVar2 == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        String screenName = analyticsDataI0.getScreenName();
                        String clickObjectName = analyticsDataI0.getClickObjectName();
                        if (clickObjectName == null) {
                            clickObjectName = "click-image-card";
                        }
                        String value = analyticsDataI0.getValue();
                        if (value == null) {
                            value = "DO-QR-MenuPage-MastHead";
                        }
                        Integer position = analyticsDataI0.getPosition();
                        in.swiggy.android.analytics.gtm.c cVarI = aVar2.i(screenName, clickObjectName, value, String.valueOf(position != null ? position.intValue() : 0), analyticsDataI0.getContext(), analyticsDataI0.getExtraData());
                        in.swiggy.android.analytics.interfaces.a aVar3 = fVar.f43556k;
                        if (aVar3 == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        aVar3.d(cVarI);
                    }
                    String type = cta.getType();
                    if (type == null) {
                        type = "deeplink";
                    } else {
                        if (type.length() == 0) {
                            type = null;
                        }
                        if (type == null) {
                            type = "deeplink";
                        }
                    }
                    in.swiggy.android.listingkit.interfaces.k kVar = fVar.f43558m;
                    if (kVar == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    in.swiggy.android.listingkit.interfaces.k.v(kVar, type, link, null, 4);
                }
                return Unit.f87273a;
        }
    }
}
