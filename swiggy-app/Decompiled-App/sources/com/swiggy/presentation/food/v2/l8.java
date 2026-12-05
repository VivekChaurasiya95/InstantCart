package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        FrequencyCapping frequencyCappingDecode = null;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PocketHeroMenuHeaderPopUp(strDecode, arrayList, zBooleanValue, strDecode4, strDecode5, frequencyCappingDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(PocketHeroMenuTextV2.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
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
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = (PocketHeroMenuHeaderPopUp) obj;
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getBanner_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pocketHeroMenuHeaderPopUp.getBanner_image_id());
        }
        PocketHeroMenuTextV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, pocketHeroMenuHeaderPopUp.getOffers());
        if (pocketHeroMenuHeaderPopUp.getAuto_show()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(pocketHeroMenuHeaderPopUp.getAuto_show()));
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, pocketHeroMenuHeaderPopUp.getEntity_id());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, pocketHeroMenuHeaderPopUp.getEntity_type());
        }
        if (pocketHeroMenuHeaderPopUp.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 6, pocketHeroMenuHeaderPopUp.getFrequency_capping());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getBottom_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, pocketHeroMenuHeaderPopUp.getBottom_text());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getCta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, pocketHeroMenuHeaderPopUp.getCta_text());
        }
        protoWriter.writeBytes(pocketHeroMenuHeaderPopUp.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = (PocketHeroMenuHeaderPopUp) obj;
        int iE = pocketHeroMenuHeaderPopUp.unknownFields().e();
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getBanner_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pocketHeroMenuHeaderPopUp.getBanner_image_id());
        }
        int iEncodedSizeWithTag = PocketHeroMenuTextV2.ADAPTER.asRepeated().encodedSizeWithTag(2, pocketHeroMenuHeaderPopUp.getOffers()) + iE;
        if (pocketHeroMenuHeaderPopUp.getAuto_show()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(pocketHeroMenuHeaderPopUp.getAuto_show()));
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getEntity_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, pocketHeroMenuHeaderPopUp.getEntity_id());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getEntity_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, pocketHeroMenuHeaderPopUp.getEntity_type());
        }
        if (pocketHeroMenuHeaderPopUp.getFrequency_capping() != null) {
            iEncodedSizeWithTag += FrequencyCapping.ADAPTER.encodedSizeWithTag(6, pocketHeroMenuHeaderPopUp.getFrequency_capping());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getBottom_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, pocketHeroMenuHeaderPopUp.getBottom_text());
        }
        return !Intrinsics.e(pocketHeroMenuHeaderPopUp.getCta_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, pocketHeroMenuHeaderPopUp.getCta_text()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = (PocketHeroMenuHeaderPopUp) obj;
        List listM256redactElements = Internal.m256redactElements(pocketHeroMenuHeaderPopUp.getOffers(), PocketHeroMenuTextV2.ADAPTER);
        FrequencyCapping frequency_capping = pocketHeroMenuHeaderPopUp.getFrequency_capping();
        return PocketHeroMenuHeaderPopUp.a(pocketHeroMenuHeaderPopUp, listM256redactElements, frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = (PocketHeroMenuHeaderPopUp) obj;
        reverseProtoWriter.writeBytes(pocketHeroMenuHeaderPopUp.unknownFields());
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getCta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, pocketHeroMenuHeaderPopUp.getCta_text());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getBottom_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, pocketHeroMenuHeaderPopUp.getBottom_text());
        }
        if (pocketHeroMenuHeaderPopUp.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 6, pocketHeroMenuHeaderPopUp.getFrequency_capping());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, pocketHeroMenuHeaderPopUp.getEntity_type());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderPopUp.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, pocketHeroMenuHeaderPopUp.getEntity_id());
        }
        if (pocketHeroMenuHeaderPopUp.getAuto_show()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(pocketHeroMenuHeaderPopUp.getAuto_show()));
        }
        PocketHeroMenuTextV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, pocketHeroMenuHeaderPopUp.getOffers());
        if (Intrinsics.e(pocketHeroMenuHeaderPopUp.getBanner_image_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pocketHeroMenuHeaderPopUp.getBanner_image_id());
    }
}
