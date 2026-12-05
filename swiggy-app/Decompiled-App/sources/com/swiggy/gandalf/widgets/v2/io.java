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
public final class io extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Tabs(arrayList, analyticsDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Tab.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tabs tabs = (Tabs) obj;
        Tab.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, tabs.getTabs());
        if (tabs.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, tabs.getAnalytics());
        }
        if (!Intrinsics.e(tabs.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tabs.getWidget_id());
        }
        protoWriter.writeBytes(tabs.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tabs tabs = (Tabs) obj;
        int iEncodedSizeWithTag = Tab.ADAPTER.asRepeated().encodedSizeWithTag(1, tabs.getTabs()) + tabs.unknownFields().e();
        if (tabs.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(2, tabs.getAnalytics());
        }
        return !Intrinsics.e(tabs.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, tabs.getWidget_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Tabs tabs = (Tabs) obj;
        List listM256redactElements = Internal.m256redactElements(tabs.getTabs(), Tab.ADAPTER);
        Analytics analytics = tabs.getAnalytics();
        return Tabs.a(tabs, listM256redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tabs tabs = (Tabs) obj;
        reverseProtoWriter.writeBytes(tabs.unknownFields());
        if (!Intrinsics.e(tabs.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tabs.getWidget_id());
        }
        if (tabs.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, tabs.getAnalytics());
        }
        Tab.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, tabs.getTabs());
    }
}
