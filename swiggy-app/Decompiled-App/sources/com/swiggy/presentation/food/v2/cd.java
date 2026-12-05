package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        InfoList infoListDecode = null;
        StyleInfo styleInfoDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TimingsInfo(strDecode, strDecode3, infoListDecode, styleInfoDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                infoListDecode = InfoList.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                styleInfoDecode = StyleInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        if (!Intrinsics.e(timingsInfo.getStatus(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, timingsInfo.getStatus());
        }
        if (!Intrinsics.e(timingsInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, timingsInfo.getMessage());
        }
        if (timingsInfo.getOutlet_timing() != null) {
            InfoList.ADAPTER.encodeWithTag(protoWriter, 3, timingsInfo.getOutlet_timing());
        }
        if (timingsInfo.getStyle_info() != null) {
            StyleInfo.ADAPTER.encodeWithTag(protoWriter, 4, timingsInfo.getStyle_info());
        }
        if (!Intrinsics.e(timingsInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, timingsInfo.getTitle());
        }
        protoWriter.writeBytes(timingsInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        int iE = timingsInfo.unknownFields().e();
        if (!Intrinsics.e(timingsInfo.getStatus(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, timingsInfo.getStatus());
        }
        if (!Intrinsics.e(timingsInfo.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, timingsInfo.getMessage());
        }
        if (timingsInfo.getOutlet_timing() != null) {
            iE += InfoList.ADAPTER.encodedSizeWithTag(3, timingsInfo.getOutlet_timing());
        }
        if (timingsInfo.getStyle_info() != null) {
            iE += StyleInfo.ADAPTER.encodedSizeWithTag(4, timingsInfo.getStyle_info());
        }
        return !Intrinsics.e(timingsInfo.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, timingsInfo.getTitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        InfoList outlet_timing = timingsInfo.getOutlet_timing();
        InfoList infoListRedact = outlet_timing != null ? InfoList.ADAPTER.redact(outlet_timing) : null;
        StyleInfo style_info = timingsInfo.getStyle_info();
        return TimingsInfo.a(timingsInfo, infoListRedact, style_info != null ? StyleInfo.ADAPTER.redact(style_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        reverseProtoWriter.writeBytes(timingsInfo.unknownFields());
        if (!Intrinsics.e(timingsInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, timingsInfo.getTitle());
        }
        if (timingsInfo.getStyle_info() != null) {
            StyleInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, timingsInfo.getStyle_info());
        }
        if (timingsInfo.getOutlet_timing() != null) {
            InfoList.ADAPTER.encodeWithTag(reverseProtoWriter, 3, timingsInfo.getOutlet_timing());
        }
        if (!Intrinsics.e(timingsInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, timingsInfo.getMessage());
        }
        if (Intrinsics.e(timingsInfo.getStatus(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, timingsInfo.getStatus());
    }
}
