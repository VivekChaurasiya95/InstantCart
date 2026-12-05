package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PositionedWidgetBadgeList.LayoutStyleType layoutStyleTypeDecode = PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PositionedWidgetBadgeList.LayoutStyle(layoutStyleTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    layoutStyleTypeDecode = PositionedWidgetBadgeList.LayoutStyleType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PositionedWidgetBadgeList.LayoutStyle layoutStyle = (PositionedWidgetBadgeList.LayoutStyle) obj;
        if (!Intrinsics.e(layoutStyle.getType(), PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID.INSTANCE)) {
            PositionedWidgetBadgeList.LayoutStyleType.ADAPTER.encodeWithTag(protoWriter, 1, layoutStyle.getType());
        }
        protoWriter.writeBytes(layoutStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PositionedWidgetBadgeList.LayoutStyle layoutStyle = (PositionedWidgetBadgeList.LayoutStyle) obj;
        int iE = layoutStyle.unknownFields().e();
        return !Intrinsics.e(layoutStyle.getType(), PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID.INSTANCE) ? PositionedWidgetBadgeList.LayoutStyleType.ADAPTER.encodedSizeWithTag(1, layoutStyle.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PositionedWidgetBadgeList.LayoutStyle.a((PositionedWidgetBadgeList.LayoutStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PositionedWidgetBadgeList.LayoutStyle layoutStyle = (PositionedWidgetBadgeList.LayoutStyle) obj;
        reverseProtoWriter.writeBytes(layoutStyle.unknownFields());
        if (Intrinsics.e(layoutStyle.getType(), PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        PositionedWidgetBadgeList.LayoutStyleType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, layoutStyle.getType());
    }
}
