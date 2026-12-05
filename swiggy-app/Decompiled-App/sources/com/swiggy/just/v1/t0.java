package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.LoudCallout(stylizedTextDecode, strDecode, strDecode2, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.LoudCallout loudCallout = (Variation.LoudCallout) obj;
        if (loudCallout.getText() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, loudCallout.getText());
        }
        if (!Intrinsics.e(loudCallout.getEnd_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, loudCallout.getEnd_image_id());
        }
        if (!Intrinsics.e(loudCallout.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, loudCallout.getBackground_color());
        }
        if (loudCallout.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, loudCallout.getAnalytics());
        }
        protoWriter.writeBytes(loudCallout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.LoudCallout loudCallout = (Variation.LoudCallout) obj;
        int iE = loudCallout.unknownFields().e();
        if (loudCallout.getText() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, loudCallout.getText());
        }
        if (!Intrinsics.e(loudCallout.getEnd_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, loudCallout.getEnd_image_id());
        }
        if (!Intrinsics.e(loudCallout.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, loudCallout.getBackground_color());
        }
        return loudCallout.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(4, loudCallout.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.LoudCallout loudCallout = (Variation.LoudCallout) obj;
        StylizedText text = loudCallout.getText();
        StylizedText stylizedTextRedact = text != null ? StylizedText.ADAPTER.redact(text) : null;
        Analytics analytics = loudCallout.getAnalytics();
        return Variation.LoudCallout.a(loudCallout, stylizedTextRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.LoudCallout loudCallout = (Variation.LoudCallout) obj;
        reverseProtoWriter.writeBytes(loudCallout.unknownFields());
        if (loudCallout.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, loudCallout.getAnalytics());
        }
        if (!Intrinsics.e(loudCallout.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, loudCallout.getBackground_color());
        }
        if (!Intrinsics.e(loudCallout.getEnd_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, loudCallout.getEnd_image_id());
        }
        if (loudCallout.getText() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, loudCallout.getText());
        }
    }
}
