package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b2 extends ProtoAdapter {
    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x001f. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:4:0x0018 for B:6:0x001f already processed. Defaulting to fallback option. */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:6:0x001f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r17) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.presentation.food.v2.b2.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Deal deal = (Deal) obj;
        if (!Intrinsics.e(deal.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, deal.getId());
        }
        if (deal.getPrice() != null) {
            Deal.Price.ADAPTER.encodeWithTag(protoWriter, 3, deal.getPrice());
        }
        if (deal.getRule() != null) {
            Deal.Rule.ADAPTER.encodeWithTag(protoWriter, 4, deal.getRule());
        }
        Deal.Badge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, deal.getBadges());
        if (!Intrinsics.e(deal.getStatus(), Deal.Status.STATUS_INVALID.INSTANCE)) {
            Deal.Status.ADAPTER.encodeWithTag(protoWriter, 6, deal.getStatus());
        }
        if (deal.getButton() != null) {
            Deal.Button.ADAPTER.encodeWithTag(protoWriter, 7, deal.getButton());
        }
        if (deal.getTnc() != null) {
            Deal.TnC.ADAPTER.encodeWithTag(protoWriter, 8, deal.getTnc());
        }
        if (deal.getStatus_comm() != null) {
            Deal.StatusComm.ADAPTER.encodeWithTag(protoWriter, 9, deal.getStatus_comm());
        }
        if (deal.getDinecash_price() != null) {
            Deal.DineCashPrice.ADAPTER.encodeWithTag(protoWriter, 10, deal.getDinecash_price());
        }
        protoWriter.writeBytes(deal.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Deal deal = (Deal) obj;
        int iE = deal.unknownFields().e();
        if (!Intrinsics.e(deal.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, deal.getId());
        }
        if (deal.getPrice() != null) {
            iE += Deal.Price.ADAPTER.encodedSizeWithTag(3, deal.getPrice());
        }
        if (deal.getRule() != null) {
            iE += Deal.Rule.ADAPTER.encodedSizeWithTag(4, deal.getRule());
        }
        int iEncodedSizeWithTag = Deal.Badge.ADAPTER.asRepeated().encodedSizeWithTag(5, deal.getBadges()) + iE;
        if (!Intrinsics.e(deal.getStatus(), Deal.Status.STATUS_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += Deal.Status.ADAPTER.encodedSizeWithTag(6, deal.getStatus());
        }
        if (deal.getButton() != null) {
            iEncodedSizeWithTag += Deal.Button.ADAPTER.encodedSizeWithTag(7, deal.getButton());
        }
        if (deal.getTnc() != null) {
            iEncodedSizeWithTag += Deal.TnC.ADAPTER.encodedSizeWithTag(8, deal.getTnc());
        }
        if (deal.getStatus_comm() != null) {
            iEncodedSizeWithTag += Deal.StatusComm.ADAPTER.encodedSizeWithTag(9, deal.getStatus_comm());
        }
        return deal.getDinecash_price() != null ? Deal.DineCashPrice.ADAPTER.encodedSizeWithTag(10, deal.getDinecash_price()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Deal deal = (Deal) obj;
        Deal.Price price = deal.getPrice();
        Deal.Price priceRedact = price != null ? Deal.Price.ADAPTER.redact(price) : null;
        Deal.Rule rule = deal.getRule();
        Deal.Rule ruleRedact = rule != null ? Deal.Rule.ADAPTER.redact(rule) : null;
        List listM256redactElements = Internal.m256redactElements(deal.getBadges(), Deal.Badge.ADAPTER);
        Deal.Button button = deal.getButton();
        Deal.Button buttonRedact = button != null ? Deal.Button.ADAPTER.redact(button) : null;
        Deal.TnC tnc = deal.getTnc();
        Deal.TnC tnCRedact = tnc != null ? Deal.TnC.ADAPTER.redact(tnc) : null;
        Deal.StatusComm status_comm = deal.getStatus_comm();
        Deal.StatusComm statusCommRedact = status_comm != null ? Deal.StatusComm.ADAPTER.redact(status_comm) : null;
        Deal.DineCashPrice dinecash_price = deal.getDinecash_price();
        return Deal.a(deal, priceRedact, ruleRedact, listM256redactElements, buttonRedact, tnCRedact, statusCommRedact, dinecash_price != null ? Deal.DineCashPrice.ADAPTER.redact(dinecash_price) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Deal deal = (Deal) obj;
        reverseProtoWriter.writeBytes(deal.unknownFields());
        if (deal.getDinecash_price() != null) {
            Deal.DineCashPrice.ADAPTER.encodeWithTag(reverseProtoWriter, 10, deal.getDinecash_price());
        }
        if (deal.getStatus_comm() != null) {
            Deal.StatusComm.ADAPTER.encodeWithTag(reverseProtoWriter, 9, deal.getStatus_comm());
        }
        if (deal.getTnc() != null) {
            Deal.TnC.ADAPTER.encodeWithTag(reverseProtoWriter, 8, deal.getTnc());
        }
        if (deal.getButton() != null) {
            Deal.Button.ADAPTER.encodeWithTag(reverseProtoWriter, 7, deal.getButton());
        }
        if (!Intrinsics.e(deal.getStatus(), Deal.Status.STATUS_INVALID.INSTANCE)) {
            Deal.Status.ADAPTER.encodeWithTag(reverseProtoWriter, 6, deal.getStatus());
        }
        Deal.Badge.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, deal.getBadges());
        if (deal.getRule() != null) {
            Deal.Rule.ADAPTER.encodeWithTag(reverseProtoWriter, 4, deal.getRule());
        }
        if (deal.getPrice() != null) {
            Deal.Price.ADAPTER.encodeWithTag(reverseProtoWriter, 3, deal.getPrice());
        }
        if (Intrinsics.e(deal.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, deal.getId());
    }
}
