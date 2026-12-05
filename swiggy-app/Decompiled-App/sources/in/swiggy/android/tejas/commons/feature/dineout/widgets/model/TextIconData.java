package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextIconData;", "", "info", "", "icon", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subtitle", "iconDimension", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;)V", "getInfo", "()Ljava/lang/String;", "getIcon", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubtitle", "getIconDimension", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextIconData {

    @NotNull
    private final String icon;
    private final FavouriteItemStyle iconDimension;

    @NotNull
    private final String info;
    private final TextInfoV2 subtitle;
    private final TextInfoV2 title;

    public TextIconData(@NotNull String str, @NotNull String str2, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, FavouriteItemStyle favouriteItemStyle) {
        str.getClass();
        str2.getClass();
        this.info = str;
        this.icon = str2;
        this.title = textInfoV2;
        this.subtitle = textInfoV3;
        this.iconDimension = favouriteItemStyle;
    }

    public static /* synthetic */ TextIconData copy$default(TextIconData textIconData, String str, String str2, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, FavouriteItemStyle favouriteItemStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = textIconData.info;
        }
        if ((i2 & 2) != 0) {
            str2 = textIconData.icon;
        }
        if ((i2 & 4) != 0) {
            textInfoV2 = textIconData.title;
        }
        if ((i2 & 8) != 0) {
            textInfoV3 = textIconData.subtitle;
        }
        if ((i2 & 16) != 0) {
            favouriteItemStyle = textIconData.iconDimension;
        }
        FavouriteItemStyle favouriteItemStyle2 = favouriteItemStyle;
        TextInfoV2 textInfoV4 = textInfoV2;
        return textIconData.copy(str, str2, textInfoV4, textInfoV3, favouriteItemStyle2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextInfoV2 getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FavouriteItemStyle getIconDimension() {
        return this.iconDimension;
    }

    @NotNull
    public final TextIconData copy(@NotNull String info, @NotNull String icon, TextInfoV2 title, TextInfoV2 subtitle, FavouriteItemStyle iconDimension) {
        info.getClass();
        icon.getClass();
        return new TextIconData(info, icon, title, subtitle, iconDimension);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextIconData)) {
            return false;
        }
        TextIconData textIconData = (TextIconData) other;
        return Intrinsics.e(this.info, textIconData.info) && Intrinsics.e(this.icon, textIconData.icon) && Intrinsics.e(this.title, textIconData.title) && Intrinsics.e(this.subtitle, textIconData.subtitle) && Intrinsics.e(this.iconDimension, textIconData.iconDimension);
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final FavouriteItemStyle getIconDimension() {
        return this.iconDimension;
    }

    @NotNull
    public final String getInfo() {
        return this.info;
    }

    public final TextInfoV2 getSubtitle() {
        return this.subtitle;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iB = w.b(this.info.hashCode() * 31, 31, this.icon);
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (iB + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.subtitle;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        FavouriteItemStyle favouriteItemStyle = this.iconDimension;
        return iHashCode2 + (favouriteItemStyle != null ? favouriteItemStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.info;
        String str2 = this.icon;
        TextInfoV2 textInfoV2 = this.title;
        TextInfoV2 textInfoV3 = this.subtitle;
        FavouriteItemStyle favouriteItemStyle = this.iconDimension;
        StringBuilder sbW = w.w("TextIconData(info=", str, ", icon=", str2, ", title=");
        sbW.append(textInfoV2);
        sbW.append(", subtitle=");
        sbW.append(textInfoV3);
        sbW.append(", iconDimension=");
        sbW.append(favouriteItemStyle);
        sbW.append(")");
        return sbW.toString();
    }
}
