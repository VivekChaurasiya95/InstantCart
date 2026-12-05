package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        int iIntValue = 0;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AnchorTag(strDecode, strDecode5, strDecode2, strDecode3, strDecode4, iIntValue, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AnchorTag anchorTag = (AnchorTag) obj;
        if (!Intrinsics.e(anchorTag.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, anchorTag.getTitle());
        }
        if (!Intrinsics.e(anchorTag.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, anchorTag.getTitle_color());
        }
        if (!Intrinsics.e(anchorTag.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, anchorTag.getSub_title());
        }
        if (!Intrinsics.e(anchorTag.getSub_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, anchorTag.getSub_title_color());
        }
        if (!Intrinsics.e(anchorTag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, anchorTag.getBackground_color());
        }
        if (anchorTag.getJump_to_index() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(anchorTag.getJump_to_index()));
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 7, anchorTag.getImage_ids());
        protoWriter.writeBytes(anchorTag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AnchorTag anchorTag = (AnchorTag) obj;
        int iE = anchorTag.unknownFields().e();
        if (!Intrinsics.e(anchorTag.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, anchorTag.getTitle());
        }
        if (!Intrinsics.e(anchorTag.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, anchorTag.getTitle_color());
        }
        if (!Intrinsics.e(anchorTag.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, anchorTag.getSub_title());
        }
        if (!Intrinsics.e(anchorTag.getSub_title_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, anchorTag.getSub_title_color());
        }
        if (!Intrinsics.e(anchorTag.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, anchorTag.getBackground_color());
        }
        if (anchorTag.getJump_to_index() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(anchorTag.getJump_to_index()));
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(7, anchorTag.getImage_ids()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AnchorTag.a((AnchorTag) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AnchorTag anchorTag = (AnchorTag) obj;
        reverseProtoWriter.writeBytes(anchorTag.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 7, anchorTag.getImage_ids());
        if (anchorTag.getJump_to_index() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(anchorTag.getJump_to_index()));
        }
        if (!Intrinsics.e(anchorTag.getBackground_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, anchorTag.getBackground_color());
        }
        if (!Intrinsics.e(anchorTag.getSub_title_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, anchorTag.getSub_title_color());
        }
        if (!Intrinsics.e(anchorTag.getSub_title(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, anchorTag.getSub_title());
        }
        if (!Intrinsics.e(anchorTag.getTitle_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, anchorTag.getTitle_color());
        }
        if (Intrinsics.e(anchorTag.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, anchorTag.getTitle());
    }
}
