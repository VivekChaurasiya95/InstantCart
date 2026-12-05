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
public final class k7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        FacetWidget facetWidgetDecode = null;
        int iIntValue = 0;
        SortViewConfig sortViewConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FilterSortWidget(facetWidgetDecode, arrayList, iIntValue, arrayList2, sortViewConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                facetWidgetDecode = FacetWidget.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(SortConfig.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 4) {
                arrayList2.add(FacetWidget.Facet.ADAPTER.decode(protoReader));
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                sortViewConfigDecode = SortViewConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FilterSortWidget filterSortWidget = (FilterSortWidget) obj;
        if (filterSortWidget.getFacets() != null) {
            FacetWidget.ADAPTER.encodeWithTag(protoWriter, 1, filterSortWidget.getFacets());
        }
        SortConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, filterSortWidget.getSort_configs());
        if (filterSortWidget.getRestaurant_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(filterSortWidget.getRestaurant_count()));
        }
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, filterSortWidget.getFacet_list());
        if (filterSortWidget.getSort_view_config() != null) {
            SortViewConfig.ADAPTER.encodeWithTag(protoWriter, 5, filterSortWidget.getSort_view_config());
        }
        protoWriter.writeBytes(filterSortWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FilterSortWidget filterSortWidget = (FilterSortWidget) obj;
        int iE = filterSortWidget.unknownFields().e();
        if (filterSortWidget.getFacets() != null) {
            iE += FacetWidget.ADAPTER.encodedSizeWithTag(1, filterSortWidget.getFacets());
        }
        int iEncodedSizeWithTag = SortConfig.ADAPTER.asRepeated().encodedSizeWithTag(2, filterSortWidget.getSort_configs()) + iE;
        if (filterSortWidget.getRestaurant_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(filterSortWidget.getRestaurant_count()));
        }
        int iEncodedSizeWithTag2 = FacetWidget.Facet.ADAPTER.asRepeated().encodedSizeWithTag(4, filterSortWidget.getFacet_list()) + iEncodedSizeWithTag;
        return filterSortWidget.getSort_view_config() != null ? SortViewConfig.ADAPTER.encodedSizeWithTag(5, filterSortWidget.getSort_view_config()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FilterSortWidget filterSortWidget = (FilterSortWidget) obj;
        FacetWidget facets = filterSortWidget.getFacets();
        FacetWidget facetWidgetRedact = facets != null ? FacetWidget.ADAPTER.redact(facets) : null;
        List listM256redactElements = Internal.m256redactElements(filterSortWidget.getSort_configs(), SortConfig.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(filterSortWidget.getFacet_list(), FacetWidget.Facet.ADAPTER);
        SortViewConfig sort_view_config = filterSortWidget.getSort_view_config();
        return FilterSortWidget.a(filterSortWidget, facetWidgetRedact, listM256redactElements, listM256redactElements2, sort_view_config != null ? SortViewConfig.ADAPTER.redact(sort_view_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FilterSortWidget filterSortWidget = (FilterSortWidget) obj;
        reverseProtoWriter.writeBytes(filterSortWidget.unknownFields());
        if (filterSortWidget.getSort_view_config() != null) {
            SortViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, filterSortWidget.getSort_view_config());
        }
        FacetWidget.Facet.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, filterSortWidget.getFacet_list());
        if (filterSortWidget.getRestaurant_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(filterSortWidget.getRestaurant_count()));
        }
        SortConfig.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, filterSortWidget.getSort_configs());
        if (filterSortWidget.getFacets() != null) {
            FacetWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 1, filterSortWidget.getFacets());
        }
    }
}
