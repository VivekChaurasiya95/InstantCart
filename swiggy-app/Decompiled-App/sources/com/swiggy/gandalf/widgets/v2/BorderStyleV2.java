package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BorderStyleV2;", "Lcom/squareup/wire/Message;", "", "", "color", "", ComposeSessionReplayConstants.CSS.HEIGHT, "opacity", "blur_value", "gap", "radius", "unselected_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;FFFFFLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "F", "getHeight", "()F", "getOpacity", "getBlur_value", "getGap", "getRadius", "getUnselected_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BorderStyleV2 extends Message {

    @NotNull
    public static final ProtoAdapter<BorderStyleV2> ADAPTER = new i1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BorderStyleV2.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BorderStyleV2", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/border_style.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "blurValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final float blur_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float gap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float opacity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final float radius;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String unselected_color;

    public /* synthetic */ BorderStyleV2(String str, float f2, float f3, float f4, float f5, float f6, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0.0f : f2, (i2 & 4) != 0 ? 0.0f : f3, (i2 & 8) != 0 ? 0.0f : f4, (i2 & 16) != 0 ? 0.0f : f5, (i2 & 32) != 0 ? 0.0f : f6, (i2 & 64) != 0 ? "" : str2, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static BorderStyleV2 a(BorderStyleV2 borderStyleV2, ByteString byteString) {
        String str = borderStyleV2.color;
        float f2 = borderStyleV2.height;
        float f3 = borderStyleV2.opacity;
        float f4 = borderStyleV2.blur_value;
        float f5 = borderStyleV2.gap;
        float f6 = borderStyleV2.radius;
        String str2 = borderStyleV2.unselected_color;
        borderStyleV2.getClass();
        return new BorderStyleV2(str, f2, f3, f4, f5, f6, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BorderStyleV2)) {
            return false;
        }
        BorderStyleV2 borderStyleV2 = (BorderStyleV2) obj;
        return Intrinsics.e(unknownFields(), borderStyleV2.unknownFields()) && Intrinsics.e(this.color, borderStyleV2.color) && this.height == borderStyleV2.height && this.opacity == borderStyleV2.opacity && this.blur_value == borderStyleV2.blur_value && this.gap == borderStyleV2.gap && this.radius == borderStyleV2.radius && Intrinsics.e(this.unselected_color, borderStyleV2.unselected_color);
    }

    public final float getBlur_value() {
        return this.blur_value;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final float getGap() {
        return this.gap;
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

    @NotNull
    public final String getUnselected_color() {
        return this.unselected_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unselected_color.hashCode() + androidx.appcompat.widget.a1.c(this.radius, androidx.appcompat.widget.a1.c(this.gap, androidx.appcompat.widget.a1.c(this.blur_value, androidx.appcompat.widget.a1.c(this.opacity, androidx.appcompat.widget.a1.c(this.height, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.color), 37), 37), 37), 37), 37);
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
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        com.google.android.gms.internal.ads.a.p("height=", this.height, arrayList);
        com.google.android.gms.internal.ads.a.p("opacity=", this.opacity, arrayList);
        com.google.android.gms.internal.ads.a.p("blur_value=", this.blur_value, arrayList);
        com.google.android.gms.internal.ads.a.p("gap=", this.gap, arrayList);
        com.google.android.gms.internal.ads.a.p("radius=", this.radius, arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_color=", Internal.sanitize(this.unselected_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "BorderStyleV2{", "}", null, 56);
    }

    public BorderStyleV2() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 255, null);
    }

    public BorderStyleV2(@NotNull String str, float f2, float f3, float f4, float f5, float f6, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.color = str;
        this.height = f2;
        this.opacity = f3;
        this.blur_value = f4;
        this.gap = f5;
        this.radius = f6;
        this.unselected_color = str2;
    }
}
