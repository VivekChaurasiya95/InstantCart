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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BorderAnimationConfig;", "Lcom/squareup/wire/Message;", "", "", "duration", "", "repeat_count", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(FILcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "F", "getDuration", "()F", "I", "getRepeat_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BorderAnimationConfig extends Message {

    @NotNull
    public static final ProtoAdapter<BorderAnimationConfig> ADAPTER = new f1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BorderAnimationConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BorderAnimationConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/nba_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final float duration;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final LinearGradient gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "repeatCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int repeat_count;

    public /* synthetic */ BorderAnimationConfig(float f2, int i2, LinearGradient linearGradient, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : linearGradient, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static BorderAnimationConfig a(BorderAnimationConfig borderAnimationConfig, LinearGradient linearGradient, ByteString byteString) {
        float f2 = borderAnimationConfig.duration;
        int i2 = borderAnimationConfig.repeat_count;
        borderAnimationConfig.getClass();
        return new BorderAnimationConfig(f2, i2, linearGradient, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BorderAnimationConfig)) {
            return false;
        }
        BorderAnimationConfig borderAnimationConfig = (BorderAnimationConfig) obj;
        return Intrinsics.e(unknownFields(), borderAnimationConfig.unknownFields()) && this.duration == borderAnimationConfig.duration && this.repeat_count == borderAnimationConfig.repeat_count && Intrinsics.e(this.gradient, borderAnimationConfig.gradient);
    }

    public final float getDuration() {
        return this.duration;
    }

    public final LinearGradient getGradient() {
        return this.gradient;
    }

    public final int getRepeat_count() {
        return this.repeat_count;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.repeat_count, androidx.appcompat.widget.a1.c(this.duration, unknownFields().hashCode() * 37, 37), 37);
        LinearGradient linearGradient = this.gradient;
        int iHashCode = iB + (linearGradient != null ? linearGradient.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.p("duration=", this.duration, arrayList);
        com.appsflyer.internal.k.q(this.repeat_count, "repeat_count=", arrayList);
        LinearGradient linearGradient = this.gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "BorderAnimationConfig{", "}", null, 56);
    }

    public BorderAnimationConfig() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, null, null, 15, null);
    }

    public BorderAnimationConfig(float f2, int i2, LinearGradient linearGradient, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.duration = f2;
        this.repeat_count = i2;
        this.gradient = linearGradient;
    }
}
