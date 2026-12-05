package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        long jLongValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DeliveryInstructions(zBooleanValue, strDecode, arrayList, jLongValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(Instruction.ADAPTER.decode(protoReader));
            } else if (iNextTag == 4) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DeliveryInstructions deliveryInstructions = (DeliveryInstructions) obj;
        if (deliveryInstructions.getDel_instructions_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(deliveryInstructions.getDel_instructions_enabled()));
        }
        if (!Intrinsics.e(deliveryInstructions.getDirections_to_reach(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, deliveryInstructions.getDirections_to_reach());
        }
        Instruction.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, deliveryInstructions.getInstructions());
        if (deliveryInstructions.getAddress_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(deliveryInstructions.getAddress_id()));
        }
        if (!Intrinsics.e(deliveryInstructions.getAddress_animation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, deliveryInstructions.getAddress_animation_id());
        }
        protoWriter.writeBytes(deliveryInstructions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DeliveryInstructions deliveryInstructions = (DeliveryInstructions) obj;
        int iE = deliveryInstructions.unknownFields().e();
        if (deliveryInstructions.getDel_instructions_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(deliveryInstructions.getDel_instructions_enabled()));
        }
        if (!Intrinsics.e(deliveryInstructions.getDirections_to_reach(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, deliveryInstructions.getDirections_to_reach());
        }
        int iEncodedSizeWithTag = Instruction.ADAPTER.asRepeated().encodedSizeWithTag(3, deliveryInstructions.getInstructions()) + iE;
        if (deliveryInstructions.getAddress_id() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(deliveryInstructions.getAddress_id()));
        }
        return !Intrinsics.e(deliveryInstructions.getAddress_animation_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, deliveryInstructions.getAddress_animation_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DeliveryInstructions deliveryInstructions = (DeliveryInstructions) obj;
        return DeliveryInstructions.a(deliveryInstructions, null, Internal.m256redactElements(deliveryInstructions.getInstructions(), Instruction.ADAPTER), ByteString.f88811d, 27);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DeliveryInstructions deliveryInstructions = (DeliveryInstructions) obj;
        reverseProtoWriter.writeBytes(deliveryInstructions.unknownFields());
        if (!Intrinsics.e(deliveryInstructions.getAddress_animation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, deliveryInstructions.getAddress_animation_id());
        }
        if (deliveryInstructions.getAddress_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(deliveryInstructions.getAddress_id()));
        }
        Instruction.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, deliveryInstructions.getInstructions());
        if (!Intrinsics.e(deliveryInstructions.getDirections_to_reach(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, deliveryInstructions.getDirections_to_reach());
        }
        if (deliveryInstructions.getDel_instructions_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(deliveryInstructions.getDel_instructions_enabled()));
        }
    }
}
