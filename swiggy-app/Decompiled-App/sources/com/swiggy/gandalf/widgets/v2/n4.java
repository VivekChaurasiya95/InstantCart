package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        CountdownTimer.CountdownTimerStyle countdownTimerStyleDecode = null;
        long jLongValue = 0;
        long jLongValue2 = 0;
        Analytics analyticsDecode = null;
        Layout.ContainerStyle containerStyleDecode = null;
        float fFloatValue = 0.0f;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CountdownTimer(jLongValue, countdownTimerStyleDecode, analyticsDecode, fFloatValue, containerStyleDecode, jLongValue2, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 2:
                    countdownTimerStyleDecode = CountdownTimer.CountdownTimerStyle.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 5:
                    containerStyleDecode = Layout.ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 7:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CountdownTimer countdownTimer = (CountdownTimer) obj;
        if (countdownTimer.getStart_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(countdownTimer.getStart_time()));
        }
        if (countdownTimer.getStyle() != null) {
            CountdownTimer.CountdownTimerStyle.ADAPTER.encodeWithTag(protoWriter, 2, countdownTimer.getStyle());
        }
        if (countdownTimer.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, countdownTimer.getAnalytics());
        }
        if (!Float.valueOf(countdownTimer.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(countdownTimer.getItem_spacing()));
        }
        if (countdownTimer.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, countdownTimer.getContainer_style());
        }
        if (countdownTimer.getCountdown_end_show_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(countdownTimer.getCountdown_end_show_time()));
        }
        if (countdownTimer.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 7, countdownTimer.getItem_style());
        }
        protoWriter.writeBytes(countdownTimer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CountdownTimer countdownTimer = (CountdownTimer) obj;
        int iE = countdownTimer.unknownFields().e();
        if (countdownTimer.getStart_time() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(countdownTimer.getStart_time()));
        }
        if (countdownTimer.getStyle() != null) {
            iE += CountdownTimer.CountdownTimerStyle.ADAPTER.encodedSizeWithTag(2, countdownTimer.getStyle());
        }
        if (countdownTimer.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(3, countdownTimer.getAnalytics());
        }
        if (!Float.valueOf(countdownTimer.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(countdownTimer.getItem_spacing()));
        }
        if (countdownTimer.getContainer_style() != null) {
            iE += Layout.ContainerStyle.ADAPTER.encodedSizeWithTag(5, countdownTimer.getContainer_style());
        }
        if (countdownTimer.getCountdown_end_show_time() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(countdownTimer.getCountdown_end_show_time()));
        }
        return countdownTimer.getItem_style() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(7, countdownTimer.getItem_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CountdownTimer countdownTimer = (CountdownTimer) obj;
        CountdownTimer.CountdownTimerStyle style = countdownTimer.getStyle();
        CountdownTimer.CountdownTimerStyle countdownTimerStyleRedact = style != null ? CountdownTimer.CountdownTimerStyle.ADAPTER.redact(style) : null;
        Analytics analytics = countdownTimer.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Layout.ContainerStyle container_style = countdownTimer.getContainer_style();
        Layout.ContainerStyle containerStyleRedact = container_style != null ? Layout.ContainerStyle.ADAPTER.redact(container_style) : null;
        ImageInfoLayoutCard.ItemStyle item_style = countdownTimer.getItem_style();
        return CountdownTimer.a(countdownTimer, countdownTimerStyleRedact, analyticsRedact, containerStyleRedact, item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CountdownTimer countdownTimer = (CountdownTimer) obj;
        reverseProtoWriter.writeBytes(countdownTimer.unknownFields());
        if (countdownTimer.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, countdownTimer.getItem_style());
        }
        if (countdownTimer.getCountdown_end_show_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 6, Long.valueOf(countdownTimer.getCountdown_end_show_time()));
        }
        if (countdownTimer.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, countdownTimer.getContainer_style());
        }
        if (!Float.valueOf(countdownTimer.getItem_spacing()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(countdownTimer.getItem_spacing()));
        }
        if (countdownTimer.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, countdownTimer.getAnalytics());
        }
        if (countdownTimer.getStyle() != null) {
            CountdownTimer.CountdownTimerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, countdownTimer.getStyle());
        }
        if (countdownTimer.getStart_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(countdownTimer.getStart_time()));
        }
    }
}
