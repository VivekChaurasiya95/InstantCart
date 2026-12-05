package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        RequestCtx requestCtxDecode = null;
        Address addressDecode = null;
        boolean zBooleanValue = false;
        EntityCtx entityCtxDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CreateAddressRequest(requestCtxDecode, entityCtxDecode, addressDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                requestCtxDecode = RequestCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                entityCtxDecode = EntityCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                addressDecode = Address.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CreateAddressRequest createAddressRequest = (CreateAddressRequest) obj;
        if (createAddressRequest.getRequest_ctx() != null) {
            RequestCtx.ADAPTER.encodeWithTag(protoWriter, 1, createAddressRequest.getRequest_ctx());
        }
        if (createAddressRequest.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(protoWriter, 2, createAddressRequest.getEntity_ctx());
        }
        if (createAddressRequest.getAddress() != null) {
            Address.ADAPTER.encodeWithTag(protoWriter, 3, createAddressRequest.getAddress());
        }
        if (createAddressRequest.getInclude_address()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(createAddressRequest.getInclude_address()));
        }
        protoWriter.writeBytes(createAddressRequest.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CreateAddressRequest createAddressRequest = (CreateAddressRequest) obj;
        int iE = createAddressRequest.unknownFields().e();
        if (createAddressRequest.getRequest_ctx() != null) {
            iE += RequestCtx.ADAPTER.encodedSizeWithTag(1, createAddressRequest.getRequest_ctx());
        }
        if (createAddressRequest.getEntity_ctx() != null) {
            iE += EntityCtx.ADAPTER.encodedSizeWithTag(2, createAddressRequest.getEntity_ctx());
        }
        if (createAddressRequest.getAddress() != null) {
            iE += Address.ADAPTER.encodedSizeWithTag(3, createAddressRequest.getAddress());
        }
        return createAddressRequest.getInclude_address() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(createAddressRequest.getInclude_address())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CreateAddressRequest createAddressRequest = (CreateAddressRequest) obj;
        RequestCtx request_ctx = createAddressRequest.getRequest_ctx();
        RequestCtx requestCtxRedact = request_ctx != null ? RequestCtx.ADAPTER.redact(request_ctx) : null;
        EntityCtx entity_ctx = createAddressRequest.getEntity_ctx();
        EntityCtx entityCtxRedact = entity_ctx != null ? EntityCtx.ADAPTER.redact(entity_ctx) : null;
        Address address = createAddressRequest.getAddress();
        return CreateAddressRequest.a(createAddressRequest, requestCtxRedact, entityCtxRedact, address != null ? Address.ADAPTER.redact(address) : null, ByteString.f88811d, 8);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CreateAddressRequest createAddressRequest = (CreateAddressRequest) obj;
        reverseProtoWriter.writeBytes(createAddressRequest.unknownFields());
        if (createAddressRequest.getInclude_address()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(createAddressRequest.getInclude_address()));
        }
        if (createAddressRequest.getAddress() != null) {
            Address.ADAPTER.encodeWithTag(reverseProtoWriter, 3, createAddressRequest.getAddress());
        }
        if (createAddressRequest.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, createAddressRequest.getEntity_ctx());
        }
        if (createAddressRequest.getRequest_ctx() != null) {
            RequestCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, createAddressRequest.getRequest_ctx());
        }
    }
}
