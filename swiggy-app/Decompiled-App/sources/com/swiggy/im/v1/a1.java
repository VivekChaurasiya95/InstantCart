package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        com.swiggy.gandalf.widgets.v2.Header headerDecode = null;
        Layout layoutDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoDetailCard(headerDecode, arrayList, arrayList2, layoutDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDecode = com.swiggy.gandalf.widgets.v2.Header.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(InfoDetail.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                arrayList2.add(InfoDetailAction.ADAPTER.decode(protoReader));
            } else if (iNextTag == 4) {
                layoutDecode = Layout.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoDetailCard infoDetailCard = (InfoDetailCard) obj;
        if (infoDetailCard.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(protoWriter, 1, infoDetailCard.getHeader_());
        }
        InfoDetail.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, infoDetailCard.getDetails());
        InfoDetailAction.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, infoDetailCard.getActions());
        if (infoDetailCard.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 4, infoDetailCard.getLayout());
        }
        if (infoDetailCard.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, infoDetailCard.getAnalytics_info());
        }
        protoWriter.writeBytes(infoDetailCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoDetailCard infoDetailCard = (InfoDetailCard) obj;
        int iE = infoDetailCard.unknownFields().e();
        if (infoDetailCard.getHeader_() != null) {
            iE += com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodedSizeWithTag(1, infoDetailCard.getHeader_());
        }
        int iEncodedSizeWithTag = InfoDetailAction.ADAPTER.asRepeated().encodedSizeWithTag(3, infoDetailCard.getActions()) + InfoDetail.ADAPTER.asRepeated().encodedSizeWithTag(2, infoDetailCard.getDetails()) + iE;
        if (infoDetailCard.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(4, infoDetailCard.getLayout());
        }
        return infoDetailCard.getAnalytics_info() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, infoDetailCard.getAnalytics_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InfoDetailCard infoDetailCard = (InfoDetailCard) obj;
        com.swiggy.gandalf.widgets.v2.Header header_ = infoDetailCard.getHeader_();
        com.swiggy.gandalf.widgets.v2.Header headerRedact = header_ != null ? com.swiggy.gandalf.widgets.v2.Header.ADAPTER.redact(header_) : null;
        List listM256redactElements = Internal.m256redactElements(infoDetailCard.getDetails(), InfoDetail.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(infoDetailCard.getActions(), InfoDetailAction.ADAPTER);
        Layout layout = infoDetailCard.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        Analytics analytics_info = infoDetailCard.getAnalytics_info();
        return new InfoDetailCard(headerRedact, listM256redactElements, listM256redactElements2, layoutRedact, analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoDetailCard infoDetailCard = (InfoDetailCard) obj;
        reverseProtoWriter.writeBytes(infoDetailCard.unknownFields());
        if (infoDetailCard.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, infoDetailCard.getAnalytics_info());
        }
        if (infoDetailCard.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 4, infoDetailCard.getLayout());
        }
        InfoDetailAction.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, infoDetailCard.getActions());
        InfoDetail.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, infoDetailCard.getDetails());
        if (infoDetailCard.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, infoDetailCard.getHeader_());
        }
    }
}
