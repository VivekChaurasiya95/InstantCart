package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CalendarDropDownStrip;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;", "calendar_popup", "Lcom/swiggy/gandalf/widgets/v2/ToolTip;", "tooltip", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;Lcom/swiggy/gandalf/widgets/v2/ToolTip;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;", "getCalendar_popup", "()Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;", "Lcom/swiggy/gandalf/widgets/v2/ToolTip;", "getTooltip", "()Lcom/swiggy/gandalf/widgets/v2/ToolTip;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CalendarDropDownStrip extends Message {

    @NotNull
    public static final ProtoAdapter<CalendarDropDownStrip> ADAPTER = new s2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CalendarDropDownStrip.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CalendarDropDownStrip", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/calendar_popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CalendarPopUp#ADAPTER", jsonName = "calendarPopup", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CalendarPopUp calendar_popup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ToolTip#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ToolTip tooltip;

    public /* synthetic */ CalendarDropDownStrip(String str, CalendarPopUp calendarPopUp, ToolTip toolTip, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : calendarPopUp, (i2 & 4) != 0 ? null : toolTip, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static CalendarDropDownStrip a(CalendarDropDownStrip calendarDropDownStrip, CalendarPopUp calendarPopUp, ToolTip toolTip, ByteString byteString) {
        String str = calendarDropDownStrip.title;
        calendarDropDownStrip.getClass();
        return new CalendarDropDownStrip(str, calendarPopUp, toolTip, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CalendarDropDownStrip)) {
            return false;
        }
        CalendarDropDownStrip calendarDropDownStrip = (CalendarDropDownStrip) obj;
        return Intrinsics.e(unknownFields(), calendarDropDownStrip.unknownFields()) && Intrinsics.e(this.title, calendarDropDownStrip.title) && Intrinsics.e(this.calendar_popup, calendarDropDownStrip.calendar_popup) && Intrinsics.e(this.tooltip, calendarDropDownStrip.tooltip);
    }

    public final CalendarPopUp getCalendar_popup() {
        return this.calendar_popup;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final ToolTip getTooltip() {
        return this.tooltip;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
        CalendarPopUp calendarPopUp = this.calendar_popup;
        int iHashCode = (iB + (calendarPopUp != null ? calendarPopUp.hashCode() : 0)) * 37;
        ToolTip toolTip = this.tooltip;
        int iHashCode2 = iHashCode + (toolTip != null ? toolTip.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        CalendarPopUp calendarPopUp = this.calendar_popup;
        if (calendarPopUp != null) {
            arrayList.add("calendar_popup=" + calendarPopUp);
        }
        ToolTip toolTip = this.tooltip;
        if (toolTip != null) {
            arrayList.add("tooltip=" + toolTip);
        }
        return CollectionsKt.b0(arrayList, ", ", "CalendarDropDownStrip{", "}", null, 56);
    }

    public CalendarDropDownStrip() {
        this(null, null, null, null, 15, null);
    }

    public CalendarDropDownStrip(@NotNull String str, CalendarPopUp calendarPopUp, ToolTip toolTip, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.calendar_popup = calendarPopUp;
        this.tooltip = toolTip;
    }
}
