package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends ProtoAdapter {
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
                return new CommsStyling(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        CommsStyling commsStyling = (CommsStyling) obj;
        if (!Intrinsics.e(commsStyling.getSla_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, commsStyling.getSla_text_colour());
        }
        if (!Intrinsics.e(commsStyling.getSla_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, commsStyling.getSla_icon());
        }
        if (!Intrinsics.e(commsStyling.getFree_delivery_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, commsStyling.getFree_delivery_text_color());
        }
        if (!Intrinsics.e(commsStyling.getOffer_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, commsStyling.getOffer_text_color());
        }
        if (!Intrinsics.e(commsStyling.getOffer_background_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, commsStyling.getOffer_background_image());
        }
        protoWriter.writeBytes(commsStyling.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CommsStyling commsStyling = (CommsStyling) obj;
        int iE = commsStyling.unknownFields().e();
        if (!Intrinsics.e(commsStyling.getSla_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, commsStyling.getSla_text_colour());
        }
        if (!Intrinsics.e(commsStyling.getSla_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, commsStyling.getSla_icon());
        }
        if (!Intrinsics.e(commsStyling.getFree_delivery_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, commsStyling.getFree_delivery_text_color());
        }
        if (!Intrinsics.e(commsStyling.getOffer_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, commsStyling.getOffer_text_color());
        }
        return !Intrinsics.e(commsStyling.getOffer_background_image(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, commsStyling.getOffer_background_image()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CommsStyling.a((CommsStyling) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CommsStyling commsStyling = (CommsStyling) obj;
        reverseProtoWriter.writeBytes(commsStyling.unknownFields());
        if (!Intrinsics.e(commsStyling.getOffer_background_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, commsStyling.getOffer_background_image());
        }
        if (!Intrinsics.e(commsStyling.getOffer_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, commsStyling.getOffer_text_color());
        }
        if (!Intrinsics.e(commsStyling.getFree_delivery_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, commsStyling.getFree_delivery_text_color());
        }
        if (!Intrinsics.e(commsStyling.getSla_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, commsStyling.getSla_icon());
        }
        if (Intrinsics.e(commsStyling.getSla_text_colour(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, commsStyling.getSla_text_colour());
    }
}
