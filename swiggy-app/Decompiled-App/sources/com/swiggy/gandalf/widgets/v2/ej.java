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
public final class ej extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ProgressiveBannerType progressiveBannerTypeDecode = ProgressiveBannerType.PROGRESSIVE_BANNER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        Layout.ContainerStyle containerStyleDecode = null;
        String strDecode = "";
        ProgressiveBannerInfoWidget.Banner bannerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ProgressiveBannerInfoWidget(bannerDecode, strDecode, progressiveBannerTypeDecode, paddingDecode, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                bannerDecode = ProgressiveBannerInfoWidget.Banner.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    progressiveBannerTypeDecode = ProgressiveBannerType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                containerStyleDecode = Layout.ContainerStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ProgressiveBannerInfoWidget progressiveBannerInfoWidget = (ProgressiveBannerInfoWidget) obj;
        if (progressiveBannerInfoWidget.getBanner() != null) {
            ProgressiveBannerInfoWidget.Banner.ADAPTER.encodeWithTag(protoWriter, 1, progressiveBannerInfoWidget.getBanner());
        }
        if (!Intrinsics.e(progressiveBannerInfoWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, progressiveBannerInfoWidget.getWidget_id());
        }
        if (!Intrinsics.e(progressiveBannerInfoWidget.getWidget_type(), ProgressiveBannerType.PROGRESSIVE_BANNER_TYPE_INVALID.INSTANCE)) {
            ProgressiveBannerType.ADAPTER.encodeWithTag(protoWriter, 3, progressiveBannerInfoWidget.getWidget_type());
        }
        if (progressiveBannerInfoWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 4, progressiveBannerInfoWidget.getWidget_padding());
        }
        if (progressiveBannerInfoWidget.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, progressiveBannerInfoWidget.getContainer_style());
        }
        protoWriter.writeBytes(progressiveBannerInfoWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ProgressiveBannerInfoWidget progressiveBannerInfoWidget = (ProgressiveBannerInfoWidget) obj;
        int iE = progressiveBannerInfoWidget.unknownFields().e();
        if (progressiveBannerInfoWidget.getBanner() != null) {
            iE += ProgressiveBannerInfoWidget.Banner.ADAPTER.encodedSizeWithTag(1, progressiveBannerInfoWidget.getBanner());
        }
        if (!Intrinsics.e(progressiveBannerInfoWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, progressiveBannerInfoWidget.getWidget_id());
        }
        if (!Intrinsics.e(progressiveBannerInfoWidget.getWidget_type(), ProgressiveBannerType.PROGRESSIVE_BANNER_TYPE_INVALID.INSTANCE)) {
            iE += ProgressiveBannerType.ADAPTER.encodedSizeWithTag(3, progressiveBannerInfoWidget.getWidget_type());
        }
        if (progressiveBannerInfoWidget.getWidget_padding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(4, progressiveBannerInfoWidget.getWidget_padding());
        }
        return progressiveBannerInfoWidget.getContainer_style() != null ? Layout.ContainerStyle.ADAPTER.encodedSizeWithTag(5, progressiveBannerInfoWidget.getContainer_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ProgressiveBannerInfoWidget progressiveBannerInfoWidget = (ProgressiveBannerInfoWidget) obj;
        ProgressiveBannerInfoWidget.Banner banner = progressiveBannerInfoWidget.getBanner();
        ProgressiveBannerInfoWidget.Banner bannerRedact = banner != null ? ProgressiveBannerInfoWidget.Banner.ADAPTER.redact(banner) : null;
        Padding widget_padding = progressiveBannerInfoWidget.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        Layout.ContainerStyle container_style = progressiveBannerInfoWidget.getContainer_style();
        return ProgressiveBannerInfoWidget.a(progressiveBannerInfoWidget, bannerRedact, paddingRedact, container_style != null ? Layout.ContainerStyle.ADAPTER.redact(container_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ProgressiveBannerInfoWidget progressiveBannerInfoWidget = (ProgressiveBannerInfoWidget) obj;
        reverseProtoWriter.writeBytes(progressiveBannerInfoWidget.unknownFields());
        if (progressiveBannerInfoWidget.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, progressiveBannerInfoWidget.getContainer_style());
        }
        if (progressiveBannerInfoWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 4, progressiveBannerInfoWidget.getWidget_padding());
        }
        if (!Intrinsics.e(progressiveBannerInfoWidget.getWidget_type(), ProgressiveBannerType.PROGRESSIVE_BANNER_TYPE_INVALID.INSTANCE)) {
            ProgressiveBannerType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, progressiveBannerInfoWidget.getWidget_type());
        }
        if (!Intrinsics.e(progressiveBannerInfoWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, progressiveBannerInfoWidget.getWidget_id());
        }
        if (progressiveBannerInfoWidget.getBanner() != null) {
            ProgressiveBannerInfoWidget.Banner.ADAPTER.encodeWithTag(reverseProtoWriter, 1, progressiveBannerInfoWidget.getBanner());
        }
    }
}
