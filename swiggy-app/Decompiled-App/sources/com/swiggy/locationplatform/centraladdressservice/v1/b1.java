package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.protobuf.FieldMask;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        UpdateMode.UPDATE_MODE_INVALID update_mode_invalid = UpdateMode.UPDATE_MODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Address addressDecode = null;
        FieldMask fieldMaskDecode = null;
        String strDecode = "";
        boolean zBooleanValue = false;
        UpdateMode updateModeDecode = update_mode_invalid;
        RequestCtx requestCtxDecode = null;
        EntityCtx entityCtxDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UpdateAddressRequest(requestCtxDecode, entityCtxDecode, addressDecode, strDecode, zBooleanValue, updateModeDecode, fieldMaskDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    requestCtxDecode = RequestCtx.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    entityCtxDecode = EntityCtx.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    addressDecode = Address.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    try {
                        updateModeDecode = UpdateMode.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 7:
                    fieldMaskDecode = FieldMask.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UpdateAddressRequest updateAddressRequest = (UpdateAddressRequest) obj;
        if (updateAddressRequest.getRequest_ctx() != null) {
            RequestCtx.ADAPTER.encodeWithTag(protoWriter, 1, updateAddressRequest.getRequest_ctx());
        }
        if (updateAddressRequest.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(protoWriter, 2, updateAddressRequest.getEntity_ctx());
        }
        if (updateAddressRequest.getAddress() != null) {
            Address.ADAPTER.encodeWithTag(protoWriter, 3, updateAddressRequest.getAddress());
        }
        if (!Intrinsics.e(updateAddressRequest.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, updateAddressRequest.getId());
        }
        if (updateAddressRequest.getInclude_address()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(updateAddressRequest.getInclude_address()));
        }
        if (!Intrinsics.e(updateAddressRequest.getUpdate_mode(), UpdateMode.UPDATE_MODE_INVALID.INSTANCE)) {
            UpdateMode.ADAPTER.encodeWithTag(protoWriter, 6, updateAddressRequest.getUpdate_mode());
        }
        if (updateAddressRequest.getUpdate_mask() != null) {
            FieldMask.ADAPTER.encodeWithTag(protoWriter, 7, updateAddressRequest.getUpdate_mask());
        }
        protoWriter.writeBytes(updateAddressRequest.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UpdateAddressRequest updateAddressRequest = (UpdateAddressRequest) obj;
        int iE = updateAddressRequest.unknownFields().e();
        if (updateAddressRequest.getRequest_ctx() != null) {
            iE += RequestCtx.ADAPTER.encodedSizeWithTag(1, updateAddressRequest.getRequest_ctx());
        }
        if (updateAddressRequest.getEntity_ctx() != null) {
            iE += EntityCtx.ADAPTER.encodedSizeWithTag(2, updateAddressRequest.getEntity_ctx());
        }
        if (updateAddressRequest.getAddress() != null) {
            iE += Address.ADAPTER.encodedSizeWithTag(3, updateAddressRequest.getAddress());
        }
        if (!Intrinsics.e(updateAddressRequest.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, updateAddressRequest.getId());
        }
        if (updateAddressRequest.getInclude_address()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(updateAddressRequest.getInclude_address()));
        }
        if (!Intrinsics.e(updateAddressRequest.getUpdate_mode(), UpdateMode.UPDATE_MODE_INVALID.INSTANCE)) {
            iE += UpdateMode.ADAPTER.encodedSizeWithTag(6, updateAddressRequest.getUpdate_mode());
        }
        return updateAddressRequest.getUpdate_mask() != null ? FieldMask.ADAPTER.encodedSizeWithTag(7, updateAddressRequest.getUpdate_mask()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UpdateAddressRequest updateAddressRequest = (UpdateAddressRequest) obj;
        RequestCtx request_ctx = updateAddressRequest.getRequest_ctx();
        RequestCtx requestCtxRedact = request_ctx != null ? RequestCtx.ADAPTER.redact(request_ctx) : null;
        EntityCtx entity_ctx = updateAddressRequest.getEntity_ctx();
        EntityCtx entityCtxRedact = entity_ctx != null ? EntityCtx.ADAPTER.redact(entity_ctx) : null;
        Address address = updateAddressRequest.getAddress();
        Address addressRedact = address != null ? Address.ADAPTER.redact(address) : null;
        FieldMask update_mask = updateAddressRequest.getUpdate_mask();
        return UpdateAddressRequest.a(updateAddressRequest, requestCtxRedact, entityCtxRedact, addressRedact, null, update_mask != null ? FieldMask.ADAPTER.redact(update_mask) : null, ByteString.f88811d, 56);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UpdateAddressRequest updateAddressRequest = (UpdateAddressRequest) obj;
        reverseProtoWriter.writeBytes(updateAddressRequest.unknownFields());
        if (updateAddressRequest.getUpdate_mask() != null) {
            FieldMask.ADAPTER.encodeWithTag(reverseProtoWriter, 7, updateAddressRequest.getUpdate_mask());
        }
        if (!Intrinsics.e(updateAddressRequest.getUpdate_mode(), UpdateMode.UPDATE_MODE_INVALID.INSTANCE)) {
            UpdateMode.ADAPTER.encodeWithTag(reverseProtoWriter, 6, updateAddressRequest.getUpdate_mode());
        }
        if (updateAddressRequest.getInclude_address()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(updateAddressRequest.getInclude_address()));
        }
        if (!Intrinsics.e(updateAddressRequest.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, updateAddressRequest.getId());
        }
        if (updateAddressRequest.getAddress() != null) {
            Address.ADAPTER.encodeWithTag(reverseProtoWriter, 3, updateAddressRequest.getAddress());
        }
        if (updateAddressRequest.getEntity_ctx() != null) {
            EntityCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, updateAddressRequest.getEntity_ctx());
        }
        if (updateAddressRequest.getRequest_ctx() != null) {
            RequestCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, updateAddressRequest.getRequest_ctx());
        }
    }
}
