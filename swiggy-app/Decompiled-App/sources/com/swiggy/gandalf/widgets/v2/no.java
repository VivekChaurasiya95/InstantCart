package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class no extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TermsAndConditions(strDecode, strDecode2, strDecode3, strDecode4, arrayList, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TermsAndConditions termsAndConditions = (TermsAndConditions) obj;
        if (!Intrinsics.e(termsAndConditions.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, termsAndConditions.getTitle());
        }
        if (!Intrinsics.e(termsAndConditions.getBackground_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, termsAndConditions.getBackground_image_id());
        }
        if (!Intrinsics.e(termsAndConditions.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, termsAndConditions.getDescription());
        }
        if (!Intrinsics.e(termsAndConditions.getBullet_cloudinary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, termsAndConditions.getBullet_cloudinary_image_id());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, termsAndConditions.getBullet_texts());
        if (!Intrinsics.e(termsAndConditions.getClose_button_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 6, termsAndConditions.getClose_button_text());
        }
        protoWriter.writeBytes(termsAndConditions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TermsAndConditions termsAndConditions = (TermsAndConditions) obj;
        int iE = termsAndConditions.unknownFields().e();
        if (!Intrinsics.e(termsAndConditions.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, termsAndConditions.getTitle());
        }
        if (!Intrinsics.e(termsAndConditions.getBackground_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, termsAndConditions.getBackground_image_id());
        }
        if (!Intrinsics.e(termsAndConditions.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, termsAndConditions.getDescription());
        }
        if (!Intrinsics.e(termsAndConditions.getBullet_cloudinary_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, termsAndConditions.getBullet_cloudinary_image_id());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(5, termsAndConditions.getBullet_texts()) + iE;
        return !Intrinsics.e(termsAndConditions.getClose_button_text(), "") ? protoAdapter.encodedSizeWithTag(6, termsAndConditions.getClose_button_text()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TermsAndConditions.a((TermsAndConditions) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TermsAndConditions termsAndConditions = (TermsAndConditions) obj;
        reverseProtoWriter.writeBytes(termsAndConditions.unknownFields());
        if (!Intrinsics.e(termsAndConditions.getClose_button_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, termsAndConditions.getClose_button_text());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, termsAndConditions.getBullet_texts());
        if (!Intrinsics.e(termsAndConditions.getBullet_cloudinary_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, termsAndConditions.getBullet_cloudinary_image_id());
        }
        if (!Intrinsics.e(termsAndConditions.getDescription(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, termsAndConditions.getDescription());
        }
        if (!Intrinsics.e(termsAndConditions.getBackground_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, termsAndConditions.getBackground_image_id());
        }
        if (Intrinsics.e(termsAndConditions.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, termsAndConditions.getTitle());
    }
}
