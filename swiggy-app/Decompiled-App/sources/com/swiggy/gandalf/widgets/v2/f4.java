package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        TextInfo textInfoDecode3 = null;
        Layout.ContainerStyle containerStyleDecode = null;
        Layout.WidgetBorderStyle widgetBorderStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContentBox(textInfoDecode, textInfoDecode2, textInfoDecode3, containerStyleDecode, widgetBorderStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                textInfoDecode3 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                containerStyleDecode = Layout.ContainerStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                widgetBorderStyleDecode = Layout.WidgetBorderStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContentBox contentBox = (ContentBox) obj;
        if (contentBox.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, contentBox.getText());
        }
        if (contentBox.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, contentBox.getSubtext());
        }
        if (contentBox.getTertiary_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, contentBox.getTertiary_text());
        }
        if (contentBox.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 4, contentBox.getContainer_style());
        }
        if (contentBox.getBorder_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(protoWriter, 5, contentBox.getBorder_style());
        }
        protoWriter.writeBytes(contentBox.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContentBox contentBox = (ContentBox) obj;
        int iE = contentBox.unknownFields().e();
        if (contentBox.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, contentBox.getText());
        }
        if (contentBox.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, contentBox.getSubtext());
        }
        if (contentBox.getTertiary_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, contentBox.getTertiary_text());
        }
        if (contentBox.getContainer_style() != null) {
            iE += Layout.ContainerStyle.ADAPTER.encodedSizeWithTag(4, contentBox.getContainer_style());
        }
        return contentBox.getBorder_style() != null ? Layout.WidgetBorderStyle.ADAPTER.encodedSizeWithTag(5, contentBox.getBorder_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ContentBox contentBox = (ContentBox) obj;
        TextInfo text = contentBox.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = contentBox.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        TextInfo tertiary_text = contentBox.getTertiary_text();
        TextInfo textInfoRedact3 = tertiary_text != null ? TextInfo.ADAPTER.redact(tertiary_text) : null;
        Layout.ContainerStyle container_style = contentBox.getContainer_style();
        Layout.ContainerStyle containerStyleRedact = container_style != null ? Layout.ContainerStyle.ADAPTER.redact(container_style) : null;
        Layout.WidgetBorderStyle border_style = contentBox.getBorder_style();
        return new ContentBox(textInfoRedact, textInfoRedact2, textInfoRedact3, containerStyleRedact, border_style != null ? Layout.WidgetBorderStyle.ADAPTER.redact(border_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContentBox contentBox = (ContentBox) obj;
        reverseProtoWriter.writeBytes(contentBox.unknownFields());
        if (contentBox.getBorder_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, contentBox.getBorder_style());
        }
        if (contentBox.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, contentBox.getContainer_style());
        }
        if (contentBox.getTertiary_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, contentBox.getTertiary_text());
        }
        if (contentBox.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, contentBox.getSubtext());
        }
        if (contentBox.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, contentBox.getText());
        }
    }
}
