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
public final class r1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BottomBar.Overlay.OverlayType overlayTypeDecode = BottomBar.Overlay.OverlayType.OVERLAY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            ImageInfoLayoutCard.ItemStyle itemStyle = itemStyleDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new BottomBar.Overlay(overlayTypeDecode, itemStyle, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    try {
                        overlayTypeDecode = BottomBar.Overlay.OverlayType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag != 2) {
                    if (iNextTag == 3) {
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    }
                }
            }
            itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BottomBar.Overlay overlay = (BottomBar.Overlay) obj;
        if (!Intrinsics.e(overlay.getOverlay_type(), BottomBar.Overlay.OverlayType.OVERLAY_TYPE_INVALID.INSTANCE)) {
            BottomBar.Overlay.OverlayType.ADAPTER.encodeWithTag(protoWriter, 1, overlay.getOverlay_type());
        }
        if (overlay.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, overlay.getStyle());
        }
        if (!Intrinsics.e(overlay.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, overlay.getBackground_color());
        }
        if (!Intrinsics.e(overlay.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, overlay.getText_color());
        }
        protoWriter.writeBytes(overlay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BottomBar.Overlay overlay = (BottomBar.Overlay) obj;
        int iE = overlay.unknownFields().e();
        if (!Intrinsics.e(overlay.getOverlay_type(), BottomBar.Overlay.OverlayType.OVERLAY_TYPE_INVALID.INSTANCE)) {
            iE += BottomBar.Overlay.OverlayType.ADAPTER.encodedSizeWithTag(1, overlay.getOverlay_type());
        }
        if (overlay.getStyle() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, overlay.getStyle());
        }
        if (!Intrinsics.e(overlay.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, overlay.getBackground_color());
        }
        return !Intrinsics.e(overlay.getText_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, overlay.getText_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BottomBar.Overlay overlay = (BottomBar.Overlay) obj;
        ImageInfoLayoutCard.ItemStyle style = overlay.getStyle();
        return BottomBar.Overlay.a(overlay, style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BottomBar.Overlay overlay = (BottomBar.Overlay) obj;
        reverseProtoWriter.writeBytes(overlay.unknownFields());
        if (!Intrinsics.e(overlay.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, overlay.getText_color());
        }
        if (!Intrinsics.e(overlay.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, overlay.getBackground_color());
        }
        if (overlay.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, overlay.getStyle());
        }
        if (Intrinsics.e(overlay.getOverlay_type(), BottomBar.Overlay.OverlayType.OVERLAY_TYPE_INVALID.INSTANCE)) {
            return;
        }
        BottomBar.Overlay.OverlayType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, overlay.getOverlay_type());
    }
}
