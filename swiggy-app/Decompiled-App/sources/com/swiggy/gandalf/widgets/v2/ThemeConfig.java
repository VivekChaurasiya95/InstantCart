package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010\r\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b$\u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b(\u0010!R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "selected_background_details", "unselected_background_details", "Lcom/swiggy/gandalf/widgets/v2/StrokeDetails;", "selected_stroke_details", "unselected_stroke_details", "", "selected_text_color", "unselected_text_color", "selected_asset_id", "unselected_asset_id", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "top_linear_gradient", "background_overlay_color", "Lcom/swiggy/gandalf/widgets/v2/IconOpacity;", "selected_icon_opacity", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/StrokeDetails;Lcom/swiggy/gandalf/widgets/v2/StrokeDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/IconOpacity;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getSelected_background_details", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getUnselected_background_details", "Lcom/swiggy/gandalf/widgets/v2/StrokeDetails;", "getSelected_stroke_details", "()Lcom/swiggy/gandalf/widgets/v2/StrokeDetails;", "getUnselected_stroke_details", "Ljava/lang/String;", "getSelected_text_color", "()Ljava/lang/String;", "getUnselected_text_color", "getSelected_asset_id", "getUnselected_asset_id", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getTop_linear_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBackground_overlay_color", "Lcom/swiggy/gandalf/widgets/v2/IconOpacity;", "getSelected_icon_opacity", "()Lcom/swiggy/gandalf/widgets/v2/IconOpacity;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThemeConfig extends Message {

    @NotNull
    public static final ProtoAdapter<ThemeConfig> ADAPTER = new ip(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemeConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ThemeConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/theme_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundOverlayColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String background_overlay_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String selected_asset_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "selectedBackgroundDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final BackgroundDetails selected_background_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IconOpacity#ADAPTER", jsonName = "selectedIconOpacity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final IconOpacity selected_icon_opacity;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StrokeDetails#ADAPTER", jsonName = "selectedStrokeDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StrokeDetails selected_stroke_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String selected_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "topLinearGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final LinearGradient top_linear_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String unselected_asset_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "unselectedBackgroundDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final BackgroundDetails unselected_background_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StrokeDetails#ADAPTER", jsonName = "unselectedStrokeDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StrokeDetails unselected_stroke_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String unselected_text_color;

    public /* synthetic */ ThemeConfig(BackgroundDetails backgroundDetails, BackgroundDetails backgroundDetails2, StrokeDetails strokeDetails, StrokeDetails strokeDetails2, String str, String str2, String str3, String str4, LinearGradient linearGradient, String str5, IconOpacity iconOpacity, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : backgroundDetails, (i2 & 2) != 0 ? null : backgroundDetails2, (i2 & 4) != 0 ? null : strokeDetails, (i2 & 8) != 0 ? null : strokeDetails2, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? "" : str2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? null : linearGradient, (i2 & 512) == 0 ? str5 : "", (i2 & 1024) == 0 ? iconOpacity : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static ThemeConfig a(ThemeConfig themeConfig, BackgroundDetails backgroundDetails, BackgroundDetails backgroundDetails2, StrokeDetails strokeDetails, StrokeDetails strokeDetails2, LinearGradient linearGradient, IconOpacity iconOpacity, ByteString byteString) {
        String str = themeConfig.selected_text_color;
        String str2 = themeConfig.unselected_text_color;
        String str3 = themeConfig.selected_asset_id;
        String str4 = themeConfig.unselected_asset_id;
        String str5 = themeConfig.background_overlay_color;
        themeConfig.getClass();
        return new ThemeConfig(backgroundDetails, backgroundDetails2, strokeDetails, strokeDetails2, str, str2, str3, str4, linearGradient, str5, iconOpacity, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThemeConfig)) {
            return false;
        }
        ThemeConfig themeConfig = (ThemeConfig) obj;
        return Intrinsics.e(unknownFields(), themeConfig.unknownFields()) && Intrinsics.e(this.selected_background_details, themeConfig.selected_background_details) && Intrinsics.e(this.unselected_background_details, themeConfig.unselected_background_details) && Intrinsics.e(this.selected_stroke_details, themeConfig.selected_stroke_details) && Intrinsics.e(this.unselected_stroke_details, themeConfig.unselected_stroke_details) && Intrinsics.e(this.selected_text_color, themeConfig.selected_text_color) && Intrinsics.e(this.unselected_text_color, themeConfig.unselected_text_color) && Intrinsics.e(this.selected_asset_id, themeConfig.selected_asset_id) && Intrinsics.e(this.unselected_asset_id, themeConfig.unselected_asset_id) && Intrinsics.e(this.top_linear_gradient, themeConfig.top_linear_gradient) && Intrinsics.e(this.background_overlay_color, themeConfig.background_overlay_color) && Intrinsics.e(this.selected_icon_opacity, themeConfig.selected_icon_opacity);
    }

    @NotNull
    public final String getBackground_overlay_color() {
        return this.background_overlay_color;
    }

    @NotNull
    public final String getSelected_asset_id() {
        return this.selected_asset_id;
    }

    public final BackgroundDetails getSelected_background_details() {
        return this.selected_background_details;
    }

    public final IconOpacity getSelected_icon_opacity() {
        return this.selected_icon_opacity;
    }

    public final StrokeDetails getSelected_stroke_details() {
        return this.selected_stroke_details;
    }

    @NotNull
    public final String getSelected_text_color() {
        return this.selected_text_color;
    }

    public final LinearGradient getTop_linear_gradient() {
        return this.top_linear_gradient;
    }

    @NotNull
    public final String getUnselected_asset_id() {
        return this.unselected_asset_id;
    }

    public final BackgroundDetails getUnselected_background_details() {
        return this.unselected_background_details;
    }

    public final StrokeDetails getUnselected_stroke_details() {
        return this.unselected_stroke_details;
    }

    @NotNull
    public final String getUnselected_text_color() {
        return this.unselected_text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        BackgroundDetails backgroundDetails = this.selected_background_details;
        int iHashCode2 = (iHashCode + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37;
        BackgroundDetails backgroundDetails2 = this.unselected_background_details;
        int iHashCode3 = (iHashCode2 + (backgroundDetails2 != null ? backgroundDetails2.hashCode() : 0)) * 37;
        StrokeDetails strokeDetails = this.selected_stroke_details;
        int iHashCode4 = (iHashCode3 + (strokeDetails != null ? strokeDetails.hashCode() : 0)) * 37;
        StrokeDetails strokeDetails2 = this.unselected_stroke_details;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode4 + (strokeDetails2 != null ? strokeDetails2.hashCode() : 0)) * 37, 37, this.selected_text_color), 37, this.unselected_text_color), 37, this.selected_asset_id), 37, this.unselected_asset_id);
        LinearGradient linearGradient = this.top_linear_gradient;
        int iB2 = defpackage.w.b((iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.background_overlay_color);
        IconOpacity iconOpacity = this.selected_icon_opacity;
        int iHashCode5 = iB2 + (iconOpacity != null ? iconOpacity.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        BackgroundDetails backgroundDetails = this.selected_background_details;
        if (backgroundDetails != null) {
            arrayList.add("selected_background_details=" + backgroundDetails);
        }
        BackgroundDetails backgroundDetails2 = this.unselected_background_details;
        if (backgroundDetails2 != null) {
            arrayList.add("unselected_background_details=" + backgroundDetails2);
        }
        StrokeDetails strokeDetails = this.selected_stroke_details;
        if (strokeDetails != null) {
            arrayList.add("selected_stroke_details=" + strokeDetails);
        }
        StrokeDetails strokeDetails2 = this.unselected_stroke_details;
        if (strokeDetails2 != null) {
            arrayList.add("unselected_stroke_details=" + strokeDetails2);
        }
        com.google.android.gms.internal.ads.a.v("selected_text_color=", Internal.sanitize(this.selected_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_text_color=", Internal.sanitize(this.unselected_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_asset_id=", Internal.sanitize(this.selected_asset_id), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_asset_id=", Internal.sanitize(this.unselected_asset_id), arrayList);
        LinearGradient linearGradient = this.top_linear_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("top_linear_gradient=", linearGradient, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("background_overlay_color=", Internal.sanitize(this.background_overlay_color), arrayList);
        IconOpacity iconOpacity = this.selected_icon_opacity;
        if (iconOpacity != null) {
            arrayList.add("selected_icon_opacity=" + iconOpacity);
        }
        return CollectionsKt.b0(arrayList, ", ", "ThemeConfig{", "}", null, 56);
    }

    public ThemeConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public ThemeConfig(BackgroundDetails backgroundDetails, BackgroundDetails backgroundDetails2, StrokeDetails strokeDetails, StrokeDetails strokeDetails2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, LinearGradient linearGradient, @NotNull String str5, IconOpacity iconOpacity, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.selected_background_details = backgroundDetails;
        this.unselected_background_details = backgroundDetails2;
        this.selected_stroke_details = strokeDetails;
        this.unselected_stroke_details = strokeDetails2;
        this.selected_text_color = str;
        this.unselected_text_color = str2;
        this.selected_asset_id = str3;
        this.unselected_asset_id = str4;
        this.top_linear_gradient = linearGradient;
        this.background_overlay_color = str5;
        this.selected_icon_opacity = iconOpacity;
    }
}
