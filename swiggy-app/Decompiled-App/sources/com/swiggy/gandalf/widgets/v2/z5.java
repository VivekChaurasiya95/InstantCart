package com.swiggy.gandalf.widgets.v2;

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
public final class z5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicInfo(strDecode, strDecode2, strDecode3, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(AssociatedParams.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicInfo dynamicInfo = (DynamicInfo) obj;
        if (!Intrinsics.e(dynamicInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dynamicInfo.getId());
        }
        if (!Intrinsics.e(dynamicInfo.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dynamicInfo.getValue_());
        }
        if (!Intrinsics.e(dynamicInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dynamicInfo.getType());
        }
        AssociatedParams.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, dynamicInfo.getAssociated_params());
        protoWriter.writeBytes(dynamicInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicInfo dynamicInfo = (DynamicInfo) obj;
        int iE = dynamicInfo.unknownFields().e();
        if (!Intrinsics.e(dynamicInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dynamicInfo.getId());
        }
        if (!Intrinsics.e(dynamicInfo.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dynamicInfo.getValue_());
        }
        if (!Intrinsics.e(dynamicInfo.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dynamicInfo.getType());
        }
        return AssociatedParams.ADAPTER.asRepeated().encodedSizeWithTag(4, dynamicInfo.getAssociated_params()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicInfo dynamicInfo = (DynamicInfo) obj;
        return DynamicInfo.a(dynamicInfo, Internal.m256redactElements(dynamicInfo.getAssociated_params(), AssociatedParams.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicInfo dynamicInfo = (DynamicInfo) obj;
        reverseProtoWriter.writeBytes(dynamicInfo.unknownFields());
        AssociatedParams.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, dynamicInfo.getAssociated_params());
        if (!Intrinsics.e(dynamicInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dynamicInfo.getType());
        }
        if (!Intrinsics.e(dynamicInfo.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dynamicInfo.getValue_());
        }
        if (Intrinsics.e(dynamicInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dynamicInfo.getId());
    }
}
