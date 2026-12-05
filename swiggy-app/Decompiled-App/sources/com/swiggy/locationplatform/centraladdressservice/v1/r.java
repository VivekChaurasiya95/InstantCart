package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        RequestCtx requestCtxDecode = null;
        EntityCtx entityCtxDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DeleteAddressRequest(strDecode, requestCtxDecode, entityCtxDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                requestCtxDecode = RequestCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                entityCtxDecode = EntityCtx.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DeleteAddressRequest deleteAddressRequest = (DeleteAddressRequest) obj;
        if (!Intrinsics.e(deleteAddressRequest.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, deleteAddressRequest.getId());
        }
        if (deleteAddressRequest.getRequest_ctx() != null) {
            RequestCtx.ADAPTER.encodeWithTag(protoWriter, 2, deleteAddressRequest.getRequest_ctx());
        }
        if (deleteAddressRequest.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(protoWriter, 3, deleteAddressRequest.getEntity_ctx());
        }
        protoWriter.writeBytes(deleteAddressRequest.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DeleteAddressRequest deleteAddressRequest = (DeleteAddressRequest) obj;
        int iE = deleteAddressRequest.unknownFields().e();
        if (!Intrinsics.e(deleteAddressRequest.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, deleteAddressRequest.getId());
        }
        if (deleteAddressRequest.getRequest_ctx() != null) {
            iE += RequestCtx.ADAPTER.encodedSizeWithTag(2, deleteAddressRequest.getRequest_ctx());
        }
        return deleteAddressRequest.getEntity_ctx() != null ? EntityCtx.ADAPTER.encodedSizeWithTag(3, deleteAddressRequest.getEntity_ctx()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DeleteAddressRequest deleteAddressRequest = (DeleteAddressRequest) obj;
        RequestCtx request_ctx = deleteAddressRequest.getRequest_ctx();
        RequestCtx requestCtxRedact = request_ctx != null ? RequestCtx.ADAPTER.redact(request_ctx) : null;
        EntityCtx entity_ctx = deleteAddressRequest.getEntity_ctx();
        return DeleteAddressRequest.a(deleteAddressRequest, requestCtxRedact, entity_ctx != null ? EntityCtx.ADAPTER.redact(entity_ctx) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DeleteAddressRequest deleteAddressRequest = (DeleteAddressRequest) obj;
        reverseProtoWriter.writeBytes(deleteAddressRequest.unknownFields());
        if (deleteAddressRequest.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 3, deleteAddressRequest.getEntity_ctx());
        }
        if (deleteAddressRequest.getRequest_ctx() != null) {
            RequestCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, deleteAddressRequest.getRequest_ctx());
        }
        if (Intrinsics.e(deleteAddressRequest.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, deleteAddressRequest.getId());
    }
}
