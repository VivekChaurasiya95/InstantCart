package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010!JÂ\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b$\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b(\u0010!¨\u0006@"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/FestiveItemStyle;", "", "ctaBackgroundColor", "", "ctaBorderColor", "itemDescriptionColor", "initialPriceColor", "finalPriceColor", "variantTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/VariantTheme;", "backgroundImage", "ctaIconColor", "ctaCornerRadius", "", "itemImageBackgroundColor", "itemImageCornerRadius", "itemQuantityTextColor", "itemQuantityBackgroundColor", "itemQuantityStrokeColor", "itemQuantityCornerRadius", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/VariantTheme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "getCtaBackgroundColor", "()Ljava/lang/String;", "getCtaBorderColor", "getItemDescriptionColor", "getInitialPriceColor", "getFinalPriceColor", "getVariantTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/VariantTheme;", "getBackgroundImage", "getCtaIconColor", "getCtaCornerRadius", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getItemImageBackgroundColor", "getItemImageCornerRadius", "getItemQuantityTextColor", "getItemQuantityBackgroundColor", "getItemQuantityStrokeColor", "getItemQuantityCornerRadius", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/VariantTheme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Lin/swiggy/android/tejas/commons/listing/grid/model/FestiveItemStyle;", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FestiveItemStyle {
    private final String backgroundImage;
    private final String ctaBackgroundColor;
    private final String ctaBorderColor;
    private final Float ctaCornerRadius;
    private final String ctaIconColor;
    private final String finalPriceColor;
    private final String initialPriceColor;
    private final String itemDescriptionColor;
    private final String itemImageBackgroundColor;
    private final Float itemImageCornerRadius;
    private final String itemQuantityBackgroundColor;
    private final Float itemQuantityCornerRadius;
    private final String itemQuantityStrokeColor;
    private final String itemQuantityTextColor;
    private final VariantTheme variantTheme;

    public /* synthetic */ FestiveItemStyle(String str, String str2, String str3, String str4, String str5, VariantTheme variantTheme, String str6, String str7, Float f2, String str8, Float f3, String str9, String str10, String str11, Float f4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : variantTheme, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : f2, (i2 & 512) != 0 ? null : str8, (i2 & 1024) != 0 ? null : f3, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str9, (i2 & 4096) != 0 ? null : str10, (i2 & 8192) != 0 ? null : str11, (i2 & 16384) != 0 ? null : f4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaBackgroundColor() {
        return this.ctaBackgroundColor;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getItemImageBackgroundColor() {
        return this.itemImageBackgroundColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Float getItemImageCornerRadius() {
        return this.itemImageCornerRadius;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getItemQuantityTextColor() {
        return this.itemQuantityTextColor;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getItemQuantityBackgroundColor() {
        return this.itemQuantityBackgroundColor;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getItemQuantityStrokeColor() {
        return this.itemQuantityStrokeColor;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Float getItemQuantityCornerRadius() {
        return this.itemQuantityCornerRadius;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaBorderColor() {
        return this.ctaBorderColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemDescriptionColor() {
        return this.itemDescriptionColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInitialPriceColor() {
        return this.initialPriceColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFinalPriceColor() {
        return this.finalPriceColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VariantTheme getVariantTheme() {
        return this.variantTheme;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCtaIconColor() {
        return this.ctaIconColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Float getCtaCornerRadius() {
        return this.ctaCornerRadius;
    }

    @NotNull
    public final FestiveItemStyle copy(String ctaBackgroundColor, String ctaBorderColor, String itemDescriptionColor, String initialPriceColor, String finalPriceColor, VariantTheme variantTheme, String backgroundImage, String ctaIconColor, Float ctaCornerRadius, String itemImageBackgroundColor, Float itemImageCornerRadius, String itemQuantityTextColor, String itemQuantityBackgroundColor, String itemQuantityStrokeColor, Float itemQuantityCornerRadius) {
        return new FestiveItemStyle(ctaBackgroundColor, ctaBorderColor, itemDescriptionColor, initialPriceColor, finalPriceColor, variantTheme, backgroundImage, ctaIconColor, ctaCornerRadius, itemImageBackgroundColor, itemImageCornerRadius, itemQuantityTextColor, itemQuantityBackgroundColor, itemQuantityStrokeColor, itemQuantityCornerRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FestiveItemStyle)) {
            return false;
        }
        FestiveItemStyle festiveItemStyle = (FestiveItemStyle) other;
        return Intrinsics.e(this.ctaBackgroundColor, festiveItemStyle.ctaBackgroundColor) && Intrinsics.e(this.ctaBorderColor, festiveItemStyle.ctaBorderColor) && Intrinsics.e(this.itemDescriptionColor, festiveItemStyle.itemDescriptionColor) && Intrinsics.e(this.initialPriceColor, festiveItemStyle.initialPriceColor) && Intrinsics.e(this.finalPriceColor, festiveItemStyle.finalPriceColor) && Intrinsics.e(this.variantTheme, festiveItemStyle.variantTheme) && Intrinsics.e(this.backgroundImage, festiveItemStyle.backgroundImage) && Intrinsics.e(this.ctaIconColor, festiveItemStyle.ctaIconColor) && Intrinsics.e(this.ctaCornerRadius, festiveItemStyle.ctaCornerRadius) && Intrinsics.e(this.itemImageBackgroundColor, festiveItemStyle.itemImageBackgroundColor) && Intrinsics.e(this.itemImageCornerRadius, festiveItemStyle.itemImageCornerRadius) && Intrinsics.e(this.itemQuantityTextColor, festiveItemStyle.itemQuantityTextColor) && Intrinsics.e(this.itemQuantityBackgroundColor, festiveItemStyle.itemQuantityBackgroundColor) && Intrinsics.e(this.itemQuantityStrokeColor, festiveItemStyle.itemQuantityStrokeColor) && Intrinsics.e(this.itemQuantityCornerRadius, festiveItemStyle.itemQuantityCornerRadius);
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getCtaBackgroundColor() {
        return this.ctaBackgroundColor;
    }

    public final String getCtaBorderColor() {
        return this.ctaBorderColor;
    }

    public final Float getCtaCornerRadius() {
        return this.ctaCornerRadius;
    }

    public final String getCtaIconColor() {
        return this.ctaIconColor;
    }

    public final String getFinalPriceColor() {
        return this.finalPriceColor;
    }

    public final String getInitialPriceColor() {
        return this.initialPriceColor;
    }

    public final String getItemDescriptionColor() {
        return this.itemDescriptionColor;
    }

    public final String getItemImageBackgroundColor() {
        return this.itemImageBackgroundColor;
    }

    public final Float getItemImageCornerRadius() {
        return this.itemImageCornerRadius;
    }

    public final String getItemQuantityBackgroundColor() {
        return this.itemQuantityBackgroundColor;
    }

    public final Float getItemQuantityCornerRadius() {
        return this.itemQuantityCornerRadius;
    }

    public final String getItemQuantityStrokeColor() {
        return this.itemQuantityStrokeColor;
    }

    public final String getItemQuantityTextColor() {
        return this.itemQuantityTextColor;
    }

    public final VariantTheme getVariantTheme() {
        return this.variantTheme;
    }

    public int hashCode() {
        String str = this.ctaBackgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaBorderColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemDescriptionColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.initialPriceColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.finalPriceColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        VariantTheme variantTheme = this.variantTheme;
        int iHashCode6 = (iHashCode5 + (variantTheme == null ? 0 : variantTheme.hashCode())) * 31;
        String str6 = this.backgroundImage;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.ctaIconColor;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f2 = this.ctaCornerRadius;
        int iHashCode9 = (iHashCode8 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str8 = this.itemImageBackgroundColor;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f3 = this.itemImageCornerRadius;
        int iHashCode11 = (iHashCode10 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str9 = this.itemQuantityTextColor;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.itemQuantityBackgroundColor;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.itemQuantityStrokeColor;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Float f4 = this.itemQuantityCornerRadius;
        return iHashCode14 + (f4 != null ? f4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.ctaBackgroundColor;
        String str2 = this.ctaBorderColor;
        String str3 = this.itemDescriptionColor;
        String str4 = this.initialPriceColor;
        String str5 = this.finalPriceColor;
        VariantTheme variantTheme = this.variantTheme;
        String str6 = this.backgroundImage;
        String str7 = this.ctaIconColor;
        Float f2 = this.ctaCornerRadius;
        String str8 = this.itemImageBackgroundColor;
        Float f3 = this.itemImageCornerRadius;
        String str9 = this.itemQuantityTextColor;
        String str10 = this.itemQuantityBackgroundColor;
        String str11 = this.itemQuantityStrokeColor;
        Float f4 = this.itemQuantityCornerRadius;
        StringBuilder sbW = w.w("FestiveItemStyle(ctaBackgroundColor=", str, ", ctaBorderColor=", str2, ", itemDescriptionColor=");
        a.z(sbW, str3, ", initialPriceColor=", str4, ", finalPriceColor=");
        sbW.append(str5);
        sbW.append(", variantTheme=");
        sbW.append(variantTheme);
        sbW.append(", backgroundImage=");
        a.z(sbW, str6, ", ctaIconColor=", str7, ", ctaCornerRadius=");
        sbW.append(f2);
        sbW.append(", itemImageBackgroundColor=");
        sbW.append(str8);
        sbW.append(", itemImageCornerRadius=");
        sbW.append(f3);
        sbW.append(", itemQuantityTextColor=");
        sbW.append(str9);
        sbW.append(", itemQuantityBackgroundColor=");
        a.z(sbW, str10, ", itemQuantityStrokeColor=", str11, ", itemQuantityCornerRadius=");
        sbW.append(f4);
        sbW.append(")");
        return sbW.toString();
    }

    public FestiveItemStyle(String str, String str2, String str3, String str4, String str5, VariantTheme variantTheme, String str6, String str7, Float f2, String str8, Float f3, String str9, String str10, String str11, Float f4) {
        this.ctaBackgroundColor = str;
        this.ctaBorderColor = str2;
        this.itemDescriptionColor = str3;
        this.initialPriceColor = str4;
        this.finalPriceColor = str5;
        this.variantTheme = variantTheme;
        this.backgroundImage = str6;
        this.ctaIconColor = str7;
        this.ctaCornerRadius = f2;
        this.itemImageBackgroundColor = str8;
        this.itemImageCornerRadius = f3;
        this.itemQuantityTextColor = str9;
        this.itemQuantityBackgroundColor = str10;
        this.itemQuantityStrokeColor = str11;
        this.itemQuantityCornerRadius = f4;
    }

    public FestiveItemStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }
}
