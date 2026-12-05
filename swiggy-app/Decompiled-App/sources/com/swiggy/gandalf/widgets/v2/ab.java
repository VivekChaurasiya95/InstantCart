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
public final class ab extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ImageInfoLayoutCard.OverlayIcon.Position positionDecode = ImageInfoLayoutCard.OverlayIcon.Position.POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Margin marginDecode = null;
        BorderStyle borderStyleDecode = null;
        String strDecode = "";
        while (true) {
            ImageInfoLayoutCard.OverlayIcon.Position position = positionDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ImageInfoLayoutCard.OverlayIcon(position, strDecode, ctaDecode, itemStyleDecode, marginDecode, borderStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        try {
                            positionDecode = ImageInfoLayoutCard.OverlayIcon.Position.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 2:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        ctaDecode = Cta.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        marginDecode = Margin.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.OverlayIcon overlayIcon = (ImageInfoLayoutCard.OverlayIcon) obj;
        if (!Intrinsics.e(overlayIcon.getPosition(), ImageInfoLayoutCard.OverlayIcon.Position.POSITION_INVALID.INSTANCE)) {
            ImageInfoLayoutCard.OverlayIcon.Position.ADAPTER.encodeWithTag(protoWriter, 1, overlayIcon.getPosition());
        }
        if (!Intrinsics.e(overlayIcon.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, overlayIcon.getImage_id());
        }
        if (overlayIcon.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, overlayIcon.getAction());
        }
        if (overlayIcon.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 4, overlayIcon.getStyle());
        }
        if (overlayIcon.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(protoWriter, 5, overlayIcon.getMargin());
        }
        if (overlayIcon.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 6, overlayIcon.getBorder_style());
        }
        protoWriter.writeBytes(overlayIcon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageInfoLayoutCard.OverlayIcon overlayIcon = (ImageInfoLayoutCard.OverlayIcon) obj;
        int iE = overlayIcon.unknownFields().e();
        if (!Intrinsics.e(overlayIcon.getPosition(), ImageInfoLayoutCard.OverlayIcon.Position.POSITION_INVALID.INSTANCE)) {
            iE += ImageInfoLayoutCard.OverlayIcon.Position.ADAPTER.encodedSizeWithTag(1, overlayIcon.getPosition());
        }
        if (!Intrinsics.e(overlayIcon.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, overlayIcon.getImage_id());
        }
        if (overlayIcon.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, overlayIcon.getAction());
        }
        if (overlayIcon.getStyle() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(4, overlayIcon.getStyle());
        }
        if (overlayIcon.getMargin() != null) {
            iE += Margin.ADAPTER.encodedSizeWithTag(5, overlayIcon.getMargin());
        }
        return overlayIcon.getBorder_style() != null ? BorderStyle.ADAPTER.encodedSizeWithTag(6, overlayIcon.getBorder_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ImageInfoLayoutCard.OverlayIcon overlayIcon = (ImageInfoLayoutCard.OverlayIcon) obj;
        Cta action = overlayIcon.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        ImageInfoLayoutCard.ItemStyle style = overlayIcon.getStyle();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null;
        Margin margin = overlayIcon.getMargin();
        Margin marginRedact = margin != null ? Margin.ADAPTER.redact(margin) : null;
        BorderStyle border_style = overlayIcon.getBorder_style();
        return ImageInfoLayoutCard.OverlayIcon.a(overlayIcon, ctaRedact, itemStyleRedact, marginRedact, border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.OverlayIcon overlayIcon = (ImageInfoLayoutCard.OverlayIcon) obj;
        reverseProtoWriter.writeBytes(overlayIcon.unknownFields());
        if (overlayIcon.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, overlayIcon.getBorder_style());
        }
        if (overlayIcon.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(reverseProtoWriter, 5, overlayIcon.getMargin());
        }
        if (overlayIcon.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, overlayIcon.getStyle());
        }
        if (overlayIcon.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, overlayIcon.getAction());
        }
        if (!Intrinsics.e(overlayIcon.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, overlayIcon.getImage_id());
        }
        if (Intrinsics.e(overlayIcon.getPosition(), ImageInfoLayoutCard.OverlayIcon.Position.POSITION_INVALID.INSTANCE)) {
            return;
        }
        ImageInfoLayoutCard.OverlayIcon.Position.ADAPTER.encodeWithTag(reverseProtoWriter, 1, overlayIcon.getPosition());
    }
}
