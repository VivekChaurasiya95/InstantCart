package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vk extends ProtoAdapter {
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
                return new SavingsBreakupItem(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        SavingsBreakupItem savingsBreakupItem = (SavingsBreakupItem) obj;
        if (!Intrinsics.e(savingsBreakupItem.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, savingsBreakupItem.getTitle());
        }
        if (!Intrinsics.e(savingsBreakupItem.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, savingsBreakupItem.getSubtitle());
        }
        if (!Intrinsics.e(savingsBreakupItem.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, savingsBreakupItem.getTitle_color());
        }
        if (!Intrinsics.e(savingsBreakupItem.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, savingsBreakupItem.getSubtitle_color());
        }
        protoWriter.writeBytes(savingsBreakupItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SavingsBreakupItem savingsBreakupItem = (SavingsBreakupItem) obj;
        int iE = savingsBreakupItem.unknownFields().e();
        if (!Intrinsics.e(savingsBreakupItem.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, savingsBreakupItem.getTitle());
        }
        if (!Intrinsics.e(savingsBreakupItem.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, savingsBreakupItem.getSubtitle());
        }
        if (!Intrinsics.e(savingsBreakupItem.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, savingsBreakupItem.getTitle_color());
        }
        return !Intrinsics.e(savingsBreakupItem.getSubtitle_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, savingsBreakupItem.getSubtitle_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SavingsBreakupItem.a((SavingsBreakupItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SavingsBreakupItem savingsBreakupItem = (SavingsBreakupItem) obj;
        reverseProtoWriter.writeBytes(savingsBreakupItem.unknownFields());
        if (!Intrinsics.e(savingsBreakupItem.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, savingsBreakupItem.getSubtitle_color());
        }
        if (!Intrinsics.e(savingsBreakupItem.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, savingsBreakupItem.getTitle_color());
        }
        if (!Intrinsics.e(savingsBreakupItem.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, savingsBreakupItem.getSubtitle());
        }
        if (Intrinsics.e(savingsBreakupItem.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, savingsBreakupItem.getTitle());
    }
}
