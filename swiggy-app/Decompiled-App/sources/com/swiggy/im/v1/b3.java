package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        NavigationCard.ViewType viewTypeDecode = NavigationCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        NavigationCard.TabType tabTypeDecode = NavigationCard.TabType.TAB_TYPE_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        com.swiggy.gandalf.widgets.v2.Header headerDecode = null;
        while (true) {
            NavigationCard.TabType tabType = tabTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new NavigationCard(arrayList, analyticsDecode, headerDecode, viewTypeDecode, tabType, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        arrayList.add(NavigationCard.Tab.ADAPTER.decode(protoReader));
                        break;
                    case 2:
                        analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        headerDecode = com.swiggy.gandalf.widgets.v2.Header.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        try {
                            viewTypeDecode = NavigationCard.ViewType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 5:
                        try {
                            tabTypeDecode = NavigationCard.TabType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    case 6:
                        arrayList2.add(DynamicInfoV2.ADAPTER.decode(protoReader));
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NavigationCard navigationCard = (NavigationCard) obj;
        NavigationCard.Tab.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, navigationCard.getNavigation_tabs());
        if (navigationCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, navigationCard.getAnalytics());
        }
        if (navigationCard.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(protoWriter, 3, navigationCard.getHeader_());
        }
        if (!Intrinsics.e(navigationCard.getView_type(), NavigationCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            NavigationCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 4, navigationCard.getView_type());
        }
        if (!Intrinsics.e(navigationCard.getTab_type(), NavigationCard.TabType.TAB_TYPE_INVALID.INSTANCE)) {
            NavigationCard.TabType.ADAPTER.encodeWithTag(protoWriter, 5, navigationCard.getTab_type());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, navigationCard.getDynamic_info());
        protoWriter.writeBytes(navigationCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NavigationCard navigationCard = (NavigationCard) obj;
        int iEncodedSizeWithTag = NavigationCard.Tab.ADAPTER.asRepeated().encodedSizeWithTag(1, navigationCard.getNavigation_tabs()) + navigationCard.unknownFields().e();
        if (navigationCard.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(2, navigationCard.getAnalytics());
        }
        if (navigationCard.getHeader_() != null) {
            iEncodedSizeWithTag += com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodedSizeWithTag(3, navigationCard.getHeader_());
        }
        if (!Intrinsics.e(navigationCard.getView_type(), NavigationCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += NavigationCard.ViewType.ADAPTER.encodedSizeWithTag(4, navigationCard.getView_type());
        }
        if (!Intrinsics.e(navigationCard.getTab_type(), NavigationCard.TabType.TAB_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += NavigationCard.TabType.ADAPTER.encodedSizeWithTag(5, navigationCard.getTab_type());
        }
        return DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(6, navigationCard.getDynamic_info()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NavigationCard navigationCard = (NavigationCard) obj;
        List listM256redactElements = Internal.m256redactElements(navigationCard.getNavigation_tabs(), NavigationCard.Tab.ADAPTER);
        Analytics analytics = navigationCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        com.swiggy.gandalf.widgets.v2.Header header_ = navigationCard.getHeader_();
        return NavigationCard.a(navigationCard, listM256redactElements, analyticsRedact, header_ != null ? com.swiggy.gandalf.widgets.v2.Header.ADAPTER.redact(header_) : null, Internal.m256redactElements(navigationCard.getDynamic_info(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NavigationCard navigationCard = (NavigationCard) obj;
        reverseProtoWriter.writeBytes(navigationCard.unknownFields());
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, navigationCard.getDynamic_info());
        if (!Intrinsics.e(navigationCard.getTab_type(), NavigationCard.TabType.TAB_TYPE_INVALID.INSTANCE)) {
            NavigationCard.TabType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, navigationCard.getTab_type());
        }
        if (!Intrinsics.e(navigationCard.getView_type(), NavigationCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            NavigationCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, navigationCard.getView_type());
        }
        if (navigationCard.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 3, navigationCard.getHeader_());
        }
        if (navigationCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, navigationCard.getAnalytics());
        }
        NavigationCard.Tab.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, navigationCard.getNavigation_tabs());
    }
}
