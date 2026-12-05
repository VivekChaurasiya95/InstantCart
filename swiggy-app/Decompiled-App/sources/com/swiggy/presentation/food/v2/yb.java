package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfoDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetDinersoneRestaurant(stackedWidgetDinersoneRestaurantInfoDecode, analyticsDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stackedWidgetDinersoneRestaurantInfoDecode = StackedWidgetDinersoneRestaurantInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetDinersoneRestaurant stackedWidgetDinersoneRestaurant = (StackedWidgetDinersoneRestaurant) obj;
        if (stackedWidgetDinersoneRestaurant.getInfo() != null) {
            StackedWidgetDinersoneRestaurantInfo.ADAPTER.encodeWithTag(protoWriter, 1, stackedWidgetDinersoneRestaurant.getInfo());
        }
        if (stackedWidgetDinersoneRestaurant.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, stackedWidgetDinersoneRestaurant.getAnalytics());
        }
        if (stackedWidgetDinersoneRestaurant.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, stackedWidgetDinersoneRestaurant.getCta());
        }
        protoWriter.writeBytes(stackedWidgetDinersoneRestaurant.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetDinersoneRestaurant stackedWidgetDinersoneRestaurant = (StackedWidgetDinersoneRestaurant) obj;
        int iE = stackedWidgetDinersoneRestaurant.unknownFields().e();
        if (stackedWidgetDinersoneRestaurant.getInfo() != null) {
            iE += StackedWidgetDinersoneRestaurantInfo.ADAPTER.encodedSizeWithTag(1, stackedWidgetDinersoneRestaurant.getInfo());
        }
        if (stackedWidgetDinersoneRestaurant.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, stackedWidgetDinersoneRestaurant.getAnalytics());
        }
        return stackedWidgetDinersoneRestaurant.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, stackedWidgetDinersoneRestaurant.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetDinersoneRestaurant stackedWidgetDinersoneRestaurant = (StackedWidgetDinersoneRestaurant) obj;
        StackedWidgetDinersoneRestaurantInfo info = stackedWidgetDinersoneRestaurant.getInfo();
        StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfoRedact = info != null ? StackedWidgetDinersoneRestaurantInfo.ADAPTER.redact(info) : null;
        Analytics analytics = stackedWidgetDinersoneRestaurant.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = stackedWidgetDinersoneRestaurant.getCta();
        return new StackedWidgetDinersoneRestaurant(stackedWidgetDinersoneRestaurantInfoRedact, analyticsRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetDinersoneRestaurant stackedWidgetDinersoneRestaurant = (StackedWidgetDinersoneRestaurant) obj;
        reverseProtoWriter.writeBytes(stackedWidgetDinersoneRestaurant.unknownFields());
        if (stackedWidgetDinersoneRestaurant.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedWidgetDinersoneRestaurant.getCta());
        }
        if (stackedWidgetDinersoneRestaurant.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stackedWidgetDinersoneRestaurant.getAnalytics());
        }
        if (stackedWidgetDinersoneRestaurant.getInfo() != null) {
            StackedWidgetDinersoneRestaurantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackedWidgetDinersoneRestaurant.getInfo());
        }
    }
}
