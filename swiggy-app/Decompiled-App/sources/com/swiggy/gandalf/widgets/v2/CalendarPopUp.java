package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008f\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b&\u0010\u001aR\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b(\u0010\"R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b)\u0010\"R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CalendarPopUp;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/gandalf/widgets/v2/CalendarDetails;", "details", "button_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfo;", "dynamic_info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "button_color", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "current_day_cta", "next_day_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CalendarDetails;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/CalendarDetails;", "getDetails", "()Lcom/swiggy/gandalf/widgets/v2/CalendarDetails;", "getButton_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getButton_color", "getWidget_id", "getCurrent_day_cta", "getNext_day_cta", "Ljava/util/List;", "getDynamic_info", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CalendarPopUp extends Message {

    @NotNull
    public static final ProtoAdapter<CalendarPopUp> ADAPTER = new u2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CalendarPopUp.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CalendarPopUp", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/calendar_popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String button_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String button_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "currentDayCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Cta current_day_cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CalendarDetails#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final CalendarDetails details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfo#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<DynamicInfo> dynamic_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "nextDayCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Cta next_day_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String widget_id;

    public CalendarPopUp(String str, String str2, CalendarDetails calendarDetails, String str3, Cta cta, List list, Analytics analytics, String str4, String str5, Cta cta2, Cta cta3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : calendarDetails, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? "" : str4, (i2 & 256) == 0 ? str5 : "", (i2 & 512) != 0 ? null : cta2, (i2 & 1024) == 0 ? cta3 : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static CalendarPopUp a(CalendarPopUp calendarPopUp, CalendarDetails calendarDetails, Cta cta, List list, Analytics analytics, Cta cta2, Cta cta3, ByteString byteString) {
        String str = calendarPopUp.title;
        String str2 = calendarPopUp.subtitle;
        String str3 = calendarPopUp.button_text;
        String str4 = calendarPopUp.button_color;
        String str5 = calendarPopUp.widget_id;
        calendarPopUp.getClass();
        return new CalendarPopUp(str, str2, calendarDetails, str3, cta, list, analytics, str4, str5, cta2, cta3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CalendarPopUp)) {
            return false;
        }
        CalendarPopUp calendarPopUp = (CalendarPopUp) obj;
        return Intrinsics.e(unknownFields(), calendarPopUp.unknownFields()) && Intrinsics.e(this.title, calendarPopUp.title) && Intrinsics.e(this.subtitle, calendarPopUp.subtitle) && Intrinsics.e(this.details, calendarPopUp.details) && Intrinsics.e(this.button_text, calendarPopUp.button_text) && Intrinsics.e(this.cta, calendarPopUp.cta) && Intrinsics.e(this.dynamic_info, calendarPopUp.dynamic_info) && Intrinsics.e(this.analytics, calendarPopUp.analytics) && Intrinsics.e(this.button_color, calendarPopUp.button_color) && Intrinsics.e(this.widget_id, calendarPopUp.widget_id) && Intrinsics.e(this.current_day_cta, calendarPopUp.current_day_cta) && Intrinsics.e(this.next_day_cta, calendarPopUp.next_day_cta);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getButton_color() {
        return this.button_color;
    }

    @NotNull
    public final String getButton_text() {
        return this.button_text;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final Cta getCurrent_day_cta() {
        return this.current_day_cta;
    }

    public final CalendarDetails getDetails() {
        return this.details;
    }

    @NotNull
    public final List<DynamicInfo> getDynamic_info() {
        return this.dynamic_info;
    }

    public final Cta getNext_day_cta() {
        return this.next_day_cta;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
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
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle);
        CalendarDetails calendarDetails = this.details;
        int iB2 = defpackage.w.b((iB + (calendarDetails != null ? calendarDetails.hashCode() : 0)) * 37, 37, this.button_text);
        Cta cta = this.cta;
        int iD = androidx.camera.camera2.internal.l.d((iB2 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.dynamic_info);
        Analytics analytics = this.analytics;
        int iB3 = defpackage.w.b(defpackage.w.b((iD + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.button_color), 37, this.widget_id);
        Cta cta2 = this.current_day_cta;
        int iHashCode = (iB3 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        Cta cta3 = this.next_day_cta;
        int iHashCode2 = iHashCode + (cta3 != null ? cta3.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        CalendarDetails calendarDetails = this.details;
        if (calendarDetails != null) {
            arrayList.add("details=" + calendarDetails);
        }
        com.google.android.gms.internal.ads.a.v("button_text=", Internal.sanitize(this.button_text), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        if (!this.dynamic_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info=", arrayList, this.dynamic_info);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("button_color=", Internal.sanitize(this.button_color), arrayList);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        Cta cta2 = this.current_day_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("current_day_cta=", cta2, arrayList);
        }
        Cta cta3 = this.next_day_cta;
        if (cta3 != null) {
            com.appsflyer.internal.k.u("next_day_cta=", cta3, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CalendarPopUp{", "}", null, 56);
    }

    public CalendarPopUp() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public CalendarPopUp(@NotNull String str, @NotNull String str2, CalendarDetails calendarDetails, @NotNull String str3, Cta cta, @NotNull List<DynamicInfo> list, Analytics analytics, @NotNull String str4, @NotNull String str5, Cta cta2, Cta cta3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subtitle = str2;
        this.details = calendarDetails;
        this.button_text = str3;
        this.cta = cta;
        this.analytics = analytics;
        this.button_color = str4;
        this.widget_id = str5;
        this.current_day_cta = cta2;
        this.next_day_cta = cta3;
        this.dynamic_info = Internal.immutableCopyOf("dynamic_info", list);
    }
}
