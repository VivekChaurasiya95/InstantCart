package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VegOnlyDetails(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VegOnlyDetails vegOnlyDetails = (VegOnlyDetails) obj;
        if (!Intrinsics.e(vegOnlyDetails.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, vegOnlyDetails.getImage_id());
        }
        if (!Intrinsics.e(vegOnlyDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, vegOnlyDetails.getTitle());
        }
        if (!Intrinsics.e(vegOnlyDetails.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, vegOnlyDetails.getDescription());
        }
        protoWriter.writeBytes(vegOnlyDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VegOnlyDetails vegOnlyDetails = (VegOnlyDetails) obj;
        int iE = vegOnlyDetails.unknownFields().e();
        if (!Intrinsics.e(vegOnlyDetails.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, vegOnlyDetails.getImage_id());
        }
        if (!Intrinsics.e(vegOnlyDetails.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, vegOnlyDetails.getTitle());
        }
        return !Intrinsics.e(vegOnlyDetails.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, vegOnlyDetails.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return VegOnlyDetails.a((VegOnlyDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VegOnlyDetails vegOnlyDetails = (VegOnlyDetails) obj;
        reverseProtoWriter.writeBytes(vegOnlyDetails.unknownFields());
        if (!Intrinsics.e(vegOnlyDetails.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, vegOnlyDetails.getDescription());
        }
        if (!Intrinsics.e(vegOnlyDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, vegOnlyDetails.getTitle());
        }
        if (Intrinsics.e(vegOnlyDetails.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, vegOnlyDetails.getImage_id());
    }
}
