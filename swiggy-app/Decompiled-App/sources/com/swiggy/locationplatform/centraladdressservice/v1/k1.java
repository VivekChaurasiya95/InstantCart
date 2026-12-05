package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VoiceDirections(strDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.UINT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VoiceDirections voiceDirections = (VoiceDirections) obj;
        if (!Intrinsics.e(voiceDirections.getUri(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, voiceDirections.getUri());
        }
        if (voiceDirections.getDuration() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 2, Integer.valueOf(voiceDirections.getDuration()));
        }
        protoWriter.writeBytes(voiceDirections.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VoiceDirections voiceDirections = (VoiceDirections) obj;
        int iE = voiceDirections.unknownFields().e();
        if (!Intrinsics.e(voiceDirections.getUri(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, voiceDirections.getUri());
        }
        return voiceDirections.getDuration() != 0 ? ProtoAdapter.UINT32.encodedSizeWithTag(2, Integer.valueOf(voiceDirections.getDuration())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return VoiceDirections.a((VoiceDirections) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VoiceDirections voiceDirections = (VoiceDirections) obj;
        reverseProtoWriter.writeBytes(voiceDirections.unknownFields());
        if (voiceDirections.getDuration() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(voiceDirections.getDuration()));
        }
        if (Intrinsics.e(voiceDirections.getUri(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, voiceDirections.getUri());
    }
}
