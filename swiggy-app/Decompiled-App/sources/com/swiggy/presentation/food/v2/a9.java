package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        float fFloatValue = 0.0f;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PriceComparisonComms(arrayList, zBooleanValue, strDecode, zBooleanValue2, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(PriceComparisonCommElement.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PriceComparisonComms priceComparisonComms = (PriceComparisonComms) obj;
        PriceComparisonCommElement.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, priceComparisonComms.getComs());
        if (priceComparisonComms.getIs_animation_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(priceComparisonComms.getIs_animation_enabled()));
        }
        if (!Intrinsics.e(priceComparisonComms.getLottie_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, priceComparisonComms.getLottie_text());
        }
        if (priceComparisonComms.getShow_reinforcement_lottie()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(priceComparisonComms.getShow_reinforcement_lottie()));
        }
        if (!Float.valueOf(priceComparisonComms.getSavings()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(priceComparisonComms.getSavings()));
        }
        protoWriter.writeBytes(priceComparisonComms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PriceComparisonComms priceComparisonComms = (PriceComparisonComms) obj;
        int iEncodedSizeWithTag = PriceComparisonCommElement.ADAPTER.asRepeated().encodedSizeWithTag(1, priceComparisonComms.getComs()) + priceComparisonComms.unknownFields().e();
        if (priceComparisonComms.getIs_animation_enabled()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(priceComparisonComms.getIs_animation_enabled()));
        }
        if (!Intrinsics.e(priceComparisonComms.getLottie_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, priceComparisonComms.getLottie_text());
        }
        if (priceComparisonComms.getShow_reinforcement_lottie()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(priceComparisonComms.getShow_reinforcement_lottie()));
        }
        return !Float.valueOf(priceComparisonComms.getSavings()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(priceComparisonComms.getSavings())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PriceComparisonComms priceComparisonComms = (PriceComparisonComms) obj;
        return PriceComparisonComms.a(priceComparisonComms, Internal.m256redactElements(priceComparisonComms.getComs(), PriceComparisonCommElement.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PriceComparisonComms priceComparisonComms = (PriceComparisonComms) obj;
        reverseProtoWriter.writeBytes(priceComparisonComms.unknownFields());
        if (!Float.valueOf(priceComparisonComms.getSavings()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(priceComparisonComms.getSavings()));
        }
        if (priceComparisonComms.getShow_reinforcement_lottie()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(priceComparisonComms.getShow_reinforcement_lottie()));
        }
        if (!Intrinsics.e(priceComparisonComms.getLottie_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, priceComparisonComms.getLottie_text());
        }
        if (priceComparisonComms.getIs_animation_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(priceComparisonComms.getIs_animation_enabled()));
        }
        PriceComparisonCommElement.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, priceComparisonComms.getComs());
    }
}
