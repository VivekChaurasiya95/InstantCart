package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserPassWidget.UserPassInfo(strDecode, iIntValue, iIntValue2, strDecode3, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserPassWidget.UserPassInfo userPassInfo = (UserPassWidget.UserPassInfo) obj;
        if (!Intrinsics.e(userPassInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, userPassInfo.getId());
        }
        if (userPassInfo.getMax_usage() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(userPassInfo.getMax_usage()));
        }
        if (userPassInfo.getRedeemed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(userPassInfo.getRedeemed()));
        }
        if (!Intrinsics.e(userPassInfo.getSavings_comms(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, userPassInfo.getSavings_comms());
        }
        if (!Intrinsics.e(userPassInfo.getUsage_comms(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, userPassInfo.getUsage_comms());
        }
        protoWriter.writeBytes(userPassInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserPassWidget.UserPassInfo userPassInfo = (UserPassWidget.UserPassInfo) obj;
        int iE = userPassInfo.unknownFields().e();
        if (!Intrinsics.e(userPassInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, userPassInfo.getId());
        }
        if (userPassInfo.getMax_usage() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(userPassInfo.getMax_usage()));
        }
        if (userPassInfo.getRedeemed() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(userPassInfo.getRedeemed()));
        }
        if (!Intrinsics.e(userPassInfo.getSavings_comms(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, userPassInfo.getSavings_comms());
        }
        return !Intrinsics.e(userPassInfo.getUsage_comms(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, userPassInfo.getUsage_comms()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return UserPassWidget.UserPassInfo.a((UserPassWidget.UserPassInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserPassWidget.UserPassInfo userPassInfo = (UserPassWidget.UserPassInfo) obj;
        reverseProtoWriter.writeBytes(userPassInfo.unknownFields());
        if (!Intrinsics.e(userPassInfo.getUsage_comms(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, userPassInfo.getUsage_comms());
        }
        if (!Intrinsics.e(userPassInfo.getSavings_comms(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, userPassInfo.getSavings_comms());
        }
        if (userPassInfo.getRedeemed() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(userPassInfo.getRedeemed()));
        }
        if (userPassInfo.getMax_usage() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(userPassInfo.getMax_usage()));
        }
        if (Intrinsics.e(userPassInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, userPassInfo.getId());
    }
}
