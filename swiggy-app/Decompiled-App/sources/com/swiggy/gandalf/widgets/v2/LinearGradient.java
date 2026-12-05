package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lcom/squareup/wire/Message;", "", "", "", "colours", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "gradient_direction", "", "opacities", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/GradientDirection;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "getGradient_direction", "()Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "Ljava/util/List;", "getColours", "()Ljava/util/List;", "getOpacities", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LinearGradient extends Message {

    @NotNull
    public static final ProtoAdapter<LinearGradient> ADAPTER = new hd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LinearGradient.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LinearGradient", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/gradient.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<String> colours;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientDirection#ADAPTER", jsonName = "gradientDirection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 3)
    @NotNull
    private final GradientDirection gradient_direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.PACKED, schemaIndex = 2, tag = 4)
    @NotNull
    private final List<Float> opacities;

    public LinearGradient(List list, GradientDirection gradientDirection, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? GradientDirection.GRADIENT_DIRECTION_INVALID.INSTANCE : gradientDirection, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static LinearGradient a(LinearGradient linearGradient, ByteString byteString) {
        List<String> list = linearGradient.colours;
        GradientDirection gradientDirection = linearGradient.gradient_direction;
        List<Float> list2 = linearGradient.opacities;
        linearGradient.getClass();
        return new LinearGradient(list, gradientDirection, list2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LinearGradient)) {
            return false;
        }
        LinearGradient linearGradient = (LinearGradient) obj;
        return Intrinsics.e(unknownFields(), linearGradient.unknownFields()) && Intrinsics.e(this.colours, linearGradient.colours) && Intrinsics.e(this.gradient_direction, linearGradient.gradient_direction) && Intrinsics.e(this.opacities, linearGradient.opacities);
    }

    @NotNull
    public final List<String> getColours() {
        return this.colours;
    }

    @NotNull
    public final GradientDirection getGradient_direction() {
        return this.gradient_direction;
    }

    @NotNull
    public final List<Float> getOpacities() {
        return this.opacities;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.opacities.hashCode() + ((this.gradient_direction.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.colours)) * 37);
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
        arrayList.add("gradient_direction=" + this.gradient_direction);
        if (!this.opacities.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("opacities=", arrayList, this.opacities);
        }
        return CollectionsKt.b0(arrayList, ", ", "LinearGradient{", "}", null, 56);
    }

    public LinearGradient(@NotNull List<String> list, @NotNull GradientDirection gradientDirection, @NotNull List<Float> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.gradient_direction = gradientDirection;
        this.colours = Internal.immutableCopyOf("colours", list);
        this.opacities = Internal.immutableCopyOf("opacities", list2);
    }

    public LinearGradient() {
        this(null, null, null, null, 15, null);
    }
}
