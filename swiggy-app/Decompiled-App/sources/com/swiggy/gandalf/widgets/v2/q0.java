package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BannerCardInfoWithStyle.Accessibility(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BannerCardInfoWithStyle.Accessibility accessibility = (BannerCardInfoWithStyle.Accessibility) obj;
        if (!Intrinsics.e(accessibility.getAlt_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, accessibility.getAlt_text());
        }
        if (!Intrinsics.e(accessibility.getAlt_text_cta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, accessibility.getAlt_text_cta());
        }
        protoWriter.writeBytes(accessibility.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BannerCardInfoWithStyle.Accessibility accessibility = (BannerCardInfoWithStyle.Accessibility) obj;
        int iE = accessibility.unknownFields().e();
        if (!Intrinsics.e(accessibility.getAlt_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, accessibility.getAlt_text());
        }
        return !Intrinsics.e(accessibility.getAlt_text_cta(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, accessibility.getAlt_text_cta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BannerCardInfoWithStyle.Accessibility.a((BannerCardInfoWithStyle.Accessibility) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BannerCardInfoWithStyle.Accessibility accessibility = (BannerCardInfoWithStyle.Accessibility) obj;
        reverseProtoWriter.writeBytes(accessibility.unknownFields());
        if (!Intrinsics.e(accessibility.getAlt_text_cta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, accessibility.getAlt_text_cta());
        }
        if (Intrinsics.e(accessibility.getAlt_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, accessibility.getAlt_text());
    }
}
