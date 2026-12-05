package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class th extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0036. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int i2 = 0;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        UpgradeComms upgradeCommsDecode = null;
        Copy copyDecode = null;
        Cta ctaDecode = null;
        String strDecode12 = strDecode11;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode;
            if (iNextTag == -1) {
                return new Plan(i2, str, strDecode12, arrayList, arrayList2, upgradeCommsDecode, copyDecode, strDecode2, strDecode3, strDecode4, strDecode5, zBooleanValue, ctaDecode, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, strDecode11, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode = str;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    iIntValue = i2;
                    break;
                case 3:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 4:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    iIntValue = i2;
                    strDecode = str;
                    break;
                case 5:
                    arrayList2.add(Benefit.ADAPTER.decode(protoReader));
                    iIntValue = i2;
                    strDecode = str;
                    break;
                case 6:
                    upgradeCommsDecode = UpgradeComms.ADAPTER.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 7:
                    copyDecode = Copy.ADAPTER.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 10:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 11:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 12:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 13:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 14:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 15:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 16:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 17:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case 18:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    iIntValue = i2;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    iIntValue = i2;
                    strDecode = str;
                    break;
            }
            i2 = iIntValue;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Plan plan = (Plan) obj;
        reverseProtoWriter.writeBytes(plan.unknownFields());
        if (!Intrinsics.e(plan.getPlan_offer_header_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, plan.getPlan_offer_header_text_color());
        }
        if (!Intrinsics.e(plan.getPlan_offer_header_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, plan.getPlan_offer_header_bg_color());
        }
        if (!Intrinsics.e(plan.getPlan_offer_header_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, plan.getPlan_offer_header_text());
        }
        if (!Intrinsics.e(plan.getPlan_footer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, plan.getPlan_footer());
        }
        if (!Intrinsics.e(plan.getBadge_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, plan.getBadge_type());
        }
        if (!Intrinsics.e(plan.getBadge_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, plan.getBadge_text());
        }
        if (plan.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 13, plan.getCta());
        }
        if (plan.getIs_recommended()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 12, Boolean.valueOf(plan.getIs_recommended()));
        }
        if (!Intrinsics.e(plan.getPrice_comm_per_month(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, plan.getPrice_comm_per_month());
        }
        if (!Intrinsics.e(plan.getPrice_comm_subtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, plan.getPrice_comm_subtitle());
        }
        if (!Intrinsics.e(plan.getPrice_comm(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, plan.getPrice_comm());
        }
        if (!Intrinsics.e(plan.getDuration(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, plan.getDuration());
        }
        if (plan.getCopy() != null) {
            Copy.ADAPTER.encodeWithTag(reverseProtoWriter, 7, plan.getCopy());
        }
        if (plan.getUpgrade_comms() != null) {
            UpgradeComms.ADAPTER.encodeWithTag(reverseProtoWriter, 6, plan.getUpgrade_comms());
        }
        Benefit.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, plan.getBenefits());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 4, plan.getSavings());
        if (!Intrinsics.e(plan.getName(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, plan.getName());
        }
        if (!Intrinsics.e(plan.getTag(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, plan.getTag());
        }
        if (plan.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(plan.getId()));
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Plan plan = (Plan) obj;
        int iE = plan.unknownFields().e();
        if (plan.getId() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(plan.getId()));
        }
        if (!Intrinsics.e(plan.getTag(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, plan.getTag());
        }
        if (!Intrinsics.e(plan.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, plan.getName());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = Benefit.ADAPTER.asRepeated().encodedSizeWithTag(5, plan.getBenefits()) + protoAdapter.asRepeated().encodedSizeWithTag(4, plan.getSavings()) + iE;
        if (plan.getUpgrade_comms() != null) {
            iEncodedSizeWithTag += UpgradeComms.ADAPTER.encodedSizeWithTag(6, plan.getUpgrade_comms());
        }
        if (plan.getCopy() != null) {
            iEncodedSizeWithTag += Copy.ADAPTER.encodedSizeWithTag(7, plan.getCopy());
        }
        if (!Intrinsics.e(plan.getDuration(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(8, plan.getDuration());
        }
        if (!Intrinsics.e(plan.getPrice_comm(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(9, plan.getPrice_comm());
        }
        if (!Intrinsics.e(plan.getPrice_comm_subtitle(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(10, plan.getPrice_comm_subtitle());
        }
        if (!Intrinsics.e(plan.getPrice_comm_per_month(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(11, plan.getPrice_comm_per_month());
        }
        if (plan.getIs_recommended()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(12, Boolean.valueOf(plan.getIs_recommended()));
        }
        if (plan.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(13, plan.getCta());
        }
        if (!Intrinsics.e(plan.getBadge_text(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(14, plan.getBadge_text());
        }
        if (!Intrinsics.e(plan.getBadge_type(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(15, plan.getBadge_type());
        }
        if (!Intrinsics.e(plan.getPlan_footer(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(16, plan.getPlan_footer());
        }
        if (!Intrinsics.e(plan.getPlan_offer_header_text(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(17, plan.getPlan_offer_header_text());
        }
        if (!Intrinsics.e(plan.getPlan_offer_header_bg_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(19, plan.getPlan_offer_header_bg_color());
        }
        return !Intrinsics.e(plan.getPlan_offer_header_text_color(), "") ? protoAdapter.encodedSizeWithTag(18, plan.getPlan_offer_header_text_color()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Plan plan = (Plan) obj;
        List listM256redactElements = Internal.m256redactElements(plan.getBenefits(), Benefit.ADAPTER);
        UpgradeComms upgrade_comms = plan.getUpgrade_comms();
        UpgradeComms upgradeCommsRedact = upgrade_comms != null ? UpgradeComms.ADAPTER.redact(upgrade_comms) : null;
        Copy copy = plan.getCopy();
        Copy copyRedact = copy != null ? Copy.ADAPTER.redact(copy) : null;
        Cta cta = plan.getCta();
        return Plan.a(plan, listM256redactElements, upgradeCommsRedact, copyRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Plan plan = (Plan) obj;
        if (plan.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(plan.getId()));
        }
        if (!Intrinsics.e(plan.getTag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, plan.getTag());
        }
        if (!Intrinsics.e(plan.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, plan.getName());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, plan.getSavings());
        Benefit.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, plan.getBenefits());
        if (plan.getUpgrade_comms() != null) {
            UpgradeComms.ADAPTER.encodeWithTag(protoWriter, 6, plan.getUpgrade_comms());
        }
        if (plan.getCopy() != null) {
            Copy.ADAPTER.encodeWithTag(protoWriter, 7, plan.getCopy());
        }
        if (!Intrinsics.e(plan.getDuration(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 8, plan.getDuration());
        }
        if (!Intrinsics.e(plan.getPrice_comm(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 9, plan.getPrice_comm());
        }
        if (!Intrinsics.e(plan.getPrice_comm_subtitle(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 10, plan.getPrice_comm_subtitle());
        }
        if (!Intrinsics.e(plan.getPrice_comm_per_month(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 11, plan.getPrice_comm_per_month());
        }
        if (plan.getIs_recommended()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, Boolean.valueOf(plan.getIs_recommended()));
        }
        if (plan.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 13, plan.getCta());
        }
        if (!Intrinsics.e(plan.getBadge_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 14, plan.getBadge_text());
        }
        if (!Intrinsics.e(plan.getBadge_type(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 15, plan.getBadge_type());
        }
        if (!Intrinsics.e(plan.getPlan_footer(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 16, plan.getPlan_footer());
        }
        if (!Intrinsics.e(plan.getPlan_offer_header_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 17, plan.getPlan_offer_header_text());
        }
        if (!Intrinsics.e(plan.getPlan_offer_header_bg_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 19, plan.getPlan_offer_header_bg_color());
        }
        if (!Intrinsics.e(plan.getPlan_offer_header_text_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 18, plan.getPlan_offer_header_text_color());
        }
        protoWriter.writeBytes(plan.unknownFields());
    }
}
