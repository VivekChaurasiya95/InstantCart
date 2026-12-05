package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        FloatingActionWidget.Icon iconDecode = null;
        Cta ctaDecode = null;
        TextInfo textInfoDecode = null;
        Analytics analyticsDecode = null;
        float fFloatValue = 0.0f;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FloatingActionWidget.Item(strDecode, strDecode2, strDecode3, iconDecode, ctaDecode, fFloatValue, textInfoDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    iconDecode = FloatingActionWidget.Icon.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 7:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingActionWidget.Item item = (FloatingActionWidget.Item) obj;
        if (!Intrinsics.e(item.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, item.getId());
        }
        if (!Intrinsics.e(item.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, item.getName());
        }
        if (!Intrinsics.e(item.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, item.getLabel());
        }
        if (item.getIcon() != null) {
            FloatingActionWidget.Icon.ADAPTER.encodeWithTag(protoWriter, 4, item.getIcon());
        }
        if (item.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, item.getCta());
        }
        if (!Float.valueOf(item.getAngle()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(item.getAngle()));
        }
        if (item.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 7, item.getText());
        }
        if (item.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, item.getAnalytics());
        }
        protoWriter.writeBytes(item.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingActionWidget.Item item = (FloatingActionWidget.Item) obj;
        int iE = item.unknownFields().e();
        if (!Intrinsics.e(item.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, item.getId());
        }
        if (!Intrinsics.e(item.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, item.getName());
        }
        if (!Intrinsics.e(item.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, item.getLabel());
        }
        if (item.getIcon() != null) {
            iE += FloatingActionWidget.Icon.ADAPTER.encodedSizeWithTag(4, item.getIcon());
        }
        if (item.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, item.getCta());
        }
        if (!Float.valueOf(item.getAngle()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(item.getAngle()));
        }
        if (item.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(7, item.getText());
        }
        return item.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(8, item.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FloatingActionWidget.Item item = (FloatingActionWidget.Item) obj;
        FloatingActionWidget.Icon icon = item.getIcon();
        FloatingActionWidget.Icon iconRedact = icon != null ? FloatingActionWidget.Icon.ADAPTER.redact(icon) : null;
        Cta cta = item.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        TextInfo text = item.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        Analytics analytics = item.getAnalytics();
        return FloatingActionWidget.Item.a(item, iconRedact, ctaRedact, textInfoRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingActionWidget.Item item = (FloatingActionWidget.Item) obj;
        reverseProtoWriter.writeBytes(item.unknownFields());
        if (item.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, item.getAnalytics());
        }
        if (item.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, item.getText());
        }
        if (!Float.valueOf(item.getAngle()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(item.getAngle()));
        }
        if (item.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, item.getCta());
        }
        if (item.getIcon() != null) {
            FloatingActionWidget.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 4, item.getIcon());
        }
        if (!Intrinsics.e(item.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, item.getLabel());
        }
        if (!Intrinsics.e(item.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, item.getName());
        }
        if (Intrinsics.e(item.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, item.getId());
    }
}
