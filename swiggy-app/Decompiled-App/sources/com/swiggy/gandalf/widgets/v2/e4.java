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
public final class e4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Position.POSITION_INVALID position_invalid = Position.POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        Media mediaDecode = null;
        TextContainer textContainerDecode = null;
        ContainerStyle containerStyleDecode = null;
        Media mediaDecode2 = null;
        TooltipV2 tooltipV2Decode = null;
        boolean zBooleanValue = false;
        Position positionDecode = position_invalid;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContentBlockV2(textInfoDecode2, textInfoDecode, mediaDecode, textContainerDecode, containerStyleDecode, positionDecode, mediaDecode2, zBooleanValue, tooltipV2Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    mediaDecode = Media.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    textContainerDecode = TextContainer.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    try {
                        positionDecode = Position.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 7:
                    mediaDecode2 = Media.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    tooltipV2Decode = TooltipV2.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContentBlockV2 contentBlockV2 = (ContentBlockV2) obj;
        if (contentBlockV2.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, contentBlockV2.getText());
        }
        if (contentBlockV2.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, contentBlockV2.getSubtext());
        }
        if (contentBlockV2.getIcon() != null) {
            Media.ADAPTER.encodeWithTag(protoWriter, 3, contentBlockV2.getIcon());
        }
        if (contentBlockV2.getText_container() != null) {
            TextContainer.ADAPTER.encodeWithTag(protoWriter, 4, contentBlockV2.getText_container());
        }
        if (contentBlockV2.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, contentBlockV2.getContainer_style());
        }
        if (!Intrinsics.e(contentBlockV2.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 6, contentBlockV2.getPosition());
        }
        if (contentBlockV2.getSubtext_icon() != null) {
            Media.ADAPTER.encodeWithTag(protoWriter, 7, contentBlockV2.getSubtext_icon());
        }
        if (contentBlockV2.getText_icon_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(contentBlockV2.getText_icon_separator()));
        }
        if (contentBlockV2.getTooltip() != null) {
            TooltipV2.ADAPTER.encodeWithTag(protoWriter, 9, contentBlockV2.getTooltip());
        }
        protoWriter.writeBytes(contentBlockV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContentBlockV2 contentBlockV2 = (ContentBlockV2) obj;
        int iE = contentBlockV2.unknownFields().e();
        if (contentBlockV2.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, contentBlockV2.getText());
        }
        if (contentBlockV2.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, contentBlockV2.getSubtext());
        }
        if (contentBlockV2.getIcon() != null) {
            iE += Media.ADAPTER.encodedSizeWithTag(3, contentBlockV2.getIcon());
        }
        if (contentBlockV2.getText_container() != null) {
            iE += TextContainer.ADAPTER.encodedSizeWithTag(4, contentBlockV2.getText_container());
        }
        if (contentBlockV2.getContainer_style() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(5, contentBlockV2.getContainer_style());
        }
        if (!Intrinsics.e(contentBlockV2.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            iE += Position.ADAPTER.encodedSizeWithTag(6, contentBlockV2.getPosition());
        }
        if (contentBlockV2.getSubtext_icon() != null) {
            iE += Media.ADAPTER.encodedSizeWithTag(7, contentBlockV2.getSubtext_icon());
        }
        if (contentBlockV2.getText_icon_separator()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(contentBlockV2.getText_icon_separator()));
        }
        return contentBlockV2.getTooltip() != null ? TooltipV2.ADAPTER.encodedSizeWithTag(9, contentBlockV2.getTooltip()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ContentBlockV2 contentBlockV2 = (ContentBlockV2) obj;
        TextInfo text = contentBlockV2.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = contentBlockV2.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        Media icon = contentBlockV2.getIcon();
        Media mediaRedact = icon != null ? Media.ADAPTER.redact(icon) : null;
        TextContainer text_container = contentBlockV2.getText_container();
        TextContainer textContainerRedact = text_container != null ? TextContainer.ADAPTER.redact(text_container) : null;
        ContainerStyle container_style = contentBlockV2.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        Media subtext_icon = contentBlockV2.getSubtext_icon();
        Media mediaRedact2 = subtext_icon != null ? Media.ADAPTER.redact(subtext_icon) : null;
        TooltipV2 tooltip = contentBlockV2.getTooltip();
        return ContentBlockV2.a(contentBlockV2, textInfoRedact, textInfoRedact2, mediaRedact, textContainerRedact, containerStyleRedact, mediaRedact2, tooltip != null ? TooltipV2.ADAPTER.redact(tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContentBlockV2 contentBlockV2 = (ContentBlockV2) obj;
        reverseProtoWriter.writeBytes(contentBlockV2.unknownFields());
        if (contentBlockV2.getTooltip() != null) {
            TooltipV2.ADAPTER.encodeWithTag(reverseProtoWriter, 9, contentBlockV2.getTooltip());
        }
        if (contentBlockV2.getText_icon_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(contentBlockV2.getText_icon_separator()));
        }
        if (contentBlockV2.getSubtext_icon() != null) {
            Media.ADAPTER.encodeWithTag(reverseProtoWriter, 7, contentBlockV2.getSubtext_icon());
        }
        if (!Intrinsics.e(contentBlockV2.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 6, contentBlockV2.getPosition());
        }
        if (contentBlockV2.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, contentBlockV2.getContainer_style());
        }
        if (contentBlockV2.getText_container() != null) {
            TextContainer.ADAPTER.encodeWithTag(reverseProtoWriter, 4, contentBlockV2.getText_container());
        }
        if (contentBlockV2.getIcon() != null) {
            Media.ADAPTER.encodeWithTag(reverseProtoWriter, 3, contentBlockV2.getIcon());
        }
        if (contentBlockV2.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, contentBlockV2.getSubtext());
        }
        if (contentBlockV2.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, contentBlockV2.getText());
        }
    }
}
