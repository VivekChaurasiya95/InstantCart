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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0010\u0010\u000fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientBorderConfig;", "Lcom/squareup/wire/Message;", "", "", "", "colors", "", ComposeSessionReplayConstants.CSS.WIDTH, "angle", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;FFLokio/ByteString;)V", "F", "getWidth", "()F", "getAngle", "Ljava/util/List;", "getColors", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GradientBorderConfig extends Message {

    @NotNull
    public static final ProtoAdapter<GradientBorderConfig> ADAPTER = new i9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GradientBorderConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GradientBorderConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float angle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<String> colors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float width;

    public GradientBorderConfig(List list, float f2, float f3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? 0.0f : f2, (i2 & 4) != 0 ? 0.0f : f3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static GradientBorderConfig a(GradientBorderConfig gradientBorderConfig, ByteString byteString) {
        List<String> list = gradientBorderConfig.colors;
        float f2 = gradientBorderConfig.width;
        float f3 = gradientBorderConfig.angle;
        gradientBorderConfig.getClass();
        return new GradientBorderConfig(list, f2, f3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GradientBorderConfig)) {
            return false;
        }
        GradientBorderConfig gradientBorderConfig = (GradientBorderConfig) obj;
        return Intrinsics.e(unknownFields(), gradientBorderConfig.unknownFields()) && Intrinsics.e(this.colors, gradientBorderConfig.colors) && this.width == gradientBorderConfig.width && this.angle == gradientBorderConfig.angle;
    }

    public final float getAngle() {
        return this.angle;
    }

    @NotNull
    public final List<String> getColors() {
        return this.colors;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Float.hashCode(this.angle) + androidx.appcompat.widget.a1.c(this.width, androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.colors), 37);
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
        if (!this.colors.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("colors=", Internal.sanitize(this.colors), arrayList);
        }
        com.google.android.gms.internal.ads.a.p("width=", this.width, arrayList);
        com.google.android.gms.internal.ads.a.p("angle=", this.angle, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "GradientBorderConfig{", "}", null, 56);
    }

    public GradientBorderConfig(@NotNull List<String> list, float f2, float f3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.width = f2;
        this.angle = f3;
        this.colors = Internal.immutableCopyOf("colors", list);
    }

    public GradientBorderConfig() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 15, null);
    }
}
