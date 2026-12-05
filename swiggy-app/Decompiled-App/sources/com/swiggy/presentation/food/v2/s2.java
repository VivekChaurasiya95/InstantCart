package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s2 extends ProtoAdapter {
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
                return new DiscountMeta(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        DiscountMeta discountMeta = (DiscountMeta) obj;
        if (!Intrinsics.e(discountMeta.getMeta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, discountMeta.getMeta());
        }
        if (!Intrinsics.e(discountMeta.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, discountMeta.getDiscount_type());
        }
        if (!Intrinsics.e(discountMeta.getOperation_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, discountMeta.getOperation_type());
        }
        if (!Intrinsics.e(discountMeta.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, discountMeta.getIcon_id());
        }
        if (!Intrinsics.e(discountMeta.getAnimation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, discountMeta.getAnimation_id());
        }
        protoWriter.writeBytes(discountMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscountMeta discountMeta = (DiscountMeta) obj;
        int iE = discountMeta.unknownFields().e();
        if (!Intrinsics.e(discountMeta.getMeta(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, discountMeta.getMeta());
        }
        if (!Intrinsics.e(discountMeta.getDiscount_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, discountMeta.getDiscount_type());
        }
        if (!Intrinsics.e(discountMeta.getOperation_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, discountMeta.getOperation_type());
        }
        if (!Intrinsics.e(discountMeta.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, discountMeta.getIcon_id());
        }
        return !Intrinsics.e(discountMeta.getAnimation_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, discountMeta.getAnimation_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DiscountMeta.a((DiscountMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscountMeta discountMeta = (DiscountMeta) obj;
        reverseProtoWriter.writeBytes(discountMeta.unknownFields());
        if (!Intrinsics.e(discountMeta.getAnimation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, discountMeta.getAnimation_id());
        }
        if (!Intrinsics.e(discountMeta.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, discountMeta.getIcon_id());
        }
        if (!Intrinsics.e(discountMeta.getOperation_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, discountMeta.getOperation_type());
        }
        if (!Intrinsics.e(discountMeta.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, discountMeta.getDiscount_type());
        }
        if (Intrinsics.e(discountMeta.getMeta(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, discountMeta.getMeta());
    }
}
