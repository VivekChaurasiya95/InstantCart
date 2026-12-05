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
public final class rc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ElevationLevel.ELEVATION_LEVEL_INVALID elevation_level_invalid = ElevationLevel.ELEVATION_LEVEL_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Layout.CornerRadius cornerRadiusDecode = null;
        Layout.SeparatorConfig separatorConfigDecode = null;
        GradientStyle gradientStyleDecode = null;
        String strDecode = "";
        ElevationLevel elevationLevelDecode = elevation_level_invalid;
        Padding paddingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.ContainerStyle(paddingDecode, cornerRadiusDecode, strDecode, separatorConfigDecode, gradientStyleDecode, elevationLevelDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    separatorConfigDecode = Layout.SeparatorConfig.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    gradientStyleDecode = GradientStyle.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    try {
                        elevationLevelDecode = ElevationLevel.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.ContainerStyle containerStyle = (Layout.ContainerStyle) obj;
        if (containerStyle.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, containerStyle.getContainer_padding());
        }
        if (containerStyle.getContainer_corner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 2, containerStyle.getContainer_corner_radius());
        }
        if (!Intrinsics.e(containerStyle.getContainer_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, containerStyle.getContainer_color());
        }
        if (containerStyle.getContainer_separator_config() != null) {
            Layout.SeparatorConfig.ADAPTER.encodeWithTag(protoWriter, 4, containerStyle.getContainer_separator_config());
        }
        if (containerStyle.getContainer_background_gradient() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 5, containerStyle.getContainer_background_gradient());
        }
        if (!Intrinsics.e(containerStyle.getElevation(), ElevationLevel.ELEVATION_LEVEL_INVALID.INSTANCE)) {
            ElevationLevel.ADAPTER.encodeWithTag(protoWriter, 6, containerStyle.getElevation());
        }
        protoWriter.writeBytes(containerStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.ContainerStyle containerStyle = (Layout.ContainerStyle) obj;
        int iE = containerStyle.unknownFields().e();
        if (containerStyle.getContainer_padding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(1, containerStyle.getContainer_padding());
        }
        if (containerStyle.getContainer_corner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(2, containerStyle.getContainer_corner_radius());
        }
        if (!Intrinsics.e(containerStyle.getContainer_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, containerStyle.getContainer_color());
        }
        if (containerStyle.getContainer_separator_config() != null) {
            iE += Layout.SeparatorConfig.ADAPTER.encodedSizeWithTag(4, containerStyle.getContainer_separator_config());
        }
        if (containerStyle.getContainer_background_gradient() != null) {
            iE += GradientStyle.ADAPTER.encodedSizeWithTag(5, containerStyle.getContainer_background_gradient());
        }
        return !Intrinsics.e(containerStyle.getElevation(), ElevationLevel.ELEVATION_LEVEL_INVALID.INSTANCE) ? ElevationLevel.ADAPTER.encodedSizeWithTag(6, containerStyle.getElevation()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Layout.ContainerStyle containerStyle = (Layout.ContainerStyle) obj;
        Padding container_padding = containerStyle.getContainer_padding();
        Padding paddingRedact = container_padding != null ? Padding.ADAPTER.redact(container_padding) : null;
        Layout.CornerRadius container_corner_radius = containerStyle.getContainer_corner_radius();
        Layout.CornerRadius cornerRadiusRedact = container_corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(container_corner_radius) : null;
        Layout.SeparatorConfig container_separator_config = containerStyle.getContainer_separator_config();
        Layout.SeparatorConfig separatorConfigRedact = container_separator_config != null ? Layout.SeparatorConfig.ADAPTER.redact(container_separator_config) : null;
        GradientStyle container_background_gradient = containerStyle.getContainer_background_gradient();
        return Layout.ContainerStyle.a(containerStyle, paddingRedact, cornerRadiusRedact, separatorConfigRedact, container_background_gradient != null ? GradientStyle.ADAPTER.redact(container_background_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.ContainerStyle containerStyle = (Layout.ContainerStyle) obj;
        reverseProtoWriter.writeBytes(containerStyle.unknownFields());
        if (!Intrinsics.e(containerStyle.getElevation(), ElevationLevel.ELEVATION_LEVEL_INVALID.INSTANCE)) {
            ElevationLevel.ADAPTER.encodeWithTag(reverseProtoWriter, 6, containerStyle.getElevation());
        }
        if (containerStyle.getContainer_background_gradient() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, containerStyle.getContainer_background_gradient());
        }
        if (containerStyle.getContainer_separator_config() != null) {
            Layout.SeparatorConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, containerStyle.getContainer_separator_config());
        }
        if (!Intrinsics.e(containerStyle.getContainer_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, containerStyle.getContainer_color());
        }
        if (containerStyle.getContainer_corner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 2, containerStyle.getContainer_corner_radius());
        }
        if (containerStyle.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, containerStyle.getContainer_padding());
        }
    }
}
