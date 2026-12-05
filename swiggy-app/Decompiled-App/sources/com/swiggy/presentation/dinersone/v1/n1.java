package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n1 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27065a;

    public n1(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.dinersone.v1.GenerateBillWidget", syntax, (Object) null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
        this.f27065a = LazyKt.lazy(new cp(13));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x002a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x001e. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:4:0x0017 for B:6:0x001e already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:6:0x001e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r18) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.presentation.dinersone.v1.n1.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GenerateBillWidget generateBillWidget = (GenerateBillWidget) obj;
        if (!Intrinsics.e(generateBillWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, generateBillWidget.getWidget_id());
        }
        if (generateBillWidget.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 2, generateBillWidget.getContainer_style());
        }
        if (generateBillWidget.getBackground() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 3, generateBillWidget.getBackground());
        }
        if (generateBillWidget.getLotte() != null) {
            LotteInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 4, generateBillWidget.getLotte());
        }
        if (generateBillWidget.getFlow_config() != null) {
            GenerateBillFlowConfig.ADAPTER.encodeWithTag(protoWriter, 5, generateBillWidget.getFlow_config());
        }
        if (!Intrinsics.e(generateBillWidget.getCurrent_state(), GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE)) {
            GenerateBillState.ADAPTER.encodeWithTag(protoWriter, 6, generateBillWidget.getCurrent_state());
        }
        ((ProtoAdapter) this.f27065a.getF87262a()).encodeWithTag(protoWriter, 7, generateBillWidget.getStates());
        if (generateBillWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, generateBillWidget.getAnalytics());
        }
        protoWriter.writeBytes(generateBillWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GenerateBillWidget generateBillWidget = (GenerateBillWidget) obj;
        int iE = generateBillWidget.unknownFields().e();
        if (!Intrinsics.e(generateBillWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, generateBillWidget.getWidget_id());
        }
        if (generateBillWidget.getContainer_style() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(2, generateBillWidget.getContainer_style());
        }
        if (generateBillWidget.getBackground() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(3, generateBillWidget.getBackground());
        }
        if (generateBillWidget.getLotte() != null) {
            iE += LotteInfoLayoutCard.ADAPTER.encodedSizeWithTag(4, generateBillWidget.getLotte());
        }
        if (generateBillWidget.getFlow_config() != null) {
            iE += GenerateBillFlowConfig.ADAPTER.encodedSizeWithTag(5, generateBillWidget.getFlow_config());
        }
        if (!Intrinsics.e(generateBillWidget.getCurrent_state(), GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE)) {
            iE += GenerateBillState.ADAPTER.encodedSizeWithTag(6, generateBillWidget.getCurrent_state());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27065a.getF87262a()).encodedSizeWithTag(7, generateBillWidget.getStates()) + iE;
        return generateBillWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(8, generateBillWidget.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GenerateBillWidget generateBillWidget = (GenerateBillWidget) obj;
        ContainerStyle container_style = generateBillWidget.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        BackgroundDetails background = generateBillWidget.getBackground();
        BackgroundDetails backgroundDetailsRedact = background != null ? BackgroundDetails.ADAPTER.redact(background) : null;
        LotteInfoLayoutCard lotte = generateBillWidget.getLotte();
        LotteInfoLayoutCard lotteInfoLayoutCardRedact = lotte != null ? LotteInfoLayoutCard.ADAPTER.redact(lotte) : null;
        GenerateBillFlowConfig flow_config = generateBillWidget.getFlow_config();
        GenerateBillFlowConfig generateBillFlowConfigRedact = flow_config != null ? GenerateBillFlowConfig.ADAPTER.redact(flow_config) : null;
        Map mapM257redactElements = Internal.m257redactElements(generateBillWidget.getStates(), GenerateBillStateRenderConfig.ADAPTER);
        Analytics analytics = generateBillWidget.getAnalytics();
        return GenerateBillWidget.a(generateBillWidget, containerStyleRedact, backgroundDetailsRedact, lotteInfoLayoutCardRedact, generateBillFlowConfigRedact, mapM257redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GenerateBillWidget generateBillWidget = (GenerateBillWidget) obj;
        reverseProtoWriter.writeBytes(generateBillWidget.unknownFields());
        if (generateBillWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, generateBillWidget.getAnalytics());
        }
        ((ProtoAdapter) this.f27065a.getF87262a()).encodeWithTag(reverseProtoWriter, 7, generateBillWidget.getStates());
        if (!Intrinsics.e(generateBillWidget.getCurrent_state(), GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE)) {
            GenerateBillState.ADAPTER.encodeWithTag(reverseProtoWriter, 6, generateBillWidget.getCurrent_state());
        }
        if (generateBillWidget.getFlow_config() != null) {
            GenerateBillFlowConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, generateBillWidget.getFlow_config());
        }
        if (generateBillWidget.getLotte() != null) {
            LotteInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 4, generateBillWidget.getLotte());
        }
        if (generateBillWidget.getBackground() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, generateBillWidget.getBackground());
        }
        if (generateBillWidget.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, generateBillWidget.getContainer_style());
        }
        if (Intrinsics.e(generateBillWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, generateBillWidget.getWidget_id());
    }
}
