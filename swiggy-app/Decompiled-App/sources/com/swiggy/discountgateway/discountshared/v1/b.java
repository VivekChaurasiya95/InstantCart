package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        long jBeginMessage = protoReader.beginMessage();
        Image imageDecode = null;
        Image imageDecode2 = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Image imageDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Callout(imageDecode, strDecode, imageDecode3, strDecode2, imageDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    imageDecode = Image.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    imageDecode3 = Image.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    imageDecode2 = Image.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Callout callout = (Callout) obj;
        protoWriter.getClass();
        callout.getClass();
        if (callout.getHeader_image() != null) {
            Image.ADAPTER.encodeWithTag(protoWriter, 1, callout.getHeader_image());
        }
        if (!Intrinsics.e(callout.getHeader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, callout.getHeader_text());
        }
        if (callout.getLogo_image() != null) {
            Image.ADAPTER.encodeWithTag(protoWriter, 3, callout.getLogo_image());
        }
        if (!Intrinsics.e(callout.getLogo_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, callout.getLogo_text());
        }
        if (callout.getBackground_image() != null) {
            Image.ADAPTER.encodeWithTag(protoWriter, 5, callout.getBackground_image());
        }
        if (!Intrinsics.e(callout.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, callout.getTitle());
        }
        if (!Intrinsics.e(callout.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, callout.getSub_title());
        }
        if (!Intrinsics.e(callout.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, callout.getDescription());
        }
        protoWriter.writeBytes(callout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Callout callout = (Callout) obj;
        callout.getClass();
        int iE = callout.unknownFields().e();
        if (callout.getHeader_image() != null) {
            iE += Image.ADAPTER.encodedSizeWithTag(1, callout.getHeader_image());
        }
        if (!Intrinsics.e(callout.getHeader_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, callout.getHeader_text());
        }
        if (callout.getLogo_image() != null) {
            iE += Image.ADAPTER.encodedSizeWithTag(3, callout.getLogo_image());
        }
        if (!Intrinsics.e(callout.getLogo_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, callout.getLogo_text());
        }
        if (callout.getBackground_image() != null) {
            iE += Image.ADAPTER.encodedSizeWithTag(5, callout.getBackground_image());
        }
        if (!Intrinsics.e(callout.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, callout.getTitle());
        }
        if (!Intrinsics.e(callout.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, callout.getSub_title());
        }
        return !Intrinsics.e(callout.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, callout.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Callout callout = (Callout) obj;
        callout.getClass();
        Image header_image = callout.getHeader_image();
        Image imageRedact = header_image != null ? Image.ADAPTER.redact(header_image) : null;
        Image logo_image = callout.getLogo_image();
        Image imageRedact2 = logo_image != null ? Image.ADAPTER.redact(logo_image) : null;
        Image background_image = callout.getBackground_image();
        return Callout.a(callout, imageRedact, imageRedact2, background_image != null ? Image.ADAPTER.redact(background_image) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Callout callout = (Callout) obj;
        reverseProtoWriter.getClass();
        callout.getClass();
        reverseProtoWriter.writeBytes(callout.unknownFields());
        if (!Intrinsics.e(callout.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, callout.getDescription());
        }
        if (!Intrinsics.e(callout.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, callout.getSub_title());
        }
        if (!Intrinsics.e(callout.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, callout.getTitle());
        }
        if (callout.getBackground_image() != null) {
            Image.ADAPTER.encodeWithTag(reverseProtoWriter, 5, callout.getBackground_image());
        }
        if (!Intrinsics.e(callout.getLogo_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, callout.getLogo_text());
        }
        if (callout.getLogo_image() != null) {
            Image.ADAPTER.encodeWithTag(reverseProtoWriter, 3, callout.getLogo_image());
        }
        if (!Intrinsics.e(callout.getHeader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, callout.getHeader_text());
        }
        if (callout.getHeader_image() != null) {
            Image.ADAPTER.encodeWithTag(reverseProtoWriter, 1, callout.getHeader_image());
        }
    }
}
