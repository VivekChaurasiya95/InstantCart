package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.activity.a;
import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00012BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData;", "", "previewImage", "", "shadowPreviewImage", "imageWidth", "", "imageHeight", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "backgroundColor", "containerPadding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "containerCornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "borderStyle", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData$BorderStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;FFLin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData$BorderStyle;)V", "getPreviewImage", "()Ljava/lang/String;", "getShadowPreviewImage", "getImageWidth", "()F", "getImageHeight", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getBackgroundColor", "getContainerPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getContainerCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData$BorderStyle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "BorderStyle", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantExploreMoreCardData {

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final BorderStyle borderStyle;

    @NotNull
    private final CornerRadius containerCornerRadius;

    @NotNull
    private final Padding containerPadding;

    @NotNull
    private final CTA cta;
    private final float imageHeight;
    private final float imageWidth;

    @NotNull
    private final String previewImage;

    @NotNull
    private final String shadowPreviewImage;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData$BorderStyle;", "", "color", "", ComposeSessionReplayConstants.CSS.HEIGHT, "", "opacity", "radius", "<init>", "(Ljava/lang/String;FFF)V", "getColor", "()Ljava/lang/String;", "getHeight", "()F", "getOpacity", "getRadius", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BorderStyle {

        @NotNull
        private final String color;
        private final float height;
        private final float opacity;
        private final float radius;

        public BorderStyle(@NotNull String str, float f2, float f3, float f4) {
            str.getClass();
            this.color = str;
            this.height = f2;
            this.opacity = f3;
            this.radius = f4;
        }

        public static /* synthetic */ BorderStyle copy$default(BorderStyle borderStyle, String str, float f2, float f3, float f4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = borderStyle.color;
            }
            if ((i2 & 2) != 0) {
                f2 = borderStyle.height;
            }
            if ((i2 & 4) != 0) {
                f3 = borderStyle.opacity;
            }
            if ((i2 & 8) != 0) {
                f4 = borderStyle.radius;
            }
            return borderStyle.copy(str, f2, f3, f4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getOpacity() {
            return this.opacity;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getRadius() {
            return this.radius;
        }

        @NotNull
        public final BorderStyle copy(@NotNull String color, float height, float opacity, float radius) {
            color.getClass();
            return new BorderStyle(color, height, opacity, radius);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BorderStyle)) {
                return false;
            }
            BorderStyle borderStyle = (BorderStyle) other;
            return Intrinsics.e(this.color, borderStyle.color) && Float.compare(this.height, borderStyle.height) == 0 && Float.compare(this.opacity, borderStyle.opacity) == 0 && Float.compare(this.radius, borderStyle.radius) == 0;
        }

        @NotNull
        public final String getColor() {
            return this.color;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getOpacity() {
            return this.opacity;
        }

        public final float getRadius() {
            return this.radius;
        }

        public int hashCode() {
            return Float.hashCode(this.radius) + a1.c(this.opacity, a1.c(this.height, this.color.hashCode() * 31, 31), 31);
        }

        @NotNull
        public String toString() {
            String str = this.color;
            float f2 = this.height;
            return a.m(com.google.android.gms.internal.ads.a.j("BorderStyle(color=", str, ", height=", f2, ", opacity="), this.opacity, ", radius=", this.radius, ")");
        }
    }

    public DineoutRestaurantExploreMoreCardData(@NotNull String str, @NotNull String str2, float f2, float f3, @NotNull CTA cta, @NotNull String str3, @NotNull Padding padding, @NotNull CornerRadius cornerRadius, @NotNull BorderStyle borderStyle) {
        str.getClass();
        str2.getClass();
        cta.getClass();
        str3.getClass();
        padding.getClass();
        cornerRadius.getClass();
        borderStyle.getClass();
        this.previewImage = str;
        this.shadowPreviewImage = str2;
        this.imageWidth = f2;
        this.imageHeight = f3;
        this.cta = cta;
        this.backgroundColor = str3;
        this.containerPadding = padding;
        this.containerCornerRadius = cornerRadius;
        this.borderStyle = borderStyle;
    }

    public static /* synthetic */ DineoutRestaurantExploreMoreCardData copy$default(DineoutRestaurantExploreMoreCardData dineoutRestaurantExploreMoreCardData, String str, String str2, float f2, float f3, CTA cta, String str3, Padding padding, CornerRadius cornerRadius, BorderStyle borderStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dineoutRestaurantExploreMoreCardData.previewImage;
        }
        if ((i2 & 2) != 0) {
            str2 = dineoutRestaurantExploreMoreCardData.shadowPreviewImage;
        }
        if ((i2 & 4) != 0) {
            f2 = dineoutRestaurantExploreMoreCardData.imageWidth;
        }
        if ((i2 & 8) != 0) {
            f3 = dineoutRestaurantExploreMoreCardData.imageHeight;
        }
        if ((i2 & 16) != 0) {
            cta = dineoutRestaurantExploreMoreCardData.cta;
        }
        if ((i2 & 32) != 0) {
            str3 = dineoutRestaurantExploreMoreCardData.backgroundColor;
        }
        if ((i2 & 64) != 0) {
            padding = dineoutRestaurantExploreMoreCardData.containerPadding;
        }
        if ((i2 & 128) != 0) {
            cornerRadius = dineoutRestaurantExploreMoreCardData.containerCornerRadius;
        }
        if ((i2 & 256) != 0) {
            borderStyle = dineoutRestaurantExploreMoreCardData.borderStyle;
        }
        CornerRadius cornerRadius2 = cornerRadius;
        BorderStyle borderStyle2 = borderStyle;
        String str4 = str3;
        Padding padding2 = padding;
        CTA cta2 = cta;
        float f4 = f2;
        return dineoutRestaurantExploreMoreCardData.copy(str, str2, f4, f3, cta2, str4, padding2, cornerRadius2, borderStyle2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreviewImage() {
        return this.previewImage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShadowPreviewImage() {
        return this.shadowPreviewImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getImageWidth() {
        return this.imageWidth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getImageHeight() {
        return this.imageHeight;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Padding getContainerPadding() {
        return this.containerPadding;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CornerRadius getContainerCornerRadius() {
        return this.containerCornerRadius;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final DineoutRestaurantExploreMoreCardData copy(@NotNull String previewImage, @NotNull String shadowPreviewImage, float imageWidth, float imageHeight, @NotNull CTA cta, @NotNull String backgroundColor, @NotNull Padding containerPadding, @NotNull CornerRadius containerCornerRadius, @NotNull BorderStyle borderStyle) {
        previewImage.getClass();
        shadowPreviewImage.getClass();
        cta.getClass();
        backgroundColor.getClass();
        containerPadding.getClass();
        containerCornerRadius.getClass();
        borderStyle.getClass();
        return new DineoutRestaurantExploreMoreCardData(previewImage, shadowPreviewImage, imageWidth, imageHeight, cta, backgroundColor, containerPadding, containerCornerRadius, borderStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantExploreMoreCardData)) {
            return false;
        }
        DineoutRestaurantExploreMoreCardData dineoutRestaurantExploreMoreCardData = (DineoutRestaurantExploreMoreCardData) other;
        return Intrinsics.e(this.previewImage, dineoutRestaurantExploreMoreCardData.previewImage) && Intrinsics.e(this.shadowPreviewImage, dineoutRestaurantExploreMoreCardData.shadowPreviewImage) && Float.compare(this.imageWidth, dineoutRestaurantExploreMoreCardData.imageWidth) == 0 && Float.compare(this.imageHeight, dineoutRestaurantExploreMoreCardData.imageHeight) == 0 && Intrinsics.e(this.cta, dineoutRestaurantExploreMoreCardData.cta) && Intrinsics.e(this.backgroundColor, dineoutRestaurantExploreMoreCardData.backgroundColor) && Intrinsics.e(this.containerPadding, dineoutRestaurantExploreMoreCardData.containerPadding) && Intrinsics.e(this.containerCornerRadius, dineoutRestaurantExploreMoreCardData.containerCornerRadius) && Intrinsics.e(this.borderStyle, dineoutRestaurantExploreMoreCardData.borderStyle);
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final BorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final CornerRadius getContainerCornerRadius() {
        return this.containerCornerRadius;
    }

    @NotNull
    public final Padding getContainerPadding() {
        return this.containerPadding;
    }

    @NotNull
    public final CTA getCta() {
        return this.cta;
    }

    public final float getImageHeight() {
        return this.imageHeight;
    }

    public final float getImageWidth() {
        return this.imageWidth;
    }

    @NotNull
    public final String getPreviewImage() {
        return this.previewImage;
    }

    @NotNull
    public final String getShadowPreviewImage() {
        return this.shadowPreviewImage;
    }

    public int hashCode() {
        return this.borderStyle.hashCode() + ((this.containerCornerRadius.hashCode() + ((this.containerPadding.hashCode() + w.b((this.cta.hashCode() + a1.c(this.imageHeight, a1.c(this.imageWidth, w.b(this.previewImage.hashCode() * 31, 31, this.shadowPreviewImage), 31), 31)) * 31, 31, this.backgroundColor)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.previewImage;
        String str2 = this.shadowPreviewImage;
        float f2 = this.imageWidth;
        float f3 = this.imageHeight;
        CTA cta = this.cta;
        String str3 = this.backgroundColor;
        Padding padding = this.containerPadding;
        CornerRadius cornerRadius = this.containerCornerRadius;
        BorderStyle borderStyle = this.borderStyle;
        StringBuilder sbW = w.w("DineoutRestaurantExploreMoreCardData(previewImage=", str, ", shadowPreviewImage=", str2, ", imageWidth=");
        com.google.android.gms.internal.ads.a.x(sbW, f2, ", imageHeight=", f3, ", cta=");
        sbW.append(cta);
        sbW.append(", backgroundColor=");
        sbW.append(str3);
        sbW.append(", containerPadding=");
        sbW.append(padding);
        sbW.append(", containerCornerRadius=");
        sbW.append(cornerRadius);
        sbW.append(", borderStyle=");
        sbW.append(borderStyle);
        sbW.append(")");
        return sbW.toString();
    }
}
