package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.events.grid.model.TextContainerV2;
import in.swiggy.android.tejas.commons.events.grid.model.TileCaptionSectionV1;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends b {
    public final ThemeType W;
    public final DoTextInfoV2 X;
    public final DoTextInfoV2 Y;
    public final DoTextInfoV2 Z;
    public final String c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i2, int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, BusinessLine businessLine, ThemeType themeType, EntityTileListingCardEntity entityTileListingCardEntity, CornerRadius cornerRadius, String str) {
        EntityTileTextContainer textContainersV2;
        EntityTileTextContainer textContainersV3;
        TextContainerV2 price;
        EntityTileTextContainer textContainersV4;
        TextContainerV2 date;
        EntityTileTextContainer textContainersV5;
        TextContainerV2 eventName;
        super(entityTileListingCardEntity, i2, i3, i4, cornerRadius, businessLine, str, aVar);
        entityTileListingCardEntity.getClass();
        themeType.getClass();
        businessLine.getClass();
        str.getClass();
        aVar.getClass();
        this.W = themeType;
        EntityTileV1 data = entityTileListingCardEntity.getData();
        TileCaptionSectionV1 captionSection = data.getCaptionSection();
        TextContainerV2 area = null;
        DoTextInfoV2 doTextInfoV2D = in.swiggy.android.mxn.utils.a.d((captionSection == null || (textContainersV5 = captionSection.getTextContainersV2()) == null || (eventName = textContainersV5.getEventName()) == null) ? null : eventName.getTextInfoOption());
        this.X = doTextInfoV2D;
        TileCaptionSectionV1 captionSection2 = data.getCaptionSection();
        DoTextInfoV2 doTextInfoV2D2 = in.swiggy.android.mxn.utils.a.d((captionSection2 == null || (textContainersV4 = captionSection2.getTextContainersV2()) == null || (date = textContainersV4.getDate()) == null) ? null : date.getTextInfoOption());
        this.Y = doTextInfoV2D2;
        TileCaptionSectionV1 captionSection3 = data.getCaptionSection();
        DoTextInfoV2 doTextInfoV2D3 = in.swiggy.android.mxn.utils.a.d((captionSection3 == null || (textContainersV3 = captionSection3.getTextContainersV2()) == null || (price = textContainersV3.getPrice()) == null) ? null : price.getTextInfoOption());
        this.Z = doTextInfoV2D3;
        String str2 = doTextInfoV2D.f79601a;
        TileCaptionSectionV1 captionSection4 = data.getCaptionSection();
        if (captionSection4 != null && (textContainersV2 = captionSection4.getTextContainersV2()) != null) {
            area = textContainersV2.getArea();
        }
        String str3 = doTextInfoV2D2.f79601a;
        String str4 = doTextInfoV2D3.f79601a;
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" at ");
        sb.append(area);
        sb.append(" on ");
        sb.append(str3);
        this.c0 = androidx.camera.camera2.internal.l.v(sb, ", ", str4);
    }

    @Override // in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b
    public final int X0(int i2, int i3, int i4) {
        return this.f58520m > 0 ? i3 : in.swiggy.android.commons.utils.c.V(i2, i3, i4, P0());
    }

    @Override // in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b
    public final int Y0(int i2) {
        return this.f58519l > 0 ? i2 : com.facebook.appevents.c.c(i2, P0());
    }
}
