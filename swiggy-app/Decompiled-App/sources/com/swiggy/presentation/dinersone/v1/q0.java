package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        Cta ctaDecode = null;
        LogoCtx logoCtxDecode = null;
        TextInfo textInfoDecode2 = null;
        Analytics analyticsDecode = null;
        DynamicBanner.LogoStyle logoStyleDecode = null;
        String strDecode = "";
        ContentBlock contentBlockDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicBanner(textInfoDecode, contentBlockDecode, ctaDecode, logoCtxDecode, strDecode, textInfoDecode2, analyticsDecode, logoStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    contentBlockDecode = ContentBlock.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    logoStyleDecode = DynamicBanner.LogoStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicBanner dynamicBanner = (DynamicBanner) obj;
        if (dynamicBanner.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, dynamicBanner.getTitle());
        }
        if (dynamicBanner.getContent_block() != null) {
            ContentBlock.ADAPTER.encodeWithTag(protoWriter, 2, dynamicBanner.getContent_block());
        }
        if (dynamicBanner.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, dynamicBanner.getAction());
        }
        if (dynamicBanner.getLogo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 4, dynamicBanner.getLogo());
        }
        if (!Intrinsics.e(dynamicBanner.getBackground_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, dynamicBanner.getBackground_asset_id());
        }
        if (dynamicBanner.getFooter() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 6, dynamicBanner.getFooter());
        }
        if (dynamicBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, dynamicBanner.getAnalytics());
        }
        if (dynamicBanner.getLogo_style() != null) {
            DynamicBanner.LogoStyle.ADAPTER.encodeWithTag(protoWriter, 8, dynamicBanner.getLogo_style());
        }
        protoWriter.writeBytes(dynamicBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicBanner dynamicBanner = (DynamicBanner) obj;
        int iE = dynamicBanner.unknownFields().e();
        if (dynamicBanner.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, dynamicBanner.getTitle());
        }
        if (dynamicBanner.getContent_block() != null) {
            iE += ContentBlock.ADAPTER.encodedSizeWithTag(2, dynamicBanner.getContent_block());
        }
        if (dynamicBanner.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, dynamicBanner.getAction());
        }
        if (dynamicBanner.getLogo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(4, dynamicBanner.getLogo());
        }
        if (!Intrinsics.e(dynamicBanner.getBackground_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, dynamicBanner.getBackground_asset_id());
        }
        if (dynamicBanner.getFooter() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(6, dynamicBanner.getFooter());
        }
        if (dynamicBanner.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, dynamicBanner.getAnalytics());
        }
        return dynamicBanner.getLogo_style() != null ? DynamicBanner.LogoStyle.ADAPTER.encodedSizeWithTag(8, dynamicBanner.getLogo_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicBanner dynamicBanner = (DynamicBanner) obj;
        TextInfo title = dynamicBanner.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        ContentBlock content_block = dynamicBanner.getContent_block();
        ContentBlock contentBlockRedact = content_block != null ? ContentBlock.ADAPTER.redact(content_block) : null;
        Cta action = dynamicBanner.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        LogoCtx logo = dynamicBanner.getLogo();
        LogoCtx logoCtxRedact = logo != null ? LogoCtx.ADAPTER.redact(logo) : null;
        TextInfo footer = dynamicBanner.getFooter();
        TextInfo textInfoRedact2 = footer != null ? TextInfo.ADAPTER.redact(footer) : null;
        Analytics analytics = dynamicBanner.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        DynamicBanner.LogoStyle logo_style = dynamicBanner.getLogo_style();
        return DynamicBanner.a(dynamicBanner, textInfoRedact, contentBlockRedact, ctaRedact, logoCtxRedact, textInfoRedact2, analyticsRedact, logo_style != null ? DynamicBanner.LogoStyle.ADAPTER.redact(logo_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicBanner dynamicBanner = (DynamicBanner) obj;
        reverseProtoWriter.writeBytes(dynamicBanner.unknownFields());
        if (dynamicBanner.getLogo_style() != null) {
            DynamicBanner.LogoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dynamicBanner.getLogo_style());
        }
        if (dynamicBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dynamicBanner.getAnalytics());
        }
        if (dynamicBanner.getFooter() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, dynamicBanner.getFooter());
        }
        if (!Intrinsics.e(dynamicBanner.getBackground_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, dynamicBanner.getBackground_asset_id());
        }
        if (dynamicBanner.getLogo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dynamicBanner.getLogo());
        }
        if (dynamicBanner.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dynamicBanner.getAction());
        }
        if (dynamicBanner.getContent_block() != null) {
            ContentBlock.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dynamicBanner.getContent_block());
        }
        if (dynamicBanner.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dynamicBanner.getTitle());
        }
    }
}
