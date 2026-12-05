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
public final class j4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        long jLongValue = 0;
        float fFloatValue = 0.0f;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FeeDetails(jLongValue, arrayList, fFloatValue, strDecode, strDecode4, strDecode5, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 2:
                    arrayList.add(Fee.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FeeDetails feeDetails = (FeeDetails) obj;
        if (feeDetails.getRestaurant_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(feeDetails.getRestaurant_id()));
        }
        Fee.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, feeDetails.getFees());
        if (!Float.valueOf(feeDetails.getTotal_fee()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(feeDetails.getTotal_fee()));
        }
        if (!Intrinsics.e(feeDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, feeDetails.getTitle());
        }
        if (!Intrinsics.e(feeDetails.getAmount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, feeDetails.getAmount());
        }
        if (!Intrinsics.e(feeDetails.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, feeDetails.getIcon());
        }
        if (!Intrinsics.e(feeDetails.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, feeDetails.getMessage());
        }
        if (!Intrinsics.e(feeDetails.getStrike_off_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, feeDetails.getStrike_off_text());
        }
        protoWriter.writeBytes(feeDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FeeDetails feeDetails = (FeeDetails) obj;
        int iE = feeDetails.unknownFields().e();
        if (feeDetails.getRestaurant_id() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(feeDetails.getRestaurant_id()));
        }
        int iEncodedSizeWithTag = Fee.ADAPTER.asRepeated().encodedSizeWithTag(2, feeDetails.getFees()) + iE;
        if (!Float.valueOf(feeDetails.getTotal_fee()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(feeDetails.getTotal_fee()));
        }
        if (!Intrinsics.e(feeDetails.getTitle(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, feeDetails.getTitle());
        }
        if (!Intrinsics.e(feeDetails.getAmount(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, feeDetails.getAmount());
        }
        if (!Intrinsics.e(feeDetails.getIcon(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, feeDetails.getIcon());
        }
        if (!Intrinsics.e(feeDetails.getMessage(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, feeDetails.getMessage());
        }
        return !Intrinsics.e(feeDetails.getStrike_off_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, feeDetails.getStrike_off_text()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FeeDetails feeDetails = (FeeDetails) obj;
        return FeeDetails.a(feeDetails, Internal.m256redactElements(feeDetails.getFees(), Fee.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FeeDetails feeDetails = (FeeDetails) obj;
        reverseProtoWriter.writeBytes(feeDetails.unknownFields());
        if (!Intrinsics.e(feeDetails.getStrike_off_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, feeDetails.getStrike_off_text());
        }
        if (!Intrinsics.e(feeDetails.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, feeDetails.getMessage());
        }
        if (!Intrinsics.e(feeDetails.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, feeDetails.getIcon());
        }
        if (!Intrinsics.e(feeDetails.getAmount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, feeDetails.getAmount());
        }
        if (!Intrinsics.e(feeDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, feeDetails.getTitle());
        }
        if (!Float.valueOf(feeDetails.getTotal_fee()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(feeDetails.getTotal_fee()));
        }
        Fee.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, feeDetails.getFees());
        if (feeDetails.getRestaurant_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(feeDetails.getRestaurant_id()));
        }
    }
}
