package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CreativeInfo(strDecode, creativeTypeDecode, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CreativeInfo creativeInfo = (CreativeInfo) obj;
        if (!Intrinsics.e(creativeInfo.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, creativeInfo.getCreative_id());
        }
        if (!Intrinsics.e(creativeInfo.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 2, creativeInfo.getCreative_type());
        }
        if (creativeInfo.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, creativeInfo.getStyle());
        }
        protoWriter.writeBytes(creativeInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CreativeInfo creativeInfo = (CreativeInfo) obj;
        int iE = creativeInfo.unknownFields().e();
        if (!Intrinsics.e(creativeInfo.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, creativeInfo.getCreative_id());
        }
        if (!Intrinsics.e(creativeInfo.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(2, creativeInfo.getCreative_type());
        }
        return creativeInfo.getStyle() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, creativeInfo.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CreativeInfo creativeInfo = (CreativeInfo) obj;
        ImageInfoLayoutCard.ItemStyle style = creativeInfo.getStyle();
        return CreativeInfo.a(creativeInfo, style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CreativeInfo creativeInfo = (CreativeInfo) obj;
        reverseProtoWriter.writeBytes(creativeInfo.unknownFields());
        if (creativeInfo.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, creativeInfo.getStyle());
        }
        if (!Intrinsics.e(creativeInfo.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, creativeInfo.getCreative_type());
        }
        if (Intrinsics.e(creativeInfo.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, creativeInfo.getCreative_id());
    }
}
