package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\"\u0010\u0015¨\u0006#"}, d2 = {"Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "bg_gradient", "", "rating_icon_color", "rating_text_color", "rating_count_text_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "rating_font_name", "rating_count_font_name", "Lcom/swiggy/presentation/food/v2/BrandLabelPresentationConfig;", "brand_label_presentation_config", "stroke_gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/presentation/food/v2/BrandLabelPresentationConfig;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBg_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Ljava/lang/String;", "getRating_icon_color", "()Ljava/lang/String;", "getRating_text_color", "getRating_count_text_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getRating_font_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getRating_count_font_name", "Lcom/swiggy/presentation/food/v2/BrandLabelPresentationConfig;", "getBrand_label_presentation_config", "()Lcom/swiggy/presentation/food/v2/BrandLabelPresentationConfig;", "getStroke_gradient", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingsPresentationConfig extends Message {

    @NotNull
    public static final ProtoAdapter<RatingsPresentationConfig> ADAPTER = new i9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RatingsPresentationConfig.class), "type.googleapis.com/swiggy.presentation.food.v2.RatingsPresentationConfig", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/ratings.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "bgGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LinearGradient bg_gradient;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BrandLabelPresentationConfig#ADAPTER", jsonName = "brandLabelPresentationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final BrandLabelPresentationConfig brand_label_presentation_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "ratingCountFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final FontName rating_count_font_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingCountTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String rating_count_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "ratingFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final FontName rating_font_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingIconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String rating_icon_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String rating_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "strokeGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final LinearGradient stroke_gradient;

    public /* synthetic */ RatingsPresentationConfig(LinearGradient linearGradient, String str, String str2, String str3, FontName fontName, FontName fontName2, BrandLabelPresentationConfig brandLabelPresentationConfig, LinearGradient linearGradient2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : linearGradient, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 32) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 64) != 0 ? null : brandLabelPresentationConfig, (i2 & 128) != 0 ? null : linearGradient2, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static RatingsPresentationConfig a(RatingsPresentationConfig ratingsPresentationConfig, LinearGradient linearGradient, BrandLabelPresentationConfig brandLabelPresentationConfig, LinearGradient linearGradient2, ByteString byteString) {
        String str = ratingsPresentationConfig.rating_icon_color;
        String str2 = ratingsPresentationConfig.rating_text_color;
        String str3 = ratingsPresentationConfig.rating_count_text_color;
        FontName fontName = ratingsPresentationConfig.rating_font_name;
        FontName fontName2 = ratingsPresentationConfig.rating_count_font_name;
        ratingsPresentationConfig.getClass();
        return new RatingsPresentationConfig(linearGradient, str, str2, str3, fontName, fontName2, brandLabelPresentationConfig, linearGradient2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RatingsPresentationConfig)) {
            return false;
        }
        RatingsPresentationConfig ratingsPresentationConfig = (RatingsPresentationConfig) obj;
        return Intrinsics.e(unknownFields(), ratingsPresentationConfig.unknownFields()) && Intrinsics.e(this.bg_gradient, ratingsPresentationConfig.bg_gradient) && Intrinsics.e(this.rating_icon_color, ratingsPresentationConfig.rating_icon_color) && Intrinsics.e(this.rating_text_color, ratingsPresentationConfig.rating_text_color) && Intrinsics.e(this.rating_count_text_color, ratingsPresentationConfig.rating_count_text_color) && Intrinsics.e(this.rating_font_name, ratingsPresentationConfig.rating_font_name) && Intrinsics.e(this.rating_count_font_name, ratingsPresentationConfig.rating_count_font_name) && Intrinsics.e(this.brand_label_presentation_config, ratingsPresentationConfig.brand_label_presentation_config) && Intrinsics.e(this.stroke_gradient, ratingsPresentationConfig.stroke_gradient);
    }

    public final LinearGradient getBg_gradient() {
        return this.bg_gradient;
    }

    public final BrandLabelPresentationConfig getBrand_label_presentation_config() {
        return this.brand_label_presentation_config;
    }

    @NotNull
    public final FontName getRating_count_font_name() {
        return this.rating_count_font_name;
    }

    @NotNull
    public final String getRating_count_text_color() {
        return this.rating_count_text_color;
    }

    @NotNull
    public final FontName getRating_font_name() {
        return this.rating_font_name;
    }

    @NotNull
    public final String getRating_icon_color() {
        return this.rating_icon_color;
    }

    @NotNull
    public final String getRating_text_color() {
        return this.rating_text_color;
    }

    public final LinearGradient getStroke_gradient() {
        return this.stroke_gradient;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LinearGradient linearGradient = this.bg_gradient;
        int iA = com.swiggy.assure.v1.x0.a(this.rating_count_font_name, com.swiggy.assure.v1.x0.a(this.rating_font_name, defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.rating_icon_color), 37, this.rating_text_color), 37, this.rating_count_text_color), 37), 37);
        BrandLabelPresentationConfig brandLabelPresentationConfig = this.brand_label_presentation_config;
        int iHashCode2 = (iA + (brandLabelPresentationConfig != null ? brandLabelPresentationConfig.hashCode() : 0)) * 37;
        LinearGradient linearGradient2 = this.stroke_gradient;
        int iHashCode3 = iHashCode2 + (linearGradient2 != null ? linearGradient2.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        LinearGradient linearGradient = this.bg_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("bg_gradient=", linearGradient, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("rating_icon_color=", Internal.sanitize(this.rating_icon_color), arrayList);
        com.google.android.gms.internal.ads.a.v("rating_text_color=", Internal.sanitize(this.rating_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("rating_count_text_color=", Internal.sanitize(this.rating_count_text_color), arrayList);
        com.google.android.gms.internal.ads.a.s("rating_font_name=", this.rating_font_name, arrayList);
        com.google.android.gms.internal.ads.a.s("rating_count_font_name=", this.rating_count_font_name, arrayList);
        BrandLabelPresentationConfig brandLabelPresentationConfig = this.brand_label_presentation_config;
        if (brandLabelPresentationConfig != null) {
            arrayList.add("brand_label_presentation_config=" + brandLabelPresentationConfig);
        }
        LinearGradient linearGradient2 = this.stroke_gradient;
        if (linearGradient2 != null) {
            com.appsflyer.internal.k.w("stroke_gradient=", linearGradient2, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "RatingsPresentationConfig{", "}", null, 56);
    }

    public RatingsPresentationConfig() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public RatingsPresentationConfig(LinearGradient linearGradient, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull FontName fontName, @NotNull FontName fontName2, BrandLabelPresentationConfig brandLabelPresentationConfig, LinearGradient linearGradient2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.bg_gradient = linearGradient;
        this.rating_icon_color = str;
        this.rating_text_color = str2;
        this.rating_count_text_color = str3;
        this.rating_font_name = fontName;
        this.rating_count_font_name = fontName2;
        this.brand_label_presentation_config = brandLabelPresentationConfig;
        this.stroke_gradient = linearGradient2;
    }
}
