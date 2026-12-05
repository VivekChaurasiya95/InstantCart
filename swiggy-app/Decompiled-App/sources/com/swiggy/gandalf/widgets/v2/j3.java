package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryBenefitTracker(strDecode, strDecode6, iIntValue, iIntValue2, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CategoryBenefitTracker categoryBenefitTracker = (CategoryBenefitTracker) obj;
        if (!Intrinsics.e(categoryBenefitTracker.getCategory_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, categoryBenefitTracker.getCategory_name());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getBenefit_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, categoryBenefitTracker.getBenefit_name());
        }
        if (categoryBenefitTracker.getTotal_benefit_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(categoryBenefitTracker.getTotal_benefit_count()));
        }
        if (categoryBenefitTracker.getRemaining_benefit_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(categoryBenefitTracker.getRemaining_benefit_count()));
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, categoryBenefitTracker.getTracker_color());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_start_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, categoryBenefitTracker.getTracker_start_color());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_end_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, categoryBenefitTracker.getTracker_end_color());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, categoryBenefitTracker.getBanner_id());
        }
        protoWriter.writeBytes(categoryBenefitTracker.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryBenefitTracker categoryBenefitTracker = (CategoryBenefitTracker) obj;
        int iE = categoryBenefitTracker.unknownFields().e();
        if (!Intrinsics.e(categoryBenefitTracker.getCategory_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, categoryBenefitTracker.getCategory_name());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getBenefit_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, categoryBenefitTracker.getBenefit_name());
        }
        if (categoryBenefitTracker.getTotal_benefit_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(categoryBenefitTracker.getTotal_benefit_count()));
        }
        if (categoryBenefitTracker.getRemaining_benefit_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(categoryBenefitTracker.getRemaining_benefit_count()));
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, categoryBenefitTracker.getTracker_color());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_start_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, categoryBenefitTracker.getTracker_start_color());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_end_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, categoryBenefitTracker.getTracker_end_color());
        }
        return !Intrinsics.e(categoryBenefitTracker.getBanner_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, categoryBenefitTracker.getBanner_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CategoryBenefitTracker.a((CategoryBenefitTracker) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryBenefitTracker categoryBenefitTracker = (CategoryBenefitTracker) obj;
        reverseProtoWriter.writeBytes(categoryBenefitTracker.unknownFields());
        if (!Intrinsics.e(categoryBenefitTracker.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, categoryBenefitTracker.getBanner_id());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_end_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, categoryBenefitTracker.getTracker_end_color());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_start_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, categoryBenefitTracker.getTracker_start_color());
        }
        if (!Intrinsics.e(categoryBenefitTracker.getTracker_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, categoryBenefitTracker.getTracker_color());
        }
        if (categoryBenefitTracker.getRemaining_benefit_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(categoryBenefitTracker.getRemaining_benefit_count()));
        }
        if (categoryBenefitTracker.getTotal_benefit_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(categoryBenefitTracker.getTotal_benefit_count()));
        }
        if (!Intrinsics.e(categoryBenefitTracker.getBenefit_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, categoryBenefitTracker.getBenefit_name());
        }
        if (Intrinsics.e(categoryBenefitTracker.getCategory_name(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, categoryBenefitTracker.getCategory_name());
    }
}
