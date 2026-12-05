package com.swiggy.gandalf.widgets.v2;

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
public final class x0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BenefitsInfo(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(CouponBenefit.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BenefitsInfo benefitsInfo = (BenefitsInfo) obj;
        if (!Intrinsics.e(benefitsInfo.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, benefitsInfo.getHeader_());
        }
        CouponBenefit.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, benefitsInfo.getBenefits());
        protoWriter.writeBytes(benefitsInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BenefitsInfo benefitsInfo = (BenefitsInfo) obj;
        int iE = benefitsInfo.unknownFields().e();
        if (!Intrinsics.e(benefitsInfo.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, benefitsInfo.getHeader_());
        }
        return CouponBenefit.ADAPTER.asRepeated().encodedSizeWithTag(2, benefitsInfo.getBenefits()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BenefitsInfo benefitsInfo = (BenefitsInfo) obj;
        return BenefitsInfo.a(benefitsInfo, Internal.m256redactElements(benefitsInfo.getBenefits(), CouponBenefit.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BenefitsInfo benefitsInfo = (BenefitsInfo) obj;
        reverseProtoWriter.writeBytes(benefitsInfo.unknownFields());
        CouponBenefit.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, benefitsInfo.getBenefits());
        if (Intrinsics.e(benefitsInfo.getHeader_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, benefitsInfo.getHeader_());
    }
}
