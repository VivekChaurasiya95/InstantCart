package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B_\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CountdownTimer;", "Lcom/squareup/wire/Message;", "", "", "start_time", "Lcom/swiggy/gandalf/widgets/v2/CountdownTimer$CountdownTimerStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "item_spacing", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "container_style", "countdown_end_show_time", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/gandalf/widgets/v2/CountdownTimer$CountdownTimerStyle;Lcom/swiggy/gandalf/widgets/v2/Analytics;FLcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;JLcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "J", "getStart_time", "()J", "Lcom/swiggy/gandalf/widgets/v2/CountdownTimer$CountdownTimerStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/CountdownTimer$CountdownTimerStyle;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "F", "getItem_spacing", "()F", "Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$ContainerStyle;", "getCountdown_end_show_time", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "CountdownTimerStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CountdownTimer extends Message {

    @NotNull
    public static final ProtoAdapter<CountdownTimer> ADAPTER = new n4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CountdownTimer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CountdownTimer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Layout.ContainerStyle container_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "countdownEndShowTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final long countdown_end_show_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final float item_spacing;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "startTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long start_time;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CountdownTimer$CountdownTimerStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CountdownTimerStyle style;

    public /* synthetic */ CountdownTimer(long j2, CountdownTimerStyle countdownTimerStyle, Analytics analytics, float f2, Layout.ContainerStyle containerStyle, long j3, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? null : countdownTimerStyle, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 16) != 0 ? null : containerStyle, (i2 & 32) != 0 ? 0L : j3, (i2 & 64) != 0 ? null : itemStyle, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static CountdownTimer a(CountdownTimer countdownTimer, CountdownTimerStyle countdownTimerStyle, Analytics analytics, Layout.ContainerStyle containerStyle, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString) {
        long j2 = countdownTimer.start_time;
        float f2 = countdownTimer.item_spacing;
        long j3 = countdownTimer.countdown_end_show_time;
        countdownTimer.getClass();
        return new CountdownTimer(j2, countdownTimerStyle, analytics, f2, containerStyle, j3, itemStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CountdownTimer)) {
            return false;
        }
        CountdownTimer countdownTimer = (CountdownTimer) obj;
        return Intrinsics.e(unknownFields(), countdownTimer.unknownFields()) && this.start_time == countdownTimer.start_time && Intrinsics.e(this.style, countdownTimer.style) && Intrinsics.e(this.analytics, countdownTimer.analytics) && this.item_spacing == countdownTimer.item_spacing && Intrinsics.e(this.container_style, countdownTimer.container_style) && this.countdown_end_show_time == countdownTimer.countdown_end_show_time && Intrinsics.e(this.item_style, countdownTimer.item_style);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Layout.ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final long getCountdown_end_show_time() {
        return this.countdown_end_show_time;
    }

    public final float getItem_spacing() {
        return this.item_spacing;
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    public final long getStart_time() {
        return this.start_time;
    }

    public final CountdownTimerStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.start_time);
        CountdownTimerStyle countdownTimerStyle = this.style;
        int iHashCode = (iC + (countdownTimerStyle != null ? countdownTimerStyle.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iC2 = androidx.appcompat.widget.a1.c(this.item_spacing, (iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37, 37);
        Layout.ContainerStyle containerStyle = this.container_style;
        int iC3 = androidx.camera.camera2.internal.l.c((iC2 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37, 37, this.countdown_end_show_time);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode2 = iC3 + (itemStyle != null ? itemStyle.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.o(this.start_time, "start_time=", arrayList);
        CountdownTimerStyle countdownTimerStyle = this.style;
        if (countdownTimerStyle != null) {
            arrayList.add("style=" + countdownTimerStyle);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.p("item_spacing=", this.item_spacing, arrayList);
        Layout.ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            arrayList.add("container_style=" + containerStyle);
        }
        com.google.android.gms.internal.ads.a.o(this.countdown_end_show_time, "countdown_end_show_time=", arrayList);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CountdownTimer{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CountdownTimer$CountdownTimerStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ContentBox;", "day", "hour", "minute", "second", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ContentBox;Lcom/swiggy/gandalf/widgets/v2/ContentBox;Lcom/swiggy/gandalf/widgets/v2/ContentBox;Lcom/swiggy/gandalf/widgets/v2/ContentBox;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ContentBox;", "getDay", "()Lcom/swiggy/gandalf/widgets/v2/ContentBox;", "getHour", "getMinute", "getSecond", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CountdownTimerStyle extends Message {

        @NotNull
        public static final ProtoAdapter<CountdownTimerStyle> ADAPTER = new o4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CountdownTimerStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CountdownTimer.CountdownTimerStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContentBox#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final ContentBox day;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContentBox#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final ContentBox hour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContentBox#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final ContentBox minute;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContentBox#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final ContentBox second;

        public /* synthetic */ CountdownTimerStyle(ContentBox contentBox, ContentBox contentBox2, ContentBox contentBox3, ContentBox contentBox4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : contentBox, (i2 & 2) != 0 ? null : contentBox2, (i2 & 4) != 0 ? null : contentBox3, (i2 & 8) != 0 ? null : contentBox4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CountdownTimerStyle)) {
                return false;
            }
            CountdownTimerStyle countdownTimerStyle = (CountdownTimerStyle) obj;
            return Intrinsics.e(unknownFields(), countdownTimerStyle.unknownFields()) && Intrinsics.e(this.day, countdownTimerStyle.day) && Intrinsics.e(this.hour, countdownTimerStyle.hour) && Intrinsics.e(this.minute, countdownTimerStyle.minute) && Intrinsics.e(this.second, countdownTimerStyle.second);
        }

        public final ContentBox getDay() {
            return this.day;
        }

        public final ContentBox getHour() {
            return this.hour;
        }

        public final ContentBox getMinute() {
            return this.minute;
        }

        public final ContentBox getSecond() {
            return this.second;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            ContentBox contentBox = this.day;
            int iHashCode2 = (iHashCode + (contentBox != null ? contentBox.hashCode() : 0)) * 37;
            ContentBox contentBox2 = this.hour;
            int iHashCode3 = (iHashCode2 + (contentBox2 != null ? contentBox2.hashCode() : 0)) * 37;
            ContentBox contentBox3 = this.minute;
            int iHashCode4 = (iHashCode3 + (contentBox3 != null ? contentBox3.hashCode() : 0)) * 37;
            ContentBox contentBox4 = this.second;
            int iHashCode5 = iHashCode4 + (contentBox4 != null ? contentBox4.hashCode() : 0);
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
            ContentBox contentBox = this.day;
            if (contentBox != null) {
                arrayList.add("day=" + contentBox);
            }
            ContentBox contentBox2 = this.hour;
            if (contentBox2 != null) {
                arrayList.add("hour=" + contentBox2);
            }
            ContentBox contentBox3 = this.minute;
            if (contentBox3 != null) {
                arrayList.add("minute=" + contentBox3);
            }
            ContentBox contentBox4 = this.second;
            if (contentBox4 != null) {
                arrayList.add("second=" + contentBox4);
            }
            return CollectionsKt.b0(arrayList, ", ", "CountdownTimerStyle{", "}", null, 56);
        }

        public CountdownTimerStyle() {
            this(null, null, null, null, null, 31, null);
        }

        public CountdownTimerStyle(ContentBox contentBox, ContentBox contentBox2, ContentBox contentBox3, ContentBox contentBox4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.day = contentBox;
            this.hour = contentBox2;
            this.minute = contentBox3;
            this.second = contentBox4;
        }
    }

    public CountdownTimer() {
        this(0L, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 0L, null, null, 255, null);
    }

    public CountdownTimer(long j2, CountdownTimerStyle countdownTimerStyle, Analytics analytics, float f2, Layout.ContainerStyle containerStyle, long j3, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.start_time = j2;
        this.style = countdownTimerStyle;
        this.analytics = analytics;
        this.item_spacing = f2;
        this.container_style = containerStyle;
        this.countdown_end_show_time = j3;
        this.item_style = itemStyle;
    }
}
