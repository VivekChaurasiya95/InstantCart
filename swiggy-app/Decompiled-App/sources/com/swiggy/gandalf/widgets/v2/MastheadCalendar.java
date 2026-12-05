package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bBA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MastheadCalendar;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MastheadCalendar$ItemStyle;", "item_style", "Lcom/squareup/wire/AnyMessage;", "card", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/CalendarHelpCard;", "help_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MastheadCalendar$ItemStyle;Lcom/squareup/wire/AnyMessage;Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/gandalf/widgets/v2/CalendarHelpCard;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MastheadCalendar$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/MastheadCalendar$ItemStyle;", "Lcom/squareup/wire/AnyMessage;", "getCard", "()Lcom/squareup/wire/AnyMessage;", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/CalendarHelpCard;", "getHelp_card", "()Lcom/swiggy/gandalf/widgets/v2/CalendarHelpCard;", "ItemStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MastheadCalendar extends Message {

    @NotNull
    public static final ProtoAdapter<MastheadCalendar> ADAPTER = new he(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MastheadCalendar.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MastheadCalendar", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/masthead.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final AnyMessage card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Header header_;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CalendarHelpCard#ADAPTER", jsonName = "helpCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CalendarHelpCard help_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MastheadCalendar$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ItemStyle item_style;

    public /* synthetic */ MastheadCalendar(ItemStyle itemStyle, AnyMessage anyMessage, Header header, CalendarHelpCard calendarHelpCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itemStyle, (i2 & 2) != 0 ? null : anyMessage, (i2 & 4) != 0 ? null : header, (i2 & 8) != 0 ? null : calendarHelpCard, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MastheadCalendar)) {
            return false;
        }
        MastheadCalendar mastheadCalendar = (MastheadCalendar) obj;
        return Intrinsics.e(unknownFields(), mastheadCalendar.unknownFields()) && Intrinsics.e(this.item_style, mastheadCalendar.item_style) && Intrinsics.e(this.card, mastheadCalendar.card) && Intrinsics.e(this.header_, mastheadCalendar.header_) && Intrinsics.e(this.help_card, mastheadCalendar.help_card);
    }

    public final AnyMessage getCard() {
        return this.card;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    public final CalendarHelpCard getHelp_card() {
        return this.help_card;
    }

    public final ItemStyle getItem_style() {
        return this.item_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ItemStyle itemStyle = this.item_style;
        int iHashCode2 = (iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        AnyMessage anyMessage = this.card;
        int iHashCode3 = (iHashCode2 + (anyMessage != null ? anyMessage.hashCode() : 0)) * 37;
        Header header = this.header_;
        int iHashCode4 = (iHashCode3 + (header != null ? header.hashCode() : 0)) * 37;
        CalendarHelpCard calendarHelpCard = this.help_card;
        int iHashCode5 = iHashCode4 + (calendarHelpCard != null ? calendarHelpCard.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            arrayList.add("item_style=" + itemStyle);
        }
        AnyMessage anyMessage = this.card;
        if (anyMessage != null) {
            arrayList.add("card=" + anyMessage);
        }
        Header header = this.header_;
        if (header != null) {
            h.x("header_=", header, arrayList);
        }
        CalendarHelpCard calendarHelpCard = this.help_card;
        if (calendarHelpCard != null) {
            arrayList.add("help_card=" + calendarHelpCard);
        }
        return CollectionsKt.b0(arrayList, ", ", "MastheadCalendar{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MastheadCalendar$ItemStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ItemStyle> ADAPTER = new ie(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MastheadCalendar.ItemStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/masthead.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Dimension width;

        public /* synthetic */ ItemStyle(Dimension dimension, Dimension dimension2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemStyle)) {
                return false;
            }
            ItemStyle itemStyle = (ItemStyle) obj;
            return Intrinsics.e(unknownFields(), itemStyle.unknownFields()) && Intrinsics.e(this.width, itemStyle.width) && Intrinsics.e(this.height, itemStyle.height);
        }

        public final Dimension getHeight() {
            return this.height;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Dimension dimension = this.width;
            int iHashCode2 = (iHashCode + (dimension != null ? dimension.hashCode() : 0)) * 37;
            Dimension dimension2 = this.height;
            int iHashCode3 = iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0);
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
            Dimension dimension = this.width;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
            }
            Dimension dimension2 = this.height;
            if (dimension2 != null) {
                com.swiggy.assure.v1.x0.y("height=", dimension2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ItemStyle{", "}", null, 56);
        }

        public ItemStyle() {
            this(null, null, null, 7, null);
        }

        public ItemStyle(Dimension dimension, Dimension dimension2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = dimension;
            this.height = dimension2;
        }
    }

    public MastheadCalendar() {
        this(null, null, null, null, null, 31, null);
    }

    public MastheadCalendar(ItemStyle itemStyle, AnyMessage anyMessage, Header header, CalendarHelpCard calendarHelpCard, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.item_style = itemStyle;
        this.card = anyMessage;
        this.header_ = header;
        this.help_card = calendarHelpCard;
    }
}
