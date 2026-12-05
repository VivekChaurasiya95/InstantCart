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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimensions;", "Lcom/squareup/wire/Message;", "", "", "length_in_cm", "width_in_cm", "height_in_cm", "volume_in_cc", "Lokio/ByteString;", "unknownFields", "<init>", "(IIIILokio/ByteString;)V", "I", "getLength_in_cm", "()I", "getWidth_in_cm", "getHeight_in_cm", "getVolume_in_cc", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Dimensions extends Message {

    @NotNull
    public static final ProtoAdapter<Dimensions> ADAPTER = new s5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Dimensions.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Dimensions", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/mart_menu_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "heightInCm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int height_in_cm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "lengthInCm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int length_in_cm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "volumeInCc", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int volume_in_cc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "widthInCm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int width_in_cm;

    public /* synthetic */ Dimensions(int i2, int i3, int i4, int i5, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i4, (i6 & 8) != 0 ? 0 : i5, (i6 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Dimensions a(Dimensions dimensions, ByteString byteString) {
        int i2 = dimensions.length_in_cm;
        int i3 = dimensions.width_in_cm;
        int i4 = dimensions.height_in_cm;
        int i5 = dimensions.volume_in_cc;
        dimensions.getClass();
        return new Dimensions(i2, i3, i4, i5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Dimensions)) {
            return false;
        }
        Dimensions dimensions = (Dimensions) obj;
        return Intrinsics.e(unknownFields(), dimensions.unknownFields()) && this.length_in_cm == dimensions.length_in_cm && this.width_in_cm == dimensions.width_in_cm && this.height_in_cm == dimensions.height_in_cm && this.volume_in_cc == dimensions.volume_in_cc;
    }

    public final int getHeight_in_cm() {
        return this.height_in_cm;
    }

    public final int getLength_in_cm() {
        return this.length_in_cm;
    }

    public final int getVolume_in_cc() {
        return this.volume_in_cc;
    }

    public final int getWidth_in_cm() {
        return this.width_in_cm;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.volume_in_cc) + androidx.camera.camera2.internal.l.b(this.height_in_cm, androidx.camera.camera2.internal.l.b(this.width_in_cm, androidx.camera.camera2.internal.l.b(this.length_in_cm, unknownFields().hashCode() * 37, 37), 37), 37);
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
        com.appsflyer.internal.k.q(this.length_in_cm, "length_in_cm=", arrayList);
        com.appsflyer.internal.k.q(this.width_in_cm, "width_in_cm=", arrayList);
        com.appsflyer.internal.k.q(this.height_in_cm, "height_in_cm=", arrayList);
        com.appsflyer.internal.k.q(this.volume_in_cc, "volume_in_cc=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Dimensions{", "}", null, 56);
    }

    public Dimensions() {
        this(0, 0, 0, 0, null, 31, null);
    }

    public Dimensions(int i2, int i3, int i4, int i5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.length_in_cm = i2;
        this.width_in_cm = i3;
        this.height_in_cm = i4;
        this.volume_in_cc = i5;
    }
}
