package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Layout.CornerRadius cornerRadiusDecode = null;
        Container.ContainerSize containerSizeDecode = null;
        FloatingProgressButton.StrokeConfig strokeConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LiteMedia.MediaStyle(cornerRadiusDecode, containerSizeDecode, strokeConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                containerSizeDecode = Container.ContainerSize.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strokeConfigDecode = FloatingProgressButton.StrokeConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LiteMedia.MediaStyle mediaStyle = (LiteMedia.MediaStyle) obj;
        if (mediaStyle.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 1, mediaStyle.getCorner_radius());
        }
        if (mediaStyle.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(protoWriter, 2, mediaStyle.getSize());
        }
        if (mediaStyle.getStroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(protoWriter, 3, mediaStyle.getStroke_config());
        }
        protoWriter.writeBytes(mediaStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LiteMedia.MediaStyle mediaStyle = (LiteMedia.MediaStyle) obj;
        int iE = mediaStyle.unknownFields().e();
        if (mediaStyle.getCorner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(1, mediaStyle.getCorner_radius());
        }
        if (mediaStyle.getSize() != null) {
            iE += Container.ContainerSize.ADAPTER.encodedSizeWithTag(2, mediaStyle.getSize());
        }
        return mediaStyle.getStroke_config() != null ? FloatingProgressButton.StrokeConfig.ADAPTER.encodedSizeWithTag(3, mediaStyle.getStroke_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LiteMedia.MediaStyle mediaStyle = (LiteMedia.MediaStyle) obj;
        Layout.CornerRadius corner_radius = mediaStyle.getCorner_radius();
        Layout.CornerRadius cornerRadiusRedact = corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null;
        Container.ContainerSize size = mediaStyle.getSize();
        Container.ContainerSize containerSizeRedact = size != null ? Container.ContainerSize.ADAPTER.redact(size) : null;
        FloatingProgressButton.StrokeConfig stroke_config = mediaStyle.getStroke_config();
        return new LiteMedia.MediaStyle(cornerRadiusRedact, containerSizeRedact, stroke_config != null ? FloatingProgressButton.StrokeConfig.ADAPTER.redact(stroke_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LiteMedia.MediaStyle mediaStyle = (LiteMedia.MediaStyle) obj;
        reverseProtoWriter.writeBytes(mediaStyle.unknownFields());
        if (mediaStyle.getStroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, mediaStyle.getStroke_config());
        }
        if (mediaStyle.getSize() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mediaStyle.getSize());
        }
        if (mediaStyle.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mediaStyle.getCorner_radius());
        }
    }
}
