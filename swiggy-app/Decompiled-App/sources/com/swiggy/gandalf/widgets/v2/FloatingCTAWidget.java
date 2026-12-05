package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget;", "Lcom/squareup/wire/Message;", "", "", "fab_label", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$Icon;", "fab_icon", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "fab_style", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment;", "alignment", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$Icon;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment;Lokio/ByteString;)V", "Ljava/lang/String;", "getFab_label", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$Icon;", "getFab_icon", "()Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$Icon;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getFab_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment;", "Icon", "FABWidgetAlignment", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FloatingCTAWidget extends Message {

    @NotNull
    public static final ProtoAdapter<FloatingCTAWidget> ADAPTER = new u7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FloatingCTAWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingCTAWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_cta_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingCTAWidget$FABWidgetAlignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final FABWidgetAlignment alignment;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingCTAWidget$Icon#ADAPTER", jsonName = "fabIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Icon fab_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fabLabel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String fab_label;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "fabStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ContainerStyle fab_style;

    public /* synthetic */ FloatingCTAWidget(String str, Icon icon, ContainerStyle containerStyle, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, FABWidgetAlignment fABWidgetAlignment, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : icon, (i2 & 4) != 0 ? null : containerStyle, (i2 & 8) != 0 ? null : accessibility, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE : fABWidgetAlignment, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static FloatingCTAWidget a(FloatingCTAWidget floatingCTAWidget, Icon icon, ContainerStyle containerStyle, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, ByteString byteString) {
        String str = floatingCTAWidget.fab_label;
        FABWidgetAlignment fABWidgetAlignment = floatingCTAWidget.alignment;
        floatingCTAWidget.getClass();
        return new FloatingCTAWidget(str, icon, containerStyle, accessibility, analytics, fABWidgetAlignment, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FloatingCTAWidget)) {
            return false;
        }
        FloatingCTAWidget floatingCTAWidget = (FloatingCTAWidget) obj;
        return Intrinsics.e(unknownFields(), floatingCTAWidget.unknownFields()) && Intrinsics.e(this.fab_label, floatingCTAWidget.fab_label) && Intrinsics.e(this.fab_icon, floatingCTAWidget.fab_icon) && Intrinsics.e(this.fab_style, floatingCTAWidget.fab_style) && Intrinsics.e(this.accessibility, floatingCTAWidget.accessibility) && Intrinsics.e(this.analytics, floatingCTAWidget.analytics) && Intrinsics.e(this.alignment, floatingCTAWidget.alignment);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final FABWidgetAlignment getAlignment() {
        return this.alignment;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Icon getFab_icon() {
        return this.fab_icon;
    }

    @NotNull
    public final String getFab_label() {
        return this.fab_label;
    }

    public final ContainerStyle getFab_style() {
        return this.fab_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.fab_label);
        Icon icon = this.fab_icon;
        int iHashCode = (iB + (icon != null ? icon.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.fab_style;
        int iHashCode2 = (iHashCode + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode3 = (iHashCode2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = this.alignment.hashCode() + ((iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("fab_label=", Internal.sanitize(this.fab_label), arrayList);
        Icon icon = this.fab_icon;
        if (icon != null) {
            arrayList.add("fab_icon=" + icon);
        }
        ContainerStyle containerStyle = this.fab_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("fab_style=", containerStyle, arrayList);
        }
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        arrayList.add("alignment=" + this.alignment);
        return CollectionsKt.b0(arrayList, ", ", "FloatingCTAWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FAB_WIDGET_ALIGNMENT_INVALID", "FAB_WIDGET_ALIGNMENT_RIGHT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment$FAB_WIDGET_ALIGNMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment$FAB_WIDGET_ALIGNMENT_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class FABWidgetAlignment implements WireEnum {

        @NotNull
        public static final ProtoAdapter<FABWidgetAlignment> ADAPTER = new v7(kotlin.jvm.internal.q.a(FABWidgetAlignment.class), Syntax.PROTO_3, FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26729a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment$FAB_WIDGET_ALIGNMENT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FAB_WIDGET_ALIGNMENT_INVALID extends FABWidgetAlignment {

            @NotNull
            public static final FAB_WIDGET_ALIGNMENT_INVALID INSTANCE = new FAB_WIDGET_ALIGNMENT_INVALID();

            private FAB_WIDGET_ALIGNMENT_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FAB_WIDGET_ALIGNMENT_INVALID);
            }

            public final int hashCode() {
                return -704478261;
            }

            public final String toString() {
                return "FAB_WIDGET_ALIGNMENT_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment$FAB_WIDGET_ALIGNMENT_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FAB_WIDGET_ALIGNMENT_RIGHT extends FABWidgetAlignment {

            @NotNull
            public static final FAB_WIDGET_ALIGNMENT_RIGHT INSTANCE = new FAB_WIDGET_ALIGNMENT_RIGHT();

            private FAB_WIDGET_ALIGNMENT_RIGHT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FAB_WIDGET_ALIGNMENT_RIGHT);
            }

            public final int hashCode() {
                return 20823280;
            }

            public final String toString() {
                return "FAB_WIDGET_ALIGNMENT_RIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$FABWidgetAlignment;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends FABWidgetAlignment {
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

            @Override // com.swiggy.gandalf.widgets.v2.FloatingCTAWidget.FABWidgetAlignment, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26796a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private FABWidgetAlignment(int i2) {
            this.f26729a = i2;
        }

        @NotNull
        public static final FABWidgetAlignment fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : FAB_WIDGET_ALIGNMENT_RIGHT.INSTANCE;
            }
            return FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26796a() {
            return this.f26729a;
        }

        public /* synthetic */ FABWidgetAlignment(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingCTAWidget$Icon;", "Lcom/squareup/wire/Message;", "", "", "id", "color", "lottie_url", "image_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getColor", "getLottie_url", "getImage_url", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Icon extends Message {

        @NotNull
        public static final ProtoAdapter<Icon> ADAPTER = new w7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingCTAWidget.Icon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_cta_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String image_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String lottie_url;

        public /* synthetic */ Icon(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Icon a(Icon icon, ByteString byteString) {
            String str = icon.id;
            String str2 = icon.color;
            String str3 = icon.lottie_url;
            String str4 = icon.image_url;
            icon.getClass();
            return new Icon(str, str2, str3, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.id, icon.id) && Intrinsics.e(this.color, icon.color) && Intrinsics.e(this.lottie_url, icon.lottie_url) && Intrinsics.e(this.image_url, icon.image_url);
        }

        @NotNull
        public final String getColor() {
            return this.color;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getImage_url() {
            return this.image_url;
        }

        @NotNull
        public final String getLottie_url() {
            return this.lottie_url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.image_url.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.color), 37, this.lottie_url);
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
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
            com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
            com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
        }

        public Icon() {
            this(null, null, null, null, null, 31, null);
        }

        public Icon(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.color = str2;
            this.lottie_url = str3;
            this.image_url = str4;
        }
    }

    public FloatingCTAWidget() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public FloatingCTAWidget(@NotNull String str, Icon icon, ContainerStyle containerStyle, ImageInfoLayoutCard.Accessibility accessibility, Analytics analytics, @NotNull FABWidgetAlignment fABWidgetAlignment, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.fab_label = str;
        this.fab_icon = icon;
        this.fab_style = containerStyle;
        this.accessibility = accessibility;
        this.analytics = analytics;
        this.alignment = fABWidgetAlignment;
    }
}
