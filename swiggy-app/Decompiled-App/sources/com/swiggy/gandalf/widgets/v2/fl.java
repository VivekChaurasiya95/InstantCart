package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SearchFilterSortWidget(arrayList, arrayList2, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(SortConfig.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                arrayList2.add(FacetWidget.Facet.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SearchFilterSortWidget searchFilterSortWidget = (SearchFilterSortWidget) obj;
        SortConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, searchFilterSortWidget.getSort_configs());
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, searchFilterSortWidget.getFacet_list());
        if (searchFilterSortWidget.getSort_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, searchFilterSortWidget.getSort_analytics());
        }
        protoWriter.writeBytes(searchFilterSortWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SearchFilterSortWidget searchFilterSortWidget = (SearchFilterSortWidget) obj;
        int iEncodedSizeWithTag = FacetWidget.Facet.ADAPTER.asRepeated().encodedSizeWithTag(2, searchFilterSortWidget.getFacet_list()) + SortConfig.ADAPTER.asRepeated().encodedSizeWithTag(1, searchFilterSortWidget.getSort_configs()) + searchFilterSortWidget.unknownFields().e();
        return searchFilterSortWidget.getSort_analytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(3, searchFilterSortWidget.getSort_analytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SearchFilterSortWidget searchFilterSortWidget = (SearchFilterSortWidget) obj;
        List listM256redactElements = Internal.m256redactElements(searchFilterSortWidget.getSort_configs(), SortConfig.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(searchFilterSortWidget.getFacet_list(), FacetWidget.Facet.ADAPTER);
        Analytics sort_analytics = searchFilterSortWidget.getSort_analytics();
        return new SearchFilterSortWidget(listM256redactElements, listM256redactElements2, sort_analytics != null ? Analytics.ADAPTER.redact(sort_analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SearchFilterSortWidget searchFilterSortWidget = (SearchFilterSortWidget) obj;
        reverseProtoWriter.writeBytes(searchFilterSortWidget.unknownFields());
        if (searchFilterSortWidget.getSort_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, searchFilterSortWidget.getSort_analytics());
        }
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, searchFilterSortWidget.getFacet_list());
        SortConfig.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, searchFilterSortWidget.getSort_configs());
    }
}
