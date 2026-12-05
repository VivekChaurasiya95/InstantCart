package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestAttributes(strDecode, strDecode2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(RestAttributeDescription.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestAttributes restAttributes = (RestAttributes) obj;
        if (!Intrinsics.e(restAttributes.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restAttributes.getType());
        }
        if (!Intrinsics.e(restAttributes.getIcon_img(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restAttributes.getIcon_img());
        }
        RestAttributeDescription.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, restAttributes.getAttribute_description());
        protoWriter.writeBytes(restAttributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestAttributes restAttributes = (RestAttributes) obj;
        int iE = restAttributes.unknownFields().e();
        if (!Intrinsics.e(restAttributes.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restAttributes.getType());
        }
        if (!Intrinsics.e(restAttributes.getIcon_img(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restAttributes.getIcon_img());
        }
        return RestAttributeDescription.ADAPTER.asRepeated().encodedSizeWithTag(3, restAttributes.getAttribute_description()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestAttributes restAttributes = (RestAttributes) obj;
        return RestAttributes.a(restAttributes, Internal.m256redactElements(restAttributes.getAttribute_description(), RestAttributeDescription.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestAttributes restAttributes = (RestAttributes) obj;
        reverseProtoWriter.writeBytes(restAttributes.unknownFields());
        RestAttributeDescription.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, restAttributes.getAttribute_description());
        if (!Intrinsics.e(restAttributes.getIcon_img(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restAttributes.getIcon_img());
        }
        if (Intrinsics.e(restAttributes.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restAttributes.getType());
    }
}
