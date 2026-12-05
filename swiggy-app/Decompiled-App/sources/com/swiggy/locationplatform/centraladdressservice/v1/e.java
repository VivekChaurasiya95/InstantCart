package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        IntelligenceBlock intelligenceBlockDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddressComponent(strDecode, strDecode3, arrayList, intelligenceBlockDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 4) {
                intelligenceBlockDecode = IntelligenceBlock.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddressComponent addressComponent = (AddressComponent) obj;
        if (!Intrinsics.e(addressComponent.getLong_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addressComponent.getLong_name());
        }
        if (!Intrinsics.e(addressComponent.getShort_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, addressComponent.getShort_name());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, addressComponent.getTypes());
        if (addressComponent.getIntelligence_block() != null) {
            IntelligenceBlock.ADAPTER.encodeWithTag(protoWriter, 4, addressComponent.getIntelligence_block());
        }
        if (!Intrinsics.e(addressComponent.getPlace_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 5, addressComponent.getPlace_id());
        }
        protoWriter.writeBytes(addressComponent.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddressComponent addressComponent = (AddressComponent) obj;
        int iE = addressComponent.unknownFields().e();
        if (!Intrinsics.e(addressComponent.getLong_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, addressComponent.getLong_name());
        }
        if (!Intrinsics.e(addressComponent.getShort_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, addressComponent.getShort_name());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(3, addressComponent.getTypes()) + iE;
        if (addressComponent.getIntelligence_block() != null) {
            iEncodedSizeWithTag += IntelligenceBlock.ADAPTER.encodedSizeWithTag(4, addressComponent.getIntelligence_block());
        }
        return !Intrinsics.e(addressComponent.getPlace_id(), "") ? protoAdapter.encodedSizeWithTag(5, addressComponent.getPlace_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AddressComponent addressComponent = (AddressComponent) obj;
        IntelligenceBlock intelligence_block = addressComponent.getIntelligence_block();
        return AddressComponent.a(addressComponent, intelligence_block != null ? IntelligenceBlock.ADAPTER.redact(intelligence_block) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddressComponent addressComponent = (AddressComponent) obj;
        reverseProtoWriter.writeBytes(addressComponent.unknownFields());
        if (!Intrinsics.e(addressComponent.getPlace_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, addressComponent.getPlace_id());
        }
        if (addressComponent.getIntelligence_block() != null) {
            IntelligenceBlock.ADAPTER.encodeWithTag(reverseProtoWriter, 4, addressComponent.getIntelligence_block());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, addressComponent.getTypes());
        if (!Intrinsics.e(addressComponent.getShort_name(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, addressComponent.getShort_name());
        }
        if (Intrinsics.e(addressComponent.getLong_name(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, addressComponent.getLong_name());
    }
}
