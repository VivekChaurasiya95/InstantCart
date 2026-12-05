package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GeoTags(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GeoTags geoTags = (GeoTags) obj;
        if (!Intrinsics.e(geoTags.getCity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, geoTags.getCity_id());
        }
        protoWriter.writeBytes(geoTags.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GeoTags geoTags = (GeoTags) obj;
        int iE = geoTags.unknownFields().e();
        return !Intrinsics.e(geoTags.getCity_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, geoTags.getCity_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GeoTags.a((GeoTags) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GeoTags geoTags = (GeoTags) obj;
        reverseProtoWriter.writeBytes(geoTags.unknownFields());
        if (Intrinsics.e(geoTags.getCity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, geoTags.getCity_id());
    }
}
