package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        EnrichedAddress enrichedAddressDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GetAddressByAddressIDResponse(enrichedAddressDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                enrichedAddressDecode = EnrichedAddress.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GetAddressByAddressIDResponse getAddressByAddressIDResponse = (GetAddressByAddressIDResponse) obj;
        if (getAddressByAddressIDResponse.getAddress() != null) {
            EnrichedAddress.ADAPTER.encodeWithTag(protoWriter, 1, getAddressByAddressIDResponse.getAddress());
        }
        protoWriter.writeBytes(getAddressByAddressIDResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GetAddressByAddressIDResponse getAddressByAddressIDResponse = (GetAddressByAddressIDResponse) obj;
        int iE = getAddressByAddressIDResponse.unknownFields().e();
        return getAddressByAddressIDResponse.getAddress() != null ? EnrichedAddress.ADAPTER.encodedSizeWithTag(1, getAddressByAddressIDResponse.getAddress()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EnrichedAddress address = ((GetAddressByAddressIDResponse) obj).getAddress();
        return new GetAddressByAddressIDResponse(address != null ? EnrichedAddress.ADAPTER.redact(address) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GetAddressByAddressIDResponse getAddressByAddressIDResponse = (GetAddressByAddressIDResponse) obj;
        reverseProtoWriter.writeBytes(getAddressByAddressIDResponse.unknownFields());
        if (getAddressByAddressIDResponse.getAddress() != null) {
            EnrichedAddress.ADAPTER.encodeWithTag(reverseProtoWriter, 1, getAddressByAddressIDResponse.getAddress());
        }
    }
}
