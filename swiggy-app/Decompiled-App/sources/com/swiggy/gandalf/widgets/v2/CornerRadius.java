package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "Lcom/squareup/wire/Message;", "", "", "top_left", "top_right", "bottom_left", "bottom_right", "Lokio/ByteString;", "unknownFields", "<init>", "(FFFFLokio/ByteString;)V", "F", "getTop_left", "()F", "getTop_right", "getBottom_left", "getBottom_right", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CornerRadius extends Message {

    @NotNull
    public static final ProtoAdapter<CornerRadius> ADAPTER = new m4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CornerRadius.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CornerRadius", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/corner_radius.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "bottomLeft", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float bottom_left;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "bottomRight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final float bottom_right;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "topLeft", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final float top_left;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "topRight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float top_right;

    public /* synthetic */ CornerRadius(float f2, float f3, float f4, float f5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? 0.0f : f4, (i2 & 8) != 0 ? 0.0f : f5, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static CornerRadius a(CornerRadius cornerRadius, ByteString byteString) {
        float f2 = cornerRadius.top_left;
        float f3 = cornerRadius.top_right;
        float f4 = cornerRadius.bottom_left;
        float f5 = cornerRadius.bottom_right;
        cornerRadius.getClass();
        return new CornerRadius(f2, f3, f4, f5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CornerRadius)) {
            return false;
        }
        CornerRadius cornerRadius = (CornerRadius) obj;
        return Intrinsics.e(unknownFields(), cornerRadius.unknownFields()) && this.top_left == cornerRadius.top_left && this.top_right == cornerRadius.top_right && this.bottom_left == cornerRadius.bottom_left && this.bottom_right == cornerRadius.bottom_right;
    }

    public final float getBottom_left() {
        return this.bottom_left;
    }

    public final float getBottom_right() {
        return this.bottom_right;
    }

    public final float getTop_left() {
        return this.top_left;
    }

    public final float getTop_right() {
        return this.top_right;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Float.hashCode(this.bottom_right) + androidx.appcompat.widget.a1.c(this.bottom_left, androidx.appcompat.widget.a1.c(this.top_right, androidx.appcompat.widget.a1.c(this.top_left, unknownFields().hashCode() * 37, 37), 37), 37);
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
        com.google.android.gms.internal.ads.a.p("top_left=", this.top_left, arrayList);
        com.google.android.gms.internal.ads.a.p("top_right=", this.top_right, arrayList);
        com.google.android.gms.internal.ads.a.p("bottom_left=", this.bottom_left, arrayList);
        com.google.android.gms.internal.ads.a.p("bottom_right=", this.bottom_right, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CornerRadius{", "}", null, 56);
    }

    public CornerRadius() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
    }

    public CornerRadius(float f2, float f3, float f4, float f5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.top_left = f2;
        this.top_right = f3;
        this.bottom_left = f4;
        this.bottom_right = f5;
    }
}
