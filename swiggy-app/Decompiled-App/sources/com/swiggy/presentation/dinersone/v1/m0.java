package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        Cta ctaDecode2 = null;
        String strDecode = "";
        DinersoneRestaurantInfo dinersoneRestaurantInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DinersoneRestaurant(dinersoneRestaurantInfoDecode, analyticsDecode, ctaDecode, ctaDecode2, widgetTypeDecode, arrayList, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    dinersoneRestaurantInfoDecode = DinersoneRestaurantInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 7:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DinersoneRestaurant dinersoneRestaurant = (DinersoneRestaurant) obj;
        reverseProtoWriter.writeBytes(dinersoneRestaurant.unknownFields());
        if (!Intrinsics.e(dinersoneRestaurant.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, dinersoneRestaurant.getCollection_id());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 6, dinersoneRestaurant.getCollection_tags());
        if (!Intrinsics.e(dinersoneRestaurant.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dinersoneRestaurant.getWidget_type());
        }
        if (dinersoneRestaurant.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dinersoneRestaurant.getSecondary_cta());
        }
        if (dinersoneRestaurant.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dinersoneRestaurant.getCta());
        }
        if (dinersoneRestaurant.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dinersoneRestaurant.getAnalytics());
        }
        if (dinersoneRestaurant.getInfo() != null) {
            DinersoneRestaurantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dinersoneRestaurant.getInfo());
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DinersoneRestaurant dinersoneRestaurant = (DinersoneRestaurant) obj;
        int iE = dinersoneRestaurant.unknownFields().e();
        if (dinersoneRestaurant.getInfo() != null) {
            iE += DinersoneRestaurantInfo.ADAPTER.encodedSizeWithTag(1, dinersoneRestaurant.getInfo());
        }
        if (dinersoneRestaurant.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, dinersoneRestaurant.getAnalytics());
        }
        if (dinersoneRestaurant.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, dinersoneRestaurant.getCta());
        }
        if (dinersoneRestaurant.getSecondary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, dinersoneRestaurant.getSecondary_cta());
        }
        if (!Intrinsics.e(dinersoneRestaurant.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iE += WidgetType.ADAPTER.encodedSizeWithTag(5, dinersoneRestaurant.getWidget_type());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(6, dinersoneRestaurant.getCollection_tags()) + iE;
        return !Intrinsics.e(dinersoneRestaurant.getCollection_id(), "") ? protoAdapter.encodedSizeWithTag(7, dinersoneRestaurant.getCollection_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DinersoneRestaurant dinersoneRestaurant = (DinersoneRestaurant) obj;
        DinersoneRestaurantInfo info = dinersoneRestaurant.getInfo();
        DinersoneRestaurantInfo dinersoneRestaurantInfoRedact = info != null ? DinersoneRestaurantInfo.ADAPTER.redact(info) : null;
        Analytics analytics = dinersoneRestaurant.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = dinersoneRestaurant.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Cta secondary_cta = dinersoneRestaurant.getSecondary_cta();
        return DinersoneRestaurant.a(dinersoneRestaurant, dinersoneRestaurantInfoRedact, analyticsRedact, ctaRedact, secondary_cta != null ? Cta.ADAPTER.redact(secondary_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DinersoneRestaurant dinersoneRestaurant = (DinersoneRestaurant) obj;
        if (dinersoneRestaurant.getInfo() != null) {
            DinersoneRestaurantInfo.ADAPTER.encodeWithTag(protoWriter, 1, dinersoneRestaurant.getInfo());
        }
        if (dinersoneRestaurant.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, dinersoneRestaurant.getAnalytics());
        }
        if (dinersoneRestaurant.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, dinersoneRestaurant.getCta());
        }
        if (dinersoneRestaurant.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, dinersoneRestaurant.getSecondary_cta());
        }
        if (!Intrinsics.e(dinersoneRestaurant.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 5, dinersoneRestaurant.getWidget_type());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, dinersoneRestaurant.getCollection_tags());
        if (!Intrinsics.e(dinersoneRestaurant.getCollection_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 7, dinersoneRestaurant.getCollection_id());
        }
        protoWriter.writeBytes(dinersoneRestaurant.unknownFields());
    }
}
