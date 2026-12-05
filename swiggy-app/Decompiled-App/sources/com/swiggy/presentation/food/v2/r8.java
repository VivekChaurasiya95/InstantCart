package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.InlineSeparatorConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BadgePosition badgePositionDecode = BadgePosition.BADGE_POSITION_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        PositionedWidgetBadgeList.LayoutStyle layoutStyleDecode = null;
        InlineSeparatorConfig inlineSeparatorConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PositionedWidgetBadgeList(badgePositionDecode, arrayList, layoutStyleDecode, inlineSeparatorConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    badgePositionDecode = BadgePosition.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                arrayList.add(WidgetBadgeElement.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                layoutStyleDecode = PositionedWidgetBadgeList.LayoutStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                inlineSeparatorConfigDecode = InlineSeparatorConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PositionedWidgetBadgeList positionedWidgetBadgeList = (PositionedWidgetBadgeList) obj;
        if (!Intrinsics.e(positionedWidgetBadgeList.getPosition(), BadgePosition.BADGE_POSITION_INVALID.INSTANCE)) {
            BadgePosition.ADAPTER.encodeWithTag(protoWriter, 1, positionedWidgetBadgeList.getPosition());
        }
        WidgetBadgeElement.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, positionedWidgetBadgeList.getBadges());
        if (positionedWidgetBadgeList.getStyle() != null) {
            PositionedWidgetBadgeList.LayoutStyle.ADAPTER.encodeWithTag(protoWriter, 3, positionedWidgetBadgeList.getStyle());
        }
        if (positionedWidgetBadgeList.getInline_separator_config() != null) {
            InlineSeparatorConfig.ADAPTER.encodeWithTag(protoWriter, 4, positionedWidgetBadgeList.getInline_separator_config());
        }
        protoWriter.writeBytes(positionedWidgetBadgeList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PositionedWidgetBadgeList positionedWidgetBadgeList = (PositionedWidgetBadgeList) obj;
        int iE = positionedWidgetBadgeList.unknownFields().e();
        if (!Intrinsics.e(positionedWidgetBadgeList.getPosition(), BadgePosition.BADGE_POSITION_INVALID.INSTANCE)) {
            iE += BadgePosition.ADAPTER.encodedSizeWithTag(1, positionedWidgetBadgeList.getPosition());
        }
        int iEncodedSizeWithTag = WidgetBadgeElement.ADAPTER.asRepeated().encodedSizeWithTag(2, positionedWidgetBadgeList.getBadges()) + iE;
        if (positionedWidgetBadgeList.getStyle() != null) {
            iEncodedSizeWithTag += PositionedWidgetBadgeList.LayoutStyle.ADAPTER.encodedSizeWithTag(3, positionedWidgetBadgeList.getStyle());
        }
        return positionedWidgetBadgeList.getInline_separator_config() != null ? InlineSeparatorConfig.ADAPTER.encodedSizeWithTag(4, positionedWidgetBadgeList.getInline_separator_config()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PositionedWidgetBadgeList positionedWidgetBadgeList = (PositionedWidgetBadgeList) obj;
        List listM256redactElements = Internal.m256redactElements(positionedWidgetBadgeList.getBadges(), WidgetBadgeElement.ADAPTER);
        PositionedWidgetBadgeList.LayoutStyle style = positionedWidgetBadgeList.getStyle();
        PositionedWidgetBadgeList.LayoutStyle layoutStyleRedact = style != null ? PositionedWidgetBadgeList.LayoutStyle.ADAPTER.redact(style) : null;
        InlineSeparatorConfig inline_separator_config = positionedWidgetBadgeList.getInline_separator_config();
        return PositionedWidgetBadgeList.a(positionedWidgetBadgeList, listM256redactElements, layoutStyleRedact, inline_separator_config != null ? InlineSeparatorConfig.ADAPTER.redact(inline_separator_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PositionedWidgetBadgeList positionedWidgetBadgeList = (PositionedWidgetBadgeList) obj;
        reverseProtoWriter.writeBytes(positionedWidgetBadgeList.unknownFields());
        if (positionedWidgetBadgeList.getInline_separator_config() != null) {
            InlineSeparatorConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, positionedWidgetBadgeList.getInline_separator_config());
        }
        if (positionedWidgetBadgeList.getStyle() != null) {
            PositionedWidgetBadgeList.LayoutStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, positionedWidgetBadgeList.getStyle());
        }
        WidgetBadgeElement.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, positionedWidgetBadgeList.getBadges());
        if (Intrinsics.e(positionedWidgetBadgeList.getPosition(), BadgePosition.BADGE_POSITION_INVALID.INSTANCE)) {
            return;
        }
        BadgePosition.ADAPTER.encodeWithTag(reverseProtoWriter, 1, positionedWidgetBadgeList.getPosition());
    }
}
