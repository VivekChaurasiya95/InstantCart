package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.EMIInfo.Banner(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.EMIInfo.Banner banner = (Variation.EMIInfo.Banner) obj;
        if (!Intrinsics.e(banner.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, banner.getText());
        }
        if (!Intrinsics.e(banner.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, banner.getSub_text());
        }
        if (!Intrinsics.e(banner.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, banner.getText_color());
        }
        if (!Intrinsics.e(banner.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, banner.getSub_text_color());
        }
        if (!Intrinsics.e(banner.getOffer_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, banner.getOffer_icon());
        }
        if (!Intrinsics.e(banner.getBank_logo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, banner.getBank_logo());
        }
        protoWriter.writeBytes(banner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.EMIInfo.Banner banner = (Variation.EMIInfo.Banner) obj;
        int iE = banner.unknownFields().e();
        if (!Intrinsics.e(banner.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, banner.getText());
        }
        if (!Intrinsics.e(banner.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, banner.getSub_text());
        }
        if (!Intrinsics.e(banner.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, banner.getText_color());
        }
        if (!Intrinsics.e(banner.getSub_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, banner.getSub_text_color());
        }
        if (!Intrinsics.e(banner.getOffer_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, banner.getOffer_icon());
        }
        return !Intrinsics.e(banner.getBank_logo(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, banner.getBank_logo()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.EMIInfo.Banner.a((Variation.EMIInfo.Banner) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.EMIInfo.Banner banner = (Variation.EMIInfo.Banner) obj;
        reverseProtoWriter.writeBytes(banner.unknownFields());
        if (!Intrinsics.e(banner.getBank_logo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, banner.getBank_logo());
        }
        if (!Intrinsics.e(banner.getOffer_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, banner.getOffer_icon());
        }
        if (!Intrinsics.e(banner.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, banner.getSub_text_color());
        }
        if (!Intrinsics.e(banner.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, banner.getText_color());
        }
        if (!Intrinsics.e(banner.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, banner.getSub_text());
        }
        if (Intrinsics.e(banner.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, banner.getText());
    }
}
