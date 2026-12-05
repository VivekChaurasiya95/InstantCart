package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        GridElements gridElementsDecode = null;
        GridElements gridElementsDecode2 = null;
        Cta ctaDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BlPathwaysWidgetItem(strDecode, strDecode5, strDecode6, zBooleanValue, gridElementsDecode, gridElementsDecode2, ctaDecode, strDecode2, frequencyCappingDecode, zBooleanValue2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    gridElementsDecode = GridElements.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    gridElementsDecode2 = GridElements.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 11:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 12:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BlPathwaysWidgetItem blPathwaysWidgetItem = (BlPathwaysWidgetItem) obj;
        if (!Intrinsics.e(blPathwaysWidgetItem.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, blPathwaysWidgetItem.getBanner_id());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, blPathwaysWidgetItem.getTitle());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getTab_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, blPathwaysWidgetItem.getTab_id());
        }
        if (blPathwaysWidgetItem.getSelected_tab()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(blPathwaysWidgetItem.getSelected_tab()));
        }
        if (blPathwaysWidgetItem.getPrefix_asset() != null) {
            GridElements.ADAPTER.encodeWithTag(protoWriter, 5, blPathwaysWidgetItem.getPrefix_asset());
        }
        if (blPathwaysWidgetItem.getSuffix_asset() != null) {
            GridElements.ADAPTER.encodeWithTag(protoWriter, 6, blPathwaysWidgetItem.getSuffix_asset());
        }
        if (blPathwaysWidgetItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, blPathwaysWidgetItem.getCta());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, blPathwaysWidgetItem.getEntity_type());
        }
        if (blPathwaysWidgetItem.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 9, blPathwaysWidgetItem.getFrequency_capping());
        }
        if (blPathwaysWidgetItem.getContains_badge()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(blPathwaysWidgetItem.getContains_badge()));
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getCollapsed_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, blPathwaysWidgetItem.getCollapsed_text());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getTab_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, blPathwaysWidgetItem.getTab_type());
        }
        protoWriter.writeBytes(blPathwaysWidgetItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BlPathwaysWidgetItem blPathwaysWidgetItem = (BlPathwaysWidgetItem) obj;
        int iE = blPathwaysWidgetItem.unknownFields().e();
        if (!Intrinsics.e(blPathwaysWidgetItem.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, blPathwaysWidgetItem.getBanner_id());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, blPathwaysWidgetItem.getTitle());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getTab_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, blPathwaysWidgetItem.getTab_id());
        }
        if (blPathwaysWidgetItem.getSelected_tab()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(blPathwaysWidgetItem.getSelected_tab()));
        }
        if (blPathwaysWidgetItem.getPrefix_asset() != null) {
            iE += GridElements.ADAPTER.encodedSizeWithTag(5, blPathwaysWidgetItem.getPrefix_asset());
        }
        if (blPathwaysWidgetItem.getSuffix_asset() != null) {
            iE += GridElements.ADAPTER.encodedSizeWithTag(6, blPathwaysWidgetItem.getSuffix_asset());
        }
        if (blPathwaysWidgetItem.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(7, blPathwaysWidgetItem.getCta());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, blPathwaysWidgetItem.getEntity_type());
        }
        if (blPathwaysWidgetItem.getFrequency_capping() != null) {
            iE += FrequencyCapping.ADAPTER.encodedSizeWithTag(9, blPathwaysWidgetItem.getFrequency_capping());
        }
        if (blPathwaysWidgetItem.getContains_badge()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(blPathwaysWidgetItem.getContains_badge()));
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getCollapsed_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, blPathwaysWidgetItem.getCollapsed_text());
        }
        return !Intrinsics.e(blPathwaysWidgetItem.getTab_type(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(12, blPathwaysWidgetItem.getTab_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BlPathwaysWidgetItem blPathwaysWidgetItem = (BlPathwaysWidgetItem) obj;
        GridElements prefix_asset = blPathwaysWidgetItem.getPrefix_asset();
        GridElements gridElementsRedact = prefix_asset != null ? GridElements.ADAPTER.redact(prefix_asset) : null;
        GridElements suffix_asset = blPathwaysWidgetItem.getSuffix_asset();
        GridElements gridElementsRedact2 = suffix_asset != null ? GridElements.ADAPTER.redact(suffix_asset) : null;
        Cta cta = blPathwaysWidgetItem.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        FrequencyCapping frequency_capping = blPathwaysWidgetItem.getFrequency_capping();
        return BlPathwaysWidgetItem.a(blPathwaysWidgetItem, gridElementsRedact, gridElementsRedact2, ctaRedact, frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BlPathwaysWidgetItem blPathwaysWidgetItem = (BlPathwaysWidgetItem) obj;
        reverseProtoWriter.writeBytes(blPathwaysWidgetItem.unknownFields());
        if (!Intrinsics.e(blPathwaysWidgetItem.getTab_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, blPathwaysWidgetItem.getTab_type());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getCollapsed_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, blPathwaysWidgetItem.getCollapsed_text());
        }
        if (blPathwaysWidgetItem.getContains_badge()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(blPathwaysWidgetItem.getContains_badge()));
        }
        if (blPathwaysWidgetItem.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 9, blPathwaysWidgetItem.getFrequency_capping());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, blPathwaysWidgetItem.getEntity_type());
        }
        if (blPathwaysWidgetItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, blPathwaysWidgetItem.getCta());
        }
        if (blPathwaysWidgetItem.getSuffix_asset() != null) {
            GridElements.ADAPTER.encodeWithTag(reverseProtoWriter, 6, blPathwaysWidgetItem.getSuffix_asset());
        }
        if (blPathwaysWidgetItem.getPrefix_asset() != null) {
            GridElements.ADAPTER.encodeWithTag(reverseProtoWriter, 5, blPathwaysWidgetItem.getPrefix_asset());
        }
        if (blPathwaysWidgetItem.getSelected_tab()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(blPathwaysWidgetItem.getSelected_tab()));
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getTab_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, blPathwaysWidgetItem.getTab_id());
        }
        if (!Intrinsics.e(blPathwaysWidgetItem.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, blPathwaysWidgetItem.getTitle());
        }
        if (Intrinsics.e(blPathwaysWidgetItem.getBanner_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, blPathwaysWidgetItem.getBanner_id());
    }
}
