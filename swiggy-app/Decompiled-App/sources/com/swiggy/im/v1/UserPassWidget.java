package com.swiggy.im.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00039:;B\u008f\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\u000f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b.\u0010-R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b2\u0010-R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00103\u001a\u0004\b4\u00105R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00106\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "view_type", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/swiggy/im/v1/UserPassWidget$UserPassInfo;", "pass_details", "Lcom/swiggy/im/v1/Item;", "item", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "logo_url", "progress_bar_color", "Lcom/swiggy/im/v1/UserPassWidget$Theme;", CollectionLinkProcessor.THEME, "progress_bar_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/UserPassWidget$ViewType;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/im/v1/UserPassWidget$UserPassInfo;Lcom/swiggy/im/v1/Item;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/UserPassWidget$Theme;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Lcom/swiggy/im/v1/UserPassWidget$UserPassInfo;", "getPass_details", "()Lcom/swiggy/im/v1/UserPassWidget$UserPassInfo;", "Lcom/swiggy/im/v1/Item;", "getItem", "()Lcom/swiggy/im/v1/Item;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/lang/String;", "getLogo_url", "()Ljava/lang/String;", "getProgress_bar_color", "Lcom/swiggy/im/v1/UserPassWidget$Theme;", "getTheme", "()Lcom/swiggy/im/v1/UserPassWidget$Theme;", "getProgress_bar_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getDynamic_info", "()Ljava/util/List;", "ViewType", "Theme", "UserPassInfo", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserPassWidget extends Message {

    @NotNull
    public static final ProtoAdapter<UserPassWidget> ADAPTER = new b6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UserPassWidget.class), "type.googleapis.com/swiggy.im.v1.UserPassWidget", Syntax.PROTO_3, null, "swiggy/im/v1/item_pass.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final BackgroundDetails background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
    @NotNull
    private final List<DynamicInfoV2> dynamic_info;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Item item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String logo_url;

    @WireField(adapter = "com.swiggy.im.v1.UserPassWidget$UserPassInfo#ADAPTER", jsonName = "passDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final UserPassInfo pass_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "progressBarColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String progress_bar_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "progressBarText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String progress_bar_text;

    @WireField(adapter = "com.swiggy.im.v1.UserPassWidget$Theme#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final Theme theme;

    @WireField(adapter = "com.swiggy.im.v1.UserPassWidget$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ViewType view_type;

    public UserPassWidget(ViewType viewType, BackgroundDetails backgroundDetails, UserPassInfo userPassInfo, Item item, Analytics analytics, String str, String str2, Theme theme, String str3, Cta cta, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 2) != 0 ? null : backgroundDetails, (i2 & 4) != 0 ? null : userPassInfo, (i2 & 8) != 0 ? null : item, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? "" : str, (i2 & 64) != 0 ? "" : str2, (i2 & 128) != 0 ? Theme.THEME_INVALID.INSTANCE : theme, (i2 & 256) == 0 ? str3 : "", (i2 & 512) == 0 ? cta : null, (i2 & 1024) != 0 ? EmptyList.f87280a : list, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static UserPassWidget a(UserPassWidget userPassWidget, BackgroundDetails backgroundDetails, UserPassInfo userPassInfo, Item item, Analytics analytics, Cta cta, List list, ByteString byteString) {
        ViewType viewType = userPassWidget.view_type;
        String str = userPassWidget.logo_url;
        String str2 = userPassWidget.progress_bar_color;
        Theme theme = userPassWidget.theme;
        String str3 = userPassWidget.progress_bar_text;
        userPassWidget.getClass();
        return new UserPassWidget(viewType, backgroundDetails, userPassInfo, item, analytics, str, str2, theme, str3, cta, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserPassWidget)) {
            return false;
        }
        UserPassWidget userPassWidget = (UserPassWidget) obj;
        return Intrinsics.e(unknownFields(), userPassWidget.unknownFields()) && Intrinsics.e(this.view_type, userPassWidget.view_type) && Intrinsics.e(this.background, userPassWidget.background) && Intrinsics.e(this.pass_details, userPassWidget.pass_details) && Intrinsics.e(this.item, userPassWidget.item) && Intrinsics.e(this.analytics, userPassWidget.analytics) && Intrinsics.e(this.logo_url, userPassWidget.logo_url) && Intrinsics.e(this.progress_bar_color, userPassWidget.progress_bar_color) && Intrinsics.e(this.theme, userPassWidget.theme) && Intrinsics.e(this.progress_bar_text, userPassWidget.progress_bar_text) && Intrinsics.e(this.cta, userPassWidget.cta) && Intrinsics.e(this.dynamic_info, userPassWidget.dynamic_info);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final BackgroundDetails getBackground() {
        return this.background;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamic_info() {
        return this.dynamic_info;
    }

    public final Item getItem() {
        return this.item;
    }

    @NotNull
    public final String getLogo_url() {
        return this.logo_url;
    }

    public final UserPassInfo getPass_details() {
        return this.pass_details;
    }

    @NotNull
    public final String getProgress_bar_color() {
        return this.progress_bar_color;
    }

    @NotNull
    public final String getProgress_bar_text() {
        return this.progress_bar_text;
    }

    @NotNull
    public final Theme getTheme() {
        return this.theme;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.view_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        BackgroundDetails backgroundDetails = this.background;
        int iHashCode2 = (iHashCode + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37;
        UserPassInfo userPassInfo = this.pass_details;
        int iHashCode3 = (iHashCode2 + (userPassInfo != null ? userPassInfo.hashCode() : 0)) * 37;
        Item item = this.item;
        int iHashCode4 = (iHashCode3 + (item != null ? item.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iB = defpackage.w.b((this.theme.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.logo_url), 37, this.progress_bar_color)) * 37, 37, this.progress_bar_text);
        Cta cta = this.cta;
        int iHashCode5 = this.dynamic_info.hashCode() + ((iB + (cta != null ? cta.hashCode() : 0)) * 37);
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
        arrayList.add("view_type=" + this.view_type);
        BackgroundDetails backgroundDetails = this.background;
        if (backgroundDetails != null) {
            arrayList.add("background=" + backgroundDetails);
        }
        UserPassInfo userPassInfo = this.pass_details;
        if (userPassInfo != null) {
            arrayList.add("pass_details=" + userPassInfo);
        }
        Item item = this.item;
        if (item != null) {
            arrayList.add("item=" + item);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("logo_url=", Internal.sanitize(this.logo_url), arrayList);
        com.google.android.gms.internal.ads.a.v("progress_bar_color=", Internal.sanitize(this.progress_bar_color), arrayList);
        arrayList.add("theme=" + this.theme);
        com.google.android.gms.internal.ads.a.v("progress_bar_text=", Internal.sanitize(this.progress_bar_text), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        if (!this.dynamic_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info=", arrayList, this.dynamic_info);
        }
        return CollectionsKt.b0(arrayList, ", ", "UserPassWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$Theme;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "THEME_INVALID", "THEME_LIGHT", "THEME_DARK", "Unrecognized", "Lcom/swiggy/im/v1/UserPassWidget$Theme$THEME_DARK;", "Lcom/swiggy/im/v1/UserPassWidget$Theme$THEME_INVALID;", "Lcom/swiggy/im/v1/UserPassWidget$Theme$THEME_LIGHT;", "Lcom/swiggy/im/v1/UserPassWidget$Theme$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Theme implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Theme> ADAPTER = new c6(kotlin.jvm.internal.q.a(Theme.class), Syntax.PROTO_3, THEME_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26877a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$Theme$THEME_DARK;", "Lcom/swiggy/im/v1/UserPassWidget$Theme;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class THEME_DARK extends Theme {

            @NotNull
            public static final THEME_DARK INSTANCE = new THEME_DARK();

            private THEME_DARK() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof THEME_DARK);
            }

            public final int hashCode() {
                return -2077919415;
            }

            public final String toString() {
                return "THEME_DARK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$Theme$THEME_INVALID;", "Lcom/swiggy/im/v1/UserPassWidget$Theme;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class THEME_INVALID extends Theme {

            @NotNull
            public static final THEME_INVALID INSTANCE = new THEME_INVALID();

            private THEME_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof THEME_INVALID);
            }

            public final int hashCode() {
                return 584546596;
            }

            public final String toString() {
                return "THEME_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$Theme$THEME_LIGHT;", "Lcom/swiggy/im/v1/UserPassWidget$Theme;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class THEME_LIGHT extends Theme {

            @NotNull
            public static final THEME_LIGHT INSTANCE = new THEME_LIGHT();

            private THEME_LIGHT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof THEME_LIGHT);
            }

            public final int hashCode() {
                return 16623491;
            }

            public final String toString() {
                return "THEME_LIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$Theme$Unrecognized;", "Lcom/swiggy/im/v1/UserPassWidget$Theme;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Theme {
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

            @Override // com.swiggy.im.v1.UserPassWidget.Theme, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26765a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Theme(int i2) {
            this.f26877a = i2;
        }

        @NotNull
        public static final Theme fromValue(int i2) {
            if (i2 == 0) {
                return THEME_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : THEME_DARK.INSTANCE;
            }
            return THEME_LIGHT.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26765a() {
            return this.f26877a;
        }

        public /* synthetic */ Theme(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_ACTIVE", "VIEW_TYPE_EXHAUSTED", "VIEW_TYPE_ACTIVE_CLUSTER_CARD", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/UserPassWidget$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType$VIEW_TYPE_ACTIVE;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType$VIEW_TYPE_ACTIVE_CLUSTER_CARD;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType$VIEW_TYPE_EXHAUSTED;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType$VIEW_TYPE_INVALID;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new e6(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26878a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$ViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static ViewType a(int i2) {
                if (i2 == 0) {
                    return VIEW_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return VIEW_TYPE_ACTIVE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : VIEW_TYPE_ACTIVE_CLUSTER_CARD.INSTANCE;
                }
                return VIEW_TYPE_EXHAUSTED.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.im.v1.UserPassWidget.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26764a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$ViewType$VIEW_TYPE_ACTIVE;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_ACTIVE extends ViewType {

            @NotNull
            public static final VIEW_TYPE_ACTIVE INSTANCE = new VIEW_TYPE_ACTIVE();

            private VIEW_TYPE_ACTIVE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_ACTIVE);
            }

            public final int hashCode() {
                return -529817368;
            }

            public final String toString() {
                return "VIEW_TYPE_ACTIVE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$ViewType$VIEW_TYPE_ACTIVE_CLUSTER_CARD;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_ACTIVE_CLUSTER_CARD extends ViewType {

            @NotNull
            public static final VIEW_TYPE_ACTIVE_CLUSTER_CARD INSTANCE = new VIEW_TYPE_ACTIVE_CLUSTER_CARD();

            private VIEW_TYPE_ACTIVE_CLUSTER_CARD() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_ACTIVE_CLUSTER_CARD);
            }

            public final int hashCode() {
                return -2042320820;
            }

            public final String toString() {
                return "VIEW_TYPE_ACTIVE_CLUSTER_CARD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$ViewType$VIEW_TYPE_EXHAUSTED;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_EXHAUSTED extends ViewType {

            @NotNull
            public static final VIEW_TYPE_EXHAUSTED INSTANCE = new VIEW_TYPE_EXHAUSTED();

            private VIEW_TYPE_EXHAUSTED() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_EXHAUSTED);
            }

            public final int hashCode() {
                return 1525431815;
            }

            public final String toString() {
                return "VIEW_TYPE_EXHAUSTED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/UserPassWidget$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -417854411;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        private ViewType(int i2) {
            this.f26878a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26764a() {
            return this.f26878a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/swiggy/im/v1/UserPassWidget$UserPassInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "", "max_usage", "redeemed", "savings_comms", "usage_comms", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getMax_usage", "()I", "getRedeemed", "getSavings_comms", "getUsage_comms", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class UserPassInfo extends Message {

        @NotNull
        public static final ProtoAdapter<UserPassInfo> ADAPTER = new d6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UserPassInfo.class), "type.googleapis.com/swiggy.im.v1.UserPassWidget.UserPassInfo", Syntax.PROTO_3, null, "swiggy/im/v1/item_pass.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxUsage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int max_usage;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int redeemed;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "savingsComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String savings_comms;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "usageComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String usage_comms;

        public /* synthetic */ UserPassInfo(String str, int i2, int i3, String str2, String str3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static UserPassInfo a(UserPassInfo userPassInfo, ByteString byteString) {
            String str = userPassInfo.id;
            int i2 = userPassInfo.max_usage;
            int i3 = userPassInfo.redeemed;
            String str2 = userPassInfo.savings_comms;
            String str3 = userPassInfo.usage_comms;
            userPassInfo.getClass();
            return new UserPassInfo(str, i2, i3, str2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UserPassInfo)) {
                return false;
            }
            UserPassInfo userPassInfo = (UserPassInfo) obj;
            return Intrinsics.e(unknownFields(), userPassInfo.unknownFields()) && Intrinsics.e(this.id, userPassInfo.id) && this.max_usage == userPassInfo.max_usage && this.redeemed == userPassInfo.redeemed && Intrinsics.e(this.savings_comms, userPassInfo.savings_comms) && Intrinsics.e(this.usage_comms, userPassInfo.usage_comms);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final int getMax_usage() {
            return this.max_usage;
        }

        public final int getRedeemed() {
            return this.redeemed;
        }

        @NotNull
        public final String getSavings_comms() {
            return this.savings_comms;
        }

        @NotNull
        public final String getUsage_comms() {
            return this.usage_comms;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.usage_comms.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.redeemed, androidx.camera.camera2.internal.l.b(this.max_usage, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37), 37), 37, this.savings_comms);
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
            com.appsflyer.internal.k.q(this.max_usage, "max_usage=", arrayList);
            com.appsflyer.internal.k.q(this.redeemed, "redeemed=", arrayList);
            com.google.android.gms.internal.ads.a.v("savings_comms=", Internal.sanitize(this.savings_comms), arrayList);
            com.google.android.gms.internal.ads.a.v("usage_comms=", Internal.sanitize(this.usage_comms), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "UserPassInfo{", "}", null, 56);
        }

        public UserPassInfo() {
            this(null, 0, 0, null, null, null, 63, null);
        }

        public UserPassInfo(@NotNull String str, int i2, int i3, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.max_usage = i2;
            this.redeemed = i3;
            this.savings_comms = str2;
            this.usage_comms = str3;
        }
    }

    public UserPassWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public UserPassWidget(@NotNull ViewType viewType, BackgroundDetails backgroundDetails, UserPassInfo userPassInfo, Item item, Analytics analytics, @NotNull String str, @NotNull String str2, @NotNull Theme theme, @NotNull String str3, Cta cta, @NotNull List<DynamicInfoV2> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view_type = viewType;
        this.background = backgroundDetails;
        this.pass_details = userPassInfo;
        this.item = item;
        this.analytics = analytics;
        this.logo_url = str;
        this.progress_bar_color = str2;
        this.theme = theme;
        this.progress_bar_text = str3;
        this.cta = cta;
        this.dynamic_info = Internal.immutableCopyOf("dynamic_info", list);
    }
}
