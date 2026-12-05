package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        ReelWidget.Header headerDecode = null;
        GridWidget gridWidgetDecode = null;
        Analytics analyticsDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelWidget(strDecode, strDecode3, strDecode2, headerDecode, gridWidgetDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    headerDecode = ReelWidget.Header.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    gridWidgetDecode = GridWidget.ADAPTER.decode(protoReader);
                    break;
                case 6:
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
        ReelWidget reelWidget = (ReelWidget) obj;
        if (!Intrinsics.e(reelWidget.getReel_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, reelWidget.getReel_id());
        }
        if (!Intrinsics.e(reelWidget.getVideo_path(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, reelWidget.getVideo_path());
        }
        if (!Intrinsics.e(reelWidget.getThumbnail_path(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, reelWidget.getThumbnail_path());
        }
        if (reelWidget.getHeader_() != null) {
            ReelWidget.Header.ADAPTER.encodeWithTag(protoWriter, 4, reelWidget.getHeader_());
        }
        if (reelWidget.getGrid() != null) {
            GridWidget.ADAPTER.encodeWithTag(protoWriter, 5, reelWidget.getGrid());
        }
        if (reelWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, reelWidget.getAnalytics());
        }
        protoWriter.writeBytes(reelWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelWidget reelWidget = (ReelWidget) obj;
        int iE = reelWidget.unknownFields().e();
        if (!Intrinsics.e(reelWidget.getReel_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, reelWidget.getReel_id());
        }
        if (!Intrinsics.e(reelWidget.getVideo_path(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, reelWidget.getVideo_path());
        }
        if (!Intrinsics.e(reelWidget.getThumbnail_path(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, reelWidget.getThumbnail_path());
        }
        if (reelWidget.getHeader_() != null) {
            iE += ReelWidget.Header.ADAPTER.encodedSizeWithTag(4, reelWidget.getHeader_());
        }
        if (reelWidget.getGrid() != null) {
            iE += GridWidget.ADAPTER.encodedSizeWithTag(5, reelWidget.getGrid());
        }
        return reelWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, reelWidget.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReelWidget reelWidget = (ReelWidget) obj;
        ReelWidget.Header header_ = reelWidget.getHeader_();
        ReelWidget.Header headerRedact = header_ != null ? ReelWidget.Header.ADAPTER.redact(header_) : null;
        GridWidget grid = reelWidget.getGrid();
        GridWidget gridWidgetRedact = grid != null ? GridWidget.ADAPTER.redact(grid) : null;
        Analytics analytics = reelWidget.getAnalytics();
        return ReelWidget.a(reelWidget, headerRedact, gridWidgetRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelWidget reelWidget = (ReelWidget) obj;
        reverseProtoWriter.writeBytes(reelWidget.unknownFields());
        if (reelWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, reelWidget.getAnalytics());
        }
        if (reelWidget.getGrid() != null) {
            GridWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 5, reelWidget.getGrid());
        }
        if (reelWidget.getHeader_() != null) {
            ReelWidget.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 4, reelWidget.getHeader_());
        }
        if (!Intrinsics.e(reelWidget.getThumbnail_path(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, reelWidget.getThumbnail_path());
        }
        if (!Intrinsics.e(reelWidget.getVideo_path(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, reelWidget.getVideo_path());
        }
        if (Intrinsics.e(reelWidget.getReel_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, reelWidget.getReel_id());
    }
}
