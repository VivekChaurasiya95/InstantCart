package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0007\u0010\rR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TicketListing;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/OfferInfo;", "tickets", "", "is_event_multiselect", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;ZLokio/ByteString;)V", "Z", "()Z", "Ljava/util/List;", "getTickets", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketListing extends Message {

    @NotNull
    public static final ProtoAdapter<TicketListing> ADAPTER = new pp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TicketListing.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TicketListing", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/ticket_listing.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEventMultiselect", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_event_multiselect;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OfferInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<OfferInfo> tickets;

    public TicketListing(List list, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static TicketListing a(TicketListing ticketListing, List list, ByteString byteString) {
        boolean z = ticketListing.is_event_multiselect;
        ticketListing.getClass();
        return new TicketListing(list, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TicketListing)) {
            return false;
        }
        TicketListing ticketListing = (TicketListing) obj;
        return Intrinsics.e(unknownFields(), ticketListing.unknownFields()) && Intrinsics.e(this.tickets, ticketListing.tickets) && this.is_event_multiselect == ticketListing.is_event_multiselect;
    }

    @NotNull
    public final List<OfferInfo> getTickets() {
        return this.tickets;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.is_event_multiselect) + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.tickets);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_event_multiselect, reason: from getter */
    public final boolean getIs_event_multiselect() {
        return this.is_event_multiselect;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.tickets.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tickets=", arrayList, this.tickets);
        }
        com.appsflyer.internal.k.y("is_event_multiselect=", arrayList, this.is_event_multiselect);
        return CollectionsKt.b0(arrayList, ", ", "TicketListing{", "}", null, 56);
    }

    public TicketListing(@NotNull List<OfferInfo> list, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_event_multiselect = z;
        this.tickets = Internal.immutableCopyOf("tickets", list);
    }

    public TicketListing() {
        this(null, false, null, 7, null);
    }
}
