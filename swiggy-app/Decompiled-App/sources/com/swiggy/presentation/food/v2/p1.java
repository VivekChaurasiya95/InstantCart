package com.swiggy.presentation.food.v2;

import com.squareup.wire.AnyMessage;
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
public final class p1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        AnyMessage anyMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CreatorContent.ContentCreative(creativeTypeDecode, anyMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CreatorContent.ContentCreative contentCreative = (CreatorContent.ContentCreative) obj;
        if (!Intrinsics.e(contentCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 1, contentCreative.getCreative_type());
        }
        if (contentCreative.getCard_info() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 2, contentCreative.getCard_info());
        }
        protoWriter.writeBytes(contentCreative.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CreatorContent.ContentCreative contentCreative = (CreatorContent.ContentCreative) obj;
        int iE = contentCreative.unknownFields().e();
        if (!Intrinsics.e(contentCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(1, contentCreative.getCreative_type());
        }
        return contentCreative.getCard_info() != null ? AnyMessage.ADAPTER.encodedSizeWithTag(2, contentCreative.getCard_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CreatorContent.ContentCreative contentCreative = (CreatorContent.ContentCreative) obj;
        AnyMessage card_info = contentCreative.getCard_info();
        return CreatorContent.ContentCreative.a(contentCreative, card_info != null ? AnyMessage.ADAPTER.redact(card_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CreatorContent.ContentCreative contentCreative = (CreatorContent.ContentCreative) obj;
        reverseProtoWriter.writeBytes(contentCreative.unknownFields());
        if (contentCreative.getCard_info() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 2, contentCreative.getCard_info());
        }
        if (Intrinsics.e(contentCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, contentCreative.getCreative_type());
    }
}
