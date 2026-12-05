package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        Header.CollapseConfig collapseConfigDecode = null;
        ExtendedContentBlock extendedContentBlockDecode = null;
        Analytics analyticsDecode = null;
        ContentBlockV2 contentBlockV2Decode = null;
        String strDecode = "";
        ContentBlockV2 contentBlockV2Decode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BalanceSummaryWidget(textInfoDecode, contentBlockV2Decode2, collapseConfigDecode, extendedContentBlockDecode, analyticsDecode, strDecode, contentBlockV2Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    contentBlockV2Decode2 = ContentBlockV2.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    collapseConfigDecode = Header.CollapseConfig.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    extendedContentBlockDecode = ExtendedContentBlock.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    contentBlockV2Decode = ContentBlockV2.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BalanceSummaryWidget balanceSummaryWidget = (BalanceSummaryWidget) obj;
        if (balanceSummaryWidget.getHeader_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, balanceSummaryWidget.getHeader_text());
        }
        if (balanceSummaryWidget.getContent_block() != null) {
            ContentBlockV2.ADAPTER.encodeWithTag(protoWriter, 2, balanceSummaryWidget.getContent_block());
        }
        if (balanceSummaryWidget.getCollapse_config() != null) {
            Header.CollapseConfig.ADAPTER.encodeWithTag(protoWriter, 3, balanceSummaryWidget.getCollapse_config());
        }
        if (balanceSummaryWidget.getInfo() != null) {
            ExtendedContentBlock.ADAPTER.encodeWithTag(protoWriter, 4, balanceSummaryWidget.getInfo());
        }
        if (balanceSummaryWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, balanceSummaryWidget.getAnalytics());
        }
        if (!Intrinsics.e(balanceSummaryWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, balanceSummaryWidget.getWidget_id());
        }
        if (balanceSummaryWidget.getFooter() != null) {
            ContentBlockV2.ADAPTER.encodeWithTag(protoWriter, 7, balanceSummaryWidget.getFooter());
        }
        protoWriter.writeBytes(balanceSummaryWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BalanceSummaryWidget balanceSummaryWidget = (BalanceSummaryWidget) obj;
        int iE = balanceSummaryWidget.unknownFields().e();
        if (balanceSummaryWidget.getHeader_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, balanceSummaryWidget.getHeader_text());
        }
        if (balanceSummaryWidget.getContent_block() != null) {
            iE += ContentBlockV2.ADAPTER.encodedSizeWithTag(2, balanceSummaryWidget.getContent_block());
        }
        if (balanceSummaryWidget.getCollapse_config() != null) {
            iE += Header.CollapseConfig.ADAPTER.encodedSizeWithTag(3, balanceSummaryWidget.getCollapse_config());
        }
        if (balanceSummaryWidget.getInfo() != null) {
            iE += ExtendedContentBlock.ADAPTER.encodedSizeWithTag(4, balanceSummaryWidget.getInfo());
        }
        if (balanceSummaryWidget.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, balanceSummaryWidget.getAnalytics());
        }
        if (!Intrinsics.e(balanceSummaryWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, balanceSummaryWidget.getWidget_id());
        }
        return balanceSummaryWidget.getFooter() != null ? ContentBlockV2.ADAPTER.encodedSizeWithTag(7, balanceSummaryWidget.getFooter()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BalanceSummaryWidget balanceSummaryWidget = (BalanceSummaryWidget) obj;
        TextInfo header_text = balanceSummaryWidget.getHeader_text();
        TextInfo textInfoRedact = header_text != null ? TextInfo.ADAPTER.redact(header_text) : null;
        ContentBlockV2 content_block = balanceSummaryWidget.getContent_block();
        ContentBlockV2 contentBlockV2Redact = content_block != null ? ContentBlockV2.ADAPTER.redact(content_block) : null;
        Header.CollapseConfig collapse_config = balanceSummaryWidget.getCollapse_config();
        Header.CollapseConfig collapseConfigRedact = collapse_config != null ? Header.CollapseConfig.ADAPTER.redact(collapse_config) : null;
        ExtendedContentBlock info = balanceSummaryWidget.getInfo();
        ExtendedContentBlock extendedContentBlockRedact = info != null ? ExtendedContentBlock.ADAPTER.redact(info) : null;
        Analytics analytics = balanceSummaryWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ContentBlockV2 footer = balanceSummaryWidget.getFooter();
        return BalanceSummaryWidget.a(balanceSummaryWidget, textInfoRedact, contentBlockV2Redact, collapseConfigRedact, extendedContentBlockRedact, analyticsRedact, footer != null ? ContentBlockV2.ADAPTER.redact(footer) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BalanceSummaryWidget balanceSummaryWidget = (BalanceSummaryWidget) obj;
        reverseProtoWriter.writeBytes(balanceSummaryWidget.unknownFields());
        if (balanceSummaryWidget.getFooter() != null) {
            ContentBlockV2.ADAPTER.encodeWithTag(reverseProtoWriter, 7, balanceSummaryWidget.getFooter());
        }
        if (!Intrinsics.e(balanceSummaryWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, balanceSummaryWidget.getWidget_id());
        }
        if (balanceSummaryWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, balanceSummaryWidget.getAnalytics());
        }
        if (balanceSummaryWidget.getInfo() != null) {
            ExtendedContentBlock.ADAPTER.encodeWithTag(reverseProtoWriter, 4, balanceSummaryWidget.getInfo());
        }
        if (balanceSummaryWidget.getCollapse_config() != null) {
            Header.CollapseConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, balanceSummaryWidget.getCollapse_config());
        }
        if (balanceSummaryWidget.getContent_block() != null) {
            ContentBlockV2.ADAPTER.encodeWithTag(reverseProtoWriter, 2, balanceSummaryWidget.getContent_block());
        }
        if (balanceSummaryWidget.getHeader_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, balanceSummaryWidget.getHeader_text());
        }
    }
}
