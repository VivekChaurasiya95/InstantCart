package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Lcom/squareup/wire/Message;", "", "", "", "colours", "", "gradient_angle", "Lcom/swiggy/gandalf/widgets/v2/GradientType;", "type", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;ILcom/swiggy/gandalf/widgets/v2/GradientType;IILokio/ByteString;)V", "I", "getGradient_angle", "()I", "Lcom/swiggy/gandalf/widgets/v2/GradientType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/GradientType;", "getHeight", "getWidth", "Ljava/util/List;", "getColours", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GradientStyle extends Message {

    @NotNull
    public static final ProtoAdapter<GradientStyle> ADAPTER = new k9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GradientStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GradientStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/gradient.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<String> colours;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "gradientAngle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int gradient_angle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int height;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final GradientType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int width;

    public GradientStyle(List list, int i2, GradientType gradientType, int i3, int i4, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? EmptyList.f87280a : list, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? GradientType.GRADIENT_TYPE_INVALID.INSTANCE : gradientType, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4, (i5 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static GradientStyle a(GradientStyle gradientStyle, ByteString byteString) {
        List<String> list = gradientStyle.colours;
        int i2 = gradientStyle.gradient_angle;
        GradientType gradientType = gradientStyle.type;
        int i3 = gradientStyle.height;
        int i4 = gradientStyle.width;
        gradientStyle.getClass();
        return new GradientStyle(list, i2, gradientType, i3, i4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GradientStyle)) {
            return false;
        }
        GradientStyle gradientStyle = (GradientStyle) obj;
        return Intrinsics.e(unknownFields(), gradientStyle.unknownFields()) && Intrinsics.e(this.colours, gradientStyle.colours) && this.gradient_angle == gradientStyle.gradient_angle && Intrinsics.e(this.type, gradientStyle.type) && this.height == gradientStyle.height && this.width == gradientStyle.width;
    }

    @NotNull
    public final List<String> getColours() {
        return this.colours;
    }

    public final int getGradient_angle() {
        return this.gradient_angle;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final GradientType getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.width) + androidx.camera.camera2.internal.l.b(this.height, (this.type.hashCode() + androidx.camera.camera2.internal.l.b(this.gradient_angle, androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.colours), 37)) * 37, 37);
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
        if (!this.colours.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("colours=", Internal.sanitize(this.colours), arrayList);
        }
        com.appsflyer.internal.k.q(this.gradient_angle, "gradient_angle=", arrayList);
        arrayList.add("type=" + this.type);
        com.appsflyer.internal.k.q(this.height, "height=", arrayList);
        com.appsflyer.internal.k.q(this.width, "width=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "GradientStyle{", "}", null, 56);
    }

    public GradientStyle(@NotNull List<String> list, int i2, @NotNull GradientType gradientType, int i3, int i4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.gradient_angle = i2;
        this.type = gradientType;
        this.height = i3;
        this.width = i4;
        this.colours = Internal.immutableCopyOf("colours", list);
    }

    public GradientStyle() {
        this(null, 0, null, 0, 0, null, 63, null);
    }
}
