package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidgetListWithStyle;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget;", "upcoming_bookings", "Lcom/swiggy/gandalf/widgets/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Style;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "Ljava/util/List;", "getUpcoming_bookings", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReminderNudgeWidgetListWithStyle extends Message {

    @NotNull
    public static final ProtoAdapter<ReminderNudgeWidgetListWithStyle> ADAPTER = new ak(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReminderNudgeWidgetListWithStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReminderNudgeWidgetListWithStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/reminder_nudge_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Style style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget#ADAPTER", jsonName = "upcomingBookings", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<ReminderNudgeWidget> upcoming_bookings;

    public ReminderNudgeWidgetListWithStyle(List list, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReminderNudgeWidgetListWithStyle)) {
            return false;
        }
        ReminderNudgeWidgetListWithStyle reminderNudgeWidgetListWithStyle = (ReminderNudgeWidgetListWithStyle) obj;
        return Intrinsics.e(unknownFields(), reminderNudgeWidgetListWithStyle.unknownFields()) && Intrinsics.e(this.upcoming_bookings, reminderNudgeWidgetListWithStyle.upcoming_bookings) && Intrinsics.e(this.style, reminderNudgeWidgetListWithStyle.style);
    }

    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final List<ReminderNudgeWidget> getUpcoming_bookings() {
        return this.upcoming_bookings;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.upcoming_bookings);
        Style style = this.style;
        int iHashCode = iD + (style != null ? style.hashCode() : 0);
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
        if (!this.upcoming_bookings.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("upcoming_bookings=", arrayList, this.upcoming_bookings);
        }
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        return CollectionsKt.b0(arrayList, ", ", "ReminderNudgeWidgetListWithStyle{", "}", null, 56);
    }

    public ReminderNudgeWidgetListWithStyle(@NotNull List<ReminderNudgeWidget> list, Style style, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = style;
        this.upcoming_bookings = Internal.immutableCopyOf("upcoming_bookings", list);
    }

    public ReminderNudgeWidgetListWithStyle() {
        this(null, null, null, 7, null);
    }
}
