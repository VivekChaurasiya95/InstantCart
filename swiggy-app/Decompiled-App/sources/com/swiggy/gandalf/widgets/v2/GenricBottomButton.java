package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b%\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b&\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b'\u0010\u0017¨\u0006("}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GenricBottomButton;", "Lcom/squareup/wire/Message;", "", "", "button_text", "callout_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;", "calendar_popup", "Lcom/squareup/wire/AnyMessage;", "callout_icon", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "button_text_color", "button_color", "background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;Lcom/squareup/wire/AnyMessage;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getButton_text", "()Ljava/lang/String;", "getCallout_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;", "getCalendar_popup", "()Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;", "Lcom/squareup/wire/AnyMessage;", "getCallout_icon", "()Lcom/squareup/wire/AnyMessage;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getButton_text_color", "getButton_color", "getBackground_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenricBottomButton extends Message {

    @NotNull
    public static final ProtoAdapter<GenricBottomButton> ADAPTER = new r8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GenricBottomButton.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GenricBottomButton", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/generic_bottom_button.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String button_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String button_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String button_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CalendarPopUp#ADAPTER", jsonName = "calendarPopup", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CalendarPopUp calendar_popup;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "calloutIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final AnyMessage callout_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "calloutText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String callout_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    public /* synthetic */ GenricBottomButton(String str, String str2, Cta cta, CalendarPopUp calendarPopUp, AnyMessage anyMessage, Analytics analytics, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : calendarPopUp, (i2 & 16) != 0 ? null : anyMessage, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? "" : str4, (i2 & 256) != 0 ? "" : str5, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static GenricBottomButton a(GenricBottomButton genricBottomButton, Cta cta, CalendarPopUp calendarPopUp, AnyMessage anyMessage, Analytics analytics, ByteString byteString) {
        String str = genricBottomButton.button_text;
        String str2 = genricBottomButton.callout_text;
        String str3 = genricBottomButton.button_text_color;
        String str4 = genricBottomButton.button_color;
        String str5 = genricBottomButton.background_color;
        genricBottomButton.getClass();
        return new GenricBottomButton(str, str2, cta, calendarPopUp, anyMessage, analytics, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GenricBottomButton)) {
            return false;
        }
        GenricBottomButton genricBottomButton = (GenricBottomButton) obj;
        return Intrinsics.e(unknownFields(), genricBottomButton.unknownFields()) && Intrinsics.e(this.button_text, genricBottomButton.button_text) && Intrinsics.e(this.callout_text, genricBottomButton.callout_text) && Intrinsics.e(this.cta, genricBottomButton.cta) && Intrinsics.e(this.calendar_popup, genricBottomButton.calendar_popup) && Intrinsics.e(this.callout_icon, genricBottomButton.callout_icon) && Intrinsics.e(this.analytics, genricBottomButton.analytics) && Intrinsics.e(this.button_text_color, genricBottomButton.button_text_color) && Intrinsics.e(this.button_color, genricBottomButton.button_color) && Intrinsics.e(this.background_color, genricBottomButton.background_color);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getButton_color() {
        return this.button_color;
    }

    @NotNull
    public final String getButton_text() {
        return this.button_text;
    }

    @NotNull
    public final String getButton_text_color() {
        return this.button_text_color;
    }

    public final CalendarPopUp getCalendar_popup() {
        return this.calendar_popup;
    }

    public final AnyMessage getCallout_icon() {
        return this.callout_icon;
    }

    @NotNull
    public final String getCallout_text() {
        return this.callout_text;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.button_text), 37, this.callout_text);
        Cta cta = this.cta;
        int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
        CalendarPopUp calendarPopUp = this.calendar_popup;
        int iHashCode2 = (iHashCode + (calendarPopUp != null ? calendarPopUp.hashCode() : 0)) * 37;
        AnyMessage anyMessage = this.callout_icon;
        int iHashCode3 = (iHashCode2 + (anyMessage != null ? anyMessage.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = this.background_color.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.button_text_color), 37, this.button_color);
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
        com.google.android.gms.internal.ads.a.v("button_text=", Internal.sanitize(this.button_text), arrayList);
        com.google.android.gms.internal.ads.a.v("callout_text=", Internal.sanitize(this.callout_text), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        CalendarPopUp calendarPopUp = this.calendar_popup;
        if (calendarPopUp != null) {
            arrayList.add("calendar_popup=" + calendarPopUp);
        }
        AnyMessage anyMessage = this.callout_icon;
        if (anyMessage != null) {
            arrayList.add("callout_icon=" + anyMessage);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("button_text_color=", Internal.sanitize(this.button_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("button_color=", Internal.sanitize(this.button_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "GenricBottomButton{", "}", null, 56);
    }

    public GenricBottomButton() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public GenricBottomButton(@NotNull String str, @NotNull String str2, Cta cta, CalendarPopUp calendarPopUp, AnyMessage anyMessage, Analytics analytics, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.button_text = str;
        this.callout_text = str2;
        this.cta = cta;
        this.calendar_popup = calendarPopUp;
        this.callout_icon = anyMessage;
        this.analytics = analytics;
        this.button_text_color = str3;
        this.button_color = str4;
        this.background_color = str5;
    }
}
