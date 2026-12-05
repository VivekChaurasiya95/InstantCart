package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0005-./01Bi\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*¨\u00062"}, d2 = {"Lcom/swiggy/presentation/food/v2/BookingSlots;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/BookingSlots$Header;", "header_", "", "Lcom/swiggy/presentation/food/v2/BookingSlots$Slot;", "slots", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/presentation/food/v2/BookingSlots$SlotList;", "slot_list", "Lcom/swiggy/presentation/food/v2/BookingSlots$EmptyState;", "empty_state", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/presentation/food/v2/BookingSlots$SlotStyle;", "slot_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/BookingSlots$Header;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/BookingSlots$SlotList;Lcom/swiggy/presentation/food/v2/BookingSlots$EmptyState;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/presentation/food/v2/BookingSlots$SlotStyle;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/BookingSlots$Header;", "getHeader_", "()Lcom/swiggy/presentation/food/v2/BookingSlots$Header;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/food/v2/BookingSlots$SlotList;", "getSlot_list", "()Lcom/swiggy/presentation/food/v2/BookingSlots$SlotList;", "Lcom/swiggy/presentation/food/v2/BookingSlots$EmptyState;", "getEmpty_state", "()Lcom/swiggy/presentation/food/v2/BookingSlots$EmptyState;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/presentation/food/v2/BookingSlots$SlotStyle;", "getSlot_style", "()Lcom/swiggy/presentation/food/v2/BookingSlots$SlotStyle;", "Ljava/util/List;", "getSlots", "()Ljava/util/List;", "getSlots$annotations", "()V", "SlotList", "EmptyState", "Slot", "SlotStyle", "Header", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BookingSlots extends Message {

    @NotNull
    public static final ProtoAdapter<BookingSlots> ADAPTER = new x(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BookingSlots.class), "type.googleapis.com/swiggy.presentation.food.v2.BookingSlots", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BookingSlots$EmptyState#ADAPTER", jsonName = "emptyState", oneofName = "booking_state", schemaIndex = 4, tag = 5)
    private final EmptyState empty_state;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BookingSlots$Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BookingSlots$SlotList#ADAPTER", jsonName = "slotList", oneofName = "booking_state", schemaIndex = 3, tag = 4)
    private final SlotList slot_list;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BookingSlots$SlotStyle#ADAPTER", jsonName = "slotStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final SlotStyle slot_style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BookingSlots$Slot#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Slot> slots;

    public BookingSlots(Header header, List list, Cta cta, SlotList slotList, EmptyState emptyState, Analytics analytics, SlotStyle slotStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : slotList, (i2 & 16) != 0 ? null : emptyState, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? null : slotStyle, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getSlots$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BookingSlots)) {
            return false;
        }
        BookingSlots bookingSlots = (BookingSlots) obj;
        return Intrinsics.e(unknownFields(), bookingSlots.unknownFields()) && Intrinsics.e(this.header_, bookingSlots.header_) && Intrinsics.e(this.slots, bookingSlots.slots) && Intrinsics.e(this.cta, bookingSlots.cta) && Intrinsics.e(this.slot_list, bookingSlots.slot_list) && Intrinsics.e(this.empty_state, bookingSlots.empty_state) && Intrinsics.e(this.analytics, bookingSlots.analytics) && Intrinsics.e(this.slot_style, bookingSlots.slot_style);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final EmptyState getEmpty_state() {
        return this.empty_state;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    public final SlotList getSlot_list() {
        return this.slot_list;
    }

    public final SlotStyle getSlot_style() {
        return this.slot_style;
    }

    @NotNull
    public final List<Slot> getSlots() {
        return this.slots;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Header header = this.header_;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (header != null ? header.hashCode() : 0)) * 37, 37, this.slots);
        Cta cta = this.cta;
        int iHashCode2 = (iD + (cta != null ? cta.hashCode() : 0)) * 37;
        SlotList slotList = this.slot_list;
        int iHashCode3 = (iHashCode2 + (slotList != null ? slotList.hashCode() : 0)) * 37;
        EmptyState emptyState = this.empty_state;
        int iHashCode4 = (iHashCode3 + (emptyState != null ? emptyState.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode5 = (iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        SlotStyle slotStyle = this.slot_style;
        int iHashCode6 = iHashCode5 + (slotStyle != null ? slotStyle.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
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
            arrayList.add("header_=" + header);
        }
        if (!this.slots.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("slots=", arrayList, this.slots);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        SlotList slotList = this.slot_list;
        if (slotList != null) {
            arrayList.add("slot_list=" + slotList);
        }
        EmptyState emptyState = this.empty_state;
        if (emptyState != null) {
            arrayList.add("empty_state=" + emptyState);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        SlotStyle slotStyle = this.slot_style;
        if (slotStyle != null) {
            arrayList.add("slot_style=" + slotStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "BookingSlots{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/swiggy/presentation/food/v2/BookingSlots$SlotList;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/BookingSlots$Slot;", "slots", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getSlots", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SlotList extends Message {

        @NotNull
        public static final ProtoAdapter<SlotList> ADAPTER = new b0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlotList.class), "type.googleapis.com/swiggy.presentation.food.v2.BookingSlots.SlotList", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.BookingSlots$Slot#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<Slot> slots;

        public SlotList(List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SlotList)) {
                return false;
            }
            SlotList slotList = (SlotList) obj;
            return Intrinsics.e(unknownFields(), slotList.unknownFields()) && Intrinsics.e(this.slots, slotList.slots);
        }

        @NotNull
        public final List<Slot> getSlots() {
            return this.slots;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.slots.hashCode() + (unknownFields().hashCode() * 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            if (!this.slots.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("slots=", arrayList, this.slots);
            }
            return CollectionsKt.b0(arrayList, ", ", "SlotList{", "}", null, 56);
        }

        public SlotList() {
            this(null, null, 3, null);
        }

        public SlotList(@NotNull List<Slot> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.slots = Internal.immutableCopyOf("slots", list);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/BookingSlots$EmptyState;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "sub_title", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSub_title", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class EmptyState extends Message {

        @NotNull
        public static final ProtoAdapter<EmptyState> ADAPTER = new y(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EmptyState.class), "type.googleapis.com/swiggy.presentation.food.v2.BookingSlots.EmptyState", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextInfo sub_title;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo title;

        public /* synthetic */ EmptyState(TextInfo textInfo, TextInfo textInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EmptyState)) {
                return false;
            }
            EmptyState emptyState = (EmptyState) obj;
            return Intrinsics.e(unknownFields(), emptyState.unknownFields()) && Intrinsics.e(this.title, emptyState.title) && Intrinsics.e(this.sub_title, emptyState.sub_title);
        }

        public final TextInfo getSub_title() {
            return this.sub_title;
        }

        public final TextInfo getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.title;
            int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            TextInfo textInfo2 = this.sub_title;
            int iHashCode3 = iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0);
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
            TextInfo textInfo = this.title;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
            }
            TextInfo textInfo2 = this.sub_title;
            if (textInfo2 != null) {
                com.swiggy.gandalf.widgets.v2.h.z("sub_title=", textInfo2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "EmptyState{", "}", null, 56);
        }

        public EmptyState() {
            this(null, null, null, 7, null);
        }

        public EmptyState(TextInfo textInfo, TextInfo textInfo2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = textInfo;
            this.sub_title = textInfo2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/BookingSlots$Header;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "header_", "", "show_separator", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;ZLcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Z", "getShow_separator", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Header extends Message {

        @NotNull
        public static final ProtoAdapter<Header> ADAPTER = new z(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Header.class), "type.googleapis.com/swiggy.presentation.food.v2.BookingSlots.Header", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo header_;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Padding padding;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean show_separator;

        public /* synthetic */ Header(TextInfo textInfo, boolean z, Padding padding, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : padding, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Header a(Header header, TextInfo textInfo, Padding padding, ByteString byteString) {
            boolean z = header.show_separator;
            header.getClass();
            return new Header(textInfo, z, padding, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return false;
            }
            Header header = (Header) obj;
            return Intrinsics.e(unknownFields(), header.unknownFields()) && Intrinsics.e(this.header_, header.header_) && this.show_separator == header.show_separator && Intrinsics.e(this.padding, header.padding);
        }

        public final TextInfo getHeader_() {
            return this.header_;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        public final boolean getShow_separator() {
            return this.show_separator;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.header_;
            int iC = defpackage.w.c((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.show_separator);
            Padding padding = this.padding;
            int iHashCode2 = iC + (padding != null ? padding.hashCode() : 0);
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
            TextInfo textInfo = this.header_;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("header_=", textInfo, arrayList);
            }
            com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Header{", "}", null, 56);
        }

        public Header() {
            this(null, false, null, null, 15, null);
        }

        public Header(TextInfo textInfo, boolean z, Padding padding, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.header_ = textInfo;
            this.show_separator = z;
            this.padding = padding;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/presentation/food/v2/BookingSlots$SlotStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "size", "", "back_ground_colour", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "corner_radius", "", "item_spacing", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;FLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getSize", "()Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "Ljava/lang/String;", "getBack_ground_colour", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "F", "getItem_spacing", "()F", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SlotStyle extends Message {

        @NotNull
        public static final ProtoAdapter<SlotStyle> ADAPTER = new c0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlotStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.BookingSlots.SlotStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backGroundColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String back_ground_colour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final CornerRadius corner_radius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final float item_spacing;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Padding padding;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$ContainerSize#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Container.ContainerSize size;

        public /* synthetic */ SlotStyle(Container.ContainerSize containerSize, String str, Padding padding, CornerRadius cornerRadius, float f2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : containerSize, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : padding, (i2 & 8) != 0 ? null : cornerRadius, (i2 & 16) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static SlotStyle a(SlotStyle slotStyle, Container.ContainerSize containerSize, Padding padding, CornerRadius cornerRadius, ByteString byteString) {
            String str = slotStyle.back_ground_colour;
            float f2 = slotStyle.item_spacing;
            slotStyle.getClass();
            return new SlotStyle(containerSize, str, padding, cornerRadius, f2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SlotStyle)) {
                return false;
            }
            SlotStyle slotStyle = (SlotStyle) obj;
            return Intrinsics.e(unknownFields(), slotStyle.unknownFields()) && Intrinsics.e(this.size, slotStyle.size) && Intrinsics.e(this.back_ground_colour, slotStyle.back_ground_colour) && Intrinsics.e(this.padding, slotStyle.padding) && Intrinsics.e(this.corner_radius, slotStyle.corner_radius) && this.item_spacing == slotStyle.item_spacing;
        }

        @NotNull
        public final String getBack_ground_colour() {
            return this.back_ground_colour;
        }

        public final CornerRadius getCorner_radius() {
            return this.corner_radius;
        }

        public final float getItem_spacing() {
            return this.item_spacing;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        public final Container.ContainerSize getSize() {
            return this.size;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Container.ContainerSize containerSize = this.size;
            int iB = defpackage.w.b((iHashCode + (containerSize != null ? containerSize.hashCode() : 0)) * 37, 37, this.back_ground_colour);
            Padding padding = this.padding;
            int iHashCode2 = (iB + (padding != null ? padding.hashCode() : 0)) * 37;
            CornerRadius cornerRadius = this.corner_radius;
            int iHashCode3 = Float.hashCode(this.item_spacing) + ((iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37);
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
            Container.ContainerSize containerSize = this.size;
            if (containerSize != null) {
                arrayList.add("size=" + containerSize);
            }
            com.google.android.gms.internal.ads.a.v("back_ground_colour=", Internal.sanitize(this.back_ground_colour), arrayList);
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            CornerRadius cornerRadius = this.corner_radius;
            if (cornerRadius != null) {
                arrayList.add("corner_radius=" + cornerRadius);
            }
            com.google.android.gms.internal.ads.a.p("item_spacing=", this.item_spacing, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "SlotStyle{", "}", null, 56);
        }

        public SlotStyle() {
            this(null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 63, null);
        }

        public SlotStyle(Container.ContainerSize containerSize, @NotNull String str, Padding padding, CornerRadius cornerRadius, float f2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.size = containerSize;
            this.back_ground_colour = str;
            this.padding = padding;
            this.corner_radius = cornerRadius;
            this.item_spacing = f2;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/BookingSlots$Slot;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "sub_title", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSub_title", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Slot extends Message {

        @NotNull
        public static final ProtoAdapter<Slot> ADAPTER = new a0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Slot.class), "type.googleapis.com/swiggy.presentation.food.v2.BookingSlots.Slot", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final TextInfo sub_title;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextInfo title;

        public /* synthetic */ Slot(String str, TextInfo textInfo, TextInfo textInfo2, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? null : textInfo2, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Slot a(Slot slot, TextInfo textInfo, TextInfo textInfo2, Cta cta, ByteString byteString) {
            String str = slot.id;
            slot.getClass();
            return new Slot(str, textInfo, textInfo2, cta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Slot)) {
                return false;
            }
            Slot slot = (Slot) obj;
            return Intrinsics.e(unknownFields(), slot.unknownFields()) && Intrinsics.e(this.id, slot.id) && Intrinsics.e(this.title, slot.title) && Intrinsics.e(this.sub_title, slot.sub_title) && Intrinsics.e(this.cta, slot.cta);
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final TextInfo getSub_title() {
            return this.sub_title;
        }

        public final TextInfo getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
            TextInfo textInfo = this.title;
            int iHashCode = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            TextInfo textInfo2 = this.sub_title;
            int iHashCode2 = (iHashCode + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
            Cta cta = this.cta;
            int iHashCode3 = iHashCode2 + (cta != null ? cta.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            TextInfo textInfo = this.title;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
            }
            TextInfo textInfo2 = this.sub_title;
            if (textInfo2 != null) {
                com.swiggy.gandalf.widgets.v2.h.z("sub_title=", textInfo2, arrayList);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Slot{", "}", null, 56);
        }

        public Slot() {
            this(null, null, null, null, null, 31, null);
        }

        public Slot(@NotNull String str, TextInfo textInfo, TextInfo textInfo2, Cta cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.title = textInfo;
            this.sub_title = textInfo2;
            this.cta = cta;
        }
    }

    public BookingSlots() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public BookingSlots(Header header, @NotNull List<Slot> list, Cta cta, SlotList slotList, EmptyState emptyState, Analytics analytics, SlotStyle slotStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.cta = cta;
        this.slot_list = slotList;
        this.empty_state = emptyState;
        this.analytics = analytics;
        this.slot_style = slotStyle;
        this.slots = Internal.immutableCopyOf("slots", list);
        if (Internal.countNonNull(slotList, emptyState) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of slot_list, empty_state may be non-null");
        throw null;
    }
}
