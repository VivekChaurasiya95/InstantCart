package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionWidget(strDecode, strDecode3, strDecode2, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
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
        ActionWidget actionWidget = (ActionWidget) obj;
        if (!Intrinsics.e(actionWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, actionWidget.getId());
        }
        if (!Intrinsics.e(actionWidget.getAction_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, actionWidget.getAction_image());
        }
        if (!Intrinsics.e(actionWidget.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, actionWidget.getText());
        }
        if (actionWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, actionWidget.getCta());
        }
        if (actionWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, actionWidget.getAnalytics());
        }
        protoWriter.writeBytes(actionWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionWidget actionWidget = (ActionWidget) obj;
        int iE = actionWidget.unknownFields().e();
        if (!Intrinsics.e(actionWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, actionWidget.getId());
        }
        if (!Intrinsics.e(actionWidget.getAction_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, actionWidget.getAction_image());
        }
        if (!Intrinsics.e(actionWidget.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, actionWidget.getText());
        }
        if (actionWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, actionWidget.getCta());
        }
        return actionWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, actionWidget.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ActionWidget actionWidget = (ActionWidget) obj;
        Cta cta = actionWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = actionWidget.getAnalytics();
        return ActionWidget.a(actionWidget, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionWidget actionWidget = (ActionWidget) obj;
        reverseProtoWriter.writeBytes(actionWidget.unknownFields());
        if (actionWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, actionWidget.getAnalytics());
        }
        if (actionWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, actionWidget.getCta());
        }
        if (!Intrinsics.e(actionWidget.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, actionWidget.getText());
        }
        if (!Intrinsics.e(actionWidget.getAction_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, actionWidget.getAction_image());
        }
        if (Intrinsics.e(actionWidget.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, actionWidget.getId());
    }
}
