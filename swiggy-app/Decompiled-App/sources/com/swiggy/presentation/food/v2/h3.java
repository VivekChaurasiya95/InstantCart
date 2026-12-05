package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h3 extends ProtoAdapter {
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
                return new DishOfTheDayPresentation(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        DishOfTheDayPresentation dishOfTheDayPresentation = (DishOfTheDayPresentation) obj;
        if (!Intrinsics.e(dishOfTheDayPresentation.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dishOfTheDayPresentation.getLottie_url());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getLottie_thumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dishOfTheDayPresentation.getLottie_thumbnail());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getDish_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dishOfTheDayPresentation.getDish_image());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getOffer_lottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dishOfTheDayPresentation.getOffer_lottie_url());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getOffer_thumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, dishOfTheDayPresentation.getOffer_thumbnail());
        }
        protoWriter.writeBytes(dishOfTheDayPresentation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishOfTheDayPresentation dishOfTheDayPresentation = (DishOfTheDayPresentation) obj;
        int iE = dishOfTheDayPresentation.unknownFields().e();
        if (!Intrinsics.e(dishOfTheDayPresentation.getLottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dishOfTheDayPresentation.getLottie_url());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getLottie_thumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dishOfTheDayPresentation.getLottie_thumbnail());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getDish_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dishOfTheDayPresentation.getDish_image());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getOffer_lottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dishOfTheDayPresentation.getOffer_lottie_url());
        }
        return !Intrinsics.e(dishOfTheDayPresentation.getOffer_thumbnail(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, dishOfTheDayPresentation.getOffer_thumbnail()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DishOfTheDayPresentation.a((DishOfTheDayPresentation) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishOfTheDayPresentation dishOfTheDayPresentation = (DishOfTheDayPresentation) obj;
        reverseProtoWriter.writeBytes(dishOfTheDayPresentation.unknownFields());
        if (!Intrinsics.e(dishOfTheDayPresentation.getOffer_thumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, dishOfTheDayPresentation.getOffer_thumbnail());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getOffer_lottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dishOfTheDayPresentation.getOffer_lottie_url());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getDish_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dishOfTheDayPresentation.getDish_image());
        }
        if (!Intrinsics.e(dishOfTheDayPresentation.getLottie_thumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dishOfTheDayPresentation.getLottie_thumbnail());
        }
        if (Intrinsics.e(dishOfTheDayPresentation.getLottie_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dishOfTheDayPresentation.getLottie_url());
    }
}
