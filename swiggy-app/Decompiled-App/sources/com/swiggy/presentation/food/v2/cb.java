package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ShowAllOutlet(strDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ShowAllOutlet showAllOutlet = (ShowAllOutlet) obj;
        if (!Intrinsics.e(showAllOutlet.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, showAllOutlet.getTitle());
        }
        if (showAllOutlet.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, showAllOutlet.getAnalytics());
        }
        protoWriter.writeBytes(showAllOutlet.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ShowAllOutlet showAllOutlet = (ShowAllOutlet) obj;
        int iE = showAllOutlet.unknownFields().e();
        if (!Intrinsics.e(showAllOutlet.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, showAllOutlet.getTitle());
        }
        return showAllOutlet.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(2, showAllOutlet.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ShowAllOutlet showAllOutlet = (ShowAllOutlet) obj;
        Analytics analytics = showAllOutlet.getAnalytics();
        return ShowAllOutlet.a(showAllOutlet, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ShowAllOutlet showAllOutlet = (ShowAllOutlet) obj;
        reverseProtoWriter.writeBytes(showAllOutlet.unknownFields());
        if (showAllOutlet.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, showAllOutlet.getAnalytics());
        }
        if (Intrinsics.e(showAllOutlet.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, showAllOutlet.getTitle());
    }
}
