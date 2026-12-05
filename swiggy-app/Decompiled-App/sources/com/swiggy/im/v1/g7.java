package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price.PassPriceDetails(iIntValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Price.PassPriceDetails passPriceDetails = (Variation.Price.PassPriceDetails) obj;
        if (passPriceDetails.getMax_allowed_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(passPriceDetails.getMax_allowed_quantity()));
        }
        if (!Intrinsics.e(passPriceDetails.getQuantity_limit_breached_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, passPriceDetails.getQuantity_limit_breached_message());
        }
        protoWriter.writeBytes(passPriceDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Price.PassPriceDetails passPriceDetails = (Variation.Price.PassPriceDetails) obj;
        int iE = passPriceDetails.unknownFields().e();
        if (passPriceDetails.getMax_allowed_quantity() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(passPriceDetails.getMax_allowed_quantity()));
        }
        return !Intrinsics.e(passPriceDetails.getQuantity_limit_breached_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, passPriceDetails.getQuantity_limit_breached_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.Price.PassPriceDetails.a((Variation.Price.PassPriceDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price.PassPriceDetails passPriceDetails = (Variation.Price.PassPriceDetails) obj;
        reverseProtoWriter.writeBytes(passPriceDetails.unknownFields());
        if (!Intrinsics.e(passPriceDetails.getQuantity_limit_breached_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, passPriceDetails.getQuantity_limit_breached_message());
        }
        if (passPriceDetails.getMax_allowed_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(passPriceDetails.getMax_allowed_quantity()));
        }
    }
}
