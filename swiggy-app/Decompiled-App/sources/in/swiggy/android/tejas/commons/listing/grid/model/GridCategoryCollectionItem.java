package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridCategoryCollectionItem;", "", "id", "", "imageId", "", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "count", "Lin/swiggy/android/tejas/commons/listing/grid/model/TextWithStyling;", EntityTileTextContainer.TITLE, "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/grid/model/TextWithStyling;Lin/swiggy/android/tejas/commons/listing/grid/model/TextWithStyling;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getId", "()Ljava/lang/String;", "getImageId", "()Ljava/util/List;", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCount", "()Lin/swiggy/android/tejas/commons/listing/grid/model/TextWithStyling;", "getTitle", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridCategoryCollectionItem {
    private final CTA action;
    private final AnalyticsData analytics;
    private final TextWithStyling count;

    @NotNull
    private final String id;

    @NotNull
    private final List<String> imageId;
    private final TextWithStyling title;

    public /* synthetic */ GridCategoryCollectionItem(String str, List list, CTA cta, TextWithStyling textWithStyling, TextWithStyling textWithStyling2, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : textWithStyling, (i2 & 16) != 0 ? null : textWithStyling2, (i2 & 32) != 0 ? null : analyticsData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridCategoryCollectionItem copy$default(GridCategoryCollectionItem gridCategoryCollectionItem, String str, List list, CTA cta, TextWithStyling textWithStyling, TextWithStyling textWithStyling2, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gridCategoryCollectionItem.id;
        }
        if ((i2 & 2) != 0) {
            list = gridCategoryCollectionItem.imageId;
        }
        if ((i2 & 4) != 0) {
            cta = gridCategoryCollectionItem.action;
        }
        if ((i2 & 8) != 0) {
            textWithStyling = gridCategoryCollectionItem.count;
        }
        if ((i2 & 16) != 0) {
            textWithStyling2 = gridCategoryCollectionItem.title;
        }
        if ((i2 & 32) != 0) {
            analyticsData = gridCategoryCollectionItem.analytics;
        }
        TextWithStyling textWithStyling3 = textWithStyling2;
        AnalyticsData analyticsData2 = analyticsData;
        return gridCategoryCollectionItem.copy(str, list, cta, textWithStyling, textWithStyling3, analyticsData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> component2() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CTA getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithStyling getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithStyling getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final GridCategoryCollectionItem copy(@NotNull String id, @NotNull List<String> imageId, CTA action, TextWithStyling count, TextWithStyling title, AnalyticsData analytics) {
        id.getClass();
        imageId.getClass();
        return new GridCategoryCollectionItem(id, imageId, action, count, title, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridCategoryCollectionItem)) {
            return false;
        }
        GridCategoryCollectionItem gridCategoryCollectionItem = (GridCategoryCollectionItem) other;
        return Intrinsics.e(this.id, gridCategoryCollectionItem.id) && Intrinsics.e(this.imageId, gridCategoryCollectionItem.imageId) && Intrinsics.e(this.action, gridCategoryCollectionItem.action) && Intrinsics.e(this.count, gridCategoryCollectionItem.count) && Intrinsics.e(this.title, gridCategoryCollectionItem.title) && Intrinsics.e(this.analytics, gridCategoryCollectionItem.analytics);
    }

    public final CTA getAction() {
        return this.action;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final TextWithStyling getCount() {
        return this.count;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getImageId() {
        return this.imageId;
    }

    public final TextWithStyling getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iD = l.d(this.id.hashCode() * 31, 31, this.imageId);
        CTA cta = this.action;
        int iHashCode = (iD + (cta == null ? 0 : cta.hashCode())) * 31;
        TextWithStyling textWithStyling = this.count;
        int iHashCode2 = (iHashCode + (textWithStyling == null ? 0 : textWithStyling.hashCode())) * 31;
        TextWithStyling textWithStyling2 = this.title;
        int iHashCode3 = (iHashCode2 + (textWithStyling2 == null ? 0 : textWithStyling2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode3 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        List<String> list = this.imageId;
        CTA cta = this.action;
        TextWithStyling textWithStyling = this.count;
        TextWithStyling textWithStyling2 = this.title;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbQ = a1.q("GridCategoryCollectionItem(id=", str, ", imageId=", list, ", action=");
        sbQ.append(cta);
        sbQ.append(", count=");
        sbQ.append(textWithStyling);
        sbQ.append(", title=");
        sbQ.append(textWithStyling2);
        sbQ.append(", analytics=");
        sbQ.append(analyticsData);
        sbQ.append(")");
        return sbQ.toString();
    }

    public GridCategoryCollectionItem(@NotNull String str, @NotNull List<String> list, CTA cta, TextWithStyling textWithStyling, TextWithStyling textWithStyling2, AnalyticsData analyticsData) {
        str.getClass();
        list.getClass();
        this.id = str;
        this.imageId = list;
        this.action = cta;
        this.count = textWithStyling;
        this.title = textWithStyling2;
        this.analytics = analyticsData;
    }
}
