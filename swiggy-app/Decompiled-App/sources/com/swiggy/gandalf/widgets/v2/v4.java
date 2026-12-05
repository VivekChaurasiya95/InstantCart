package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CouponTimer(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CouponTimer couponTimer = (CouponTimer) obj;
        if (!Intrinsics.e(couponTimer.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, couponTimer.getText());
        }
        if (!Intrinsics.e(couponTimer.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, couponTimer.getText_color());
        }
        if (!Intrinsics.e(couponTimer.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, couponTimer.getBackground_color());
        }
        if (!Intrinsics.e(couponTimer.getEnd_time_epoch_in_sec(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, couponTimer.getEnd_time_epoch_in_sec());
        }
        protoWriter.writeBytes(couponTimer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CouponTimer couponTimer = (CouponTimer) obj;
        int iE = couponTimer.unknownFields().e();
        if (!Intrinsics.e(couponTimer.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, couponTimer.getText());
        }
        if (!Intrinsics.e(couponTimer.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, couponTimer.getText_color());
        }
        if (!Intrinsics.e(couponTimer.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, couponTimer.getBackground_color());
        }
        return !Intrinsics.e(couponTimer.getEnd_time_epoch_in_sec(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, couponTimer.getEnd_time_epoch_in_sec()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CouponTimer.a((CouponTimer) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CouponTimer couponTimer = (CouponTimer) obj;
        reverseProtoWriter.writeBytes(couponTimer.unknownFields());
        if (!Intrinsics.e(couponTimer.getEnd_time_epoch_in_sec(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, couponTimer.getEnd_time_epoch_in_sec());
        }
        if (!Intrinsics.e(couponTimer.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, couponTimer.getBackground_color());
        }
        if (!Intrinsics.e(couponTimer.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, couponTimer.getText_color());
        }
        if (Intrinsics.e(couponTimer.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, couponTimer.getText());
    }
}
