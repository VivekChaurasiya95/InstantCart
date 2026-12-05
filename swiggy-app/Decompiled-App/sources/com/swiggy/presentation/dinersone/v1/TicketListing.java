package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b!\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010$R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TicketListing;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail;", "ticket_details", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "footer", "disabled_header", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "slot_styles", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Footer;Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/presentation/dinersone/v1/Styles;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "getFooter", "()Lcom/swiggy/gandalf/widgets/v2/Footer;", "getDisabled_header", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "getSlot_styles", "()Lcom/swiggy/presentation/dinersone/v1/Styles;", "Ljava/util/List;", "getTicket_details", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketListing extends Message {

    @NotNull
    public static final ProtoAdapter<TicketListing> ADAPTER = new u3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TicketListing.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.TicketListing", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", jsonName = "disabledHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Header disabled_header;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Footer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Footer footer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Styles#ADAPTER", jsonName = "slotStyles", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Styles slot_styles;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TicketDetail#ADAPTER", jsonName = "ticketDetails", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<TicketDetail> ticket_details;

    public TicketListing(Header header, List list, Cta cta, String str, Footer footer, Header header2, Styles styles, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? null : footer, (i2 & 32) != 0 ? null : header2, (i2 & 64) != 0 ? null : styles, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static TicketListing a(TicketListing ticketListing, Header header, List list, Cta cta, Footer footer, Header header2, Styles styles, ByteString byteString) {
        String str = ticketListing.background_color;
        ticketListing.getClass();
        return new TicketListing(header, list, cta, str, footer, header2, styles, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TicketListing)) {
            return false;
        }
        TicketListing ticketListing = (TicketListing) obj;
        return Intrinsics.e(unknownFields(), ticketListing.unknownFields()) && Intrinsics.e(this.header_, ticketListing.header_) && Intrinsics.e(this.ticket_details, ticketListing.ticket_details) && Intrinsics.e(this.cta, ticketListing.cta) && Intrinsics.e(this.background_color, ticketListing.background_color) && Intrinsics.e(this.footer, ticketListing.footer) && Intrinsics.e(this.disabled_header, ticketListing.disabled_header) && Intrinsics.e(this.slot_styles, ticketListing.slot_styles);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final Header getDisabled_header() {
        return this.disabled_header;
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    public final Styles getSlot_styles() {
        return this.slot_styles;
    }

    @NotNull
    public final List<TicketDetail> getTicket_details() {
        return this.ticket_details;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Header header = this.header_;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (header != null ? header.hashCode() : 0)) * 37, 37, this.ticket_details);
        Cta cta = this.cta;
        int iB = defpackage.w.b((iD + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.background_color);
        Footer footer = this.footer;
        int iHashCode2 = (iB + (footer != null ? footer.hashCode() : 0)) * 37;
        Header header2 = this.disabled_header;
        int iHashCode3 = (iHashCode2 + (header2 != null ? header2.hashCode() : 0)) * 37;
        Styles styles = this.slot_styles;
        int iHashCode4 = iHashCode3 + (styles != null ? styles.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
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
        if (!this.ticket_details.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ticket_details=", arrayList, this.ticket_details);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        Footer footer = this.footer;
        if (footer != null) {
            arrayList.add("footer=" + footer);
        }
        Header header2 = this.disabled_header;
        if (header2 != null) {
            com.swiggy.gandalf.widgets.v2.h.x("disabled_header=", header2, arrayList);
        }
        Styles styles = this.slot_styles;
        if (styles != null) {
            arrayList.add("slot_styles=" + styles);
        }
        return CollectionsKt.b0(arrayList, ", ", "TicketListing{", "}", null, 56);
    }

    public TicketListing() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public TicketListing(Header header, @NotNull List<TicketDetail> list, Cta cta, @NotNull String str, Footer footer, Header header2, Styles styles, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.cta = cta;
        this.background_color = str;
        this.footer = footer;
        this.disabled_header = header2;
        this.slot_styles = styles;
        this.ticket_details = Internal.immutableCopyOf("ticket_details", list);
    }
}
