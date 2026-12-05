package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DateAndGuestWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail;", "ticket_detail", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo;", "deal_timing_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/TicketDetail;Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail;", "getTicket_detail", "()Lcom/swiggy/presentation/dinersone/v1/TicketDetail;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo;", "getDeal_timing_info", "()Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DateAndGuestWidget extends Message {

    @NotNull
    public static final ProtoAdapter<DateAndGuestWidget> ADAPTER = new r(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DateAndGuestWidget.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DateAndGuestWidget", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealTimingInfo#ADAPTER", jsonName = "dealTimingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final DealTimingInfo deal_timing_info;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TicketDetail#ADAPTER", jsonName = "ticketDetail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TicketDetail ticket_detail;

    public /* synthetic */ DateAndGuestWidget(TicketDetail ticketDetail, DealTimingInfo dealTimingInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : ticketDetail, (i2 & 2) != 0 ? null : dealTimingInfo, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DateAndGuestWidget)) {
            return false;
        }
        DateAndGuestWidget dateAndGuestWidget = (DateAndGuestWidget) obj;
        return Intrinsics.e(unknownFields(), dateAndGuestWidget.unknownFields()) && Intrinsics.e(this.ticket_detail, dateAndGuestWidget.ticket_detail) && Intrinsics.e(this.deal_timing_info, dateAndGuestWidget.deal_timing_info);
    }

    public final DealTimingInfo getDeal_timing_info() {
        return this.deal_timing_info;
    }

    public final TicketDetail getTicket_detail() {
        return this.ticket_detail;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TicketDetail ticketDetail = this.ticket_detail;
        int iHashCode2 = (iHashCode + (ticketDetail != null ? ticketDetail.hashCode() : 0)) * 37;
        DealTimingInfo dealTimingInfo = this.deal_timing_info;
        int iHashCode3 = iHashCode2 + (dealTimingInfo != null ? dealTimingInfo.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TicketDetail ticketDetail = this.ticket_detail;
        if (ticketDetail != null) {
            arrayList.add("ticket_detail=" + ticketDetail);
        }
        DealTimingInfo dealTimingInfo = this.deal_timing_info;
        if (dealTimingInfo != null) {
            arrayList.add("deal_timing_info=" + dealTimingInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "DateAndGuestWidget{", "}", null, 56);
    }

    public DateAndGuestWidget() {
        this(null, null, null, 7, null);
    }

    public DateAndGuestWidget(TicketDetail ticketDetail, DealTimingInfo dealTimingInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.ticket_detail = ticketDetail;
        this.deal_timing_info = dealTimingInfo;
    }
}
