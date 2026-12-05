package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ImageDisplayStatus imageDisplayStatusDecode = ImageDisplayStatus.IMAGE_DISPLAY_STATUS_INVALID.INSTANCE;
        ImageValidationStatus imageValidationStatusDecode = ImageValidationStatus.IMAGE_VALIDATION_STATUS_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        long jLongValue = 0;
        String strDecode = "";
        while (true) {
            ImageValidationStatus imageValidationStatus = imageValidationStatusDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ImageMeta(imageDisplayStatusDecode, imageValidationStatus, strDecode, iIntValue, iIntValue2, jLongValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        try {
                            imageDisplayStatusDecode = ImageDisplayStatus.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 2:
                        try {
                            imageValidationStatusDecode = ImageValidationStatus.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    case 3:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                        break;
                    case 5:
                        iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                        break;
                    case 6:
                        jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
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
        ImageMeta imageMeta = (ImageMeta) obj;
        if (!Intrinsics.e(imageMeta.getDisplay_status(), ImageDisplayStatus.IMAGE_DISPLAY_STATUS_INVALID.INSTANCE)) {
            ImageDisplayStatus.ADAPTER.encodeWithTag(protoWriter, 1, imageMeta.getDisplay_status());
        }
        if (!Intrinsics.e(imageMeta.getValidation_status(), ImageValidationStatus.IMAGE_VALIDATION_STATUS_INVALID.INSTANCE)) {
            ImageValidationStatus.ADAPTER.encodeWithTag(protoWriter, 2, imageMeta.getValidation_status());
        }
        if (!Intrinsics.e(imageMeta.getRejection_reason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, imageMeta.getRejection_reason());
        }
        if (imageMeta.getLikes_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(imageMeta.getLikes_count()));
        }
        if (imageMeta.getDislikes_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(imageMeta.getDislikes_count()));
        }
        if (imageMeta.getUploaded_at_secs() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(imageMeta.getUploaded_at_secs()));
        }
        protoWriter.writeBytes(imageMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageMeta imageMeta = (ImageMeta) obj;
        int iE = imageMeta.unknownFields().e();
        if (!Intrinsics.e(imageMeta.getDisplay_status(), ImageDisplayStatus.IMAGE_DISPLAY_STATUS_INVALID.INSTANCE)) {
            iE += ImageDisplayStatus.ADAPTER.encodedSizeWithTag(1, imageMeta.getDisplay_status());
        }
        if (!Intrinsics.e(imageMeta.getValidation_status(), ImageValidationStatus.IMAGE_VALIDATION_STATUS_INVALID.INSTANCE)) {
            iE += ImageValidationStatus.ADAPTER.encodedSizeWithTag(2, imageMeta.getValidation_status());
        }
        if (!Intrinsics.e(imageMeta.getRejection_reason(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, imageMeta.getRejection_reason());
        }
        if (imageMeta.getLikes_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(imageMeta.getLikes_count()));
        }
        if (imageMeta.getDislikes_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(imageMeta.getDislikes_count()));
        }
        return imageMeta.getUploaded_at_secs() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(imageMeta.getUploaded_at_secs())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ImageMeta.a((ImageMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageMeta imageMeta = (ImageMeta) obj;
        reverseProtoWriter.writeBytes(imageMeta.unknownFields());
        if (imageMeta.getUploaded_at_secs() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 6, Long.valueOf(imageMeta.getUploaded_at_secs()));
        }
        if (imageMeta.getDislikes_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(imageMeta.getDislikes_count()));
        }
        if (imageMeta.getLikes_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(imageMeta.getLikes_count()));
        }
        if (!Intrinsics.e(imageMeta.getRejection_reason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, imageMeta.getRejection_reason());
        }
        if (!Intrinsics.e(imageMeta.getValidation_status(), ImageValidationStatus.IMAGE_VALIDATION_STATUS_INVALID.INSTANCE)) {
            ImageValidationStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 2, imageMeta.getValidation_status());
        }
        if (Intrinsics.e(imageMeta.getDisplay_status(), ImageDisplayStatus.IMAGE_DISPLAY_STATUS_INVALID.INSTANCE)) {
            return;
        }
        ImageDisplayStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 1, imageMeta.getDisplay_status());
    }
}
