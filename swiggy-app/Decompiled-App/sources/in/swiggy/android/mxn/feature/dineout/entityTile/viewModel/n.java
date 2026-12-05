package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import android.view.View;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileOverlay;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.events.grid.model.PositionRankingWidget;
import in.swiggy.android.tejas.commons.events.grid.model.TextContainerV2;
import in.swiggy.android.tejas.commons.events.grid.model.TileCaptionSectionV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileMediaSectionV1;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends b implements in.swiggy.android.mvvm.recyclerview.adapter.f {
    public final DoTextInfoV2 A0;
    public final DoTextInfoV2 C0;
    public final ThemeType W;
    public final EntityTileV1 X;
    public final DoTextInfoV2 Y;
    public final DoTextInfoV2 Z;
    public final DoTextInfoV2 c0;
    public final int c1;
    public final Lazy e1;
    public final in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a g1;
    public final DoTextInfoV2 p0;
    public final ObservableBoolean p1;
    public WeakReference x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(int i2, int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, BusinessLine businessLine, ThemeType themeType, EntityTileListingCardEntity entityTileListingCardEntity, CornerRadius cornerRadius, String str) {
        LabelFont fontName;
        DlsFontV2 dlsFontV2B0;
        EntityTileOverlay overlay;
        EntityTileOverlay overlay2;
        EntityTileTextContainer textContainersV2;
        TextContainerV2 dateOfTheMonth;
        EntityTileTextContainer textContainersV3;
        TextContainerV2 month;
        EntityTileTextContainer textContainersV4;
        TextContainerV2 price;
        EntityTileTextContainer textContainersV5;
        TextContainerV2 area;
        EntityTileTextContainer textContainersV6;
        TextContainerV2 restaurantName;
        EntityTileTextContainer textContainersV7;
        TextContainerV2 eventName;
        super(entityTileListingCardEntity, i2, i3, i4, cornerRadius, businessLine, str, aVar);
        entityTileListingCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        aVar.getClass();
        themeType.getClass();
        this.W = themeType;
        EntityTileV1 data = entityTileListingCardEntity.getData();
        this.X = data;
        TileCaptionSectionV1 captionSection = data.getCaptionSection();
        TextStyleV2 textStyleV2L0 = null;
        this.Z = in.swiggy.android.mxn.utils.a.d((captionSection == null || (textContainersV7 = captionSection.getTextContainersV2()) == null || (eventName = textContainersV7.getEventName()) == null) ? null : eventName.getTextInfoOption());
        TileCaptionSectionV1 captionSection2 = data.getCaptionSection();
        this.c0 = in.swiggy.android.mxn.utils.a.d((captionSection2 == null || (textContainersV6 = captionSection2.getTextContainersV2()) == null || (restaurantName = textContainersV6.getRestaurantName()) == null) ? null : restaurantName.getTextInfoOption());
        TileCaptionSectionV1 captionSection3 = data.getCaptionSection();
        this.p0 = in.swiggy.android.mxn.utils.a.d((captionSection3 == null || (textContainersV5 = captionSection3.getTextContainersV2()) == null || (area = textContainersV5.getArea()) == null) ? null : area.getTextInfoOption());
        TileCaptionSectionV1 captionSection4 = data.getCaptionSection();
        this.A0 = in.swiggy.android.mxn.utils.a.d((captionSection4 == null || (textContainersV4 = captionSection4.getTextContainersV2()) == null || (price = textContainersV4.getPrice()) == null) ? null : price.getTextInfoOption());
        TileCaptionSectionV1 captionSection5 = data.getCaptionSection();
        this.C0 = in.swiggy.android.mxn.utils.a.d((captionSection5 == null || (textContainersV3 = captionSection5.getTextContainersV2()) == null || (month = textContainersV3.getMonth()) == null) ? null : month.getTextInfoOption());
        int i5 = 4;
        this.c1 = 4;
        this.e1 = LazyKt.lazy(new x(this, 5));
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.p1 = observableBoolean;
        TileCaptionSectionV1 captionSection6 = data.getCaptionSection();
        DoTextInfoV2 doTextInfoV2D = in.swiggy.android.mxn.utils.a.d((captionSection6 == null || (textContainersV2 = captionSection6.getTextContainersV2()) == null || (dateOfTheMonth = textContainersV2.getDateOfTheMonth()) == null) ? null : dateOfTheMonth.getTextInfoOption());
        this.Y = doTextInfoV2D;
        String str2 = doTextInfoV2D.f79601a;
        if (str2 != null && str2.length() > 0) {
            i5 = 0;
        }
        this.c1 = i5;
        n();
        TileMediaSectionV1 tileMediaSection = data.getTileMediaSection();
        if (((tileMediaSection == null || (overlay2 = tileMediaSection.getOverlay()) == null) ? null : overlay2.getPositionRanking()) == null) {
            this.g1 = null;
            observableBoolean.f(false);
            return;
        }
        TileMediaSectionV1 tileMediaSection2 = data.getTileMediaSection();
        PositionRankingWidget positionRanking = (tileMediaSection2 == null || (overlay = tileMediaSection2.getOverlay()) == null) ? null : overlay.getPositionRanking();
        String text = (positionRanking == null || (text = positionRanking.getText()) == null) ? "" : text;
        String assetId = (positionRanking == null || (assetId = positionRanking.getAssetId()) == null) ? "" : assetId;
        Integer numValueOf = positionRanking != null ? Integer.valueOf(positionRanking.getOuterStroke()) : null;
        Integer numValueOf2 = positionRanking != null ? Integer.valueOf(positionRanking.getInnerStroke()) : null;
        List<String> outerGradientColours = positionRanking != null ? positionRanking.getOuterGradientColours() : null;
        List<String> innerGradientColours = positionRanking != null ? positionRanking.getInnerGradientColours() : null;
        List<String> fillGradientColours = positionRanking != null ? positionRanking.getFillGradientColours() : null;
        if (positionRanking != null && (fontName = positionRanking.getFontName()) != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(fontName, null)) != null) {
            textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
        }
        this.g1 = new in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a(text, assetId, numValueOf, numValueOf2, outerGradientColours, innerGradientColours, fillGradientColours, textStyleV2L0);
        observableBoolean.f(true);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Strong;
    }

    @Override // in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b
    public final int X0(int i2, int i3, int i4) {
        return this.f58520m > 0 ? i3 : in.swiggy.android.commons.utils.c.V(i2, i3, i4, P0());
    }

    @Override // in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b
    public final int Y0(int i2) {
        return this.f58519l > 0 ? i2 : com.facebook.appevents.c.c(i2, P0());
    }

    public final void d1() {
        View view;
        String type;
        View viewFindViewById;
        WeakReference weakReference = this.x1;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        in.swiggy.android.listingkit.handlers.a aVar = this.z;
        if (aVar != null) {
            aVar.Q0(this.f58518k);
        }
        EntityTileV1 entityTileV1 = this.X;
        AnalyticsData analyticsInfo = entityTileV1.getAnalyticsInfo();
        Z0(analyticsInfo != null ? analyticsInfo.getExtraData() : null);
        CTA cta = entityTileV1.getCta();
        if (cta == null || (type = cta.getType()) == null) {
            type = "";
        }
        if (type.equalsIgnoreCase(CTAData.TYPE_TRANSITION)) {
            try {
                int id = view.getId();
                int i2 = in.swiggy.android.mxn.k.media_card_container;
                if (id != i2 && (viewFindViewById = view.findViewById(i2)) != null) {
                    view = viewFindViewById;
                }
                String transitionName = view.getTransitionName();
                if (transitionName == null) {
                    transitionName = "edp_shared_image";
                }
                WeakHashMap weakHashMap = x0.f10008a;
                o0.n(view, transitionName);
                HashMap mapE = p0.e(new Pair("EDP_SHARED_VIEWS", z.c(new in.swiggy.android.mndutils.model.j(view, transitionName))));
                if (kotlin.text.x.q(cta != null ? cta.getType() : null, "TRANSITION", true)) {
                    mapE.put("EDP_SHARED_VIEWS_IMAGE_URL", (String) this.U.getF87262a());
                }
                in.swiggy.android.listingkit.interfaces.k kVar = this.w;
                if (kVar != null) {
                    kVar.c(mapE, type, cta != null ? cta.getLink() : null);
                    return;
                } else {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
            } catch (Exception unused) {
            }
        }
        in.swiggy.android.listingkit.interfaces.k kVar2 = this.w;
        if (kVar2 != null) {
            in.swiggy.android.listingkit.interfaces.k.v(kVar2, type, cta != null ? cta.getLink() : null, null, 4);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }

    public final void f1(View view) {
        this.x1 = new WeakReference(view);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    @Override // in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b, in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        WeakReference weakReference = this.x1;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.x1 = null;
    }
}
