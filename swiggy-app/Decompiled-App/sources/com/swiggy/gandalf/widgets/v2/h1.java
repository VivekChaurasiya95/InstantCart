package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends ProtoAdapter {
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
                return new BorderStyle(strDecode, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        BorderStyle borderStyle = (BorderStyle) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(borderStyle.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, borderStyle.getColor());
        }
        if (!Float.valueOf(borderStyle.getHeight()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(borderStyle.getHeight()));
        }
        if (!Float.valueOf(borderStyle.getOpacity()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(borderStyle.getOpacity()));
        }
        if (!Float.valueOf(borderStyle.getBlur_value()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(borderStyle.getBlur_value()));
        }
        if (!Float.valueOf(borderStyle.getGap()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(borderStyle.getGap()));
        }
        if (!Float.valueOf(borderStyle.getRadius()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(borderStyle.getRadius()));
        }
        if (!Intrinsics.e(borderStyle.getUnselected_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, borderStyle.getUnselected_color());
        }
        protoWriter.writeBytes(borderStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BorderStyle borderStyle = (BorderStyle) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = borderStyle.unknownFields().e();
        if (!Intrinsics.e(borderStyle.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, borderStyle.getColor());
        }
        if (!Float.valueOf(borderStyle.getHeight()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(borderStyle.getHeight()));
        }
        if (!Float.valueOf(borderStyle.getOpacity()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(borderStyle.getOpacity()));
        }
        if (!Float.valueOf(borderStyle.getBlur_value()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(borderStyle.getBlur_value()));
        }
        if (!Float.valueOf(borderStyle.getGap()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(borderStyle.getGap()));
        }
        if (!Float.valueOf(borderStyle.getRadius()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(borderStyle.getRadius()));
        }
        return !Intrinsics.e(borderStyle.getUnselected_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, borderStyle.getUnselected_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BorderStyle.a((BorderStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BorderStyle borderStyle = (BorderStyle) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(borderStyle.unknownFields());
        if (!Intrinsics.e(borderStyle.getUnselected_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, borderStyle.getUnselected_color());
        }
        if (!Float.valueOf(borderStyle.getRadius()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(borderStyle.getRadius()));
        }
        if (!Float.valueOf(borderStyle.getGap()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(borderStyle.getGap()));
        }
        if (!Float.valueOf(borderStyle.getBlur_value()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(borderStyle.getBlur_value()));
        }
        if (!Float.valueOf(borderStyle.getOpacity()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(borderStyle.getOpacity()));
        }
        if (!Float.valueOf(borderStyle.getHeight()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(borderStyle.getHeight()));
        }
        if (Intrinsics.e(borderStyle.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, borderStyle.getColor());
    }
}
