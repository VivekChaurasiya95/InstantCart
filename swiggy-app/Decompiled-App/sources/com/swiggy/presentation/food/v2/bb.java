package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.CreativeType;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        PageType pageTypeDecode = PageType.PAGE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            PageType pageType = pageTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ShimmerCommsWidget.ShimmerComm(strDecode, creativeTypeDecode, strDecode2, pageType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 2) {
                    try {
                        creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 3) {
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag != 4) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    try {
                        pageTypeDecode = PageType.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ShimmerCommsWidget.ShimmerComm shimmerComm = (ShimmerCommsWidget.ShimmerComm) obj;
        if (!Intrinsics.e(shimmerComm.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, shimmerComm.getUrl());
        }
        if (!Intrinsics.e(shimmerComm.getUrl_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 2, shimmerComm.getUrl_type());
        }
        if (!Intrinsics.e(shimmerComm.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, shimmerComm.getDescription());
        }
        if (!Intrinsics.e(shimmerComm.getPage_type(), PageType.PAGE_TYPE_INVALID.INSTANCE)) {
            PageType.ADAPTER.encodeWithTag(protoWriter, 4, shimmerComm.getPage_type());
        }
        protoWriter.writeBytes(shimmerComm.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ShimmerCommsWidget.ShimmerComm shimmerComm = (ShimmerCommsWidget.ShimmerComm) obj;
        int iE = shimmerComm.unknownFields().e();
        if (!Intrinsics.e(shimmerComm.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, shimmerComm.getUrl());
        }
        if (!Intrinsics.e(shimmerComm.getUrl_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(2, shimmerComm.getUrl_type());
        }
        if (!Intrinsics.e(shimmerComm.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, shimmerComm.getDescription());
        }
        return !Intrinsics.e(shimmerComm.getPage_type(), PageType.PAGE_TYPE_INVALID.INSTANCE) ? PageType.ADAPTER.encodedSizeWithTag(4, shimmerComm.getPage_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ShimmerCommsWidget.ShimmerComm.a((ShimmerCommsWidget.ShimmerComm) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ShimmerCommsWidget.ShimmerComm shimmerComm = (ShimmerCommsWidget.ShimmerComm) obj;
        reverseProtoWriter.writeBytes(shimmerComm.unknownFields());
        if (!Intrinsics.e(shimmerComm.getPage_type(), PageType.PAGE_TYPE_INVALID.INSTANCE)) {
            PageType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, shimmerComm.getPage_type());
        }
        if (!Intrinsics.e(shimmerComm.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, shimmerComm.getDescription());
        }
        if (!Intrinsics.e(shimmerComm.getUrl_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, shimmerComm.getUrl_type());
        }
        if (Intrinsics.e(shimmerComm.getUrl(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, shimmerComm.getUrl());
    }
}
