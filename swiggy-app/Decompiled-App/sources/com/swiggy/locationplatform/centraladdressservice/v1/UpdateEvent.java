package com.swiggy.locationplatform.centraladdressservice.v1;

import com.payu.threeDS2.constants.LoggingConstants;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateEvent;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateType;", "type", "Lcom/swiggy/locationplatform/centraladdressservice/v1/InstructionUpdate;", "instruction_update", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateType;Lcom/swiggy/locationplatform/centraladdressservice/v1/InstructionUpdate;Lokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateType;", "getType", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/UpdateType;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/InstructionUpdate;", "getInstruction_update", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/InstructionUpdate;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UpdateEvent extends Message {

    @NotNull
    public static final ProtoAdapter<UpdateEvent> ADAPTER = new d1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UpdateEvent.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.UpdateEvent", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_middleware_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.InstructionUpdate#ADAPTER", jsonName = "instructionUpdate", oneofName = LoggingConstants.THREE_DS_EVENT, schemaIndex = 1, tag = 2)
    private final InstructionUpdate instruction_update;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.UpdateType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final UpdateType type;

    public /* synthetic */ UpdateEvent(UpdateType updateType, InstructionUpdate instructionUpdate, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? UpdateType.UPDATE_TYPE_INVALID.INSTANCE : updateType, (i2 & 2) != 0 ? null : instructionUpdate, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static UpdateEvent a(UpdateEvent updateEvent, InstructionUpdate instructionUpdate, ByteString byteString) {
        UpdateType updateType = updateEvent.type;
        updateEvent.getClass();
        return new UpdateEvent(updateType, instructionUpdate, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateEvent)) {
            return false;
        }
        UpdateEvent updateEvent = (UpdateEvent) obj;
        return Intrinsics.e(unknownFields(), updateEvent.unknownFields()) && Intrinsics.e(this.type, updateEvent.type) && Intrinsics.e(this.instruction_update, updateEvent.instruction_update);
    }

    public final InstructionUpdate getInstruction_update() {
        return this.instruction_update;
    }

    @NotNull
    public final UpdateType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        InstructionUpdate instructionUpdate = this.instruction_update;
        int iHashCode2 = iHashCode + (instructionUpdate != null ? instructionUpdate.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("type=" + this.type);
        InstructionUpdate instructionUpdate = this.instruction_update;
        if (instructionUpdate != null) {
            arrayList.add("instruction_update=" + instructionUpdate);
        }
        return CollectionsKt.b0(arrayList, ", ", "UpdateEvent{", "}", null, 56);
    }

    public UpdateEvent() {
        this(null, null, null, 7, null);
    }

    public UpdateEvent(@NotNull UpdateType updateType, InstructionUpdate instructionUpdate, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = updateType;
        this.instruction_update = instructionUpdate;
    }
}
