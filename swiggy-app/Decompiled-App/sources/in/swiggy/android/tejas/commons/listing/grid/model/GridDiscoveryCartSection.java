package in.swiggy.android.tejas.commons.listing.grid.model;

import com.google.android.gms.internal.ads.a;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u00103\u001a\u00020'H\u0016J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\t\u00106\u001a\u00020\u0006HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\fHÆ\u0003JM\u0010:\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020'HÖ\u0001J\t\u0010@\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u001cR\u001c\u0010 \u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u001cR\u001c\u0010#\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u001cR\u001e\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010-\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010\u001cR\u001e\u00100\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b1\u0010)\"\u0004\b2\u0010+¨\u0006A"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridDiscoveryCartSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "info", "", "Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/ItemCollectionModel;", CollectionLinkProcessor.THEME, "", "collectionId", "widgetType", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "priceComms", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getInfo", "()Ljava/util/List;", "getTheme", "()Ljava/lang/String;", "getCollectionId", "getWidgetType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "getPriceComms", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "anchorRestId", "getAnchorRestId", "setAnchorRestId", "(Ljava/lang/String;)V", "anchorTheme", "getAnchorTheme", "setAnchorTheme", "requestId", "getRequestId", "setRequestId", "widgetId", "getWidgetId", "setWidgetId", "clickedIndex", "", "getClickedIndex", "()Ljava/lang/Integer;", "setClickedIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", EntityTileTextContainer.TITLE, "getTitle", "setTitle", "verticalPosition", "getVerticalPosition", "setVerticalPosition", "getItemsCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridDiscoveryCartSection extends GridWidgetItem {
    private String anchorRestId;
    private String anchorTheme;
    private Integer clickedIndex;

    @NotNull
    private final String collectionId;
    private final CTA cta;

    @NotNull
    private final List<ItemCollectionModel> info;

    @NotNull
    private final String priceComms;
    private String requestId;

    @NotNull
    private final String theme;
    private String title;
    private Integer verticalPosition;
    private String widgetId;

    @NotNull
    private final WidgetType widgetType;

    public GridDiscoveryCartSection(@NotNull List<ItemCollectionModel> list, @NotNull String str, @NotNull String str2, @NotNull WidgetType widgetType, @NotNull String str3, CTA cta) {
        list.getClass();
        str.getClass();
        str2.getClass();
        widgetType.getClass();
        str3.getClass();
        this.info = list;
        this.theme = str;
        this.collectionId = str2;
        this.widgetType = widgetType;
        this.priceComms = str3;
        this.cta = cta;
        this.clickedIndex = 0;
        this.verticalPosition = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridDiscoveryCartSection copy$default(GridDiscoveryCartSection gridDiscoveryCartSection, List list, String str, String str2, WidgetType widgetType, String str3, CTA cta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridDiscoveryCartSection.info;
        }
        if ((i2 & 2) != 0) {
            str = gridDiscoveryCartSection.theme;
        }
        if ((i2 & 4) != 0) {
            str2 = gridDiscoveryCartSection.collectionId;
        }
        if ((i2 & 8) != 0) {
            widgetType = gridDiscoveryCartSection.widgetType;
        }
        if ((i2 & 16) != 0) {
            str3 = gridDiscoveryCartSection.priceComms;
        }
        if ((i2 & 32) != 0) {
            cta = gridDiscoveryCartSection.cta;
        }
        String str4 = str3;
        CTA cta2 = cta;
        return gridDiscoveryCartSection.copy(list, str, str2, widgetType, str4, cta2);
    }

    @NotNull
    public final List<ItemCollectionModel> component1() {
        return this.info;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPriceComms() {
        return this.priceComms;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final GridDiscoveryCartSection copy(@NotNull List<ItemCollectionModel> info, @NotNull String theme, @NotNull String collectionId, @NotNull WidgetType widgetType, @NotNull String priceComms, CTA cta) {
        info.getClass();
        theme.getClass();
        collectionId.getClass();
        widgetType.getClass();
        priceComms.getClass();
        return new GridDiscoveryCartSection(info, theme, collectionId, widgetType, priceComms, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridDiscoveryCartSection)) {
            return false;
        }
        GridDiscoveryCartSection gridDiscoveryCartSection = (GridDiscoveryCartSection) other;
        return Intrinsics.e(this.info, gridDiscoveryCartSection.info) && Intrinsics.e(this.theme, gridDiscoveryCartSection.theme) && Intrinsics.e(this.collectionId, gridDiscoveryCartSection.collectionId) && this.widgetType == gridDiscoveryCartSection.widgetType && Intrinsics.e(this.priceComms, gridDiscoveryCartSection.priceComms) && Intrinsics.e(this.cta, gridDiscoveryCartSection.cta);
    }

    public final String getAnchorRestId() {
        return this.anchorRestId;
    }

    public final String getAnchorTheme() {
        return this.anchorTheme;
    }

    public final Integer getClickedIndex() {
        return this.clickedIndex;
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final List<ItemCollectionModel> getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.info.size();
    }

    @NotNull
    public final String getPriceComms() {
        return this.priceComms;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getVerticalPosition() {
        return this.verticalPosition;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    public int hashCode() {
        int iB = w.b((this.widgetType.hashCode() + w.b(w.b(this.info.hashCode() * 31, 31, this.theme), 31, this.collectionId)) * 31, 31, this.priceComms);
        CTA cta = this.cta;
        return iB + (cta == null ? 0 : cta.hashCode());
    }

    public final void setAnchorRestId(String str) {
        this.anchorRestId = str;
    }

    public final void setAnchorTheme(String str) {
        this.anchorTheme = str;
    }

    public final void setClickedIndex(Integer num) {
        this.clickedIndex = num;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVerticalPosition(Integer num) {
        this.verticalPosition = num;
    }

    public final void setWidgetId(String str) {
        this.widgetId = str;
    }

    @NotNull
    public String toString() {
        List<ItemCollectionModel> list = this.info;
        String str = this.theme;
        String str2 = this.collectionId;
        WidgetType widgetType = this.widgetType;
        String str3 = this.priceComms;
        CTA cta = this.cta;
        StringBuilder sbK = a.k("GridDiscoveryCartSection(info=", ", theme=", str, list, ", collectionId=");
        sbK.append(str2);
        sbK.append(", widgetType=");
        sbK.append(widgetType);
        sbK.append(", priceComms=");
        sbK.append(str3);
        sbK.append(", cta=");
        sbK.append(cta);
        sbK.append(")");
        return sbK.toString();
    }
}
