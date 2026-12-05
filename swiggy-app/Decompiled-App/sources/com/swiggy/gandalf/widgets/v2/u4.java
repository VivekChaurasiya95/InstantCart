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
public final class u4 extends ProtoAdapter {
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
                return new CouponSectionTitleFlashMessage(strDecode, strDecode2, strDecode3, arrayList, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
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
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = (CouponSectionTitleFlashMessage) obj;
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, couponSectionTitleFlashMessage.getText());
        }
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, couponSectionTitleFlashMessage.getText_color());
        }
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, couponSectionTitleFlashMessage.getBorder_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, couponSectionTitleFlashMessage.getBg_color());
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getTitle(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 5, couponSectionTitleFlashMessage.getTitle());
        }
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getTitle_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 6, couponSectionTitleFlashMessage.getTitle_color());
        }
        protoWriter.writeBytes(couponSectionTitleFlashMessage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = (CouponSectionTitleFlashMessage) obj;
        int iE = couponSectionTitleFlashMessage.unknownFields().e();
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, couponSectionTitleFlashMessage.getText());
        }
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, couponSectionTitleFlashMessage.getText_color());
        }
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getBorder_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, couponSectionTitleFlashMessage.getBorder_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(4, couponSectionTitleFlashMessage.getBg_color()) + iE;
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getTitle(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(5, couponSectionTitleFlashMessage.getTitle());
        }
        return !Intrinsics.e(couponSectionTitleFlashMessage.getTitle_color(), "") ? protoAdapter.encodedSizeWithTag(6, couponSectionTitleFlashMessage.getTitle_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CouponSectionTitleFlashMessage.a((CouponSectionTitleFlashMessage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessage = (CouponSectionTitleFlashMessage) obj;
        reverseProtoWriter.writeBytes(couponSectionTitleFlashMessage.unknownFields());
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, couponSectionTitleFlashMessage.getTitle_color());
        }
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, couponSectionTitleFlashMessage.getTitle());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 4, couponSectionTitleFlashMessage.getBg_color());
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getBorder_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, couponSectionTitleFlashMessage.getBorder_color());
        }
        if (!Intrinsics.e(couponSectionTitleFlashMessage.getText_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, couponSectionTitleFlashMessage.getText_color());
        }
        if (Intrinsics.e(couponSectionTitleFlashMessage.getText(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, couponSectionTitleFlashMessage.getText());
    }
}
