package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        RequestCtx requestCtxDecode = null;
        EntityCtx entityCtxDecode = null;
        UpdateEvent updateEventDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UpdateAddressEvent(requestCtxDecode, entityCtxDecode, updateEventDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                requestCtxDecode = RequestCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                entityCtxDecode = EntityCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                updateEventDecode = UpdateEvent.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UpdateAddressEvent updateAddressEvent = (UpdateAddressEvent) obj;
        if (updateAddressEvent.getRequest_ctx() != null) {
            RequestCtx.ADAPTER.encodeWithTag(protoWriter, 1, updateAddressEvent.getRequest_ctx());
        }
        if (updateAddressEvent.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(protoWriter, 2, updateAddressEvent.getEntity_ctx());
        }
        if (updateAddressEvent.getAddress_update_event() != null) {
            UpdateEvent.ADAPTER.encodeWithTag(protoWriter, 3, updateAddressEvent.getAddress_update_event());
        }
        protoWriter.writeBytes(updateAddressEvent.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UpdateAddressEvent updateAddressEvent = (UpdateAddressEvent) obj;
        int iE = updateAddressEvent.unknownFields().e();
        if (updateAddressEvent.getRequest_ctx() != null) {
            iE += RequestCtx.ADAPTER.encodedSizeWithTag(1, updateAddressEvent.getRequest_ctx());
        }
        if (updateAddressEvent.getEntity_ctx() != null) {
            iE += EntityCtx.ADAPTER.encodedSizeWithTag(2, updateAddressEvent.getEntity_ctx());
        }
        return updateAddressEvent.getAddress_update_event() != null ? UpdateEvent.ADAPTER.encodedSizeWithTag(3, updateAddressEvent.getAddress_update_event()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UpdateAddressEvent updateAddressEvent = (UpdateAddressEvent) obj;
        RequestCtx request_ctx = updateAddressEvent.getRequest_ctx();
        RequestCtx requestCtxRedact = request_ctx != null ? RequestCtx.ADAPTER.redact(request_ctx) : null;
        EntityCtx entity_ctx = updateAddressEvent.getEntity_ctx();
        EntityCtx entityCtxRedact = entity_ctx != null ? EntityCtx.ADAPTER.redact(entity_ctx) : null;
        UpdateEvent address_update_event = updateAddressEvent.getAddress_update_event();
        return new UpdateAddressEvent(requestCtxRedact, entityCtxRedact, address_update_event != null ? UpdateEvent.ADAPTER.redact(address_update_event) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UpdateAddressEvent updateAddressEvent = (UpdateAddressEvent) obj;
        reverseProtoWriter.writeBytes(updateAddressEvent.unknownFields());
        if (updateAddressEvent.getAddress_update_event() != null) {
            UpdateEvent.ADAPTER.encodeWithTag(reverseProtoWriter, 3, updateAddressEvent.getAddress_update_event());
        }
        if (updateAddressEvent.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, updateAddressEvent.getEntity_ctx());
        }
        if (updateAddressEvent.getRequest_ctx() != null) {
            RequestCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, updateAddressEvent.getRequest_ctx());
        }
    }
}
