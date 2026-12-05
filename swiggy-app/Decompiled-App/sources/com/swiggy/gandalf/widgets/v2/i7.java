package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FaqUiMetaInfo(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode5 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FaqUiMetaInfo faqUiMetaInfo = (FaqUiMetaInfo) obj;
        if (!Intrinsics.e(faqUiMetaInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, faqUiMetaInfo.getText_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, faqUiMetaInfo.getSub_text_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, faqUiMetaInfo.getBackground_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getDivider_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, faqUiMetaInfo.getDivider_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getIcon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, faqUiMetaInfo.getIcon_color());
        }
        protoWriter.writeBytes(faqUiMetaInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FaqUiMetaInfo faqUiMetaInfo = (FaqUiMetaInfo) obj;
        int iE = faqUiMetaInfo.unknownFields().e();
        if (!Intrinsics.e(faqUiMetaInfo.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, faqUiMetaInfo.getText_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getSub_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, faqUiMetaInfo.getSub_text_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, faqUiMetaInfo.getBackground_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getDivider_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, faqUiMetaInfo.getDivider_color());
        }
        return !Intrinsics.e(faqUiMetaInfo.getIcon_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, faqUiMetaInfo.getIcon_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FaqUiMetaInfo.a((FaqUiMetaInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FaqUiMetaInfo faqUiMetaInfo = (FaqUiMetaInfo) obj;
        reverseProtoWriter.writeBytes(faqUiMetaInfo.unknownFields());
        if (!Intrinsics.e(faqUiMetaInfo.getIcon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, faqUiMetaInfo.getIcon_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getDivider_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, faqUiMetaInfo.getDivider_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, faqUiMetaInfo.getBackground_color());
        }
        if (!Intrinsics.e(faqUiMetaInfo.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, faqUiMetaInfo.getSub_text_color());
        }
        if (Intrinsics.e(faqUiMetaInfo.getText_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, faqUiMetaInfo.getText_color());
    }
}
