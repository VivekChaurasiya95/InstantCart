package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class te extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        BorderStyle borderStyleDecode = null;
        CornerRadius cornerRadiusDecode = null;
        Layout.WidgetBorderStyle widgetBorderStyleDecode = null;
        GyroConfig gyroConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MediaInfoLayoutCard.ItemStyle(dimensionDecode, dimensionDecode2, borderStyleDecode, cornerRadiusDecode, widgetBorderStyleDecode, gyroConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    dimensionDecode = Dimension.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    widgetBorderStyleDecode = Layout.WidgetBorderStyle.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    gyroConfigDecode = GyroConfig.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MediaInfoLayoutCard.ItemStyle itemStyle = (MediaInfoLayoutCard.ItemStyle) obj;
        if (itemStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, itemStyle.getWidth());
        }
        if (itemStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, itemStyle.getHeight());
        }
        if (itemStyle.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 3, itemStyle.getBorder_style());
        }
        if (itemStyle.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 4, itemStyle.getCorner_radius());
        }
        if (itemStyle.getWidget_border_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(protoWriter, 5, itemStyle.getWidget_border_style());
        }
        if (itemStyle.getGyro_config() != null) {
            GyroConfig.ADAPTER.encodeWithTag(protoWriter, 6, itemStyle.getGyro_config());
        }
        protoWriter.writeBytes(itemStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaInfoLayoutCard.ItemStyle itemStyle = (MediaInfoLayoutCard.ItemStyle) obj;
        int iE = itemStyle.unknownFields().e();
        if (itemStyle.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, itemStyle.getWidth());
        }
        if (itemStyle.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(2, itemStyle.getHeight());
        }
        if (itemStyle.getBorder_style() != null) {
            iE += BorderStyle.ADAPTER.encodedSizeWithTag(3, itemStyle.getBorder_style());
        }
        if (itemStyle.getCorner_radius() != null) {
            iE += CornerRadius.ADAPTER.encodedSizeWithTag(4, itemStyle.getCorner_radius());
        }
        if (itemStyle.getWidget_border_style() != null) {
            iE += Layout.WidgetBorderStyle.ADAPTER.encodedSizeWithTag(5, itemStyle.getWidget_border_style());
        }
        return itemStyle.getGyro_config() != null ? GyroConfig.ADAPTER.encodedSizeWithTag(6, itemStyle.getGyro_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MediaInfoLayoutCard.ItemStyle itemStyle = (MediaInfoLayoutCard.ItemStyle) obj;
        Dimension width = itemStyle.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = itemStyle.getHeight();
        Dimension dimensionRedact2 = height != null ? Dimension.ADAPTER.redact(height) : null;
        BorderStyle border_style = itemStyle.getBorder_style();
        BorderStyle borderStyleRedact = border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null;
        CornerRadius corner_radius = itemStyle.getCorner_radius();
        CornerRadius cornerRadiusRedact = corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null;
        Layout.WidgetBorderStyle widget_border_style = itemStyle.getWidget_border_style();
        Layout.WidgetBorderStyle widgetBorderStyleRedact = widget_border_style != null ? Layout.WidgetBorderStyle.ADAPTER.redact(widget_border_style) : null;
        GyroConfig gyro_config = itemStyle.getGyro_config();
        return new MediaInfoLayoutCard.ItemStyle(dimensionRedact, dimensionRedact2, borderStyleRedact, cornerRadiusRedact, widgetBorderStyleRedact, gyro_config != null ? GyroConfig.ADAPTER.redact(gyro_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaInfoLayoutCard.ItemStyle itemStyle = (MediaInfoLayoutCard.ItemStyle) obj;
        reverseProtoWriter.writeBytes(itemStyle.unknownFields());
        if (itemStyle.getGyro_config() != null) {
            GyroConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 6, itemStyle.getGyro_config());
        }
        if (itemStyle.getWidget_border_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, itemStyle.getWidget_border_style());
        }
        if (itemStyle.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 4, itemStyle.getCorner_radius());
        }
        if (itemStyle.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemStyle.getBorder_style());
        }
        if (itemStyle.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemStyle.getHeight());
        }
        if (itemStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemStyle.getWidth());
        }
    }
}
