package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AdsUIDisplayTypeEnum adsUIDisplayTypeEnumDecode = AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        AdsDifferentiatedMediaDetails adsDifferentiatedMediaDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AdsUI(adsUIDisplayTypeEnumDecode, adsDifferentiatedMediaDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    adsUIDisplayTypeEnumDecode = AdsUIDisplayTypeEnum.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                adsDifferentiatedMediaDetailsDecode = AdsDifferentiatedMediaDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AdsUI adsUI = (AdsUI) obj;
        if (!Intrinsics.e(adsUI.getDisplay_type(), AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE)) {
            AdsUIDisplayTypeEnum.ADAPTER.encodeWithTag(protoWriter, 1, adsUI.getDisplay_type());
        }
        if (adsUI.getDifferentiated_ui_media_details() != null) {
            AdsDifferentiatedMediaDetails.ADAPTER.encodeWithTag(protoWriter, 2, adsUI.getDifferentiated_ui_media_details());
        }
        protoWriter.writeBytes(adsUI.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AdsUI adsUI = (AdsUI) obj;
        int iE = adsUI.unknownFields().e();
        if (!Intrinsics.e(adsUI.getDisplay_type(), AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE)) {
            iE += AdsUIDisplayTypeEnum.ADAPTER.encodedSizeWithTag(1, adsUI.getDisplay_type());
        }
        return adsUI.getDifferentiated_ui_media_details() != null ? AdsDifferentiatedMediaDetails.ADAPTER.encodedSizeWithTag(2, adsUI.getDifferentiated_ui_media_details()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AdsUI adsUI = (AdsUI) obj;
        AdsDifferentiatedMediaDetails differentiated_ui_media_details = adsUI.getDifferentiated_ui_media_details();
        return AdsUI.a(adsUI, differentiated_ui_media_details != null ? AdsDifferentiatedMediaDetails.ADAPTER.redact(differentiated_ui_media_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AdsUI adsUI = (AdsUI) obj;
        reverseProtoWriter.writeBytes(adsUI.unknownFields());
        if (adsUI.getDifferentiated_ui_media_details() != null) {
            AdsDifferentiatedMediaDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, adsUI.getDifferentiated_ui_media_details());
        }
        if (Intrinsics.e(adsUI.getDisplay_type(), AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE)) {
            return;
        }
        AdsUIDisplayTypeEnum.ADAPTER.encodeWithTag(reverseProtoWriter, 1, adsUI.getDisplay_type());
    }
}
