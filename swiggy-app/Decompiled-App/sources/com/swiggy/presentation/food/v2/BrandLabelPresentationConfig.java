package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/BrandLabelPresentationConfig;", "Lcom/squareup/wire/Message;", "", "", "text_color", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "stroke_gradient", "brand_label_text", "bg_gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getStroke_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBrand_label_text", "getBg_gradient", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BrandLabelPresentationConfig extends Message {

    @NotNull
    public static final ProtoAdapter<BrandLabelPresentationConfig> ADAPTER = new d0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BrandLabelPresentationConfig.class), "type.googleapis.com/swiggy.presentation.food.v2.BrandLabelPresentationConfig", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/ratings.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "bgGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LinearGradient bg_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "brandLabelText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String brand_label_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "strokeGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LinearGradient stroke_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text_color;

    public /* synthetic */ BrandLabelPresentationConfig(String str, LinearGradient linearGradient, String str2, LinearGradient linearGradient2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : linearGradient, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : linearGradient2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static BrandLabelPresentationConfig a(BrandLabelPresentationConfig brandLabelPresentationConfig, LinearGradient linearGradient, LinearGradient linearGradient2, ByteString byteString) {
        String str = brandLabelPresentationConfig.text_color;
        String str2 = brandLabelPresentationConfig.brand_label_text;
        brandLabelPresentationConfig.getClass();
        return new BrandLabelPresentationConfig(str, linearGradient, str2, linearGradient2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrandLabelPresentationConfig)) {
            return false;
        }
        BrandLabelPresentationConfig brandLabelPresentationConfig = (BrandLabelPresentationConfig) obj;
        return Intrinsics.e(unknownFields(), brandLabelPresentationConfig.unknownFields()) && Intrinsics.e(this.text_color, brandLabelPresentationConfig.text_color) && Intrinsics.e(this.stroke_gradient, brandLabelPresentationConfig.stroke_gradient) && Intrinsics.e(this.brand_label_text, brandLabelPresentationConfig.brand_label_text) && Intrinsics.e(this.bg_gradient, brandLabelPresentationConfig.bg_gradient);
    }

    public final LinearGradient getBg_gradient() {
        return this.bg_gradient;
    }

    @NotNull
    public final String getBrand_label_text() {
        return this.brand_label_text;
    }

    public final LinearGradient getStroke_gradient() {
        return this.stroke_gradient;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text_color);
        LinearGradient linearGradient = this.stroke_gradient;
        int iB2 = defpackage.w.b((iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.brand_label_text);
        LinearGradient linearGradient2 = this.bg_gradient;
        int iHashCode = iB2 + (linearGradient2 != null ? linearGradient2.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        LinearGradient linearGradient = this.stroke_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("stroke_gradient=", linearGradient, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("brand_label_text=", Internal.sanitize(this.brand_label_text), arrayList);
        LinearGradient linearGradient2 = this.bg_gradient;
        if (linearGradient2 != null) {
            com.appsflyer.internal.k.w("bg_gradient=", linearGradient2, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "BrandLabelPresentationConfig{", "}", null, 56);
    }

    public BrandLabelPresentationConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public BrandLabelPresentationConfig(@NotNull String str, LinearGradient linearGradient, @NotNull String str2, LinearGradient linearGradient2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text_color = str;
        this.stroke_gradient = linearGradient;
        this.brand_label_text = str2;
        this.bg_gradient = linearGradient2;
    }
}
