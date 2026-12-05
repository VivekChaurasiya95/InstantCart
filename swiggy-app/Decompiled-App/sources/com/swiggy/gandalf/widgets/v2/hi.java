package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hi extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PopupBackground(strDecode, iIntValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PopupBackground popupBackground = (PopupBackground) obj;
        if (!Intrinsics.e(popupBackground.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, popupBackground.getUrl());
        }
        if (popupBackground.getDelay() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(popupBackground.getDelay()));
        }
        if (!Intrinsics.e(popupBackground.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, popupBackground.getImage_id());
        }
        protoWriter.writeBytes(popupBackground.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PopupBackground popupBackground = (PopupBackground) obj;
        int iE = popupBackground.unknownFields().e();
        if (!Intrinsics.e(popupBackground.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, popupBackground.getUrl());
        }
        if (popupBackground.getDelay() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(popupBackground.getDelay()));
        }
        return !Intrinsics.e(popupBackground.getImage_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, popupBackground.getImage_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PopupBackground.a((PopupBackground) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PopupBackground popupBackground = (PopupBackground) obj;
        reverseProtoWriter.writeBytes(popupBackground.unknownFields());
        if (!Intrinsics.e(popupBackground.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, popupBackground.getImage_id());
        }
        if (popupBackground.getDelay() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(popupBackground.getDelay()));
        }
        if (Intrinsics.e(popupBackground.getUrl(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, popupBackground.getUrl());
    }
}
