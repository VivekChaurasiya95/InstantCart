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
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LinearGradient linearGradientDecode = null;
        LinearGradient linearGradientDecode2 = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BrandLabelPresentationConfig(strDecode, linearGradientDecode, strDecode2, linearGradientDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode2 = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BrandLabelPresentationConfig brandLabelPresentationConfig = (BrandLabelPresentationConfig) obj;
        if (!Intrinsics.e(brandLabelPresentationConfig.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, brandLabelPresentationConfig.getText_color());
        }
        if (brandLabelPresentationConfig.getStroke_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 2, brandLabelPresentationConfig.getStroke_gradient());
        }
        if (!Intrinsics.e(brandLabelPresentationConfig.getBrand_label_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, brandLabelPresentationConfig.getBrand_label_text());
        }
        if (brandLabelPresentationConfig.getBg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, brandLabelPresentationConfig.getBg_gradient());
        }
        protoWriter.writeBytes(brandLabelPresentationConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BrandLabelPresentationConfig brandLabelPresentationConfig = (BrandLabelPresentationConfig) obj;
        int iE = brandLabelPresentationConfig.unknownFields().e();
        if (!Intrinsics.e(brandLabelPresentationConfig.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, brandLabelPresentationConfig.getText_color());
        }
        if (brandLabelPresentationConfig.getStroke_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(2, brandLabelPresentationConfig.getStroke_gradient());
        }
        if (!Intrinsics.e(brandLabelPresentationConfig.getBrand_label_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, brandLabelPresentationConfig.getBrand_label_text());
        }
        return brandLabelPresentationConfig.getBg_gradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(4, brandLabelPresentationConfig.getBg_gradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BrandLabelPresentationConfig brandLabelPresentationConfig = (BrandLabelPresentationConfig) obj;
        LinearGradient stroke_gradient = brandLabelPresentationConfig.getStroke_gradient();
        LinearGradient linearGradientRedact = stroke_gradient != null ? LinearGradient.ADAPTER.redact(stroke_gradient) : null;
        LinearGradient bg_gradient = brandLabelPresentationConfig.getBg_gradient();
        return BrandLabelPresentationConfig.a(brandLabelPresentationConfig, linearGradientRedact, bg_gradient != null ? LinearGradient.ADAPTER.redact(bg_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BrandLabelPresentationConfig brandLabelPresentationConfig = (BrandLabelPresentationConfig) obj;
        reverseProtoWriter.writeBytes(brandLabelPresentationConfig.unknownFields());
        if (brandLabelPresentationConfig.getBg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, brandLabelPresentationConfig.getBg_gradient());
        }
        if (!Intrinsics.e(brandLabelPresentationConfig.getBrand_label_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, brandLabelPresentationConfig.getBrand_label_text());
        }
        if (brandLabelPresentationConfig.getStroke_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 2, brandLabelPresentationConfig.getStroke_gradient());
        }
        if (Intrinsics.e(brandLabelPresentationConfig.getText_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, brandLabelPresentationConfig.getText_color());
    }
}
