package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.Tab;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)Bs\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b\r\u0010!R\u001a\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b\u0010\u0010!R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b(\u0010'¨\u0006*"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "header_", "", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;", "dates", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "slot_styles", "Lcom/swiggy/presentation/dinersone/v1/CombinedTicketListingInfo;", "offers", "", "is_slot_sold_out_enabled", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "slot_group_header", "is_offer_default_selection_enabled", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;", "display_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/RichText;Ljava/util/List;Lcom/swiggy/presentation/dinersone/v1/Styles;Lcom/swiggy/presentation/dinersone/v1/CombinedTicketListingInfo;ZLjava/util/List;ZLcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Lcom/swiggy/presentation/dinersone/v1/Styles;", "getSlot_styles", "()Lcom/swiggy/presentation/dinersone/v1/Styles;", "Lcom/swiggy/presentation/dinersone/v1/CombinedTicketListingInfo;", "getOffers", "()Lcom/swiggy/presentation/dinersone/v1/CombinedTicketListingInfo;", "Z", "()Z", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;", "getDisplay_type", "()Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;", "Ljava/util/List;", "getDates", "()Ljava/util/List;", "getSlot_group_header", "DisplayType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealTimingInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DealTimingInfo> ADAPTER = new y(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DealTimingInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DealTimingInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealDateInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<DealDateInfo> dates;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealTimingInfo$DisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final DisplayType display_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RichText header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOfferDefaultSelectionEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean is_offer_default_selection_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSlotSoldOutEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean is_slot_sold_out_enabled;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.CombinedTicketListingInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CombinedTicketListingInfo offers;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab#ADAPTER", jsonName = "slotGroupHeader", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Tab> slot_group_header;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Styles#ADAPTER", jsonName = "slotStyles", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Styles slot_styles;

    public DealTimingInfo(RichText richText, List list, Styles styles, CombinedTicketListingInfo combinedTicketListingInfo, boolean z, List list2, boolean z2, DisplayType displayType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : richText, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : styles, (i2 & 8) != 0 ? null : combinedTicketListingInfo, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? DisplayType.DISPLAY_TYPE_INVALID.INSTANCE : displayType, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static DealTimingInfo a(DealTimingInfo dealTimingInfo, RichText richText, List list, Styles styles, CombinedTicketListingInfo combinedTicketListingInfo, List list2, ByteString byteString) {
        boolean z = dealTimingInfo.is_slot_sold_out_enabled;
        boolean z2 = dealTimingInfo.is_offer_default_selection_enabled;
        DisplayType displayType = dealTimingInfo.display_type;
        dealTimingInfo.getClass();
        return new DealTimingInfo(richText, list, styles, combinedTicketListingInfo, z, list2, z2, displayType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DealTimingInfo)) {
            return false;
        }
        DealTimingInfo dealTimingInfo = (DealTimingInfo) obj;
        return Intrinsics.e(unknownFields(), dealTimingInfo.unknownFields()) && Intrinsics.e(this.header_, dealTimingInfo.header_) && Intrinsics.e(this.dates, dealTimingInfo.dates) && Intrinsics.e(this.slot_styles, dealTimingInfo.slot_styles) && Intrinsics.e(this.offers, dealTimingInfo.offers) && this.is_slot_sold_out_enabled == dealTimingInfo.is_slot_sold_out_enabled && Intrinsics.e(this.slot_group_header, dealTimingInfo.slot_group_header) && this.is_offer_default_selection_enabled == dealTimingInfo.is_offer_default_selection_enabled && Intrinsics.e(this.display_type, dealTimingInfo.display_type);
    }

    @NotNull
    public final List<DealDateInfo> getDates() {
        return this.dates;
    }

    @NotNull
    public final DisplayType getDisplay_type() {
        return this.display_type;
    }

    public final RichText getHeader_() {
        return this.header_;
    }

    public final CombinedTicketListingInfo getOffers() {
        return this.offers;
    }

    @NotNull
    public final List<Tab> getSlot_group_header() {
        return this.slot_group_header;
    }

    public final Styles getSlot_styles() {
        return this.slot_styles;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        RichText richText = this.header_;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (richText != null ? richText.hashCode() : 0)) * 37, 37, this.dates);
        Styles styles = this.slot_styles;
        int iHashCode2 = (iD + (styles != null ? styles.hashCode() : 0)) * 37;
        CombinedTicketListingInfo combinedTicketListingInfo = this.offers;
        int iHashCode3 = this.display_type.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.c((iHashCode2 + (combinedTicketListingInfo != null ? combinedTicketListingInfo.hashCode() : 0)) * 37, 37, this.is_slot_sold_out_enabled), 37, this.slot_group_header), 37, this.is_offer_default_selection_enabled);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_offer_default_selection_enabled, reason: from getter */
    public final boolean getIs_offer_default_selection_enabled() {
        return this.is_offer_default_selection_enabled;
    }

    /* JADX INFO: renamed from: is_slot_sold_out_enabled, reason: from getter */
    public final boolean getIs_slot_sold_out_enabled() {
        return this.is_slot_sold_out_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        RichText richText = this.header_;
        if (richText != null) {
            arrayList.add("header_=" + richText);
        }
        if (!this.dates.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dates=", arrayList, this.dates);
        }
        Styles styles = this.slot_styles;
        if (styles != null) {
            arrayList.add("slot_styles=" + styles);
        }
        CombinedTicketListingInfo combinedTicketListingInfo = this.offers;
        if (combinedTicketListingInfo != null) {
            arrayList.add("offers=" + combinedTicketListingInfo);
        }
        com.appsflyer.internal.k.y("is_slot_sold_out_enabled=", arrayList, this.is_slot_sold_out_enabled);
        if (!this.slot_group_header.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("slot_group_header=", arrayList, this.slot_group_header);
        }
        com.appsflyer.internal.k.y("is_offer_default_selection_enabled=", arrayList, this.is_offer_default_selection_enabled);
        arrayList.add("display_type=" + this.display_type);
        return CollectionsKt.b0(arrayList, ", ", "DealTimingInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISPLAY_TYPE_INVALID", "DISPLAY_TYPE_DROPDOWN", "DISPLAY_TYPE_SCROLL", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType$DISPLAY_TYPE_DROPDOWN;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType$DISPLAY_TYPE_SCROLL;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DisplayType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DisplayType> ADAPTER = new z(kotlin.jvm.internal.q.a(DisplayType.class), Syntax.PROTO_3, DISPLAY_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27049a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType$DISPLAY_TYPE_DROPDOWN;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_DROPDOWN extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_DROPDOWN INSTANCE = new DISPLAY_TYPE_DROPDOWN();

            private DISPLAY_TYPE_DROPDOWN() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_DROPDOWN);
            }

            public final int hashCode() {
                return -690639260;
            }

            public final String toString() {
                return "DISPLAY_TYPE_DROPDOWN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_INVALID extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_INVALID INSTANCE = new DISPLAY_TYPE_INVALID();

            private DISPLAY_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1789334236;
            }

            public final String toString() {
                return "DISPLAY_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType$DISPLAY_TYPE_SCROLL;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_SCROLL extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_SCROLL INSTANCE = new DISPLAY_TYPE_SCROLL();

            private DISPLAY_TYPE_SCROLL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_SCROLL);
            }

            public final int hashCode() {
                return 1742327264;
            }

            public final String toString() {
                return "DISPLAY_TYPE_SCROLL";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/DealTimingInfo$DisplayType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DisplayType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.dinersone.v1.DealTimingInfo.DisplayType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26734a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DisplayType(int i2) {
            this.f27049a = i2;
        }

        @NotNull
        public static final DisplayType fromValue(int i2) {
            if (i2 == 0) {
                return DISPLAY_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : DISPLAY_TYPE_SCROLL.INSTANCE;
            }
            return DISPLAY_TYPE_DROPDOWN.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26734a() {
            return this.f27049a;
        }

        public /* synthetic */ DisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public DealTimingInfo() {
        this(null, null, null, null, false, null, false, null, null, 511, null);
    }

    public DealTimingInfo(RichText richText, @NotNull List<DealDateInfo> list, Styles styles, CombinedTicketListingInfo combinedTicketListingInfo, boolean z, @NotNull List<Tab> list2, boolean z2, @NotNull DisplayType displayType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = richText;
        this.slot_styles = styles;
        this.offers = combinedTicketListingInfo;
        this.is_slot_sold_out_enabled = z;
        this.is_offer_default_selection_enabled = z2;
        this.display_type = displayType;
        this.dates = Internal.immutableCopyOf("dates", list);
        this.slot_group_header = Internal.immutableCopyOf("slot_group_header", list2);
    }
}
