package com.swiggy.tns.duplix.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Instant;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        CloningSignals cloningSignalsDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Instant instantDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new WhitelistClonedUserRequest(cloningSignalsDecode, strDecode, strDecode2, strDecode3, instantDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                cloningSignalsDecode = CloningSignals.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        WhitelistClonedUserRequest whitelistClonedUserRequest = (WhitelistClonedUserRequest) obj;
        if (whitelistClonedUserRequest.getCloning_signals() != null) {
            CloningSignals.ADAPTER.encodeWithTag(protoWriter, 1, whitelistClonedUserRequest.getCloning_signals());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, whitelistClonedUserRequest.getTid());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, whitelistClonedUserRequest.getDevice_id());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getUser_reason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, whitelistClonedUserRequest.getUser_reason());
        }
        if (whitelistClonedUserRequest.getRequest_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 5, whitelistClonedUserRequest.getRequest_time());
        }
        protoWriter.writeBytes(whitelistClonedUserRequest.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        WhitelistClonedUserRequest whitelistClonedUserRequest = (WhitelistClonedUserRequest) obj;
        int iE = whitelistClonedUserRequest.unknownFields().e();
        if (whitelistClonedUserRequest.getCloning_signals() != null) {
            iE += CloningSignals.ADAPTER.encodedSizeWithTag(1, whitelistClonedUserRequest.getCloning_signals());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getTid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, whitelistClonedUserRequest.getTid());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getDevice_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, whitelistClonedUserRequest.getDevice_id());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getUser_reason(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, whitelistClonedUserRequest.getUser_reason());
        }
        return whitelistClonedUserRequest.getRequest_time() != null ? ProtoAdapter.INSTANT.encodedSizeWithTag(5, whitelistClonedUserRequest.getRequest_time()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        WhitelistClonedUserRequest whitelistClonedUserRequest = (WhitelistClonedUserRequest) obj;
        CloningSignals cloning_signals = whitelistClonedUserRequest.getCloning_signals();
        CloningSignals cloningSignalsRedact = cloning_signals != null ? CloningSignals.ADAPTER.redact(cloning_signals) : null;
        Instant request_time = whitelistClonedUserRequest.getRequest_time();
        return WhitelistClonedUserRequest.a(whitelistClonedUserRequest, cloningSignalsRedact, request_time != null ? ProtoAdapter.INSTANT.redact(request_time) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        WhitelistClonedUserRequest whitelistClonedUserRequest = (WhitelistClonedUserRequest) obj;
        reverseProtoWriter.writeBytes(whitelistClonedUserRequest.unknownFields());
        if (whitelistClonedUserRequest.getRequest_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 5, whitelistClonedUserRequest.getRequest_time());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getUser_reason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, whitelistClonedUserRequest.getUser_reason());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, whitelistClonedUserRequest.getDevice_id());
        }
        if (!Intrinsics.e(whitelistClonedUserRequest.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, whitelistClonedUserRequest.getTid());
        }
        if (whitelistClonedUserRequest.getCloning_signals() != null) {
            CloningSignals.ADAPTER.encodeWithTag(reverseProtoWriter, 1, whitelistClonedUserRequest.getCloning_signals());
        }
    }
}
