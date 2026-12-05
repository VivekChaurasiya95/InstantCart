package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BorderStyleV2(strDecode, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 3:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 4:
                    fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 5:
                    fFloatValue4 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 6:
                    fFloatValue5 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BorderStyleV2 borderStyleV2 = (BorderStyleV2) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(borderStyleV2.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, borderStyleV2.getColor());
        }
        if (!Float.valueOf(borderStyleV2.getHeight()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(borderStyleV2.getHeight()));
        }
        if (!Float.valueOf(borderStyleV2.getOpacity()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(borderStyleV2.getOpacity()));
        }
        if (!Float.valueOf(borderStyleV2.getBlur_value()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(borderStyleV2.getBlur_value()));
        }
        if (!Float.valueOf(borderStyleV2.getGap()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(borderStyleV2.getGap()));
        }
        if (!Float.valueOf(borderStyleV2.getRadius()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(borderStyleV2.getRadius()));
        }
        if (!Intrinsics.e(borderStyleV2.getUnselected_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, borderStyleV2.getUnselected_color());
        }
        protoWriter.writeBytes(borderStyleV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BorderStyleV2 borderStyleV2 = (BorderStyleV2) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = borderStyleV2.unknownFields().e();
        if (!Intrinsics.e(borderStyleV2.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, borderStyleV2.getColor());
        }
        if (!Float.valueOf(borderStyleV2.getHeight()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(borderStyleV2.getHeight()));
        }
        if (!Float.valueOf(borderStyleV2.getOpacity()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(borderStyleV2.getOpacity()));
        }
        if (!Float.valueOf(borderStyleV2.getBlur_value()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(borderStyleV2.getBlur_value()));
        }
        if (!Float.valueOf(borderStyleV2.getGap()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(borderStyleV2.getGap()));
        }
        if (!Float.valueOf(borderStyleV2.getRadius()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(borderStyleV2.getRadius()));
        }
        return !Intrinsics.e(borderStyleV2.getUnselected_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, borderStyleV2.getUnselected_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BorderStyleV2.a((BorderStyleV2) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BorderStyleV2 borderStyleV2 = (BorderStyleV2) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(borderStyleV2.unknownFields());
        if (!Intrinsics.e(borderStyleV2.getUnselected_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, borderStyleV2.getUnselected_color());
        }
        if (!Float.valueOf(borderStyleV2.getRadius()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(borderStyleV2.getRadius()));
        }
        if (!Float.valueOf(borderStyleV2.getGap()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(borderStyleV2.getGap()));
        }
        if (!Float.valueOf(borderStyleV2.getBlur_value()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(borderStyleV2.getBlur_value()));
        }
        if (!Float.valueOf(borderStyleV2.getOpacity()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(borderStyleV2.getOpacity()));
        }
        if (!Float.valueOf(borderStyleV2.getHeight()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(borderStyleV2.getHeight()));
        }
        if (Intrinsics.e(borderStyleV2.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, borderStyleV2.getColor());
    }
}
