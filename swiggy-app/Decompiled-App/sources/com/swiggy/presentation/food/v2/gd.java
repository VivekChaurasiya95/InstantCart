package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ToolBarItem(ctaDecode, strDecode, strDecode2, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ToolBarItem toolBarItem = (ToolBarItem) obj;
        if (toolBarItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, toolBarItem.getCta());
        }
        if (!Intrinsics.e(toolBarItem.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, toolBarItem.getIcon());
        }
        if (!Intrinsics.e(toolBarItem.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, toolBarItem.getPlaceholder());
        }
        if (toolBarItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, toolBarItem.getAnalytics());
        }
        protoWriter.writeBytes(toolBarItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ToolBarItem toolBarItem = (ToolBarItem) obj;
        int iE = toolBarItem.unknownFields().e();
        if (toolBarItem.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, toolBarItem.getCta());
        }
        if (!Intrinsics.e(toolBarItem.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, toolBarItem.getIcon());
        }
        if (!Intrinsics.e(toolBarItem.getPlaceholder(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, toolBarItem.getPlaceholder());
        }
        return toolBarItem.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(4, toolBarItem.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ToolBarItem toolBarItem = (ToolBarItem) obj;
        Cta cta = toolBarItem.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = toolBarItem.getAnalytics();
        return ToolBarItem.a(toolBarItem, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ToolBarItem toolBarItem = (ToolBarItem) obj;
        reverseProtoWriter.writeBytes(toolBarItem.unknownFields());
        if (toolBarItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, toolBarItem.getAnalytics());
        }
        if (!Intrinsics.e(toolBarItem.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, toolBarItem.getPlaceholder());
        }
        if (!Intrinsics.e(toolBarItem.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, toolBarItem.getIcon());
        }
        if (toolBarItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, toolBarItem.getCta());
        }
    }
}
