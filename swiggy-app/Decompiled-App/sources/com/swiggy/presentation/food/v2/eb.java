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
public final class eb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SiblingOutletsSection(arrayList, strDecode, strDecode2, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(SiblingOutletInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SiblingOutletsSection siblingOutletsSection = (SiblingOutletsSection) obj;
        SiblingOutletInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, siblingOutletsSection.getSibling_outlets());
        if (!Intrinsics.e(siblingOutletsSection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, siblingOutletsSection.getTitle());
        }
        if (!Intrinsics.e(siblingOutletsSection.getSee_more_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, siblingOutletsSection.getSee_more_title());
        }
        if (siblingOutletsSection.getSee_more_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(siblingOutletsSection.getSee_more_threshold()));
        }
        protoWriter.writeBytes(siblingOutletsSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SiblingOutletsSection siblingOutletsSection = (SiblingOutletsSection) obj;
        int iEncodedSizeWithTag = SiblingOutletInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, siblingOutletsSection.getSibling_outlets()) + siblingOutletsSection.unknownFields().e();
        if (!Intrinsics.e(siblingOutletsSection.getTitle(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, siblingOutletsSection.getTitle());
        }
        if (!Intrinsics.e(siblingOutletsSection.getSee_more_title(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, siblingOutletsSection.getSee_more_title());
        }
        return siblingOutletsSection.getSee_more_threshold() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(siblingOutletsSection.getSee_more_threshold())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SiblingOutletsSection siblingOutletsSection = (SiblingOutletsSection) obj;
        return SiblingOutletsSection.a(siblingOutletsSection, Internal.m256redactElements(siblingOutletsSection.getSibling_outlets(), SiblingOutletInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SiblingOutletsSection siblingOutletsSection = (SiblingOutletsSection) obj;
        reverseProtoWriter.writeBytes(siblingOutletsSection.unknownFields());
        if (siblingOutletsSection.getSee_more_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(siblingOutletsSection.getSee_more_threshold()));
        }
        if (!Intrinsics.e(siblingOutletsSection.getSee_more_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, siblingOutletsSection.getSee_more_title());
        }
        if (!Intrinsics.e(siblingOutletsSection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, siblingOutletsSection.getTitle());
        }
        SiblingOutletInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, siblingOutletsSection.getSibling_outlets());
    }
}
