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
public final class ne extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002f. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        VegClassifier vegClassifier;
        Media.BytesVideoSource bytesVideoSource;
        String str;
        Position positionDecode = Position.POSITION_INVALID.INSTANCE;
        VegClassifier.VEG_CLASSIFIER_INVALID veg_classifier_invalid = VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        Media.BytesVideoSource.BYTES_VIDEO_SOURCE_INVALID bytes_video_source_invalid = Media.BytesVideoSource.BYTES_VIDEO_SOURCE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        Media mediaDecode = null;
        Cta ctaDecode = null;
        VideoCardInfo videoCardInfoDecode = null;
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        Layout.CornerRadius cornerRadiusDecode = null;
        Padding paddingDecode = null;
        Media.BytesVideoSource bytesVideoSourceDecode = bytes_video_source_invalid;
        String strDecode8 = strDecode7;
        VegClassifier vegClassifierDecode = veg_classifier_invalid;
        while (true) {
            Position position = positionDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Media(strDecode8, strDecode, strDecode2, strDecode3, mediaDecode, strDecode4, strDecode5, position, ctaDecode, strDecode6, videoCardInfoDecode, strDecode7, vegClassifierDecode, dimensionDecode, dimensionDecode2, bytesVideoSourceDecode, cornerRadiusDecode, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 5:
                    mediaDecode = Media.ADAPTER.decode(protoReader);
                    positionDecode = position;
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 8:
                    vegClassifier = vegClassifierDecode;
                    bytesVideoSource = bytesVideoSourceDecode;
                    str = strDecode8;
                    try {
                        positionDecode = Position.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        positionDecode = position;
                    }
                    vegClassifierDecode = vegClassifier;
                    strDecode8 = str;
                    bytesVideoSourceDecode = bytesVideoSource;
                    break;
                case 9:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    positionDecode = position;
                    break;
                case 10:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 11:
                    videoCardInfoDecode = VideoCardInfo.ADAPTER.decode(protoReader);
                    positionDecode = position;
                    break;
                case 12:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    positionDecode = position;
                    break;
                case 13:
                    vegClassifier = vegClassifierDecode;
                    bytesVideoSource = bytesVideoSourceDecode;
                    str = strDecode8;
                    try {
                        vegClassifierDecode = VegClassifier.ADAPTER.decode(protoReader);
                        strDecode8 = str;
                        bytesVideoSourceDecode = bytesVideoSource;
                        positionDecode = position;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        positionDecode = position;
                        vegClassifierDecode = vegClassifier;
                        strDecode8 = str;
                        bytesVideoSourceDecode = bytesVideoSource;
                    }
                    break;
                case 14:
                    dimensionDecode = Dimension.ADAPTER.decode(protoReader);
                    positionDecode = position;
                    break;
                case 15:
                    dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
                    positionDecode = position;
                    break;
                case 16:
                    try {
                        bytesVideoSourceDecode = Media.BytesVideoSource.ADAPTER.decode(protoReader);
                        positionDecode = position;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        vegClassifier = vegClassifierDecode;
                        bytesVideoSource = bytesVideoSourceDecode;
                        str = strDecode8;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        positionDecode = position;
                        vegClassifierDecode = vegClassifier;
                        strDecode8 = str;
                        bytesVideoSourceDecode = bytesVideoSource;
                    }
                    break;
                case 17:
                    cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
                    positionDecode = position;
                    break;
                case 18:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    positionDecode = position;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    vegClassifier = vegClassifierDecode;
                    bytesVideoSource = bytesVideoSourceDecode;
                    str = strDecode8;
                    positionDecode = position;
                    vegClassifierDecode = vegClassifier;
                    strDecode8 = str;
                    bytesVideoSourceDecode = bytesVideoSource;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Media media = (Media) obj;
        if (!Intrinsics.e(media.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, media.getType());
        }
        if (!Intrinsics.e(media.getTag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, media.getTag());
        }
        if (!Intrinsics.e(media.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, media.getId());
        }
        if (!Intrinsics.e(media.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, media.getDescription());
        }
        if (media.getPlaceholder() != null) {
            Media.ADAPTER.encodeWithTag(protoWriter, 5, media.getPlaceholder());
        }
        if (!Intrinsics.e(media.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, media.getName());
        }
        if (!Intrinsics.e(media.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, media.getUrl());
        }
        if (!Intrinsics.e(media.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 8, media.getPosition());
        }
        if (media.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 9, media.getCta());
        }
        if (!Intrinsics.e(media.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, media.getTitle());
        }
        if (media.getVideo_card_info() != null) {
            VideoCardInfo.ADAPTER.encodeWithTag(protoWriter, 11, media.getVideo_card_info());
        }
        if (!Intrinsics.e(media.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, media.getTitle_color());
        }
        if (!Intrinsics.e(media.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(protoWriter, 13, media.getVeg_classifier());
        }
        if (media.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 14, media.getWidth());
        }
        if (media.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 15, media.getHeight());
        }
        if (!Intrinsics.e(media.getVideo_source(), Media.BytesVideoSource.BYTES_VIDEO_SOURCE_INVALID.INSTANCE)) {
            Media.BytesVideoSource.ADAPTER.encodeWithTag(protoWriter, 16, media.getVideo_source());
        }
        if (media.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 17, media.getCorner_radius());
        }
        if (media.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 18, media.getPadding());
        }
        protoWriter.writeBytes(media.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Media media = (Media) obj;
        int iE = media.unknownFields().e();
        if (!Intrinsics.e(media.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, media.getType());
        }
        if (!Intrinsics.e(media.getTag(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, media.getTag());
        }
        if (!Intrinsics.e(media.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, media.getId());
        }
        if (!Intrinsics.e(media.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, media.getDescription());
        }
        if (media.getPlaceholder() != null) {
            iE += Media.ADAPTER.encodedSizeWithTag(5, media.getPlaceholder());
        }
        if (!Intrinsics.e(media.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, media.getName());
        }
        if (!Intrinsics.e(media.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, media.getUrl());
        }
        if (!Intrinsics.e(media.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            iE += Position.ADAPTER.encodedSizeWithTag(8, media.getPosition());
        }
        if (media.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(9, media.getCta());
        }
        if (!Intrinsics.e(media.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, media.getTitle());
        }
        if (media.getVideo_card_info() != null) {
            iE += VideoCardInfo.ADAPTER.encodedSizeWithTag(11, media.getVideo_card_info());
        }
        if (!Intrinsics.e(media.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, media.getTitle_color());
        }
        if (!Intrinsics.e(media.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            iE += VegClassifier.ADAPTER.encodedSizeWithTag(13, media.getVeg_classifier());
        }
        if (media.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(14, media.getWidth());
        }
        if (media.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(15, media.getHeight());
        }
        if (!Intrinsics.e(media.getVideo_source(), Media.BytesVideoSource.BYTES_VIDEO_SOURCE_INVALID.INSTANCE)) {
            iE += Media.BytesVideoSource.ADAPTER.encodedSizeWithTag(16, media.getVideo_source());
        }
        if (media.getCorner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(17, media.getCorner_radius());
        }
        return media.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(18, media.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Media media = (Media) obj;
        Media placeholder = media.getPlaceholder();
        Media mediaRedact = placeholder != null ? Media.ADAPTER.redact(placeholder) : null;
        Cta cta = media.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        VideoCardInfo video_card_info = media.getVideo_card_info();
        VideoCardInfo videoCardInfoRedact = video_card_info != null ? VideoCardInfo.ADAPTER.redact(video_card_info) : null;
        Dimension width = media.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = media.getHeight();
        Dimension dimensionRedact2 = height != null ? Dimension.ADAPTER.redact(height) : null;
        Layout.CornerRadius corner_radius = media.getCorner_radius();
        Layout.CornerRadius cornerRadiusRedact = corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null;
        Padding padding = media.getPadding();
        return Media.a(media, mediaRedact, ctaRedact, videoCardInfoRedact, dimensionRedact, dimensionRedact2, cornerRadiusRedact, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Media media = (Media) obj;
        reverseProtoWriter.writeBytes(media.unknownFields());
        if (media.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 18, media.getPadding());
        }
        if (media.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 17, media.getCorner_radius());
        }
        if (!Intrinsics.e(media.getVideo_source(), Media.BytesVideoSource.BYTES_VIDEO_SOURCE_INVALID.INSTANCE)) {
            Media.BytesVideoSource.ADAPTER.encodeWithTag(reverseProtoWriter, 16, media.getVideo_source());
        }
        if (media.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 15, media.getHeight());
        }
        if (media.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 14, media.getWidth());
        }
        if (!Intrinsics.e(media.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(reverseProtoWriter, 13, media.getVeg_classifier());
        }
        if (!Intrinsics.e(media.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, media.getTitle_color());
        }
        if (media.getVideo_card_info() != null) {
            VideoCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, media.getVideo_card_info());
        }
        if (!Intrinsics.e(media.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, media.getTitle());
        }
        if (media.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 9, media.getCta());
        }
        if (!Intrinsics.e(media.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 8, media.getPosition());
        }
        if (!Intrinsics.e(media.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, media.getUrl());
        }
        if (!Intrinsics.e(media.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, media.getName());
        }
        if (media.getPlaceholder() != null) {
            Media.ADAPTER.encodeWithTag(reverseProtoWriter, 5, media.getPlaceholder());
        }
        if (!Intrinsics.e(media.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, media.getDescription());
        }
        if (!Intrinsics.e(media.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, media.getId());
        }
        if (!Intrinsics.e(media.getTag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, media.getTag());
        }
        if (Intrinsics.e(media.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, media.getType());
    }
}
