package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CombinedTicketListingInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "", "Lcom/swiggy/presentation/dinersone/v1/TicketListing;", "ticket_listings", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "footer", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Footer;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "getFooter", "()Lcom/swiggy/gandalf/widgets/v2/Footer;", "Ljava/util/List;", "getTicket_listings", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CombinedTicketListingInfo extends Message {

    @NotNull
    public static final ProtoAdapter<CombinedTicketListingInfo> ADAPTER = new j(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CombinedTicketListingInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.CombinedTicketListingInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Footer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Footer footer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TicketListing#ADAPTER", jsonName = "ticketListings", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<TicketListing> ticket_listings;

    public CombinedTicketListingInfo(Header header, List list, Footer footer, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : footer, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CombinedTicketListingInfo)) {
            return false;
        }
        CombinedTicketListingInfo combinedTicketListingInfo = (CombinedTicketListingInfo) obj;
        return Intrinsics.e(unknownFields(), combinedTicketListingInfo.unknownFields()) && Intrinsics.e(this.header_, combinedTicketListingInfo.header_) && Intrinsics.e(this.ticket_listings, combinedTicketListingInfo.ticket_listings) && Intrinsics.e(this.footer, combinedTicketListingInfo.footer);
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final List<TicketListing> getTicket_listings() {
        return this.ticket_listings;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Header header = this.header_;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (header != null ? header.hashCode() : 0)) * 37, 37, this.ticket_listings);
        Footer footer = this.footer;
        int iHashCode2 = iD + (footer != null ? footer.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Header header = this.header_;
        if (header != null) {
            com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
        }
        if (!this.ticket_listings.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ticket_listings=", arrayList, this.ticket_listings);
        }
        Footer footer = this.footer;
        if (footer != null) {
            arrayList.add("footer=" + footer);
        }
        return CollectionsKt.b0(arrayList, ", ", "CombinedTicketListingInfo{", "}", null, 56);
    }

    public CombinedTicketListingInfo(Header header, @NotNull List<TicketListing> list, Footer footer, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.footer = footer;
        this.ticket_listings = Internal.immutableCopyOf("ticket_listings", list);
    }

    public CombinedTicketListingInfo() {
        this(null, null, null, null, 15, null);
    }
}
