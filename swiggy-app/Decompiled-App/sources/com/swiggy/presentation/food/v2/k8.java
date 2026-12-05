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
public final class k8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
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
                return new PocketHeroMenuHeaderDropDown(strDecode, strDecode4, arrayList, arrayList2, strDecode5, zBooleanValue, strDecode2, strDecode3, frequencyCappingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(PocketHeroMenuText.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    arrayList2.add(PocketHeroMenuText.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown = (PocketHeroMenuHeaderDropDown) obj;
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pocketHeroMenuHeaderDropDown.getImage_id());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getHeader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, pocketHeroMenuHeaderDropDown.getHeader_text());
        }
        ProtoAdapter<PocketHeroMenuText> protoAdapter = PocketHeroMenuText.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, pocketHeroMenuHeaderDropDown.getFirst_text());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, pocketHeroMenuHeaderDropDown.getSecond_text());
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getBottom_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, pocketHeroMenuHeaderDropDown.getBottom_text());
        }
        if (pocketHeroMenuHeaderDropDown.getExpanded()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(pocketHeroMenuHeaderDropDown.getExpanded()));
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, pocketHeroMenuHeaderDropDown.getEntity_id());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, pocketHeroMenuHeaderDropDown.getEntity_type());
        }
        if (pocketHeroMenuHeaderDropDown.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 9, pocketHeroMenuHeaderDropDown.getFrequency_capping());
        }
        protoWriter.writeBytes(pocketHeroMenuHeaderDropDown.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown = (PocketHeroMenuHeaderDropDown) obj;
        int iE = pocketHeroMenuHeaderDropDown.unknownFields().e();
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pocketHeroMenuHeaderDropDown.getImage_id());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getHeader_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, pocketHeroMenuHeaderDropDown.getHeader_text());
        }
        ProtoAdapter<PocketHeroMenuText> protoAdapter = PocketHeroMenuText.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(4, pocketHeroMenuHeaderDropDown.getSecond_text()) + protoAdapter.asRepeated().encodedSizeWithTag(3, pocketHeroMenuHeaderDropDown.getFirst_text()) + iE;
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getBottom_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, pocketHeroMenuHeaderDropDown.getBottom_text());
        }
        if (pocketHeroMenuHeaderDropDown.getExpanded()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(pocketHeroMenuHeaderDropDown.getExpanded()));
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getEntity_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, pocketHeroMenuHeaderDropDown.getEntity_id());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getEntity_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, pocketHeroMenuHeaderDropDown.getEntity_type());
        }
        return pocketHeroMenuHeaderDropDown.getFrequency_capping() != null ? FrequencyCapping.ADAPTER.encodedSizeWithTag(9, pocketHeroMenuHeaderDropDown.getFrequency_capping()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown = (PocketHeroMenuHeaderDropDown) obj;
        List<PocketHeroMenuText> first_text = pocketHeroMenuHeaderDropDown.getFirst_text();
        ProtoAdapter<PocketHeroMenuText> protoAdapter = PocketHeroMenuText.ADAPTER;
        List listM256redactElements = Internal.m256redactElements(first_text, protoAdapter);
        List listM256redactElements2 = Internal.m256redactElements(pocketHeroMenuHeaderDropDown.getSecond_text(), protoAdapter);
        FrequencyCapping frequency_capping = pocketHeroMenuHeaderDropDown.getFrequency_capping();
        return PocketHeroMenuHeaderDropDown.a(pocketHeroMenuHeaderDropDown, listM256redactElements, listM256redactElements2, frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDown = (PocketHeroMenuHeaderDropDown) obj;
        reverseProtoWriter.writeBytes(pocketHeroMenuHeaderDropDown.unknownFields());
        if (pocketHeroMenuHeaderDropDown.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 9, pocketHeroMenuHeaderDropDown.getFrequency_capping());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, pocketHeroMenuHeaderDropDown.getEntity_type());
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, pocketHeroMenuHeaderDropDown.getEntity_id());
        }
        if (pocketHeroMenuHeaderDropDown.getExpanded()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(pocketHeroMenuHeaderDropDown.getExpanded()));
        }
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getBottom_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, pocketHeroMenuHeaderDropDown.getBottom_text());
        }
        ProtoAdapter<PocketHeroMenuText> protoAdapter = PocketHeroMenuText.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 4, pocketHeroMenuHeaderDropDown.getSecond_text());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, pocketHeroMenuHeaderDropDown.getFirst_text());
        if (!Intrinsics.e(pocketHeroMenuHeaderDropDown.getHeader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, pocketHeroMenuHeaderDropDown.getHeader_text());
        }
        if (Intrinsics.e(pocketHeroMenuHeaderDropDown.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pocketHeroMenuHeaderDropDown.getImage_id());
    }
}
