package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        ContainerStyle containerStyleDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        LotteInfoLayoutCard.LotteStyle lotteStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BottomStickyWidget(ctaDecode, strDecode, strDecode2, lotteStyleDecode, containerStyleDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    lotteStyleDecode = LotteInfoLayoutCard.LotteStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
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
        BottomStickyWidget bottomStickyWidget = (BottomStickyWidget) obj;
        if (bottomStickyWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, bottomStickyWidget.getAction());
        }
        if (!Intrinsics.e(bottomStickyWidget.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, bottomStickyWidget.getLottie_url());
        }
        if (!Intrinsics.e(bottomStickyWidget.getDisplay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, bottomStickyWidget.getDisplay_text());
        }
        if (bottomStickyWidget.getLottie_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 4, bottomStickyWidget.getLottie_style());
        }
        if (bottomStickyWidget.getStyle() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, bottomStickyWidget.getStyle());
        }
        if (bottomStickyWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, bottomStickyWidget.getAnalytics());
        }
        protoWriter.writeBytes(bottomStickyWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BottomStickyWidget bottomStickyWidget = (BottomStickyWidget) obj;
        int iE = bottomStickyWidget.unknownFields().e();
        if (bottomStickyWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, bottomStickyWidget.getAction());
        }
        if (!Intrinsics.e(bottomStickyWidget.getLottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, bottomStickyWidget.getLottie_url());
        }
        if (!Intrinsics.e(bottomStickyWidget.getDisplay_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, bottomStickyWidget.getDisplay_text());
        }
        if (bottomStickyWidget.getLottie_style() != null) {
            iE += LotteInfoLayoutCard.LotteStyle.ADAPTER.encodedSizeWithTag(4, bottomStickyWidget.getLottie_style());
        }
        if (bottomStickyWidget.getStyle() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(5, bottomStickyWidget.getStyle());
        }
        return bottomStickyWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, bottomStickyWidget.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BottomStickyWidget bottomStickyWidget = (BottomStickyWidget) obj;
        Cta action = bottomStickyWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        LotteInfoLayoutCard.LotteStyle lottie_style = bottomStickyWidget.getLottie_style();
        LotteInfoLayoutCard.LotteStyle lotteStyleRedact = lottie_style != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.redact(lottie_style) : null;
        ContainerStyle style = bottomStickyWidget.getStyle();
        ContainerStyle containerStyleRedact = style != null ? ContainerStyle.ADAPTER.redact(style) : null;
        Analytics analytics = bottomStickyWidget.getAnalytics();
        return BottomStickyWidget.a(bottomStickyWidget, ctaRedact, lotteStyleRedact, containerStyleRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BottomStickyWidget bottomStickyWidget = (BottomStickyWidget) obj;
        reverseProtoWriter.writeBytes(bottomStickyWidget.unknownFields());
        if (bottomStickyWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, bottomStickyWidget.getAnalytics());
        }
        if (bottomStickyWidget.getStyle() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, bottomStickyWidget.getStyle());
        }
        if (bottomStickyWidget.getLottie_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, bottomStickyWidget.getLottie_style());
        }
        if (!Intrinsics.e(bottomStickyWidget.getDisplay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, bottomStickyWidget.getDisplay_text());
        }
        if (!Intrinsics.e(bottomStickyWidget.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, bottomStickyWidget.getLottie_url());
        }
        if (bottomStickyWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, bottomStickyWidget.getAction());
        }
    }
}
