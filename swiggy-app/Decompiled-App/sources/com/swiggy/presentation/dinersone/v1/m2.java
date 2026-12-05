package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PayAtRestaurantOffers.Offer.Style(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers.Offer.Style style = (PayAtRestaurantOffers.Offer.Style) obj;
        if (!Intrinsics.e(style.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, style.getColor());
        }
        protoWriter.writeBytes(style.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PayAtRestaurantOffers.Offer.Style style = (PayAtRestaurantOffers.Offer.Style) obj;
        int iE = style.unknownFields().e();
        return !Intrinsics.e(style.getColor(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, style.getColor()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PayAtRestaurantOffers.Offer.Style.a((PayAtRestaurantOffers.Offer.Style) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers.Offer.Style style = (PayAtRestaurantOffers.Offer.Style) obj;
        reverseProtoWriter.writeBytes(style.unknownFields());
        if (Intrinsics.e(style.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, style.getColor());
    }
}
