package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Cta ctaDecode = null;
        Padding paddingDecode = null;
        CornerRadius cornerRadiusDecode = null;
        BorderStyle borderStyleDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExploreMoreCard(strDecode, strDecode3, itemStyleDecode, ctaDecode, strDecode2, paddingDecode, cornerRadiusDecode, borderStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ExploreMoreCard exploreMoreCard = (ExploreMoreCard) obj;
        if (!Intrinsics.e(exploreMoreCard.getPreview_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, exploreMoreCard.getPreview_image());
        }
        if (!Intrinsics.e(exploreMoreCard.getShadow_preview_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, exploreMoreCard.getShadow_preview_image());
        }
        if (exploreMoreCard.getImage_size() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, exploreMoreCard.getImage_size());
        }
        if (exploreMoreCard.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, exploreMoreCard.getAction());
        }
        if (!Intrinsics.e(exploreMoreCard.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, exploreMoreCard.getBg_colour());
        }
        if (exploreMoreCard.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 6, exploreMoreCard.getContainer_padding());
        }
        if (exploreMoreCard.getContainer_corner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 7, exploreMoreCard.getContainer_corner_radius());
        }
        if (exploreMoreCard.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 8, exploreMoreCard.getBorder_style());
        }
        protoWriter.writeBytes(exploreMoreCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExploreMoreCard exploreMoreCard = (ExploreMoreCard) obj;
        int iE = exploreMoreCard.unknownFields().e();
        if (!Intrinsics.e(exploreMoreCard.getPreview_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, exploreMoreCard.getPreview_image());
        }
        if (!Intrinsics.e(exploreMoreCard.getShadow_preview_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, exploreMoreCard.getShadow_preview_image());
        }
        if (exploreMoreCard.getImage_size() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, exploreMoreCard.getImage_size());
        }
        if (exploreMoreCard.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, exploreMoreCard.getAction());
        }
        if (!Intrinsics.e(exploreMoreCard.getBg_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, exploreMoreCard.getBg_colour());
        }
        if (exploreMoreCard.getContainer_padding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(6, exploreMoreCard.getContainer_padding());
        }
        if (exploreMoreCard.getContainer_corner_radius() != null) {
            iE += CornerRadius.ADAPTER.encodedSizeWithTag(7, exploreMoreCard.getContainer_corner_radius());
        }
        return exploreMoreCard.getBorder_style() != null ? BorderStyle.ADAPTER.encodedSizeWithTag(8, exploreMoreCard.getBorder_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ExploreMoreCard exploreMoreCard = (ExploreMoreCard) obj;
        ImageInfoLayoutCard.ItemStyle image_size = exploreMoreCard.getImage_size();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = image_size != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(image_size) : null;
        Cta action = exploreMoreCard.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        Padding container_padding = exploreMoreCard.getContainer_padding();
        Padding paddingRedact = container_padding != null ? Padding.ADAPTER.redact(container_padding) : null;
        CornerRadius container_corner_radius = exploreMoreCard.getContainer_corner_radius();
        CornerRadius cornerRadiusRedact = container_corner_radius != null ? CornerRadius.ADAPTER.redact(container_corner_radius) : null;
        BorderStyle border_style = exploreMoreCard.getBorder_style();
        return ExploreMoreCard.a(exploreMoreCard, itemStyleRedact, ctaRedact, paddingRedact, cornerRadiusRedact, border_style != null ? BorderStyle.ADAPTER.redact(border_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExploreMoreCard exploreMoreCard = (ExploreMoreCard) obj;
        reverseProtoWriter.writeBytes(exploreMoreCard.unknownFields());
        if (exploreMoreCard.getBorder_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, exploreMoreCard.getBorder_style());
        }
        if (exploreMoreCard.getContainer_corner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 7, exploreMoreCard.getContainer_corner_radius());
        }
        if (exploreMoreCard.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 6, exploreMoreCard.getContainer_padding());
        }
        if (!Intrinsics.e(exploreMoreCard.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, exploreMoreCard.getBg_colour());
        }
        if (exploreMoreCard.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, exploreMoreCard.getAction());
        }
        if (exploreMoreCard.getImage_size() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, exploreMoreCard.getImage_size());
        }
        if (!Intrinsics.e(exploreMoreCard.getShadow_preview_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, exploreMoreCard.getShadow_preview_image());
        }
        if (Intrinsics.e(exploreMoreCard.getPreview_image(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, exploreMoreCard.getPreview_image());
    }
}
