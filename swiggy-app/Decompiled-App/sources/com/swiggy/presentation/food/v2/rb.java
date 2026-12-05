package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Layout.CornerRadius cornerRadiusDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidget.TabStyle.BarConfig(strDecode, fFloatValue, cornerRadiusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidget.TabStyle.BarConfig barConfig = (StackedWidget.TabStyle.BarConfig) obj;
        if (!Intrinsics.e(barConfig.getBar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, barConfig.getBar_color());
        }
        if (!Float.valueOf(barConfig.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(barConfig.getHeight()));
        }
        if (barConfig.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 3, barConfig.getCorner_radius());
        }
        protoWriter.writeBytes(barConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidget.TabStyle.BarConfig barConfig = (StackedWidget.TabStyle.BarConfig) obj;
        int iE = barConfig.unknownFields().e();
        if (!Intrinsics.e(barConfig.getBar_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, barConfig.getBar_color());
        }
        if (!Float.valueOf(barConfig.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(barConfig.getHeight()));
        }
        return barConfig.getCorner_radius() != null ? Layout.CornerRadius.ADAPTER.encodedSizeWithTag(3, barConfig.getCorner_radius()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidget.TabStyle.BarConfig barConfig = (StackedWidget.TabStyle.BarConfig) obj;
        Layout.CornerRadius corner_radius = barConfig.getCorner_radius();
        return StackedWidget.TabStyle.BarConfig.a(barConfig, corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidget.TabStyle.BarConfig barConfig = (StackedWidget.TabStyle.BarConfig) obj;
        reverseProtoWriter.writeBytes(barConfig.unknownFields());
        if (barConfig.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 3, barConfig.getCorner_radius());
        }
        if (!Float.valueOf(barConfig.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(barConfig.getHeight()));
        }
        if (Intrinsics.e(barConfig.getBar_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, barConfig.getBar_color());
    }
}
