package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.gandalf.widgets.v2.TooltipInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Tab tabDecode = null;
        TooltipInfo tooltipInfoDecode = null;
        Layout.CornerRadius cornerRadiusDecode = null;
        Layout.CornerRadius cornerRadiusDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TabsOfferInfo(arrayList, tabDecode, tooltipInfoDecode, cornerRadiusDecode, cornerRadiusDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(OffersTab.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                tabDecode = Tab.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                tooltipInfoDecode = TooltipInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                cornerRadiusDecode2 = Layout.CornerRadius.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TabsOfferInfo tabsOfferInfo = (TabsOfferInfo) obj;
        OffersTab.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, tabsOfferInfo.getOffers_tab());
        if (tabsOfferInfo.getTab_style() != null) {
            Tab.ADAPTER.encodeWithTag(protoWriter, 2, tabsOfferInfo.getTab_style());
        }
        if (tabsOfferInfo.getTooltip() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(protoWriter, 3, tabsOfferInfo.getTooltip());
        }
        if (tabsOfferInfo.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 4, tabsOfferInfo.getCorner_radius());
        }
        if (tabsOfferInfo.getTab_corner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 5, tabsOfferInfo.getTab_corner_radius());
        }
        protoWriter.writeBytes(tabsOfferInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TabsOfferInfo tabsOfferInfo = (TabsOfferInfo) obj;
        int iEncodedSizeWithTag = OffersTab.ADAPTER.asRepeated().encodedSizeWithTag(1, tabsOfferInfo.getOffers_tab()) + tabsOfferInfo.unknownFields().e();
        if (tabsOfferInfo.getTab_style() != null) {
            iEncodedSizeWithTag += Tab.ADAPTER.encodedSizeWithTag(2, tabsOfferInfo.getTab_style());
        }
        if (tabsOfferInfo.getTooltip() != null) {
            iEncodedSizeWithTag += TooltipInfo.ADAPTER.encodedSizeWithTag(3, tabsOfferInfo.getTooltip());
        }
        if (tabsOfferInfo.getCorner_radius() != null) {
            iEncodedSizeWithTag += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(4, tabsOfferInfo.getCorner_radius());
        }
        return tabsOfferInfo.getTab_corner_radius() != null ? Layout.CornerRadius.ADAPTER.encodedSizeWithTag(5, tabsOfferInfo.getTab_corner_radius()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TabsOfferInfo tabsOfferInfo = (TabsOfferInfo) obj;
        List listM256redactElements = Internal.m256redactElements(tabsOfferInfo.getOffers_tab(), OffersTab.ADAPTER);
        Tab tab_style = tabsOfferInfo.getTab_style();
        Tab tabRedact = tab_style != null ? Tab.ADAPTER.redact(tab_style) : null;
        TooltipInfo tooltip = tabsOfferInfo.getTooltip();
        TooltipInfo tooltipInfoRedact = tooltip != null ? TooltipInfo.ADAPTER.redact(tooltip) : null;
        Layout.CornerRadius corner_radius = tabsOfferInfo.getCorner_radius();
        Layout.CornerRadius cornerRadiusRedact = corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null;
        Layout.CornerRadius tab_corner_radius = tabsOfferInfo.getTab_corner_radius();
        return new TabsOfferInfo(listM256redactElements, tabRedact, tooltipInfoRedact, cornerRadiusRedact, tab_corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(tab_corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TabsOfferInfo tabsOfferInfo = (TabsOfferInfo) obj;
        reverseProtoWriter.writeBytes(tabsOfferInfo.unknownFields());
        if (tabsOfferInfo.getTab_corner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 5, tabsOfferInfo.getTab_corner_radius());
        }
        if (tabsOfferInfo.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 4, tabsOfferInfo.getCorner_radius());
        }
        if (tabsOfferInfo.getTooltip() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, tabsOfferInfo.getTooltip());
        }
        if (tabsOfferInfo.getTab_style() != null) {
            Tab.ADAPTER.encodeWithTag(reverseProtoWriter, 2, tabsOfferInfo.getTab_style());
        }
        OffersTab.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, tabsOfferInfo.getOffers_tab());
    }
}
