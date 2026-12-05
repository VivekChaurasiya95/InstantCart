package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/squareup/wire/Message;", "", "", "left", ComposeSessionReplayConstants.CSS.TOP, ComposeSessionReplayConstants.CSS.RIGHT, "bottom", "Lokio/ByteString;", "unknownFields", "<init>", "(FFFFLokio/ByteString;)V", "F", "getLeft", "()F", "getTop", "getRight", "getBottom", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Padding extends Message {

    @NotNull
    public static final ProtoAdapter<Padding> ADAPTER = new dh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Padding.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Padding", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final float bottom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final float left;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float right;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float top;

    public /* synthetic */ Padding(float f2, float f3, float f4, float f5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? 0.0f : f4, (i2 & 8) != 0 ? 0.0f : f5, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Padding a(Padding padding, float f2, float f3, ByteString byteString, int i2) {
        float f4 = padding.left;
        if ((i2 & 2) != 0) {
            f2 = padding.top;
        }
        float f5 = f2;
        float f6 = padding.right;
        if ((i2 & 8) != 0) {
            f3 = padding.bottom;
        }
        float f7 = f3;
        if ((i2 & 16) != 0) {
            byteString = padding.unknownFields();
        }
        padding.getClass();
        return new Padding(f4, f5, f6, f7, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Padding)) {
            return false;
        }
        Padding padding = (Padding) obj;
        return Intrinsics.e(unknownFields(), padding.unknownFields()) && this.left == padding.left && this.top == padding.top && this.right == padding.right && this.bottom == padding.bottom;
    }

    public final float getBottom() {
        return this.bottom;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getTop() {
        return this.top;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Float.hashCode(this.bottom) + androidx.appcompat.widget.a1.c(this.right, androidx.appcompat.widget.a1.c(this.top, androidx.appcompat.widget.a1.c(this.left, unknownFields().hashCode() * 37, 37), 37), 37);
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
        com.google.android.gms.internal.ads.a.p("left=", this.left, arrayList);
        com.google.android.gms.internal.ads.a.p("top=", this.top, arrayList);
        com.google.android.gms.internal.ads.a.p("right=", this.right, arrayList);
        com.google.android.gms.internal.ads.a.p("bottom=", this.bottom, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Padding{", "}", null, 56);
    }

    public Padding() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
    }

    public Padding(float f2, float f3, float f4, float f5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.left = f2;
        this.top = f3;
        this.right = f4;
        this.bottom = f5;
    }
}
