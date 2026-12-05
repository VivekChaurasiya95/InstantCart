package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CalendarHelpCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/CalendarDropDownStrip;", "calendar_strip", "Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "help_card", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/CalendarDropDownStrip;Lcom/swiggy/gandalf/widgets/v2/HelpCard;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/CalendarDropDownStrip;", "getCalendar_strip", "()Lcom/swiggy/gandalf/widgets/v2/CalendarDropDownStrip;", "Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "getHelp_card", "()Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CalendarHelpCard extends Message {

    @NotNull
    public static final ProtoAdapter<CalendarHelpCard> ADAPTER = new t2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CalendarHelpCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CalendarHelpCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/calendar_popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CalendarDropDownStrip#ADAPTER", jsonName = "calendarStrip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final CalendarDropDownStrip calendar_strip;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HelpCard#ADAPTER", jsonName = "helpCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final HelpCard help_card;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String widget_id;

    public /* synthetic */ CalendarHelpCard(CalendarDropDownStrip calendarDropDownStrip, HelpCard helpCard, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : calendarDropDownStrip, (i2 & 2) != 0 ? null : helpCard, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static CalendarHelpCard a(CalendarHelpCard calendarHelpCard, CalendarDropDownStrip calendarDropDownStrip, HelpCard helpCard, ByteString byteString) {
        String str = calendarHelpCard.widget_id;
        calendarHelpCard.getClass();
        return new CalendarHelpCard(calendarDropDownStrip, helpCard, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CalendarHelpCard)) {
            return false;
        }
        CalendarHelpCard calendarHelpCard = (CalendarHelpCard) obj;
        return Intrinsics.e(unknownFields(), calendarHelpCard.unknownFields()) && Intrinsics.e(this.calendar_strip, calendarHelpCard.calendar_strip) && Intrinsics.e(this.help_card, calendarHelpCard.help_card) && Intrinsics.e(this.widget_id, calendarHelpCard.widget_id);
    }

    public final CalendarDropDownStrip getCalendar_strip() {
        return this.calendar_strip;
    }

    public final HelpCard getHelp_card() {
        return this.help_card;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        CalendarDropDownStrip calendarDropDownStrip = this.calendar_strip;
        int iHashCode2 = (iHashCode + (calendarDropDownStrip != null ? calendarDropDownStrip.hashCode() : 0)) * 37;
        HelpCard helpCard = this.help_card;
        int iHashCode3 = this.widget_id.hashCode() + ((iHashCode2 + (helpCard != null ? helpCard.hashCode() : 0)) * 37);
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
        CalendarDropDownStrip calendarDropDownStrip = this.calendar_strip;
        if (calendarDropDownStrip != null) {
            arrayList.add("calendar_strip=" + calendarDropDownStrip);
        }
        HelpCard helpCard = this.help_card;
        if (helpCard != null) {
            arrayList.add("help_card=" + helpCard);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CalendarHelpCard{", "}", null, 56);
    }

    public CalendarHelpCard() {
        this(null, null, null, null, 15, null);
    }

    public CalendarHelpCard(CalendarDropDownStrip calendarDropDownStrip, HelpCard helpCard, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.calendar_strip = calendarDropDownStrip;
        this.help_card = helpCard;
        this.widget_id = str;
    }
}
