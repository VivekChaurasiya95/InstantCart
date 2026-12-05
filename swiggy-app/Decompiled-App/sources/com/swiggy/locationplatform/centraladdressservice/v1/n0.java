package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InstructionUpdate(strDecode, iIntValue, strDecode3, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InstructionUpdate instructionUpdate = (InstructionUpdate) obj;
        if (!Intrinsics.e(instructionUpdate.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, instructionUpdate.getId());
        }
        if (instructionUpdate.getVersion() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(instructionUpdate.getVersion()));
        }
        if (!Intrinsics.e(instructionUpdate.getInstruction(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, instructionUpdate.getInstruction());
        }
        if (!Intrinsics.e(instructionUpdate.getVoice_directions_s3_uri(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, instructionUpdate.getVoice_directions_s3_uri());
        }
        protoWriter.writeBytes(instructionUpdate.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InstructionUpdate instructionUpdate = (InstructionUpdate) obj;
        int iE = instructionUpdate.unknownFields().e();
        if (!Intrinsics.e(instructionUpdate.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, instructionUpdate.getId());
        }
        if (instructionUpdate.getVersion() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(instructionUpdate.getVersion()));
        }
        if (!Intrinsics.e(instructionUpdate.getInstruction(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, instructionUpdate.getInstruction());
        }
        return !Intrinsics.e(instructionUpdate.getVoice_directions_s3_uri(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, instructionUpdate.getVoice_directions_s3_uri()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return InstructionUpdate.a((InstructionUpdate) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InstructionUpdate instructionUpdate = (InstructionUpdate) obj;
        reverseProtoWriter.writeBytes(instructionUpdate.unknownFields());
        if (!Intrinsics.e(instructionUpdate.getVoice_directions_s3_uri(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, instructionUpdate.getVoice_directions_s3_uri());
        }
        if (!Intrinsics.e(instructionUpdate.getInstruction(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, instructionUpdate.getInstruction());
        }
        if (instructionUpdate.getVersion() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(instructionUpdate.getVersion()));
        }
        if (Intrinsics.e(instructionUpdate.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, instructionUpdate.getId());
    }
}
