package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class lf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        AnyMessage anyMessageDecode = null;
        String strDecode = "";
        MultiTypeCreativeInfoWithStyle.RenderableInfo renderableInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiTypeCreativeInfoWithStyle.MultiTypeCreative(renderableInfoDecode, creativeTypeDecode, strDecode, anyMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                renderableInfoDecode = MultiTypeCreativeInfoWithStyle.RenderableInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle.MultiTypeCreative multiTypeCreative = (MultiTypeCreativeInfoWithStyle.MultiTypeCreative) obj;
        if (multiTypeCreative.getRenderable_info() != null) {
            MultiTypeCreativeInfoWithStyle.RenderableInfo.ADAPTER.encodeWithTag(protoWriter, 1, multiTypeCreative.getRenderable_info());
        }
        if (!Intrinsics.e(multiTypeCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 2, multiTypeCreative.getCreative_type());
        }
        if (!Intrinsics.e(multiTypeCreative.getTab_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, multiTypeCreative.getTab_id());
        }
        if (multiTypeCreative.getCard_info() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 4, multiTypeCreative.getCard_info());
        }
        protoWriter.writeBytes(multiTypeCreative.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiTypeCreativeInfoWithStyle.MultiTypeCreative multiTypeCreative = (MultiTypeCreativeInfoWithStyle.MultiTypeCreative) obj;
        int iE = multiTypeCreative.unknownFields().e();
        if (multiTypeCreative.getRenderable_info() != null) {
            iE += MultiTypeCreativeInfoWithStyle.RenderableInfo.ADAPTER.encodedSizeWithTag(1, multiTypeCreative.getRenderable_info());
        }
        if (!Intrinsics.e(multiTypeCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(2, multiTypeCreative.getCreative_type());
        }
        if (!Intrinsics.e(multiTypeCreative.getTab_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, multiTypeCreative.getTab_id());
        }
        return multiTypeCreative.getCard_info() != null ? AnyMessage.ADAPTER.encodedSizeWithTag(4, multiTypeCreative.getCard_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiTypeCreativeInfoWithStyle.MultiTypeCreative multiTypeCreative = (MultiTypeCreativeInfoWithStyle.MultiTypeCreative) obj;
        MultiTypeCreativeInfoWithStyle.RenderableInfo renderable_info = multiTypeCreative.getRenderable_info();
        MultiTypeCreativeInfoWithStyle.RenderableInfo renderableInfoRedact = renderable_info != null ? MultiTypeCreativeInfoWithStyle.RenderableInfo.ADAPTER.redact(renderable_info) : null;
        AnyMessage card_info = multiTypeCreative.getCard_info();
        return MultiTypeCreativeInfoWithStyle.MultiTypeCreative.a(multiTypeCreative, renderableInfoRedact, card_info != null ? AnyMessage.ADAPTER.redact(card_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle.MultiTypeCreative multiTypeCreative = (MultiTypeCreativeInfoWithStyle.MultiTypeCreative) obj;
        reverseProtoWriter.writeBytes(multiTypeCreative.unknownFields());
        if (multiTypeCreative.getCard_info() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 4, multiTypeCreative.getCard_info());
        }
        if (!Intrinsics.e(multiTypeCreative.getTab_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, multiTypeCreative.getTab_id());
        }
        if (!Intrinsics.e(multiTypeCreative.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, multiTypeCreative.getCreative_type());
        }
        if (multiTypeCreative.getRenderable_info() != null) {
            MultiTypeCreativeInfoWithStyle.RenderableInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, multiTypeCreative.getRenderable_info());
        }
    }
}
