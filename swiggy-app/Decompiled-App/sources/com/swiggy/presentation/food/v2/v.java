package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LinearGradient linearGradientDecode = null;
        boolean zBooleanValue = false;
        float fFloatValue = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BackgroundImageOverlayInfo(zBooleanValue, strDecode, fFloatValue, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = (BackgroundImageOverlayInfo) obj;
        if (backgroundImageOverlayInfo.getAdd_overlay()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(backgroundImageOverlayInfo.getAdd_overlay()));
        }
        if (!Intrinsics.e(backgroundImageOverlayInfo.getHex_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, backgroundImageOverlayInfo.getHex_colour());
        }
        if (!Float.valueOf(backgroundImageOverlayInfo.getTranslucent_percentage()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(backgroundImageOverlayInfo.getTranslucent_percentage()));
        }
        if (backgroundImageOverlayInfo.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, backgroundImageOverlayInfo.getGradient());
        }
        protoWriter.writeBytes(backgroundImageOverlayInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = (BackgroundImageOverlayInfo) obj;
        int iE = backgroundImageOverlayInfo.unknownFields().e();
        if (backgroundImageOverlayInfo.getAdd_overlay()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(backgroundImageOverlayInfo.getAdd_overlay()));
        }
        if (!Intrinsics.e(backgroundImageOverlayInfo.getHex_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, backgroundImageOverlayInfo.getHex_colour());
        }
        if (!Float.valueOf(backgroundImageOverlayInfo.getTranslucent_percentage()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(backgroundImageOverlayInfo.getTranslucent_percentage()));
        }
        return backgroundImageOverlayInfo.getGradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(4, backgroundImageOverlayInfo.getGradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = (BackgroundImageOverlayInfo) obj;
        LinearGradient gradient = backgroundImageOverlayInfo.getGradient();
        return BackgroundImageOverlayInfo.a(backgroundImageOverlayInfo, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = (BackgroundImageOverlayInfo) obj;
        reverseProtoWriter.writeBytes(backgroundImageOverlayInfo.unknownFields());
        if (backgroundImageOverlayInfo.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, backgroundImageOverlayInfo.getGradient());
        }
        if (!Float.valueOf(backgroundImageOverlayInfo.getTranslucent_percentage()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(backgroundImageOverlayInfo.getTranslucent_percentage()));
        }
        if (!Intrinsics.e(backgroundImageOverlayInfo.getHex_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, backgroundImageOverlayInfo.getHex_colour());
        }
        if (backgroundImageOverlayInfo.getAdd_overlay()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(backgroundImageOverlayInfo.getAdd_overlay()));
        }
    }
}
