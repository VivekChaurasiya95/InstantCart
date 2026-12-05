package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004Bk\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b$\u0010%Jv\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b(\u0010\u0019J\u0010\u0010)\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010\u0019R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u00106R$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u00101\u001a\u0004\b7\u0010\u0019\"\u0004\b8\u00109R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b:\u0010\u0019R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b>\u0010!R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010#R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010A\u001a\u0004\bB\u0010%\"\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/listing/grid/model/CardGrid;", "Lin/swiggy/android/tejas/commons/listing/grid/model/IScrollAnchor;", "Lin/swiggy/android/tejas/commons/listing/grid/model/IConsumeParentWidgetStyling;", "data", "", "widgetId", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "pathwayBackground", "scrollAnchorId", "anchorName", "", "scrollToAnchorPosition", "", "anchorItemCount", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "behaviourType", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;", "parentStyling", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/CardGrid;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;)V", "component1", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CardGrid;", "component2", "()Ljava/lang/String;", "component3", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "component4", "component5", "component6", "()Z", "component7", "()Ljava/lang/Integer;", "component8", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "component9", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;", "copy", "(Lin/swiggy/android/tejas/commons/listing/grid/model/CardGrid;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/GridEntity;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/commons/listing/grid/model/CardGrid;", "getData", "Ljava/lang/String;", "getWidgetId", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "getPathwayBackground", "setPathwayBackground", "(Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;)V", "getScrollAnchorId", "setScrollAnchorId", "(Ljava/lang/String;)V", "getAnchorName", "Z", "getScrollToAnchorPosition", "Ljava/lang/Integer;", "getAnchorItemCount", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "getBehaviourType", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;", "getParentStyling", "setParentStyling", "(Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridEntity extends ListingCardEntity<CardGrid> implements IScrollAnchor, IConsumeParentWidgetStyling {
    private final Integer anchorItemCount;
    private final String anchorName;
    private final ScrollAnchorBehaviourType behaviourType;

    @NotNull
    private final CardGrid data;
    private CardListStyle parentStyling;
    private b.C0105b pathwayBackground;
    private String scrollAnchorId;
    private final boolean scrollToAnchorPosition;

    @NotNull
    private final String widgetId;

    public /* synthetic */ GridEntity(CardGrid cardGrid, String str, b.C0105b c0105b, String str2, String str3, boolean z, Integer num, ScrollAnchorBehaviourType scrollAnchorBehaviourType, CardListStyle cardListStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cardGrid, (i2 & 2) != 0 ? "null" : str, (i2 & 4) != 0 ? null : c0105b, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : num, (i2 & 128) != 0 ? null : scrollAnchorBehaviourType, (i2 & 256) != 0 ? null : cardListStyle);
    }

    public static /* synthetic */ GridEntity copy$default(GridEntity gridEntity, CardGrid cardGrid, String str, b.C0105b c0105b, String str2, String str3, boolean z, Integer num, ScrollAnchorBehaviourType scrollAnchorBehaviourType, CardListStyle cardListStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cardGrid = gridEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = gridEntity.widgetId;
        }
        if ((i2 & 4) != 0) {
            c0105b = gridEntity.pathwayBackground;
        }
        if ((i2 & 8) != 0) {
            str2 = gridEntity.scrollAnchorId;
        }
        if ((i2 & 16) != 0) {
            str3 = gridEntity.anchorName;
        }
        if ((i2 & 32) != 0) {
            z = gridEntity.scrollToAnchorPosition;
        }
        if ((i2 & 64) != 0) {
            num = gridEntity.anchorItemCount;
        }
        if ((i2 & 128) != 0) {
            scrollAnchorBehaviourType = gridEntity.behaviourType;
        }
        if ((i2 & 256) != 0) {
            cardListStyle = gridEntity.parentStyling;
        }
        ScrollAnchorBehaviourType scrollAnchorBehaviourType2 = scrollAnchorBehaviourType;
        CardListStyle cardListStyle2 = cardListStyle;
        boolean z2 = z;
        Integer num2 = num;
        String str4 = str3;
        b.C0105b c0105b2 = c0105b;
        return gridEntity.copy(cardGrid, str, c0105b2, str2, str4, z2, num2, scrollAnchorBehaviourType2, cardListStyle2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardGrid getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final b.C0105b getPathwayBackground() {
        return this.pathwayBackground;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAnchorName() {
        return this.anchorName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getScrollToAnchorPosition() {
        return this.scrollToAnchorPosition;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getAnchorItemCount() {
        return this.anchorItemCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ScrollAnchorBehaviourType getBehaviourType() {
        return this.behaviourType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CardListStyle getParentStyling() {
        return this.parentStyling;
    }

    @NotNull
    public final GridEntity copy(@NotNull CardGrid data, @NotNull String widgetId, b.C0105b pathwayBackground, String scrollAnchorId, String anchorName, boolean scrollToAnchorPosition, Integer anchorItemCount, ScrollAnchorBehaviourType behaviourType, CardListStyle parentStyling) {
        data.getClass();
        widgetId.getClass();
        return new GridEntity(data, widgetId, pathwayBackground, scrollAnchorId, anchorName, scrollToAnchorPosition, anchorItemCount, behaviourType, parentStyling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridEntity)) {
            return false;
        }
        GridEntity gridEntity = (GridEntity) other;
        return Intrinsics.e(this.data, gridEntity.data) && Intrinsics.e(this.widgetId, gridEntity.widgetId) && Intrinsics.e(this.pathwayBackground, gridEntity.pathwayBackground) && Intrinsics.e(this.scrollAnchorId, gridEntity.scrollAnchorId) && Intrinsics.e(this.anchorName, gridEntity.anchorName) && this.scrollToAnchorPosition == gridEntity.scrollToAnchorPosition && Intrinsics.e(this.anchorItemCount, gridEntity.anchorItemCount) && this.behaviourType == gridEntity.behaviourType && Intrinsics.e(this.parentStyling, gridEntity.parentStyling);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public Integer getAnchorItemCount() {
        return this.anchorItemCount;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public String getAnchorName() {
        return this.anchorName;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public ScrollAnchorBehaviourType getBehaviourType() {
        return this.behaviourType;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling
    public CardListStyle getParentStyling() {
        return this.parentStyling;
    }

    public final b.C0105b getPathwayBackground() {
        return this.pathwayBackground;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public boolean getScrollToAnchorPosition() {
        return this.scrollToAnchorPosition;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iB = w.b(this.data.hashCode() * 31, 31, this.widgetId);
        b.C0105b c0105b = this.pathwayBackground;
        int iHashCode = (iB + (c0105b == null ? 0 : c0105b.hashCode())) * 31;
        String str = this.scrollAnchorId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.anchorName;
        int iC = w.c((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.scrollToAnchorPosition);
        Integer num = this.anchorItemCount;
        int iHashCode3 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        ScrollAnchorBehaviourType scrollAnchorBehaviourType = this.behaviourType;
        int iHashCode4 = (iHashCode3 + (scrollAnchorBehaviourType == null ? 0 : scrollAnchorBehaviourType.hashCode())) * 31;
        CardListStyle cardListStyle = this.parentStyling;
        return iHashCode4 + (cardListStyle != null ? cardListStyle.hashCode() : 0);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling
    public void setParentStyling(CardListStyle cardListStyle) {
        this.parentStyling = cardListStyle;
    }

    public final void setPathwayBackground(b.C0105b c0105b) {
        this.pathwayBackground = c0105b;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public void setScrollAnchorId(String str) {
        this.scrollAnchorId = str;
    }

    @NotNull
    public String toString() {
        CardGrid cardGrid = this.data;
        String str = this.widgetId;
        b.C0105b c0105b = this.pathwayBackground;
        String str2 = this.scrollAnchorId;
        String str3 = this.anchorName;
        boolean z = this.scrollToAnchorPosition;
        Integer num = this.anchorItemCount;
        ScrollAnchorBehaviourType scrollAnchorBehaviourType = this.behaviourType;
        CardListStyle cardListStyle = this.parentStyling;
        StringBuilder sb = new StringBuilder("GridEntity(data=");
        sb.append(cardGrid);
        sb.append(", widgetId=");
        sb.append(str);
        sb.append(", pathwayBackground=");
        sb.append(c0105b);
        sb.append(", scrollAnchorId=");
        sb.append(str2);
        sb.append(", anchorName=");
        a.A(sb, str3, ", scrollToAnchorPosition=", z, ", anchorItemCount=");
        sb.append(num);
        sb.append(", behaviourType=");
        sb.append(scrollAnchorBehaviourType);
        sb.append(", parentStyling=");
        sb.append(cardListStyle);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public CardGrid getData() {
        return this.data;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridEntity(@NotNull CardGrid cardGrid, @NotNull String str, b.C0105b c0105b, String str2, String str3, boolean z, Integer num, ScrollAnchorBehaviourType scrollAnchorBehaviourType, CardListStyle cardListStyle) {
        super(null, null, cardGrid.isMenuVisitable(), null, 11, null);
        cardGrid.getClass();
        str.getClass();
        this.data = cardGrid;
        this.widgetId = str;
        this.pathwayBackground = c0105b;
        this.scrollAnchorId = str2;
        this.anchorName = str3;
        this.scrollToAnchorPosition = z;
        this.anchorItemCount = num;
        this.behaviourType = scrollAnchorBehaviourType;
        this.parentStyling = cardListStyle;
    }
}
