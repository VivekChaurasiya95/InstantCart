package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescriptionDecode = null;
        FloatingProgressButton floatingProgressButtonDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GenerateBillStateRenderConfig(textInfoDecode, generateBillStateRenderConfigDescriptionDecode, floatingProgressButtonDecode, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                generateBillStateRenderConfigDescriptionDecode = GenerateBillStateRenderConfigDescription.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                floatingProgressButtonDecode = FloatingProgressButton.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GenerateBillStateRenderConfig generateBillStateRenderConfig = (GenerateBillStateRenderConfig) obj;
        if (generateBillStateRenderConfig.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, generateBillStateRenderConfig.getTitle());
        }
        if (generateBillStateRenderConfig.getDescription() != null) {
            GenerateBillStateRenderConfigDescription.ADAPTER.encodeWithTag(protoWriter, 2, generateBillStateRenderConfig.getDescription());
        }
        if (generateBillStateRenderConfig.getFloating_progress_button() != null) {
            FloatingProgressButton.ADAPTER.encodeWithTag(protoWriter, 3, generateBillStateRenderConfig.getFloating_progress_button());
        }
        if (generateBillStateRenderConfig.getNavigation() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, generateBillStateRenderConfig.getNavigation());
        }
        if (generateBillStateRenderConfig.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, generateBillStateRenderConfig.getAnalytics());
        }
        protoWriter.writeBytes(generateBillStateRenderConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GenerateBillStateRenderConfig generateBillStateRenderConfig = (GenerateBillStateRenderConfig) obj;
        int iE = generateBillStateRenderConfig.unknownFields().e();
        if (generateBillStateRenderConfig.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, generateBillStateRenderConfig.getTitle());
        }
        if (generateBillStateRenderConfig.getDescription() != null) {
            iE += GenerateBillStateRenderConfigDescription.ADAPTER.encodedSizeWithTag(2, generateBillStateRenderConfig.getDescription());
        }
        if (generateBillStateRenderConfig.getFloating_progress_button() != null) {
            iE += FloatingProgressButton.ADAPTER.encodedSizeWithTag(3, generateBillStateRenderConfig.getFloating_progress_button());
        }
        if (generateBillStateRenderConfig.getNavigation() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, generateBillStateRenderConfig.getNavigation());
        }
        return generateBillStateRenderConfig.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, generateBillStateRenderConfig.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GenerateBillStateRenderConfig generateBillStateRenderConfig = (GenerateBillStateRenderConfig) obj;
        TextInfo title = generateBillStateRenderConfig.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        GenerateBillStateRenderConfigDescription description = generateBillStateRenderConfig.getDescription();
        GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescriptionRedact = description != null ? GenerateBillStateRenderConfigDescription.ADAPTER.redact(description) : null;
        FloatingProgressButton floating_progress_button = generateBillStateRenderConfig.getFloating_progress_button();
        FloatingProgressButton floatingProgressButtonRedact = floating_progress_button != null ? FloatingProgressButton.ADAPTER.redact(floating_progress_button) : null;
        Cta navigation = generateBillStateRenderConfig.getNavigation();
        Cta ctaRedact = navigation != null ? Cta.ADAPTER.redact(navigation) : null;
        Analytics analytics = generateBillStateRenderConfig.getAnalytics();
        return new GenerateBillStateRenderConfig(textInfoRedact, generateBillStateRenderConfigDescriptionRedact, floatingProgressButtonRedact, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GenerateBillStateRenderConfig generateBillStateRenderConfig = (GenerateBillStateRenderConfig) obj;
        reverseProtoWriter.writeBytes(generateBillStateRenderConfig.unknownFields());
        if (generateBillStateRenderConfig.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, generateBillStateRenderConfig.getAnalytics());
        }
        if (generateBillStateRenderConfig.getNavigation() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, generateBillStateRenderConfig.getNavigation());
        }
        if (generateBillStateRenderConfig.getFloating_progress_button() != null) {
            FloatingProgressButton.ADAPTER.encodeWithTag(reverseProtoWriter, 3, generateBillStateRenderConfig.getFloating_progress_button());
        }
        if (generateBillStateRenderConfig.getDescription() != null) {
            GenerateBillStateRenderConfigDescription.ADAPTER.encodeWithTag(reverseProtoWriter, 2, generateBillStateRenderConfig.getDescription());
        }
        if (generateBillStateRenderConfig.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, generateBillStateRenderConfig.getTitle());
        }
    }
}
