package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        float fFloatValue6 = 0.0f;
        float fFloatValue7 = 0.0f;
        float fFloatValue8 = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.CustomStyle(fFloatValue, fFloatValue2, strDecode, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 2:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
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
                    fFloatValue6 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 8:
                    fFloatValue7 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 9:
                    fFloatValue8 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.CustomStyle customStyle = (Layout.CustomStyle) obj;
        Float fValueOf = Float.valueOf(customStyle.getMargin_left());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, Float.valueOf(customStyle.getMargin_left()));
        }
        if (!Float.valueOf(customStyle.getMargin_right()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(customStyle.getMargin_right()));
        }
        if (!Intrinsics.e(customStyle.getWidth(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, customStyle.getWidth());
        }
        if (!Float.valueOf(customStyle.getMargin_top()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(customStyle.getMargin_top()));
        }
        if (!Float.valueOf(customStyle.getMargin_bottom()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(customStyle.getMargin_bottom()));
        }
        if (!Float.valueOf(customStyle.getPadding_left()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(customStyle.getPadding_left()));
        }
        if (!Float.valueOf(customStyle.getPadding_right()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 7, Float.valueOf(customStyle.getPadding_right()));
        }
        if (!Float.valueOf(customStyle.getPadding_top()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, Float.valueOf(customStyle.getPadding_top()));
        }
        if (!Float.valueOf(customStyle.getPadding_bottom()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 9, Float.valueOf(customStyle.getPadding_bottom()));
        }
        protoWriter.writeBytes(customStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.CustomStyle customStyle = (Layout.CustomStyle) obj;
        int iE = customStyle.unknownFields().e();
        Float fValueOf = Float.valueOf(customStyle.getMargin_left());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(1, Float.valueOf(customStyle.getMargin_left()));
        }
        if (!Float.valueOf(customStyle.getMargin_right()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(customStyle.getMargin_right()));
        }
        if (!Intrinsics.e(customStyle.getWidth(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, customStyle.getWidth());
        }
        if (!Float.valueOf(customStyle.getMargin_top()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(customStyle.getMargin_top()));
        }
        if (!Float.valueOf(customStyle.getMargin_bottom()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(customStyle.getMargin_bottom()));
        }
        if (!Float.valueOf(customStyle.getPadding_left()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(customStyle.getPadding_left()));
        }
        if (!Float.valueOf(customStyle.getPadding_right()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(7, Float.valueOf(customStyle.getPadding_right()));
        }
        if (!Float.valueOf(customStyle.getPadding_top()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(8, Float.valueOf(customStyle.getPadding_top()));
        }
        return !Float.valueOf(customStyle.getPadding_bottom()).equals(fValueOf2) ? ProtoAdapter.FLOAT.encodedSizeWithTag(9, Float.valueOf(customStyle.getPadding_bottom())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Layout.CustomStyle.a((Layout.CustomStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.CustomStyle customStyle = (Layout.CustomStyle) obj;
        reverseProtoWriter.writeBytes(customStyle.unknownFields());
        Float fValueOf = Float.valueOf(customStyle.getPadding_bottom());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 9, Float.valueOf(customStyle.getPadding_bottom()));
        }
        if (!Float.valueOf(customStyle.getPadding_top()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 8, Float.valueOf(customStyle.getPadding_top()));
        }
        if (!Float.valueOf(customStyle.getPadding_right()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 7, Float.valueOf(customStyle.getPadding_right()));
        }
        if (!Float.valueOf(customStyle.getPadding_left()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(customStyle.getPadding_left()));
        }
        if (!Float.valueOf(customStyle.getMargin_bottom()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(customStyle.getMargin_bottom()));
        }
        if (!Float.valueOf(customStyle.getMargin_top()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(customStyle.getMargin_top()));
        }
        if (!Intrinsics.e(customStyle.getWidth(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, customStyle.getWidth());
        }
        if (!Float.valueOf(customStyle.getMargin_right()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(customStyle.getMargin_right()));
        }
        if (Float.valueOf(customStyle.getMargin_left()).equals(fValueOf2)) {
            return;
        }
        ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 1, Float.valueOf(customStyle.getMargin_left()));
    }
}
