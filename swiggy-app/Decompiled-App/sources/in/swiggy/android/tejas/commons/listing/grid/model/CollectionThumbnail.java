package in.swiggy.android.tejas.commons.listing.grid.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/CollectionThumbnail;", "", EntityTileTextContainer.TITLE, "", "subtitle", "imageId", "imageStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getImageId", "getImageStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CollectionThumbnail {

    @NotNull
    private final String imageId;

    @NotNull
    private final ItemStyle imageStyle;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public CollectionThumbnail(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ItemStyle itemStyle) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        itemStyle.getClass();
        this.title = str;
        this.subtitle = str2;
        this.imageId = str3;
        this.imageStyle = itemStyle;
    }

    public static /* synthetic */ CollectionThumbnail copy$default(CollectionThumbnail collectionThumbnail, String str, String str2, String str3, ItemStyle itemStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = collectionThumbnail.title;
        }
        if ((i2 & 2) != 0) {
            str2 = collectionThumbnail.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = collectionThumbnail.imageId;
        }
        if ((i2 & 8) != 0) {
            itemStyle = collectionThumbnail.imageStyle;
        }
        return collectionThumbnail.copy(str, str2, str3, itemStyle);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ItemStyle getImageStyle() {
        return this.imageStyle;
    }

    @NotNull
    public final CollectionThumbnail copy(@NotNull String title, @NotNull String subtitle, @NotNull String imageId, @NotNull ItemStyle imageStyle) {
        title.getClass();
        subtitle.getClass();
        imageId.getClass();
        imageStyle.getClass();
        return new CollectionThumbnail(title, subtitle, imageId, imageStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionThumbnail)) {
            return false;
        }
        CollectionThumbnail collectionThumbnail = (CollectionThumbnail) other;
        return Intrinsics.e(this.title, collectionThumbnail.title) && Intrinsics.e(this.subtitle, collectionThumbnail.subtitle) && Intrinsics.e(this.imageId, collectionThumbnail.imageId) && Intrinsics.e(this.imageStyle, collectionThumbnail.imageStyle);
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    public final ItemStyle getImageStyle() {
        return this.imageStyle;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.imageStyle.hashCode() + w.b(w.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.imageId);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.imageId;
        ItemStyle itemStyle = this.imageStyle;
        StringBuilder sbW = w.w("CollectionThumbnail(title=", str, ", subtitle=", str2, ", imageId=");
        sbW.append(str3);
        sbW.append(", imageStyle=");
        sbW.append(itemStyle);
        sbW.append(")");
        return sbW.toString();
    }
}
