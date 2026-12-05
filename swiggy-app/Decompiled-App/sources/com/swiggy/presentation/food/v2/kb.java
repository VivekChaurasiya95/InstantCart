package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.CreativeInfo;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        CreativeInfo creativeInfoDecode = null;
        LinearGradient linearGradientDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SlaInfo(strDecode, strDecode2, creativeInfoDecode, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                creativeInfoDecode = CreativeInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SlaInfo slaInfo = (SlaInfo) obj;
        if (!Intrinsics.e(slaInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, slaInfo.getTitle());
        }
        if (!Intrinsics.e(slaInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, slaInfo.getSub_title());
        }
        if (slaInfo.getCreative_info() != null) {
            CreativeInfo.ADAPTER.encodeWithTag(protoWriter, 3, slaInfo.getCreative_info());
        }
        if (slaInfo.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, slaInfo.getGradient());
        }
        protoWriter.writeBytes(slaInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SlaInfo slaInfo = (SlaInfo) obj;
        int iE = slaInfo.unknownFields().e();
        if (!Intrinsics.e(slaInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, slaInfo.getTitle());
        }
        if (!Intrinsics.e(slaInfo.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, slaInfo.getSub_title());
        }
        if (slaInfo.getCreative_info() != null) {
            iE += CreativeInfo.ADAPTER.encodedSizeWithTag(3, slaInfo.getCreative_info());
        }
        return slaInfo.getGradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(4, slaInfo.getGradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SlaInfo slaInfo = (SlaInfo) obj;
        CreativeInfo creative_info = slaInfo.getCreative_info();
        CreativeInfo creativeInfoRedact = creative_info != null ? CreativeInfo.ADAPTER.redact(creative_info) : null;
        LinearGradient gradient = slaInfo.getGradient();
        return SlaInfo.a(slaInfo, creativeInfoRedact, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SlaInfo slaInfo = (SlaInfo) obj;
        reverseProtoWriter.writeBytes(slaInfo.unknownFields());
        if (slaInfo.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, slaInfo.getGradient());
        }
        if (slaInfo.getCreative_info() != null) {
            CreativeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, slaInfo.getCreative_info());
        }
        if (!Intrinsics.e(slaInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, slaInfo.getSub_title());
        }
        if (Intrinsics.e(slaInfo.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, slaInfo.getTitle());
    }
}
