package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Deal.TnC(strDecode, textInfoDecode, textInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Deal.TnC tnC = (Deal.TnC) obj;
        if (!Intrinsics.e(tnC.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tnC.getBg_colour());
        }
        if (tnC.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, tnC.getTitle());
        }
        if (tnC.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, tnC.getSubtitle());
        }
        protoWriter.writeBytes(tnC.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Deal.TnC tnC = (Deal.TnC) obj;
        int iE = tnC.unknownFields().e();
        if (!Intrinsics.e(tnC.getBg_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tnC.getBg_colour());
        }
        if (tnC.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, tnC.getTitle());
        }
        return tnC.getSubtitle() != null ? TextInfo.ADAPTER.encodedSizeWithTag(3, tnC.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Deal.TnC tnC = (Deal.TnC) obj;
        TextInfo title = tnC.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo subtitle = tnC.getSubtitle();
        return Deal.TnC.a(tnC, textInfoRedact, subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Deal.TnC tnC = (Deal.TnC) obj;
        reverseProtoWriter.writeBytes(tnC.unknownFields());
        if (tnC.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, tnC.getSubtitle());
        }
        if (tnC.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, tnC.getTitle());
        }
        if (Intrinsics.e(tnC.getBg_colour(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tnC.getBg_colour());
    }
}
