package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        Cta ctaDecode = null;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExpectationNotifierPopup(strDecode, strDecode2, strDecode3, iIntValue, fFloatValue, fFloatValue2, iIntValue2, iIntValue3, ctaDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 6:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 7:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 9:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ExpectationNotifierPopup expectationNotifierPopup = (ExpectationNotifierPopup) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(expectationNotifierPopup.getPopup_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, expectationNotifierPopup.getPopup_type());
        }
        if (!Intrinsics.e(expectationNotifierPopup.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, expectationNotifierPopup.getId());
        }
        if (!Intrinsics.e(expectationNotifierPopup.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, expectationNotifierPopup.getImage_url());
        }
        if (expectationNotifierPopup.getMax_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(expectationNotifierPopup.getMax_count()));
        }
        if (!Float.valueOf(expectationNotifierPopup.getAspect_ratio()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(expectationNotifierPopup.getAspect_ratio()));
        }
        if (!Float.valueOf(expectationNotifierPopup.getWidth_ratio()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(expectationNotifierPopup.getWidth_ratio()));
        }
        if (expectationNotifierPopup.getHorizontal_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(expectationNotifierPopup.getHorizontal_margin()));
        }
        if (expectationNotifierPopup.getVertical_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(expectationNotifierPopup.getVertical_margin()));
        }
        if (expectationNotifierPopup.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 9, expectationNotifierPopup.getCta());
        }
        if (!Intrinsics.e(expectationNotifierPopup.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, expectationNotifierPopup.getBg_color());
        }
        protoWriter.writeBytes(expectationNotifierPopup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExpectationNotifierPopup expectationNotifierPopup = (ExpectationNotifierPopup) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = expectationNotifierPopup.unknownFields().e();
        if (!Intrinsics.e(expectationNotifierPopup.getPopup_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, expectationNotifierPopup.getPopup_type());
        }
        if (!Intrinsics.e(expectationNotifierPopup.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, expectationNotifierPopup.getId());
        }
        if (!Intrinsics.e(expectationNotifierPopup.getImage_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, expectationNotifierPopup.getImage_url());
        }
        if (expectationNotifierPopup.getMax_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(expectationNotifierPopup.getMax_count()));
        }
        if (!Float.valueOf(expectationNotifierPopup.getAspect_ratio()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(expectationNotifierPopup.getAspect_ratio()));
        }
        if (!Float.valueOf(expectationNotifierPopup.getWidth_ratio()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(expectationNotifierPopup.getWidth_ratio()));
        }
        if (expectationNotifierPopup.getHorizontal_margin() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(expectationNotifierPopup.getHorizontal_margin()));
        }
        if (expectationNotifierPopup.getVertical_margin() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(expectationNotifierPopup.getVertical_margin()));
        }
        if (expectationNotifierPopup.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(9, expectationNotifierPopup.getCta());
        }
        return !Intrinsics.e(expectationNotifierPopup.getBg_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(10, expectationNotifierPopup.getBg_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ExpectationNotifierPopup expectationNotifierPopup = (ExpectationNotifierPopup) obj;
        Cta cta = expectationNotifierPopup.getCta();
        return ExpectationNotifierPopup.a(expectationNotifierPopup, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExpectationNotifierPopup expectationNotifierPopup = (ExpectationNotifierPopup) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(expectationNotifierPopup.unknownFields());
        if (!Intrinsics.e(expectationNotifierPopup.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, expectationNotifierPopup.getBg_color());
        }
        if (expectationNotifierPopup.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 9, expectationNotifierPopup.getCta());
        }
        if (expectationNotifierPopup.getVertical_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(expectationNotifierPopup.getVertical_margin()));
        }
        if (expectationNotifierPopup.getHorizontal_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(expectationNotifierPopup.getHorizontal_margin()));
        }
        if (!Float.valueOf(expectationNotifierPopup.getWidth_ratio()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(expectationNotifierPopup.getWidth_ratio()));
        }
        if (!Float.valueOf(expectationNotifierPopup.getAspect_ratio()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(expectationNotifierPopup.getAspect_ratio()));
        }
        if (expectationNotifierPopup.getMax_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(expectationNotifierPopup.getMax_count()));
        }
        if (!Intrinsics.e(expectationNotifierPopup.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, expectationNotifierPopup.getImage_url());
        }
        if (!Intrinsics.e(expectationNotifierPopup.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, expectationNotifierPopup.getId());
        }
        if (Intrinsics.e(expectationNotifierPopup.getPopup_type(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, expectationNotifierPopup.getPopup_type());
    }
}
