package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        UpdateType updateTypeDecode = UpdateType.UPDATE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        InstructionUpdate instructionUpdateDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UpdateEvent(updateTypeDecode, instructionUpdateDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    updateTypeDecode = UpdateType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                instructionUpdateDecode = InstructionUpdate.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UpdateEvent updateEvent = (UpdateEvent) obj;
        if (!Intrinsics.e(updateEvent.getType(), UpdateType.UPDATE_TYPE_INVALID.INSTANCE)) {
            UpdateType.ADAPTER.encodeWithTag(protoWriter, 1, updateEvent.getType());
        }
        InstructionUpdate.ADAPTER.encodeWithTag(protoWriter, 2, updateEvent.getInstruction_update());
        protoWriter.writeBytes(updateEvent.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UpdateEvent updateEvent = (UpdateEvent) obj;
        int iE = updateEvent.unknownFields().e();
        if (!Intrinsics.e(updateEvent.getType(), UpdateType.UPDATE_TYPE_INVALID.INSTANCE)) {
            iE += UpdateType.ADAPTER.encodedSizeWithTag(1, updateEvent.getType());
        }
        return InstructionUpdate.ADAPTER.encodedSizeWithTag(2, updateEvent.getInstruction_update()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UpdateEvent updateEvent = (UpdateEvent) obj;
        InstructionUpdate instruction_update = updateEvent.getInstruction_update();
        return UpdateEvent.a(updateEvent, instruction_update != null ? InstructionUpdate.ADAPTER.redact(instruction_update) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UpdateEvent updateEvent = (UpdateEvent) obj;
        reverseProtoWriter.writeBytes(updateEvent.unknownFields());
        InstructionUpdate.ADAPTER.encodeWithTag(reverseProtoWriter, 2, updateEvent.getInstruction_update());
        if (Intrinsics.e(updateEvent.getType(), UpdateType.UPDATE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        UpdateType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, updateEvent.getType());
    }
}
