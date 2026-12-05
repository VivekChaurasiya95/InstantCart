package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Position;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Position.POSITION_INVALID position_invalid = Position.POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        Media mediaDecode = null;
        TextContainer textContainerDecode = null;
        ContainerStyle containerStyleDecode = null;
        Media mediaDecode2 = null;
        boolean zBooleanValue = false;
        Position positionDecode = position_invalid;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContentBlock(textInfoDecode2, textInfoDecode, mediaDecode, textContainerDecode, containerStyleDecode, positionDecode, mediaDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContentBlock contentBlock = (ContentBlock) obj;
        if (contentBlock.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, contentBlock.getText());
        }
        if (contentBlock.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, contentBlock.getSubtext());
        }
        if (contentBlock.getIcon() != null) {
            Media.ADAPTER.encodeWithTag(protoWriter, 3, contentBlock.getIcon());
        }
        if (contentBlock.getText_container() != null) {
            TextContainer.ADAPTER.encodeWithTag(protoWriter, 4, contentBlock.getText_container());
        }
        if (contentBlock.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, contentBlock.getContainer_style());
        }
        if (!Intrinsics.e(contentBlock.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 6, contentBlock.getPosition());
        }
        if (contentBlock.getSubtext_icon() != null) {
            Media.ADAPTER.encodeWithTag(protoWriter, 7, contentBlock.getSubtext_icon());
        }
        if (contentBlock.getText_icon_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(contentBlock.getText_icon_separator()));
        }
        protoWriter.writeBytes(contentBlock.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContentBlock contentBlock = (ContentBlock) obj;
        int iE = contentBlock.unknownFields().e();
        if (contentBlock.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, contentBlock.getText());
        }
        if (contentBlock.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, contentBlock.getSubtext());
        }
        if (contentBlock.getIcon() != null) {
            iE += Media.ADAPTER.encodedSizeWithTag(3, contentBlock.getIcon());
        }
        if (contentBlock.getText_container() != null) {
            iE += TextContainer.ADAPTER.encodedSizeWithTag(4, contentBlock.getText_container());
        }
        if (contentBlock.getContainer_style() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(5, contentBlock.getContainer_style());
        }
        if (!Intrinsics.e(contentBlock.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            iE += Position.ADAPTER.encodedSizeWithTag(6, contentBlock.getPosition());
        }
        if (contentBlock.getSubtext_icon() != null) {
            iE += Media.ADAPTER.encodedSizeWithTag(7, contentBlock.getSubtext_icon());
        }
        return contentBlock.getText_icon_separator() ? ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(contentBlock.getText_icon_separator())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ContentBlock contentBlock = (ContentBlock) obj;
        TextInfo text = contentBlock.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = contentBlock.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        Media icon = contentBlock.getIcon();
        Media mediaRedact = icon != null ? Media.ADAPTER.redact(icon) : null;
        TextContainer text_container = contentBlock.getText_container();
        TextContainer textContainerRedact = text_container != null ? TextContainer.ADAPTER.redact(text_container) : null;
        ContainerStyle container_style = contentBlock.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        Media subtext_icon = contentBlock.getSubtext_icon();
        return ContentBlock.a(contentBlock, textInfoRedact, textInfoRedact2, mediaRedact, textContainerRedact, containerStyleRedact, subtext_icon != null ? Media.ADAPTER.redact(subtext_icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContentBlock contentBlock = (ContentBlock) obj;
        reverseProtoWriter.writeBytes(contentBlock.unknownFields());
        if (contentBlock.getText_icon_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(contentBlock.getText_icon_separator()));
        }
        if (contentBlock.getSubtext_icon() != null) {
            Media.ADAPTER.encodeWithTag(reverseProtoWriter, 7, contentBlock.getSubtext_icon());
        }
        if (!Intrinsics.e(contentBlock.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 6, contentBlock.getPosition());
        }
        if (contentBlock.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, contentBlock.getContainer_style());
        }
        if (contentBlock.getText_container() != null) {
            TextContainer.ADAPTER.encodeWithTag(reverseProtoWriter, 4, contentBlock.getText_container());
        }
        if (contentBlock.getIcon() != null) {
            Media.ADAPTER.encodeWithTag(reverseProtoWriter, 3, contentBlock.getIcon());
        }
        if (contentBlock.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, contentBlock.getSubtext());
        }
        if (contentBlock.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, contentBlock.getText());
        }
    }
}
