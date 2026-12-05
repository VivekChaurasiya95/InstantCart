package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        Image.LinkType linkTypeDecode = Image.LinkType.LINK_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Image(linkTypeDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    linkTypeDecode = Image.LinkType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Image image = (Image) obj;
        protoWriter.getClass();
        image.getClass();
        if (!Intrinsics.e(image.getLink_type(), Image.LinkType.LINK_TYPE_INVALID.INSTANCE)) {
            Image.LinkType.ADAPTER.encodeWithTag(protoWriter, 1, image.getLink_type());
        }
        if (!Intrinsics.e(image.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, image.getLink());
        }
        protoWriter.writeBytes(image.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Image image = (Image) obj;
        image.getClass();
        int iE = image.unknownFields().e();
        if (!Intrinsics.e(image.getLink_type(), Image.LinkType.LINK_TYPE_INVALID.INSTANCE)) {
            iE += Image.LinkType.ADAPTER.encodedSizeWithTag(1, image.getLink_type());
        }
        return !Intrinsics.e(image.getLink(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, image.getLink()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Image image = (Image) obj;
        image.getClass();
        return Image.a(image, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Image image = (Image) obj;
        reverseProtoWriter.getClass();
        image.getClass();
        reverseProtoWriter.writeBytes(image.unknownFields());
        if (!Intrinsics.e(image.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, image.getLink());
        }
        if (Intrinsics.e(image.getLink_type(), Image.LinkType.LINK_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Image.LinkType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, image.getLink_type());
    }
}
