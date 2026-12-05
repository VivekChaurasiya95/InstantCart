package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.locationplatform.shared.v1.Location;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Location locationDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SuggestedAddress(strDecode, arrayList, locationDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(AddressComponent.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                locationDecode = Location.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuggestedAddress suggestedAddress = (SuggestedAddress) obj;
        if (!Intrinsics.e(suggestedAddress.getFormatted_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, suggestedAddress.getFormatted_address());
        }
        AddressComponent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, suggestedAddress.getAddress_components());
        if (suggestedAddress.getLocation() != null) {
            Location.ADAPTER.encodeWithTag(protoWriter, 3, suggestedAddress.getLocation());
        }
        protoWriter.writeBytes(suggestedAddress.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuggestedAddress suggestedAddress = (SuggestedAddress) obj;
        int iE = suggestedAddress.unknownFields().e();
        if (!Intrinsics.e(suggestedAddress.getFormatted_address(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, suggestedAddress.getFormatted_address());
        }
        int iEncodedSizeWithTag = AddressComponent.ADAPTER.asRepeated().encodedSizeWithTag(2, suggestedAddress.getAddress_components()) + iE;
        return suggestedAddress.getLocation() != null ? Location.ADAPTER.encodedSizeWithTag(3, suggestedAddress.getLocation()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SuggestedAddress suggestedAddress = (SuggestedAddress) obj;
        List listM256redactElements = Internal.m256redactElements(suggestedAddress.getAddress_components(), AddressComponent.ADAPTER);
        Location location = suggestedAddress.getLocation();
        return SuggestedAddress.a(suggestedAddress, listM256redactElements, location != null ? Location.ADAPTER.redact(location) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuggestedAddress suggestedAddress = (SuggestedAddress) obj;
        reverseProtoWriter.writeBytes(suggestedAddress.unknownFields());
        if (suggestedAddress.getLocation() != null) {
            Location.ADAPTER.encodeWithTag(reverseProtoWriter, 3, suggestedAddress.getLocation());
        }
        AddressComponent.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, suggestedAddress.getAddress_components());
        if (Intrinsics.e(suggestedAddress.getFormatted_address(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, suggestedAddress.getFormatted_address());
    }
}
