package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PocketHeroToolTip(strDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PocketHeroToolTip pocketHeroToolTip = (PocketHeroToolTip) obj;
        if (!Intrinsics.e(pocketHeroToolTip.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pocketHeroToolTip.getMessage());
        }
        if (pocketHeroToolTip.getFrequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(pocketHeroToolTip.getFrequency()));
        }
        protoWriter.writeBytes(pocketHeroToolTip.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PocketHeroToolTip pocketHeroToolTip = (PocketHeroToolTip) obj;
        int iE = pocketHeroToolTip.unknownFields().e();
        if (!Intrinsics.e(pocketHeroToolTip.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pocketHeroToolTip.getMessage());
        }
        return pocketHeroToolTip.getFrequency() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(pocketHeroToolTip.getFrequency())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PocketHeroToolTip.a((PocketHeroToolTip) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PocketHeroToolTip pocketHeroToolTip = (PocketHeroToolTip) obj;
        reverseProtoWriter.writeBytes(pocketHeroToolTip.unknownFields());
        if (pocketHeroToolTip.getFrequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(pocketHeroToolTip.getFrequency()));
        }
        if (Intrinsics.e(pocketHeroToolTip.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pocketHeroToolTip.getMessage());
    }
}
