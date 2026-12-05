package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.RichText;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoList(arrayList, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(RichText.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoList infoList = (InfoList) obj;
        RichText.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, infoList.getInfo_list());
        if (!Intrinsics.e(infoList.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, infoList.getType());
        }
        if (!Intrinsics.e(infoList.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, infoList.getTitle());
        }
        protoWriter.writeBytes(infoList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoList infoList = (InfoList) obj;
        int iEncodedSizeWithTag = RichText.ADAPTER.asRepeated().encodedSizeWithTag(1, infoList.getInfo_list()) + infoList.unknownFields().e();
        if (!Intrinsics.e(infoList.getType(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, infoList.getType());
        }
        return !Intrinsics.e(infoList.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, infoList.getTitle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InfoList infoList = (InfoList) obj;
        return InfoList.a(infoList, Internal.m256redactElements(infoList.getInfo_list(), RichText.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoList infoList = (InfoList) obj;
        reverseProtoWriter.writeBytes(infoList.unknownFields());
        if (!Intrinsics.e(infoList.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, infoList.getTitle());
        }
        if (!Intrinsics.e(infoList.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, infoList.getType());
        }
        RichText.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, infoList.getInfo_list());
    }
}
