package com.swiggy.gandalf.widgets.v2;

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
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Padding paddingDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionableInfoPanel(strDecode, paddingDecode, arrayList, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag == 5) {
                arrayList.add(ActionableInfoItem.ADAPTER.decode(protoReader));
            } else if (iNextTag != 6) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionableInfoPanel actionableInfoPanel = (ActionableInfoPanel) obj;
        if (!Intrinsics.e(actionableInfoPanel.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, actionableInfoPanel.getId());
        }
        if (actionableInfoPanel.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 2, actionableInfoPanel.getWidget_padding());
        }
        ActionableInfoItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, actionableInfoPanel.getActions());
        if (actionableInfoPanel.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, actionableInfoPanel.getAnalytics());
        }
        protoWriter.writeBytes(actionableInfoPanel.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionableInfoPanel actionableInfoPanel = (ActionableInfoPanel) obj;
        int iE = actionableInfoPanel.unknownFields().e();
        if (!Intrinsics.e(actionableInfoPanel.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, actionableInfoPanel.getId());
        }
        if (actionableInfoPanel.getWidget_padding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(2, actionableInfoPanel.getWidget_padding());
        }
        int iEncodedSizeWithTag = ActionableInfoItem.ADAPTER.asRepeated().encodedSizeWithTag(5, actionableInfoPanel.getActions()) + iE;
        return actionableInfoPanel.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, actionableInfoPanel.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ActionableInfoPanel actionableInfoPanel = (ActionableInfoPanel) obj;
        Padding widget_padding = actionableInfoPanel.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        List listM256redactElements = Internal.m256redactElements(actionableInfoPanel.getActions(), ActionableInfoItem.ADAPTER);
        Analytics analytics = actionableInfoPanel.getAnalytics();
        return ActionableInfoPanel.a(actionableInfoPanel, paddingRedact, listM256redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionableInfoPanel actionableInfoPanel = (ActionableInfoPanel) obj;
        reverseProtoWriter.writeBytes(actionableInfoPanel.unknownFields());
        if (actionableInfoPanel.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, actionableInfoPanel.getAnalytics());
        }
        ActionableInfoItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, actionableInfoPanel.getActions());
        if (actionableInfoPanel.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 2, actionableInfoPanel.getWidget_padding());
        }
        if (Intrinsics.e(actionableInfoPanel.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, actionableInfoPanel.getId());
    }
}
