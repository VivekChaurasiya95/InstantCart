package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DineoutRestaurant.WidgetType widgetTypeDecode = DineoutRestaurant.WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        DineoutRestaurantInfo dineoutRestaurantInfoDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutRestaurant(dineoutRestaurantInfoDecode, analyticsDecode, ctaDecode, widgetTypeDecode, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dineoutRestaurantInfoDecode = DineoutRestaurantInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                try {
                    widgetTypeDecode = DineoutRestaurant.WidgetType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                styleDecode = Style.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) obj;
        if (dineoutRestaurant.getInfo() != null) {
            DineoutRestaurantInfo.ADAPTER.encodeWithTag(protoWriter, 1, dineoutRestaurant.getInfo());
        }
        if (dineoutRestaurant.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, dineoutRestaurant.getAnalytics());
        }
        if (dineoutRestaurant.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, dineoutRestaurant.getCta());
        }
        if (!Intrinsics.e(dineoutRestaurant.getWidget_type(), DineoutRestaurant.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            DineoutRestaurant.WidgetType.ADAPTER.encodeWithTag(protoWriter, 4, dineoutRestaurant.getWidget_type());
        }
        if (dineoutRestaurant.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 5, dineoutRestaurant.getStyle());
        }
        protoWriter.writeBytes(dineoutRestaurant.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) obj;
        int iE = dineoutRestaurant.unknownFields().e();
        if (dineoutRestaurant.getInfo() != null) {
            iE += DineoutRestaurantInfo.ADAPTER.encodedSizeWithTag(1, dineoutRestaurant.getInfo());
        }
        if (dineoutRestaurant.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, dineoutRestaurant.getAnalytics());
        }
        if (dineoutRestaurant.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, dineoutRestaurant.getCta());
        }
        if (!Intrinsics.e(dineoutRestaurant.getWidget_type(), DineoutRestaurant.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iE += DineoutRestaurant.WidgetType.ADAPTER.encodedSizeWithTag(4, dineoutRestaurant.getWidget_type());
        }
        return dineoutRestaurant.getStyle() != null ? Style.ADAPTER.encodedSizeWithTag(5, dineoutRestaurant.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) obj;
        DineoutRestaurantInfo info = dineoutRestaurant.getInfo();
        DineoutRestaurantInfo dineoutRestaurantInfoRedact = info != null ? DineoutRestaurantInfo.ADAPTER.redact(info) : null;
        Analytics analytics = dineoutRestaurant.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = dineoutRestaurant.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Style style = dineoutRestaurant.getStyle();
        return DineoutRestaurant.a(dineoutRestaurant, dineoutRestaurantInfoRedact, analyticsRedact, ctaRedact, null, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d, 8);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) obj;
        reverseProtoWriter.writeBytes(dineoutRestaurant.unknownFields());
        if (dineoutRestaurant.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dineoutRestaurant.getStyle());
        }
        if (!Intrinsics.e(dineoutRestaurant.getWidget_type(), DineoutRestaurant.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            DineoutRestaurant.WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dineoutRestaurant.getWidget_type());
        }
        if (dineoutRestaurant.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dineoutRestaurant.getCta());
        }
        if (dineoutRestaurant.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dineoutRestaurant.getAnalytics());
        }
        if (dineoutRestaurant.getInfo() != null) {
            DineoutRestaurantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dineoutRestaurant.getInfo());
        }
    }
}
