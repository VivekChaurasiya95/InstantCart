package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        int iIntValue = 0;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FreeDeliveryInfo(strDecode, strDecode4, strDecode2, iIntValue, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FreeDeliveryInfo freeDeliveryInfo = (FreeDeliveryInfo) obj;
        if (!Intrinsics.e(freeDeliveryInfo.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, freeDeliveryInfo.getColor());
        }
        if (!Intrinsics.e(freeDeliveryInfo.getBgcolor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, freeDeliveryInfo.getBgcolor());
        }
        if (!Intrinsics.e(freeDeliveryInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, freeDeliveryInfo.getText());
        }
        if (freeDeliveryInfo.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(freeDeliveryInfo.getCount()));
        }
        if (!Intrinsics.e(freeDeliveryInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, freeDeliveryInfo.getImage_id());
        }
        protoWriter.writeBytes(freeDeliveryInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FreeDeliveryInfo freeDeliveryInfo = (FreeDeliveryInfo) obj;
        int iE = freeDeliveryInfo.unknownFields().e();
        if (!Intrinsics.e(freeDeliveryInfo.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, freeDeliveryInfo.getColor());
        }
        if (!Intrinsics.e(freeDeliveryInfo.getBgcolor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, freeDeliveryInfo.getBgcolor());
        }
        if (!Intrinsics.e(freeDeliveryInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, freeDeliveryInfo.getText());
        }
        if (freeDeliveryInfo.getCount() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(freeDeliveryInfo.getCount()));
        }
        return !Intrinsics.e(freeDeliveryInfo.getImage_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, freeDeliveryInfo.getImage_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FreeDeliveryInfo.a((FreeDeliveryInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FreeDeliveryInfo freeDeliveryInfo = (FreeDeliveryInfo) obj;
        reverseProtoWriter.writeBytes(freeDeliveryInfo.unknownFields());
        if (!Intrinsics.e(freeDeliveryInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, freeDeliveryInfo.getImage_id());
        }
        if (freeDeliveryInfo.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(freeDeliveryInfo.getCount()));
        }
        if (!Intrinsics.e(freeDeliveryInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, freeDeliveryInfo.getText());
        }
        if (!Intrinsics.e(freeDeliveryInfo.getBgcolor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, freeDeliveryInfo.getBgcolor());
        }
        if (Intrinsics.e(freeDeliveryInfo.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, freeDeliveryInfo.getColor());
    }
}
