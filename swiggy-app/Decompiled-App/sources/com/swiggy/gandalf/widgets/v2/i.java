package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        AdditionalInfo.AdditionalInfoDetails.DisplayType displayTypeDecode = AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Layout.Theme themeDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AdditionalInfo.AdditionalInfoDetails(textInfoDecode, textInfoDecode2, arrayList, displayTypeDecode, themeDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(ExtendedContentBlock.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    try {
                        displayTypeDecode = AdditionalInfo.AdditionalInfoDetails.DisplayType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 5:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AdditionalInfo.AdditionalInfoDetails additionalInfoDetails = (AdditionalInfo.AdditionalInfoDetails) obj;
        if (additionalInfoDetails.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, additionalInfoDetails.getTitle());
        }
        if (additionalInfoDetails.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, additionalInfoDetails.getSubtitle());
        }
        ExtendedContentBlock.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, additionalInfoDetails.getContent_block_list());
        if (!Intrinsics.e(additionalInfoDetails.getDisplay_type(), AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            AdditionalInfo.AdditionalInfoDetails.DisplayType.ADAPTER.encodeWithTag(protoWriter, 4, additionalInfoDetails.getDisplay_type());
        }
        if (additionalInfoDetails.getTheme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 5, additionalInfoDetails.getTheme());
        }
        if (additionalInfoDetails.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, additionalInfoDetails.getAnalytics());
        }
        protoWriter.writeBytes(additionalInfoDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AdditionalInfo.AdditionalInfoDetails additionalInfoDetails = (AdditionalInfo.AdditionalInfoDetails) obj;
        int iE = additionalInfoDetails.unknownFields().e();
        if (additionalInfoDetails.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, additionalInfoDetails.getTitle());
        }
        if (additionalInfoDetails.getSubtitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, additionalInfoDetails.getSubtitle());
        }
        int iEncodedSizeWithTag = ExtendedContentBlock.ADAPTER.asRepeated().encodedSizeWithTag(3, additionalInfoDetails.getContent_block_list()) + iE;
        if (!Intrinsics.e(additionalInfoDetails.getDisplay_type(), AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += AdditionalInfo.AdditionalInfoDetails.DisplayType.ADAPTER.encodedSizeWithTag(4, additionalInfoDetails.getDisplay_type());
        }
        if (additionalInfoDetails.getTheme() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(5, additionalInfoDetails.getTheme());
        }
        return additionalInfoDetails.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, additionalInfoDetails.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AdditionalInfo.AdditionalInfoDetails additionalInfoDetails = (AdditionalInfo.AdditionalInfoDetails) obj;
        TextInfo title = additionalInfoDetails.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo subtitle = additionalInfoDetails.getSubtitle();
        TextInfo textInfoRedact2 = subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null;
        List listM256redactElements = Internal.m256redactElements(additionalInfoDetails.getContent_block_list(), ExtendedContentBlock.ADAPTER);
        Layout.Theme theme = additionalInfoDetails.getTheme();
        Layout.Theme themeRedact = theme != null ? Layout.Theme.ADAPTER.redact(theme) : null;
        Analytics analytics = additionalInfoDetails.getAnalytics();
        return AdditionalInfo.AdditionalInfoDetails.a(additionalInfoDetails, textInfoRedact, textInfoRedact2, listM256redactElements, themeRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AdditionalInfo.AdditionalInfoDetails additionalInfoDetails = (AdditionalInfo.AdditionalInfoDetails) obj;
        reverseProtoWriter.writeBytes(additionalInfoDetails.unknownFields());
        if (additionalInfoDetails.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, additionalInfoDetails.getAnalytics());
        }
        if (additionalInfoDetails.getTheme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 5, additionalInfoDetails.getTheme());
        }
        if (!Intrinsics.e(additionalInfoDetails.getDisplay_type(), AdditionalInfo.AdditionalInfoDetails.DisplayType.DISPLAY_TYPE_INVALID.INSTANCE)) {
            AdditionalInfo.AdditionalInfoDetails.DisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, additionalInfoDetails.getDisplay_type());
        }
        ExtendedContentBlock.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, additionalInfoDetails.getContent_block_list());
        if (additionalInfoDetails.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, additionalInfoDetails.getSubtitle());
        }
        if (additionalInfoDetails.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, additionalInfoDetails.getTitle());
        }
    }
}
