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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Communication;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BlackZone;", "black_zone", "Lcom/swiggy/gandalf/widgets/v2/SwiggyNotPresent;", "swiggy_not_present", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BlackZone;Lcom/swiggy/gandalf/widgets/v2/SwiggyNotPresent;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BlackZone;", "getBlack_zone", "()Lcom/swiggy/gandalf/widgets/v2/BlackZone;", "Lcom/swiggy/gandalf/widgets/v2/SwiggyNotPresent;", "getSwiggy_not_present", "()Lcom/swiggy/gandalf/widgets/v2/SwiggyNotPresent;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Communication extends Message {

    @NotNull
    public static final ProtoAdapter<Communication> ADAPTER = new u3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Communication.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Communication", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/communication.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BlackZone#ADAPTER", jsonName = "blackZone", oneofName = "communication", schemaIndex = 0, tag = 1)
    private final BlackZone black_zone;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SwiggyNotPresent#ADAPTER", jsonName = "swiggyNotPresent", oneofName = "communication", schemaIndex = 1, tag = 2)
    private final SwiggyNotPresent swiggy_not_present;

    public Communication(BlackZone blackZone, SwiggyNotPresent swiggyNotPresent, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.black_zone = blackZone;
        this.swiggy_not_present = swiggyNotPresent;
        if (Internal.countNonNull(blackZone, swiggyNotPresent) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of black_zone, swiggy_not_present may be non-null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Communication)) {
            return false;
        }
        Communication communication = (Communication) obj;
        return Intrinsics.e(unknownFields(), communication.unknownFields()) && Intrinsics.e(this.black_zone, communication.black_zone) && Intrinsics.e(this.swiggy_not_present, communication.swiggy_not_present);
    }

    public final BlackZone getBlack_zone() {
        return this.black_zone;
    }

    public final SwiggyNotPresent getSwiggy_not_present() {
        return this.swiggy_not_present;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        BlackZone blackZone = this.black_zone;
        int iHashCode2 = (iHashCode + (blackZone != null ? blackZone.hashCode() : 0)) * 37;
        SwiggyNotPresent swiggyNotPresent = this.swiggy_not_present;
        int iHashCode3 = iHashCode2 + (swiggyNotPresent != null ? swiggyNotPresent.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        BlackZone blackZone = this.black_zone;
        if (blackZone != null) {
            arrayList.add("black_zone=" + blackZone);
        }
        SwiggyNotPresent swiggyNotPresent = this.swiggy_not_present;
        if (swiggyNotPresent != null) {
            arrayList.add("swiggy_not_present=" + swiggyNotPresent);
        }
        return CollectionsKt.b0(arrayList, ", ", "Communication{", "}", null, 56);
    }

    public /* synthetic */ Communication(BlackZone blackZone, SwiggyNotPresent swiggyNotPresent, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : blackZone, (i2 & 2) != 0 ? null : swiggyNotPresent, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public Communication() {
        this(null, null, null, 7, null);
    }
}
