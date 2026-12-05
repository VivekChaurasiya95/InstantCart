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
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddonGroup(strDecode, strDecode3, arrayList, iIntValue, iIntValue2, iIntValue3, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(AddonChoice.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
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
        AddonGroup addonGroup = (AddonGroup) obj;
        if (!Intrinsics.e(addonGroup.getGroup_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addonGroup.getGroup_id());
        }
        if (!Intrinsics.e(addonGroup.getGroup_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, addonGroup.getGroup_name());
        }
        AddonChoice.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, addonGroup.getChoices());
        if (addonGroup.getMax_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(addonGroup.getMax_addons()));
        }
        if (addonGroup.getMax_free_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(addonGroup.getMax_free_addons()));
        }
        if (addonGroup.getMin_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(addonGroup.getMin_addons()));
        }
        if (!Intrinsics.e(addonGroup.getAvailability_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, addonGroup.getAvailability_message());
        }
        protoWriter.writeBytes(addonGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddonGroup addonGroup = (AddonGroup) obj;
        int iE = addonGroup.unknownFields().e();
        if (!Intrinsics.e(addonGroup.getGroup_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, addonGroup.getGroup_id());
        }
        if (!Intrinsics.e(addonGroup.getGroup_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, addonGroup.getGroup_name());
        }
        int iEncodedSizeWithTag = AddonChoice.ADAPTER.asRepeated().encodedSizeWithTag(3, addonGroup.getChoices()) + iE;
        if (addonGroup.getMax_addons() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(addonGroup.getMax_addons()));
        }
        if (addonGroup.getMax_free_addons() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(addonGroup.getMax_free_addons()));
        }
        if (addonGroup.getMin_addons() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(addonGroup.getMin_addons()));
        }
        return !Intrinsics.e(addonGroup.getAvailability_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, addonGroup.getAvailability_message()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AddonGroup addonGroup = (AddonGroup) obj;
        return AddonGroup.a(addonGroup, Internal.m256redactElements(addonGroup.getChoices(), AddonChoice.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddonGroup addonGroup = (AddonGroup) obj;
        reverseProtoWriter.writeBytes(addonGroup.unknownFields());
        if (!Intrinsics.e(addonGroup.getAvailability_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, addonGroup.getAvailability_message());
        }
        if (addonGroup.getMin_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(addonGroup.getMin_addons()));
        }
        if (addonGroup.getMax_free_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(addonGroup.getMax_free_addons()));
        }
        if (addonGroup.getMax_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(addonGroup.getMax_addons()));
        }
        AddonChoice.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, addonGroup.getChoices());
        if (!Intrinsics.e(addonGroup.getGroup_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, addonGroup.getGroup_name());
        }
        if (Intrinsics.e(addonGroup.getGroup_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, addonGroup.getGroup_id());
    }
}
