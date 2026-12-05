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
public final class je extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        GridWidget gridWidgetDecode = null;
        SearchBar searchBarDecode = null;
        NavBarConfig navBarConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MastheadSearch(gridWidgetDecode, searchBarDecode, arrayList, navBarConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                gridWidgetDecode = GridWidget.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                searchBarDecode = SearchBar.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(TextDetails.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                navBarConfigDecode = NavBarConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MastheadSearch mastheadSearch = (MastheadSearch) obj;
        if (mastheadSearch.getWidget() != null) {
            GridWidget.ADAPTER.encodeWithTag(protoWriter, 1, mastheadSearch.getWidget());
        }
        if (mastheadSearch.getSearch_bar() != null) {
            SearchBar.ADAPTER.encodeWithTag(protoWriter, 2, mastheadSearch.getSearch_bar());
        }
        TextDetails.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, mastheadSearch.getText_details());
        if (mastheadSearch.getNav_bar_config() != null) {
            NavBarConfig.ADAPTER.encodeWithTag(protoWriter, 4, mastheadSearch.getNav_bar_config());
        }
        protoWriter.writeBytes(mastheadSearch.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MastheadSearch mastheadSearch = (MastheadSearch) obj;
        int iE = mastheadSearch.unknownFields().e();
        if (mastheadSearch.getWidget() != null) {
            iE += GridWidget.ADAPTER.encodedSizeWithTag(1, mastheadSearch.getWidget());
        }
        if (mastheadSearch.getSearch_bar() != null) {
            iE += SearchBar.ADAPTER.encodedSizeWithTag(2, mastheadSearch.getSearch_bar());
        }
        int iEncodedSizeWithTag = TextDetails.ADAPTER.asRepeated().encodedSizeWithTag(3, mastheadSearch.getText_details()) + iE;
        return mastheadSearch.getNav_bar_config() != null ? NavBarConfig.ADAPTER.encodedSizeWithTag(4, mastheadSearch.getNav_bar_config()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MastheadSearch mastheadSearch = (MastheadSearch) obj;
        GridWidget widget = mastheadSearch.getWidget();
        GridWidget gridWidgetRedact = widget != null ? GridWidget.ADAPTER.redact(widget) : null;
        SearchBar search_bar = mastheadSearch.getSearch_bar();
        SearchBar searchBarRedact = search_bar != null ? SearchBar.ADAPTER.redact(search_bar) : null;
        List listM256redactElements = Internal.m256redactElements(mastheadSearch.getText_details(), TextDetails.ADAPTER);
        NavBarConfig nav_bar_config = mastheadSearch.getNav_bar_config();
        return new MastheadSearch(gridWidgetRedact, searchBarRedact, listM256redactElements, nav_bar_config != null ? NavBarConfig.ADAPTER.redact(nav_bar_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MastheadSearch mastheadSearch = (MastheadSearch) obj;
        reverseProtoWriter.writeBytes(mastheadSearch.unknownFields());
        if (mastheadSearch.getNav_bar_config() != null) {
            NavBarConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, mastheadSearch.getNav_bar_config());
        }
        TextDetails.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, mastheadSearch.getText_details());
        if (mastheadSearch.getSearch_bar() != null) {
            SearchBar.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mastheadSearch.getSearch_bar());
        }
        if (mastheadSearch.getWidget() != null) {
            GridWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mastheadSearch.getWidget());
        }
    }
}
