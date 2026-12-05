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
public final class dm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CropType.CROP_TYPE_INVALID crop_type_invalid = CropType.CROP_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode = null;
        StaggeredMediaLayoutCard.Overlay overlayDecode = null;
        CornerRadius cornerRadiusDecode = null;
        BorderStyle borderStyleDecode = null;
        long jLongValue = 0;
        long jLongValue2 = 0;
        String strDecode = "";
        boolean zBooleanValue = false;
        CropType cropTypeDecode = crop_type_invalid;
        ImageInfoLayoutCard.ImageCardInfo imageCardInfoDecode = null;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode2 = null;
        MediaInfoLayoutCard mediaInfoLayoutCardDecode = null;
        StaggeredMediaLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StaggeredMediaLayoutCard(imageCardInfoDecode, lotteCardInfoDecode2, mediaInfoLayoutCardDecode, itemStyleDecode, lotteCardInfoDecode, jLongValue, strDecode, jLongValue2, overlayDecode, cornerRadiusDecode, zBooleanValue, cropTypeDecode, borderStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    imageCardInfoDecode = ImageInfoLayoutCard.ImageCardInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    lotteCardInfoDecode2 = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    itemStyleDecode = StaggeredMediaLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    lotteCardInfoDecode = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    cropTypeDecode = cropTypeDecode;
                    imageCardInfoDecode = imageCardInfoDecode;
                    break;
                case 6:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    cropTypeDecode = cropTypeDecode;
                    imageCardInfoDecode = imageCardInfoDecode;
                    break;
                case 8:
                    overlayDecode = StaggeredMediaLayoutCard.Overlay.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 11:
                    try {
                        cropTypeDecode = CropType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        imageCardInfoDecode = imageCardInfoDecode;
                        cropTypeDecode = cropTypeDecode;
                    }
                    break;
                case 12:
                    borderStyleDecode = BorderStyle.ADAPTER.decode(protoReader);
                    break;
                case 13:
                    mediaInfoLayoutCardDecode = MediaInfoLayoutCard.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    imageCardInfoDecode = imageCardInfoDecode;
                    cropTypeDecode = cropTypeDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StaggeredMediaLayoutCard staggeredMediaLayoutCard = (StaggeredMediaLayoutCard) obj;
        if (staggeredMediaLayoutCard.getStyle() != null) {
            StaggeredMediaLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, staggeredMediaLayoutCard.getStyle());
        }
        if (staggeredMediaLayoutCard.getExpiry_lottie() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 4, staggeredMediaLayoutCard.getExpiry_lottie());
        }
        if (staggeredMediaLayoutCard.getAuto_transition_trigger_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(staggeredMediaLayoutCard.getAuto_transition_trigger_in_seconds()));
        }
        if (!Intrinsics.e(staggeredMediaLayoutCard.getAuto_transition_toast_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, staggeredMediaLayoutCard.getAuto_transition_toast_message());
        }
        if (staggeredMediaLayoutCard.getExpiry_lottie_duration_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(staggeredMediaLayoutCard.getExpiry_lottie_duration_in_seconds()));
        }
        if (staggeredMediaLayoutCard.getOverlay() != null) {
            StaggeredMediaLayoutCard.Overlay.ADAPTER.encodeWithTag(protoWriter, 8, staggeredMediaLayoutCard.getOverlay());
        }
        if (staggeredMediaLayoutCard.getMedia_item_corner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 9, staggeredMediaLayoutCard.getMedia_item_corner_radius());
        }
        if (staggeredMediaLayoutCard.getIs_haptic_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(staggeredMediaLayoutCard.getIs_haptic_enabled()));
        }
        if (!Intrinsics.e(staggeredMediaLayoutCard.getCrop_style(), CropType.CROP_TYPE_INVALID.INSTANCE)) {
            CropType.ADAPTER.encodeWithTag(protoWriter, 11, staggeredMediaLayoutCard.getCrop_style());
        }
        if (staggeredMediaLayoutCard.getSelection_border_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(protoWriter, 12, staggeredMediaLayoutCard.getSelection_border_style());
        }
        ImageInfoLayoutCard.ImageCardInfo.ADAPTER.encodeWithTag(protoWriter, 1, staggeredMediaLayoutCard.getImage_card_info());
        LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 2, staggeredMediaLayoutCard.getLottie_card_info());
        MediaInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 13, staggeredMediaLayoutCard.getMedia_info_layout_card());
        protoWriter.writeBytes(staggeredMediaLayoutCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StaggeredMediaLayoutCard staggeredMediaLayoutCard = (StaggeredMediaLayoutCard) obj;
        int iEncodedSizeWithTag = ImageInfoLayoutCard.ImageCardInfo.ADAPTER.encodedSizeWithTag(1, staggeredMediaLayoutCard.getImage_card_info()) + staggeredMediaLayoutCard.unknownFields().e();
        ProtoAdapter<LotteInfoLayoutCard.LotteCardInfo> protoAdapter = LotteInfoLayoutCard.LotteCardInfo.ADAPTER;
        int iEncodedSizeWithTag2 = MediaInfoLayoutCard.ADAPTER.encodedSizeWithTag(13, staggeredMediaLayoutCard.getMedia_info_layout_card()) + protoAdapter.encodedSizeWithTag(2, staggeredMediaLayoutCard.getLottie_card_info()) + iEncodedSizeWithTag;
        if (staggeredMediaLayoutCard.getStyle() != null) {
            iEncodedSizeWithTag2 += StaggeredMediaLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, staggeredMediaLayoutCard.getStyle());
        }
        if (staggeredMediaLayoutCard.getExpiry_lottie() != null) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(4, staggeredMediaLayoutCard.getExpiry_lottie());
        }
        if (staggeredMediaLayoutCard.getAuto_transition_trigger_in_seconds() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(staggeredMediaLayoutCard.getAuto_transition_trigger_in_seconds()));
        }
        if (!Intrinsics.e(staggeredMediaLayoutCard.getAuto_transition_toast_message(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(6, staggeredMediaLayoutCard.getAuto_transition_toast_message());
        }
        if (staggeredMediaLayoutCard.getExpiry_lottie_duration_in_seconds() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(staggeredMediaLayoutCard.getExpiry_lottie_duration_in_seconds()));
        }
        if (staggeredMediaLayoutCard.getOverlay() != null) {
            iEncodedSizeWithTag2 += StaggeredMediaLayoutCard.Overlay.ADAPTER.encodedSizeWithTag(8, staggeredMediaLayoutCard.getOverlay());
        }
        if (staggeredMediaLayoutCard.getMedia_item_corner_radius() != null) {
            iEncodedSizeWithTag2 += CornerRadius.ADAPTER.encodedSizeWithTag(9, staggeredMediaLayoutCard.getMedia_item_corner_radius());
        }
        if (staggeredMediaLayoutCard.getIs_haptic_enabled()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(staggeredMediaLayoutCard.getIs_haptic_enabled()));
        }
        if (!Intrinsics.e(staggeredMediaLayoutCard.getCrop_style(), CropType.CROP_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += CropType.ADAPTER.encodedSizeWithTag(11, staggeredMediaLayoutCard.getCrop_style());
        }
        return staggeredMediaLayoutCard.getSelection_border_style() != null ? BorderStyle.ADAPTER.encodedSizeWithTag(12, staggeredMediaLayoutCard.getSelection_border_style()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StaggeredMediaLayoutCard staggeredMediaLayoutCard = (StaggeredMediaLayoutCard) obj;
        ImageInfoLayoutCard.ImageCardInfo image_card_info = staggeredMediaLayoutCard.getImage_card_info();
        ImageInfoLayoutCard.ImageCardInfo imageCardInfoRedact = image_card_info != null ? ImageInfoLayoutCard.ImageCardInfo.ADAPTER.redact(image_card_info) : null;
        LotteInfoLayoutCard.LotteCardInfo lottie_card_info = staggeredMediaLayoutCard.getLottie_card_info();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoRedact = lottie_card_info != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(lottie_card_info) : null;
        MediaInfoLayoutCard media_info_layout_card = staggeredMediaLayoutCard.getMedia_info_layout_card();
        MediaInfoLayoutCard mediaInfoLayoutCardRedact = media_info_layout_card != null ? MediaInfoLayoutCard.ADAPTER.redact(media_info_layout_card) : null;
        StaggeredMediaLayoutCard.ItemStyle style = staggeredMediaLayoutCard.getStyle();
        StaggeredMediaLayoutCard.ItemStyle itemStyleRedact = style != null ? StaggeredMediaLayoutCard.ItemStyle.ADAPTER.redact(style) : null;
        LotteInfoLayoutCard.LotteCardInfo expiry_lottie = staggeredMediaLayoutCard.getExpiry_lottie();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoRedact2 = expiry_lottie != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(expiry_lottie) : null;
        StaggeredMediaLayoutCard.Overlay overlay = staggeredMediaLayoutCard.getOverlay();
        StaggeredMediaLayoutCard.Overlay overlayRedact = overlay != null ? StaggeredMediaLayoutCard.Overlay.ADAPTER.redact(overlay) : null;
        CornerRadius media_item_corner_radius = staggeredMediaLayoutCard.getMedia_item_corner_radius();
        CornerRadius cornerRadiusRedact = media_item_corner_radius != null ? CornerRadius.ADAPTER.redact(media_item_corner_radius) : null;
        BorderStyle selection_border_style = staggeredMediaLayoutCard.getSelection_border_style();
        return StaggeredMediaLayoutCard.a(staggeredMediaLayoutCard, imageCardInfoRedact, lotteCardInfoRedact, mediaInfoLayoutCardRedact, itemStyleRedact, lotteCardInfoRedact2, overlayRedact, cornerRadiusRedact, selection_border_style != null ? BorderStyle.ADAPTER.redact(selection_border_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StaggeredMediaLayoutCard staggeredMediaLayoutCard = (StaggeredMediaLayoutCard) obj;
        reverseProtoWriter.writeBytes(staggeredMediaLayoutCard.unknownFields());
        MediaInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 13, staggeredMediaLayoutCard.getMedia_info_layout_card());
        ProtoAdapter<LotteInfoLayoutCard.LotteCardInfo> protoAdapter = LotteInfoLayoutCard.LotteCardInfo.ADAPTER;
        protoAdapter.encodeWithTag(reverseProtoWriter, 2, staggeredMediaLayoutCard.getLottie_card_info());
        ImageInfoLayoutCard.ImageCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, staggeredMediaLayoutCard.getImage_card_info());
        if (staggeredMediaLayoutCard.getSelection_border_style() != null) {
            BorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 12, staggeredMediaLayoutCard.getSelection_border_style());
        }
        if (!Intrinsics.e(staggeredMediaLayoutCard.getCrop_style(), CropType.CROP_TYPE_INVALID.INSTANCE)) {
            CropType.ADAPTER.encodeWithTag(reverseProtoWriter, 11, staggeredMediaLayoutCard.getCrop_style());
        }
        if (staggeredMediaLayoutCard.getIs_haptic_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(staggeredMediaLayoutCard.getIs_haptic_enabled()));
        }
        if (staggeredMediaLayoutCard.getMedia_item_corner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 9, staggeredMediaLayoutCard.getMedia_item_corner_radius());
        }
        if (staggeredMediaLayoutCard.getOverlay() != null) {
            StaggeredMediaLayoutCard.Overlay.ADAPTER.encodeWithTag(reverseProtoWriter, 8, staggeredMediaLayoutCard.getOverlay());
        }
        if (staggeredMediaLayoutCard.getExpiry_lottie_duration_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 7, Long.valueOf(staggeredMediaLayoutCard.getExpiry_lottie_duration_in_seconds()));
        }
        if (!Intrinsics.e(staggeredMediaLayoutCard.getAuto_transition_toast_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, staggeredMediaLayoutCard.getAuto_transition_toast_message());
        }
        if (staggeredMediaLayoutCard.getAuto_transition_trigger_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 5, Long.valueOf(staggeredMediaLayoutCard.getAuto_transition_trigger_in_seconds()));
        }
        if (staggeredMediaLayoutCard.getExpiry_lottie() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, staggeredMediaLayoutCard.getExpiry_lottie());
        }
        if (staggeredMediaLayoutCard.getStyle() != null) {
            StaggeredMediaLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, staggeredMediaLayoutCard.getStyle());
        }
    }
}
