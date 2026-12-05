package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u000289B\u0089\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b'\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b+\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00105\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "Lcom/swiggy/gandalf/widgets/v2/Position;", "creative_position", "background_color", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$Analytics;", "analytics_details", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "timer", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType;", "view_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Lcom/swiggy/gandalf/widgets/v2/Position;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "getCreative_position", "()Lcom/swiggy/gandalf/widgets/v2/Position;", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$Analytics;", "getAnalytics_details", "()Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$Analytics;", "getWidget_id", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "getTimer", "()Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType;", "getView_type", "()Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType;", "Analytics", "ViewType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReminderNudgeWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ReminderNudgeWidget> ADAPTER = new yj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReminderNudgeWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReminderNudgeWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/reminder_nudge_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget$Analytics#ADAPTER", jsonName = "analyticsDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Position#ADAPTER", jsonName = "creativePosition", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final Position creative_position;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final CreativeType creative_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.WelcomeWidget$Timer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final WelcomeWidget.Timer timer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final ViewType view_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String widget_id;

    public /* synthetic */ ReminderNudgeWidget(Header header, String str, CreativeType creativeType, Position position, String str2, Analytics analytics, String str3, ContainerStyle containerStyle, WelcomeWidget.Timer timer, FrequencyCappingInfo frequencyCappingInfo, ViewType viewType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 8) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? null : analytics, (i2 & 64) == 0 ? str3 : "", (i2 & 128) != 0 ? null : containerStyle, (i2 & 256) != 0 ? null : timer, (i2 & 512) == 0 ? frequencyCappingInfo : null, (i2 & 1024) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static ReminderNudgeWidget a(ReminderNudgeWidget reminderNudgeWidget, Header header, Analytics analytics, ContainerStyle containerStyle, WelcomeWidget.Timer timer, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString) {
        String str = reminderNudgeWidget.creative_id;
        CreativeType creativeType = reminderNudgeWidget.creative_type;
        Position position = reminderNudgeWidget.creative_position;
        String str2 = reminderNudgeWidget.background_color;
        String str3 = reminderNudgeWidget.widget_id;
        ViewType viewType = reminderNudgeWidget.view_type;
        reminderNudgeWidget.getClass();
        return new ReminderNudgeWidget(header, str, creativeType, position, str2, analytics, str3, containerStyle, timer, frequencyCappingInfo, viewType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReminderNudgeWidget)) {
            return false;
        }
        ReminderNudgeWidget reminderNudgeWidget = (ReminderNudgeWidget) obj;
        return Intrinsics.e(unknownFields(), reminderNudgeWidget.unknownFields()) && Intrinsics.e(this.header_, reminderNudgeWidget.header_) && Intrinsics.e(this.creative_id, reminderNudgeWidget.creative_id) && Intrinsics.e(this.creative_type, reminderNudgeWidget.creative_type) && Intrinsics.e(this.creative_position, reminderNudgeWidget.creative_position) && Intrinsics.e(this.background_color, reminderNudgeWidget.background_color) && Intrinsics.e(this.analytics_details, reminderNudgeWidget.analytics_details) && Intrinsics.e(this.widget_id, reminderNudgeWidget.widget_id) && Intrinsics.e(this.container_style, reminderNudgeWidget.container_style) && Intrinsics.e(this.timer, reminderNudgeWidget.timer) && Intrinsics.e(this.frequency_capping_info, reminderNudgeWidget.frequency_capping_info) && Intrinsics.e(this.view_type, reminderNudgeWidget.view_type);
    }

    public final Analytics getAnalytics_details() {
        return this.analytics_details;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final Position getCreative_position() {
        return this.creative_position;
    }

    @NotNull
    public final CreativeType getCreative_type() {
        return this.creative_type;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    public final WelcomeWidget.Timer getTimer() {
        return this.timer;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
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
        Header header = this.header_;
        int iB = defpackage.w.b((this.creative_position.hashCode() + ((this.creative_type.hashCode() + defpackage.w.b((iHashCode + (header != null ? header.hashCode() : 0)) * 37, 37, this.creative_id)) * 37)) * 37, 37, this.background_color);
        Analytics analytics = this.analytics_details;
        int iB2 = defpackage.w.b((iB + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.widget_id);
        ContainerStyle containerStyle = this.container_style;
        int iHashCode2 = (iB2 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        WelcomeWidget.Timer timer = this.timer;
        int iHashCode3 = (iHashCode2 + (timer != null ? timer.hashCode() : 0)) * 37;
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode4 = this.view_type.hashCode() + ((iHashCode3 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37);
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
            h.x("header_=", header, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        arrayList.add("creative_type=" + this.creative_type);
        arrayList.add("creative_position=" + this.creative_position);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        Analytics analytics = this.analytics_details;
        if (analytics != null) {
            arrayList.add("analytics_details=" + analytics);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        WelcomeWidget.Timer timer = this.timer;
        if (timer != null) {
            arrayList.add("timer=" + timer);
        }
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        arrayList.add("view_type=" + this.view_type);
        return CollectionsKt.b0(arrayList, ", ", "ReminderNudgeWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_COMPACT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType$VIEW_TYPE_COMPACT;", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType$VIEW_TYPE_INVALID;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new zj(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26788a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ViewType {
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

            @Override // com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26728a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType$VIEW_TYPE_COMPACT;", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_COMPACT extends ViewType {

            @NotNull
            public static final VIEW_TYPE_COMPACT INSTANCE = new VIEW_TYPE_COMPACT();

            private VIEW_TYPE_COMPACT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_COMPACT);
            }

            public final int hashCode() {
                return 941396461;
            }

            public final String toString() {
                return "VIEW_TYPE_COMPACT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

            @NotNull
            public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

            private VIEW_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1950697665;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        private ViewType(int i2) {
            this.f26788a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : VIEW_TYPE_COMPACT.INSTANCE;
            }
            return VIEW_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26728a() {
            return this.f26788a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget$Analytics;", "Lcom/squareup/wire/Message;", "", "", "business_line", "Lcom/swiggy/gandalf/widgets/v2/BookingDetails;", "booking_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/BookingDetails;Lokio/ByteString;)V", "Ljava/lang/String;", "getBusiness_line", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/BookingDetails;", "getBooking_details", "()Lcom/swiggy/gandalf/widgets/v2/BookingDetails;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Analytics extends Message {

        @NotNull
        public static final ProtoAdapter<Analytics> ADAPTER = new xj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Analytics.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReminderNudgeWidget.Analytics", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/reminder_nudge_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BookingDetails#ADAPTER", jsonName = "bookingDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final BookingDetails booking_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "businessLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String business_line;

        public /* synthetic */ Analytics(String str, BookingDetails bookingDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : bookingDetails, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Analytics a(Analytics analytics, BookingDetails bookingDetails, ByteString byteString) {
            String str = analytics.business_line;
            analytics.getClass();
            return new Analytics(str, bookingDetails, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) obj;
            return Intrinsics.e(unknownFields(), analytics.unknownFields()) && Intrinsics.e(this.business_line, analytics.business_line) && Intrinsics.e(this.booking_details, analytics.booking_details);
        }

        public final BookingDetails getBooking_details() {
            return this.booking_details;
        }

        @NotNull
        public final String getBusiness_line() {
            return this.business_line;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.business_line);
            BookingDetails bookingDetails = this.booking_details;
            int iHashCode = iB + (bookingDetails != null ? bookingDetails.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("business_line=", Internal.sanitize(this.business_line), arrayList);
            BookingDetails bookingDetails = this.booking_details;
            if (bookingDetails != null) {
                arrayList.add("booking_details=" + bookingDetails);
            }
            return CollectionsKt.b0(arrayList, ", ", "Analytics{", "}", null, 56);
        }

        public Analytics() {
            this(null, null, null, 7, null);
        }

        public Analytics(@NotNull String str, BookingDetails bookingDetails, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.business_line = str;
            this.booking_details = bookingDetails;
        }
    }

    public ReminderNudgeWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public ReminderNudgeWidget(Header header, @NotNull String str, @NotNull CreativeType creativeType, @NotNull Position position, @NotNull String str2, Analytics analytics, @NotNull String str3, ContainerStyle containerStyle, WelcomeWidget.Timer timer, FrequencyCappingInfo frequencyCappingInfo, @NotNull ViewType viewType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.creative_id = str;
        this.creative_type = creativeType;
        this.creative_position = position;
        this.background_color = str2;
        this.analytics_details = analytics;
        this.widget_id = str3;
        this.container_style = containerStyle;
        this.timer = timer;
        this.frequency_capping_info = frequencyCappingInfo;
        this.view_type = viewType;
    }
}
