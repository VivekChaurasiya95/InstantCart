package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StrokeStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "stroke_width", "", "stroke_color", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "stroke_gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getStroke_width", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "Ljava/lang/String;", "getStroke_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getStroke_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StrokeStyle extends Message {

    @NotNull
    public static final ProtoAdapter<StrokeStyle> ADAPTER = new an(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StrokeStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StrokeStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strokeColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String stroke_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "strokeGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final LinearGradient stroke_gradient;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", jsonName = "strokeWidth", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Dimension stroke_width;

    public /* synthetic */ StrokeStyle(Dimension dimension, String str, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : linearGradient, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static StrokeStyle a(StrokeStyle strokeStyle, Dimension dimension, LinearGradient linearGradient, ByteString byteString) {
        String str = strokeStyle.stroke_color;
        strokeStyle.getClass();
        return new StrokeStyle(dimension, str, linearGradient, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StrokeStyle)) {
            return false;
        }
        StrokeStyle strokeStyle = (StrokeStyle) obj;
        return Intrinsics.e(unknownFields(), strokeStyle.unknownFields()) && Intrinsics.e(this.stroke_width, strokeStyle.stroke_width) && Intrinsics.e(this.stroke_color, strokeStyle.stroke_color) && Intrinsics.e(this.stroke_gradient, strokeStyle.stroke_gradient);
    }

    @NotNull
    public final String getStroke_color() {
        return this.stroke_color;
    }

    public final LinearGradient getStroke_gradient() {
        return this.stroke_gradient;
    }

    public final Dimension getStroke_width() {
        return this.stroke_width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Dimension dimension = this.stroke_width;
        int iB = defpackage.w.b((iHashCode + (dimension != null ? dimension.hashCode() : 0)) * 37, 37, this.stroke_color);
        LinearGradient linearGradient = this.stroke_gradient;
        int iHashCode2 = iB + (linearGradient != null ? linearGradient.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Dimension dimension = this.stroke_width;
        if (dimension != null) {
            com.swiggy.assure.v1.x0.y("stroke_width=", dimension, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("stroke_color=", Internal.sanitize(this.stroke_color), arrayList);
        LinearGradient linearGradient = this.stroke_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("stroke_gradient=", linearGradient, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "StrokeStyle{", "}", null, 56);
    }

    public StrokeStyle() {
        this(null, null, null, null, 15, null);
    }

    public StrokeStyle(Dimension dimension, @NotNull String str, LinearGradient linearGradient, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.stroke_width = dimension;
        this.stroke_color = str;
        this.stroke_gradient = linearGradient;
    }
}
