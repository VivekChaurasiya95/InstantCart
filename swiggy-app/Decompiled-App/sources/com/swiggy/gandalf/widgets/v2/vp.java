package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TooltipV2.TooltipFrequency tooltipFrequencyDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TooltipV2(textInfoDecode, textInfoDecode2, strDecode, strDecode2, tooltipFrequencyDecode, analyticsDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    tooltipFrequencyDecode = TooltipV2.TooltipFrequency.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TooltipV2 tooltipV2 = (TooltipV2) obj;
        if (tooltipV2.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, tooltipV2.getTitle());
        }
        if (tooltipV2.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, tooltipV2.getDescription());
        }
        if (!Intrinsics.e(tooltipV2.getIcon_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tooltipV2.getIcon_image());
        }
        if (!Intrinsics.e(tooltipV2.getClose_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tooltipV2.getClose_icon());
        }
        if (tooltipV2.getFrequency() != null) {
            TooltipV2.TooltipFrequency.ADAPTER.encodeWithTag(protoWriter, 5, tooltipV2.getFrequency());
        }
        if (tooltipV2.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, tooltipV2.getAnalytics());
        }
        if (!Intrinsics.e(tooltipV2.getHeader_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, tooltipV2.getHeader_image());
        }
        protoWriter.writeBytes(tooltipV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TooltipV2 tooltipV2 = (TooltipV2) obj;
        int iE = tooltipV2.unknownFields().e();
        if (tooltipV2.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, tooltipV2.getTitle());
        }
        if (tooltipV2.getDescription() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, tooltipV2.getDescription());
        }
        if (!Intrinsics.e(tooltipV2.getIcon_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tooltipV2.getIcon_image());
        }
        if (!Intrinsics.e(tooltipV2.getClose_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, tooltipV2.getClose_icon());
        }
        if (tooltipV2.getFrequency() != null) {
            iE += TooltipV2.TooltipFrequency.ADAPTER.encodedSizeWithTag(5, tooltipV2.getFrequency());
        }
        if (tooltipV2.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, tooltipV2.getAnalytics());
        }
        return !Intrinsics.e(tooltipV2.getHeader_image(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, tooltipV2.getHeader_image()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TooltipV2 tooltipV2 = (TooltipV2) obj;
        TextInfo title = tooltipV2.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo description = tooltipV2.getDescription();
        TextInfo textInfoRedact2 = description != null ? TextInfo.ADAPTER.redact(description) : null;
        TooltipV2.TooltipFrequency frequency = tooltipV2.getFrequency();
        TooltipV2.TooltipFrequency tooltipFrequencyRedact = frequency != null ? TooltipV2.TooltipFrequency.ADAPTER.redact(frequency) : null;
        Analytics analytics = tooltipV2.getAnalytics();
        return TooltipV2.a(tooltipV2, textInfoRedact, textInfoRedact2, tooltipFrequencyRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TooltipV2 tooltipV2 = (TooltipV2) obj;
        reverseProtoWriter.writeBytes(tooltipV2.unknownFields());
        if (!Intrinsics.e(tooltipV2.getHeader_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, tooltipV2.getHeader_image());
        }
        if (tooltipV2.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, tooltipV2.getAnalytics());
        }
        if (tooltipV2.getFrequency() != null) {
            TooltipV2.TooltipFrequency.ADAPTER.encodeWithTag(reverseProtoWriter, 5, tooltipV2.getFrequency());
        }
        if (!Intrinsics.e(tooltipV2.getClose_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tooltipV2.getClose_icon());
        }
        if (!Intrinsics.e(tooltipV2.getIcon_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tooltipV2.getIcon_image());
        }
        if (tooltipV2.getDescription() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, tooltipV2.getDescription());
        }
        if (tooltipV2.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, tooltipV2.getTitle());
        }
    }
}
