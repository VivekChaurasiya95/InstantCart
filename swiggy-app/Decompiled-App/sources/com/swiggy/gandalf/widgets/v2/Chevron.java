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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Chevron;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ChevronType;", "chevron_type", "Lcom/swiggy/gandalf/widgets/v2/Position;", "position", "", "color", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ChevronType;Lcom/swiggy/gandalf/widgets/v2/Position;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ChevronType;", "getChevron_type", "()Lcom/swiggy/gandalf/widgets/v2/ChevronType;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/Position;", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Chevron extends Message {

    @NotNull
    public static final ProtoAdapter<Chevron> ADAPTER = new p3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Chevron.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Chevron", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/chevron.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ChevronType#ADAPTER", jsonName = "chevronType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ChevronType chevron_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final Position position;

    public /* synthetic */ Chevron(ChevronType chevronType, Position position, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ChevronType.CHEVRON_TYPE_INVALID.INSTANCE : chevronType, (i2 & 2) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Chevron a(Chevron chevron, ByteString byteString) {
        ChevronType chevronType = chevron.chevron_type;
        Position position = chevron.position;
        String str = chevron.color;
        chevron.getClass();
        return new Chevron(chevronType, position, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Chevron)) {
            return false;
        }
        Chevron chevron = (Chevron) obj;
        return Intrinsics.e(unknownFields(), chevron.unknownFields()) && Intrinsics.e(this.chevron_type, chevron.chevron_type) && Intrinsics.e(this.position, chevron.position) && Intrinsics.e(this.color, chevron.color);
    }

    @NotNull
    public final ChevronType getChevron_type() {
        return this.chevron_type;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.color.hashCode() + ((this.position.hashCode() + ((this.chevron_type.hashCode() + (unknownFields().hashCode() * 37)) * 37)) * 37);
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
        arrayList.add("chevron_type=" + this.chevron_type);
        arrayList.add("position=" + this.position);
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Chevron{", "}", null, 56);
    }

    public Chevron() {
        this(null, null, null, null, 15, null);
    }

    public Chevron(@NotNull ChevronType chevronType, @NotNull Position position, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.chevron_type = chevronType;
        this.position = position;
        this.color = str;
    }
}
