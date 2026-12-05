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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StrokeDetails;", "Lcom/squareup/wire/Message;", "", "", "radius", ComposeSessionReplayConstants.CSS.WIDTH, "", "hexcolor", "Lokio/ByteString;", "unknownFields", "<init>", "(IILjava/lang/String;Lokio/ByteString;)V", "I", "getRadius", "()I", "getWidth", "Ljava/lang/String;", "getHexcolor", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StrokeDetails extends Message {

    @NotNull
    public static final ProtoAdapter<StrokeDetails> ADAPTER = new zm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StrokeDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StrokeDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/theme_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String hexcolor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int radius;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int width;

    public /* synthetic */ StrokeDetails(int i2, int i3, String str, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static StrokeDetails a(StrokeDetails strokeDetails, ByteString byteString) {
        int i2 = strokeDetails.radius;
        int i3 = strokeDetails.width;
        String str = strokeDetails.hexcolor;
        strokeDetails.getClass();
        return new StrokeDetails(i2, i3, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StrokeDetails)) {
            return false;
        }
        StrokeDetails strokeDetails = (StrokeDetails) obj;
        return Intrinsics.e(unknownFields(), strokeDetails.unknownFields()) && this.radius == strokeDetails.radius && this.width == strokeDetails.width && Intrinsics.e(this.hexcolor, strokeDetails.hexcolor);
    }

    @NotNull
    public final String getHexcolor() {
        return this.hexcolor;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.hexcolor.hashCode() + androidx.camera.camera2.internal.l.b(this.width, androidx.camera.camera2.internal.l.b(this.radius, unknownFields().hashCode() * 37, 37), 37);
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
        com.appsflyer.internal.k.q(this.radius, "radius=", arrayList);
        com.appsflyer.internal.k.q(this.width, "width=", arrayList);
        com.google.android.gms.internal.ads.a.v("hexcolor=", Internal.sanitize(this.hexcolor), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StrokeDetails{", "}", null, 56);
    }

    public StrokeDetails() {
        this(0, 0, null, null, 15, null);
    }

    public StrokeDetails(int i2, int i3, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.radius = i2;
        this.width = i3;
        this.hexcolor = str;
    }
}
