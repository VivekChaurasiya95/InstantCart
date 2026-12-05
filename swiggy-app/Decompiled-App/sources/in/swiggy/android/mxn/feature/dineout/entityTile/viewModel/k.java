package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.events.grid.model.TextContainerV2;
import in.swiggy.android.tejas.commons.events.grid.model.TileCaptionSectionV1;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends b implements in.swiggy.android.searchresultskit.interfaces.a {
    public final Lazy A0;
    public final BusinessLine W;
    public final EntityTileV1 X;
    public final ObservableField Y;
    public final ObservableInt Z;
    public final ObservableFloat c0;
    public final String p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i2, int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, BusinessLine businessLine, ThemeType themeType, EntityTileListingCardEntity entityTileListingCardEntity, CornerRadius cornerRadius, String str) {
        EntityTileTextContainer textContainersV2;
        TextContainerV2 price;
        TextInfoV2 textInfoOption;
        EntityTileTextContainer textContainersV3;
        TextContainerV2 restaurantName;
        TextInfoV2 textInfoOption2;
        EntityTileTextContainer textContainersV4;
        TextContainerV2 area;
        TextInfoV2 textInfoOption3;
        EntityTileTextContainer textContainersV5;
        TextContainerV2 eventName;
        TextInfoV2 textInfoOption4;
        super(entityTileListingCardEntity, i2, i3, i4, cornerRadius, businessLine, str, aVar);
        entityTileListingCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        aVar.getClass();
        themeType.getClass();
        this.W = businessLine;
        EntityTileV1 data = entityTileListingCardEntity.getData();
        this.X = data;
        this.Y = new ObservableField();
        this.Z = new ObservableInt(0);
        this.c0 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        TileCaptionSectionV1 captionSection = data.getCaptionSection();
        String title = null;
        String title2 = (captionSection == null || (textContainersV5 = captionSection.getTextContainersV2()) == null || (eventName = textContainersV5.getEventName()) == null || (textInfoOption4 = eventName.getTextInfoOption()) == null) ? null : textInfoOption4.getTitle();
        TileCaptionSectionV1 captionSection2 = data.getCaptionSection();
        String title3 = (captionSection2 == null || (textContainersV4 = captionSection2.getTextContainersV2()) == null || (area = textContainersV4.getArea()) == null || (textInfoOption3 = area.getTextInfoOption()) == null) ? null : textInfoOption3.getTitle();
        TileCaptionSectionV1 captionSection3 = data.getCaptionSection();
        String title4 = (captionSection3 == null || (textContainersV3 = captionSection3.getTextContainersV2()) == null || (restaurantName = textContainersV3.getRestaurantName()) == null || (textInfoOption2 = restaurantName.getTextInfoOption()) == null) ? null : textInfoOption2.getTitle();
        TileCaptionSectionV1 captionSection4 = data.getCaptionSection();
        if (captionSection4 != null && (textContainersV2 = captionSection4.getTextContainersV2()) != null && (price = textContainersV2.getPrice()) != null && (textInfoOption = price.getTextInfoOption()) != null) {
            title = textInfoOption.getTitle();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(title2);
        sb.append(" at ");
        sb.append(title3);
        sb.append(" on ");
        sb.append(title4);
        this.p0 = androidx.camera.camera2.internal.l.v(sb, ", ", title);
        this.A0 = LazyKt.lazy(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(8, this, themeType));
    }

    @Override // in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.Z.f(0);
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.a
    public final void q0(boolean z, boolean z2) {
        float fS = U0().s(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (!z) {
            fS = 0.0f;
        }
        float fS2 = U0().s(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
        com.google.android.material.shape.l lVar = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar2 = new com.google.android.material.shape.l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(0);
        com.facebook.appevents.f fVarL = com.facebook.appevents.internal.e.l(0);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(fS);
        com.facebook.appevents.f fVarL2 = com.facebook.appevents.internal.e.l(0);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(fS);
        com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
        oVar.f22339a = fVarL;
        oVar.b = fVarL2;
        oVar.f22340c = lVar;
        oVar.f22341d = lVar2;
        oVar.f22342e = aVar3;
        oVar.f22343f = aVar4;
        oVar.f22344g = aVar;
        oVar.f22345h = aVar2;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        this.Y.f(oVar);
        if (z) {
            f2 = fS2;
        }
        this.c0.f(f2);
    }
}
