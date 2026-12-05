package com.swiggy.im.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemWidget.ViewType viewTypeDecode = ItemWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        double dDoubleValue = 0.0d;
        Item itemDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemWidget(itemDecode, analyticsDecode, viewTypeDecode, zBooleanValue, dDoubleValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemDecode = Item.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    viewTypeDecode = ItemWidget.ViewType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemWidget itemWidget = (ItemWidget) obj;
        if (itemWidget.getItem() != null) {
            Item.ADAPTER.encodeWithTag(protoWriter, 1, itemWidget.getItem());
        }
        if (itemWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, itemWidget.getAnalytics());
        }
        if (!Intrinsics.e(itemWidget.getView_type(), ItemWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemWidget.ViewType.ADAPTER.encodeWithTag(protoWriter, 3, itemWidget.getView_type());
        }
        if (itemWidget.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(itemWidget.getIs_available()));
        }
        if (!Double.valueOf(itemWidget.getCart_quantity()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 5, Double.valueOf(itemWidget.getCart_quantity()));
        }
        protoWriter.writeBytes(itemWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemWidget itemWidget = (ItemWidget) obj;
        int iE = itemWidget.unknownFields().e();
        if (itemWidget.getItem() != null) {
            iE += Item.ADAPTER.encodedSizeWithTag(1, itemWidget.getItem());
        }
        if (itemWidget.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, itemWidget.getAnalytics());
        }
        if (!Intrinsics.e(itemWidget.getView_type(), ItemWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += ItemWidget.ViewType.ADAPTER.encodedSizeWithTag(3, itemWidget.getView_type());
        }
        if (itemWidget.getIs_available()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(itemWidget.getIs_available()));
        }
        return !Double.valueOf(itemWidget.getCart_quantity()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(5, Double.valueOf(itemWidget.getCart_quantity())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemWidget itemWidget = (ItemWidget) obj;
        Item item = itemWidget.getItem();
        Item itemRedact = item != null ? Item.ADAPTER.redact(item) : null;
        Analytics analytics = itemWidget.getAnalytics();
        return ItemWidget.a(itemWidget, itemRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemWidget itemWidget = (ItemWidget) obj;
        reverseProtoWriter.writeBytes(itemWidget.unknownFields());
        if (!Double.valueOf(itemWidget.getCart_quantity()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 5, Double.valueOf(itemWidget.getCart_quantity()));
        }
        if (itemWidget.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(itemWidget.getIs_available()));
        }
        if (!Intrinsics.e(itemWidget.getView_type(), ItemWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemWidget.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemWidget.getView_type());
        }
        if (itemWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemWidget.getAnalytics());
        }
        if (itemWidget.getItem() != null) {
            Item.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemWidget.getItem());
        }
    }
}
