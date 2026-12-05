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
public final class tb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Layout.CornerRadius cornerRadiusDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidget.TabStyle.ProgressBarConfig(iIntValue, iIntValue2, strDecode, strDecode2, cornerRadiusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidget.TabStyle.ProgressBarConfig progressBarConfig = (StackedWidget.TabStyle.ProgressBarConfig) obj;
        if (progressBarConfig.getTimer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(progressBarConfig.getTimer()));
        }
        if (progressBarConfig.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(progressBarConfig.getHeight()));
        }
        if (!Intrinsics.e(progressBarConfig.getBar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, progressBarConfig.getBar_color());
        }
        if (!Intrinsics.e(progressBarConfig.getTrack_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, progressBarConfig.getTrack_color());
        }
        if (progressBarConfig.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 5, progressBarConfig.getCorner_radius());
        }
        protoWriter.writeBytes(progressBarConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidget.TabStyle.ProgressBarConfig progressBarConfig = (StackedWidget.TabStyle.ProgressBarConfig) obj;
        int iE = progressBarConfig.unknownFields().e();
        if (progressBarConfig.getTimer() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(progressBarConfig.getTimer()));
        }
        if (progressBarConfig.getHeight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(progressBarConfig.getHeight()));
        }
        if (!Intrinsics.e(progressBarConfig.getBar_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, progressBarConfig.getBar_color());
        }
        if (!Intrinsics.e(progressBarConfig.getTrack_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, progressBarConfig.getTrack_color());
        }
        return progressBarConfig.getCorner_radius() != null ? Layout.CornerRadius.ADAPTER.encodedSizeWithTag(5, progressBarConfig.getCorner_radius()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidget.TabStyle.ProgressBarConfig progressBarConfig = (StackedWidget.TabStyle.ProgressBarConfig) obj;
        Layout.CornerRadius corner_radius = progressBarConfig.getCorner_radius();
        return StackedWidget.TabStyle.ProgressBarConfig.a(progressBarConfig, corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidget.TabStyle.ProgressBarConfig progressBarConfig = (StackedWidget.TabStyle.ProgressBarConfig) obj;
        reverseProtoWriter.writeBytes(progressBarConfig.unknownFields());
        if (progressBarConfig.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 5, progressBarConfig.getCorner_radius());
        }
        if (!Intrinsics.e(progressBarConfig.getTrack_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, progressBarConfig.getTrack_color());
        }
        if (!Intrinsics.e(progressBarConfig.getBar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, progressBarConfig.getBar_color());
        }
        if (progressBarConfig.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(progressBarConfig.getHeight()));
        }
        if (progressBarConfig.getTimer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(progressBarConfig.getTimer()));
        }
    }
}
