package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalRestaurantHighlightsV2;", "", EntityTileTextContainer.TITLE, "", "textColour", "bgColour", "logo", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;", "fontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "getTitle", "()Ljava/lang/String;", "getTextColour", "getBgColour", "getLogo", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;", "setLogo", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;)V", "getFontName", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "setFontName", "(Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocalRestaurantHighlightsV2 {
    private final String bgColour;
    private LabelFont fontName;
    private ImageBadge logo;
    private final String textColour;

    @NotNull
    private final String title;

    public LocalRestaurantHighlightsV2(@NotNull String str, String str2, String str3, ImageBadge imageBadge, LabelFont labelFont) {
        str.getClass();
        this.title = str;
        this.textColour = str2;
        this.bgColour = str3;
        this.logo = imageBadge;
        this.fontName = labelFont;
    }

    public static /* synthetic */ LocalRestaurantHighlightsV2 copy$default(LocalRestaurantHighlightsV2 localRestaurantHighlightsV2, String str, String str2, String str3, ImageBadge imageBadge, LabelFont labelFont, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = localRestaurantHighlightsV2.title;
        }
        if ((i2 & 2) != 0) {
            str2 = localRestaurantHighlightsV2.textColour;
        }
        if ((i2 & 4) != 0) {
            str3 = localRestaurantHighlightsV2.bgColour;
        }
        if ((i2 & 8) != 0) {
            imageBadge = localRestaurantHighlightsV2.logo;
        }
        if ((i2 & 16) != 0) {
            labelFont = localRestaurantHighlightsV2.fontName;
        }
        LabelFont labelFont2 = labelFont;
        String str4 = str3;
        return localRestaurantHighlightsV2.copy(str, str2, str4, imageBadge, labelFont2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextColour() {
        return this.textColour;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBgColour() {
        return this.bgColour;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageBadge getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LabelFont getFontName() {
        return this.fontName;
    }

    @NotNull
    public final LocalRestaurantHighlightsV2 copy(@NotNull String title, String textColour, String bgColour, ImageBadge logo, LabelFont fontName) {
        title.getClass();
        return new LocalRestaurantHighlightsV2(title, textColour, bgColour, logo, fontName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalRestaurantHighlightsV2)) {
            return false;
        }
        LocalRestaurantHighlightsV2 localRestaurantHighlightsV2 = (LocalRestaurantHighlightsV2) other;
        return Intrinsics.e(this.title, localRestaurantHighlightsV2.title) && Intrinsics.e(this.textColour, localRestaurantHighlightsV2.textColour) && Intrinsics.e(this.bgColour, localRestaurantHighlightsV2.bgColour) && Intrinsics.e(this.logo, localRestaurantHighlightsV2.logo) && this.fontName == localRestaurantHighlightsV2.fontName;
    }

    public final String getBgColour() {
        return this.bgColour;
    }

    public final LabelFont getFontName() {
        return this.fontName;
    }

    public final ImageBadge getLogo() {
        return this.logo;
    }

    public final String getTextColour() {
        return this.textColour;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.textColour;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bgColour;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageBadge imageBadge = this.logo;
        int iHashCode4 = (iHashCode3 + (imageBadge == null ? 0 : imageBadge.hashCode())) * 31;
        LabelFont labelFont = this.fontName;
        return iHashCode4 + (labelFont != null ? labelFont.hashCode() : 0);
    }

    public final void setFontName(LabelFont labelFont) {
        this.fontName = labelFont;
    }

    public final void setLogo(ImageBadge imageBadge) {
        this.logo = imageBadge;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.textColour;
        String str3 = this.bgColour;
        ImageBadge imageBadge = this.logo;
        LabelFont labelFont = this.fontName;
        StringBuilder sbW = w.w("LocalRestaurantHighlightsV2(title=", str, ", textColour=", str2, ", bgColour=");
        sbW.append(str3);
        sbW.append(", logo=");
        sbW.append(imageBadge);
        sbW.append(", fontName=");
        sbW.append(labelFont);
        sbW.append(")");
        return sbW.toString();
    }
}
