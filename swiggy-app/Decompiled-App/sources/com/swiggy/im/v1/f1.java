package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FacetWidget;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.SortConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends ProtoAdapter {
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
                return new InlineFilterCard(headerDecode, layoutDecode, arrayList, arrayList2, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDecode = com.swiggy.gandalf.widgets.v2.Header.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                layoutDecode = Layout.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(FacetWidget.Facet.ADAPTER.decode(protoReader));
            } else if (iNextTag == 4) {
                arrayList2.add(SortConfig.ADAPTER.decode(protoReader));
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineFilterCard inlineFilterCard = (InlineFilterCard) obj;
        if (inlineFilterCard.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(protoWriter, 1, inlineFilterCard.getHeader_());
        }
        if (inlineFilterCard.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, inlineFilterCard.getLayout());
        }
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, inlineFilterCard.getFacet_list());
        SortConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, inlineFilterCard.getSort_configs());
        if (inlineFilterCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, inlineFilterCard.getAnalytics());
        }
        protoWriter.writeBytes(inlineFilterCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineFilterCard inlineFilterCard = (InlineFilterCard) obj;
        int iE = inlineFilterCard.unknownFields().e();
        if (inlineFilterCard.getHeader_() != null) {
            iE += com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodedSizeWithTag(1, inlineFilterCard.getHeader_());
        }
        if (inlineFilterCard.getLayout() != null) {
            iE += Layout.ADAPTER.encodedSizeWithTag(2, inlineFilterCard.getLayout());
        }
        int iEncodedSizeWithTag = SortConfig.ADAPTER.asRepeated().encodedSizeWithTag(4, inlineFilterCard.getSort_configs()) + FacetWidget.Facet.ADAPTER.asRepeated().encodedSizeWithTag(3, inlineFilterCard.getFacet_list()) + iE;
        return inlineFilterCard.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, inlineFilterCard.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InlineFilterCard inlineFilterCard = (InlineFilterCard) obj;
        com.swiggy.gandalf.widgets.v2.Header header_ = inlineFilterCard.getHeader_();
        com.swiggy.gandalf.widgets.v2.Header headerRedact = header_ != null ? com.swiggy.gandalf.widgets.v2.Header.ADAPTER.redact(header_) : null;
        Layout layout = inlineFilterCard.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        List listM256redactElements = Internal.m256redactElements(inlineFilterCard.getFacet_list(), FacetWidget.Facet.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(inlineFilterCard.getSort_configs(), SortConfig.ADAPTER);
        Analytics analytics = inlineFilterCard.getAnalytics();
        return new InlineFilterCard(headerRedact, layoutRedact, listM256redactElements, listM256redactElements2, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineFilterCard inlineFilterCard = (InlineFilterCard) obj;
        reverseProtoWriter.writeBytes(inlineFilterCard.unknownFields());
        if (inlineFilterCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, inlineFilterCard.getAnalytics());
        }
        SortConfig.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, inlineFilterCard.getSort_configs());
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, inlineFilterCard.getFacet_list());
        if (inlineFilterCard.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, inlineFilterCard.getLayout());
        }
        if (inlineFilterCard.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, inlineFilterCard.getHeader_());
        }
    }
}
