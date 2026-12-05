package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Analytics analyticsDecode = null;
        LeftToRightLinearGradient leftToRightLinearGradientDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OverviewCard(strDecode, strDecode4, analyticsDecode, strDecode2, leftToRightLinearGradientDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    leftToRightLinearGradientDecode = LeftToRightLinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 6:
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
        OverviewCard overviewCard = (OverviewCard) obj;
        if (!Intrinsics.e(overviewCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, overviewCard.getTitle());
        }
        if (!Intrinsics.e(overviewCard.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, overviewCard.getDescription());
        }
        if (overviewCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, overviewCard.getAnalytics());
        }
        if (!Intrinsics.e(overviewCard.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, overviewCard.getBackground_image());
        }
        if (overviewCard.getTitle_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(protoWriter, 5, overviewCard.getTitle_gradient());
        }
        if (!Intrinsics.e(overviewCard.getFooter_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, overviewCard.getFooter_title());
        }
        protoWriter.writeBytes(overviewCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OverviewCard overviewCard = (OverviewCard) obj;
        int iE = overviewCard.unknownFields().e();
        if (!Intrinsics.e(overviewCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, overviewCard.getTitle());
        }
        if (!Intrinsics.e(overviewCard.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, overviewCard.getDescription());
        }
        if (overviewCard.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(3, overviewCard.getAnalytics());
        }
        if (!Intrinsics.e(overviewCard.getBackground_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, overviewCard.getBackground_image());
        }
        if (overviewCard.getTitle_gradient() != null) {
            iE += LeftToRightLinearGradient.ADAPTER.encodedSizeWithTag(5, overviewCard.getTitle_gradient());
        }
        return !Intrinsics.e(overviewCard.getFooter_title(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, overviewCard.getFooter_title()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OverviewCard overviewCard = (OverviewCard) obj;
        Analytics analytics = overviewCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        LeftToRightLinearGradient title_gradient = overviewCard.getTitle_gradient();
        return OverviewCard.a(overviewCard, analyticsRedact, title_gradient != null ? LeftToRightLinearGradient.ADAPTER.redact(title_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OverviewCard overviewCard = (OverviewCard) obj;
        reverseProtoWriter.writeBytes(overviewCard.unknownFields());
        if (!Intrinsics.e(overviewCard.getFooter_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, overviewCard.getFooter_title());
        }
        if (overviewCard.getTitle_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 5, overviewCard.getTitle_gradient());
        }
        if (!Intrinsics.e(overviewCard.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, overviewCard.getBackground_image());
        }
        if (overviewCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, overviewCard.getAnalytics());
        }
        if (!Intrinsics.e(overviewCard.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, overviewCard.getDescription());
        }
        if (Intrinsics.e(overviewCard.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, overviewCard.getTitle());
    }
}
