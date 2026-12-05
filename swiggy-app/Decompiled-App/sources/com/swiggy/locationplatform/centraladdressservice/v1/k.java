package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ClientCtx(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ClientCtx clientCtx = (ClientCtx) obj;
        if (!Intrinsics.e(clientCtx.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, clientCtx.getSource());
        }
        if (!Intrinsics.e(clientCtx.getClient_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, clientCtx.getClient_id());
        }
        protoWriter.writeBytes(clientCtx.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ClientCtx clientCtx = (ClientCtx) obj;
        int iE = clientCtx.unknownFields().e();
        if (!Intrinsics.e(clientCtx.getSource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, clientCtx.getSource());
        }
        return !Intrinsics.e(clientCtx.getClient_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, clientCtx.getClient_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ClientCtx.a((ClientCtx) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ClientCtx clientCtx = (ClientCtx) obj;
        reverseProtoWriter.writeBytes(clientCtx.unknownFields());
        if (!Intrinsics.e(clientCtx.getClient_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, clientCtx.getClient_id());
        }
        if (Intrinsics.e(clientCtx.getSource(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, clientCtx.getSource());
    }
}
