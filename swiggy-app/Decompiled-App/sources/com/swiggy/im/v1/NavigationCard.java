package com.swiggy.im.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003$%&B]\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b#\u0010\"¨\u0006'"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/im/v1/NavigationCard$Tab;", "navigation_tabs", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/im/v1/NavigationCard$ViewType;", "view_type", "Lcom/swiggy/im/v1/NavigationCard$TabType;", "tab_type", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/im/v1/NavigationCard$ViewType;Lcom/swiggy/im/v1/NavigationCard$TabType;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/im/v1/NavigationCard$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/NavigationCard$ViewType;", "Lcom/swiggy/im/v1/NavigationCard$TabType;", "getTab_type", "()Lcom/swiggy/im/v1/NavigationCard$TabType;", "Ljava/util/List;", "getNavigation_tabs", "()Ljava/util/List;", "getDynamic_info", "Tab", "TabType", "ViewType", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NavigationCard extends Message {

    @NotNull
    public static final ProtoAdapter<NavigationCard> ADAPTER = new b3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NavigationCard.class), "type.googleapis.com/swiggy.im.v1.NavigationCard", Syntax.PROTO_3, null, "swiggy/im/v1/navigation_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<DynamicInfoV2> dynamic_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final com.swiggy.gandalf.widgets.v2.Header header_;

    @WireField(adapter = "com.swiggy.im.v1.NavigationCard$Tab#ADAPTER", jsonName = "navigationTabs", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Tab> navigation_tabs;

    @WireField(adapter = "com.swiggy.im.v1.NavigationCard$TabType#ADAPTER", jsonName = "tabType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final TabType tab_type;

    @WireField(adapter = "com.swiggy.im.v1.NavigationCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final ViewType view_type;

    public NavigationCard(List list, Analytics analytics, com.swiggy.gandalf.widgets.v2.Header header, ViewType viewType, TabType tabType, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : header, (i2 & 8) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 16) != 0 ? TabType.TAB_TYPE_INVALID.INSTANCE : tabType, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static NavigationCard a(NavigationCard navigationCard, List list, Analytics analytics, com.swiggy.gandalf.widgets.v2.Header header, List list2, ByteString byteString) {
        ViewType viewType = navigationCard.view_type;
        TabType tabType = navigationCard.tab_type;
        navigationCard.getClass();
        return new NavigationCard(list, analytics, header, viewType, tabType, list2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NavigationCard)) {
            return false;
        }
        NavigationCard navigationCard = (NavigationCard) obj;
        return Intrinsics.e(unknownFields(), navigationCard.unknownFields()) && Intrinsics.e(this.navigation_tabs, navigationCard.navigation_tabs) && Intrinsics.e(this.analytics, navigationCard.analytics) && Intrinsics.e(this.header_, navigationCard.header_) && Intrinsics.e(this.view_type, navigationCard.view_type) && Intrinsics.e(this.tab_type, navigationCard.tab_type) && Intrinsics.e(this.dynamic_info, navigationCard.dynamic_info);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamic_info() {
        return this.dynamic_info;
    }

    public final com.swiggy.gandalf.widgets.v2.Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final List<Tab> getNavigation_tabs() {
        return this.navigation_tabs;
    }

    @NotNull
    public final TabType getTab_type() {
        return this.tab_type;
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
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.navigation_tabs);
        Analytics analytics = this.analytics;
        int iHashCode = (iD + (analytics != null ? analytics.hashCode() : 0)) * 37;
        com.swiggy.gandalf.widgets.v2.Header header = this.header_;
        int iHashCode2 = this.dynamic_info.hashCode() + ((this.tab_type.hashCode() + ((this.view_type.hashCode() + ((iHashCode + (header != null ? header.hashCode() : 0)) * 37)) * 37)) * 37);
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
        if (!this.navigation_tabs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("navigation_tabs=", arrayList, this.navigation_tabs);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.swiggy.gandalf.widgets.v2.Header header = this.header_;
        if (header != null) {
            com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
        }
        arrayList.add("view_type=" + this.view_type);
        arrayList.add("tab_type=" + this.tab_type);
        if (!this.dynamic_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info=", arrayList, this.dynamic_info);
        }
        return CollectionsKt.b0(arrayList, ", ", "NavigationCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$TabType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TAB_TYPE_INVALID", "TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM", "Unrecognized", "Lcom/swiggy/im/v1/NavigationCard$TabType$TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM;", "Lcom/swiggy/im/v1/NavigationCard$TabType$TAB_TYPE_INVALID;", "Lcom/swiggy/im/v1/NavigationCard$TabType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class TabType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<TabType> ADAPTER = new e3(kotlin.jvm.internal.q.a(TabType.class), Syntax.PROTO_3, TAB_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26864a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$TabType$TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM;", "Lcom/swiggy/im/v1/NavigationCard$TabType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM extends TabType {

            @NotNull
            public static final TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM INSTANCE = new TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM();

            private TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM);
            }

            public final int hashCode() {
                return 851831911;
            }

            public final String toString() {
                return "TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$TabType$TAB_TYPE_INVALID;", "Lcom/swiggy/im/v1/NavigationCard$TabType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TAB_TYPE_INVALID extends TabType {

            @NotNull
            public static final TAB_TYPE_INVALID INSTANCE = new TAB_TYPE_INVALID();

            private TAB_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TAB_TYPE_INVALID);
            }

            public final int hashCode() {
                return 2024177871;
            }

            public final String toString() {
                return "TAB_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$TabType$Unrecognized;", "Lcom/swiggy/im/v1/NavigationCard$TabType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends TabType {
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

            @Override // com.swiggy.im.v1.NavigationCard.TabType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26865a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private TabType(int i2) {
            this.f26864a = i2;
        }

        @NotNull
        public static final TabType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM.INSTANCE;
            }
            return TAB_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26865a() {
            return this.f26864a;
        }

        public /* synthetic */ TabType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_HORIZONTAL", "VIEW_TYPE_VERTICAL", "Unrecognized", "Lcom/swiggy/im/v1/NavigationCard$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/NavigationCard$ViewType$VIEW_TYPE_HORIZONTAL;", "Lcom/swiggy/im/v1/NavigationCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/NavigationCard$ViewType$VIEW_TYPE_VERTICAL;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new f3(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26865a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/NavigationCard$ViewType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.im.v1.NavigationCard.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26865a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$ViewType$VIEW_TYPE_HORIZONTAL;", "Lcom/swiggy/im/v1/NavigationCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_HORIZONTAL extends ViewType {

            @NotNull
            public static final VIEW_TYPE_HORIZONTAL INSTANCE = new VIEW_TYPE_HORIZONTAL();

            private VIEW_TYPE_HORIZONTAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_HORIZONTAL);
            }

            public final int hashCode() {
                return -1598075542;
            }

            public final String toString() {
                return "VIEW_TYPE_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/NavigationCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 1854873169;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$ViewType$VIEW_TYPE_VERTICAL;", "Lcom/swiggy/im/v1/NavigationCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_VERTICAL extends ViewType {

            @NotNull
            public static final VIEW_TYPE_VERTICAL INSTANCE = new VIEW_TYPE_VERTICAL();

            private VIEW_TYPE_VERTICAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_VERTICAL);
            }

            public final int hashCode() {
                return -941439428;
            }

            public final String toString() {
                return "VIEW_TYPE_VERTICAL";
            }
        }

        private ViewType(int i2) {
            this.f26865a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            if (i2 == 0) {
                return VIEW_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : VIEW_TYPE_VERTICAL.INSTANCE;
            }
            return VIEW_TYPE_HORIZONTAL.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26865a() {
            return this.f26865a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+Bu\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0012\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b\u0012\u0010'R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$Tab;", "Lcom/squareup/wire/Message;", "", "", "name", "image_id", "Lcom/swiggy/im/v1/NavigationCard$Tab$ColorGradient;", "color_gradient", "deep_link", "", "Lcom/squareup/wire/AnyMessage;", "cards", "", "entity_count", "Lcom/swiggy/im/v1/TabStyle;", ComposeSessionReplayConstants.CSS.STYLE, "", "selected", "is_fbt_disabled", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/NavigationCard$Tab$ColorGradient;Ljava/lang/String;Ljava/util/List;ILcom/swiggy/im/v1/TabStyle;ZZLokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getImage_id", "Lcom/swiggy/im/v1/NavigationCard$Tab$ColorGradient;", "getColor_gradient", "()Lcom/swiggy/im/v1/NavigationCard$Tab$ColorGradient;", "getDeep_link", "I", "getEntity_count", "()I", "Lcom/swiggy/im/v1/TabStyle;", "getStyle", "()Lcom/swiggy/im/v1/TabStyle;", "Z", "getSelected", "()Z", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "ColorGradient", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Tab extends Message {

        @NotNull
        public static final ProtoAdapter<Tab> ADAPTER = new d3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Tab.class), "type.googleapis.com/swiggy.im.v1.NavigationCard.Tab", Syntax.PROTO_3, null, "swiggy/im/v1/navigation_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
        @NotNull
        private final List<AnyMessage> cards;

        @WireField(adapter = "com.swiggy.im.v1.NavigationCard$Tab$ColorGradient#ADAPTER", jsonName = "colorGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final ColorGradient color_gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deepLink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String deep_link;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "entityCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final int entity_count;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFbtDisabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final boolean is_fbt_disabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final boolean selected;

        @WireField(adapter = "com.swiggy.im.v1.TabStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final TabStyle style;

        public Tab(String str, String str2, ColorGradient colorGradient, String str3, List list, int i2, TabStyle tabStyle, boolean z, boolean z2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? null : colorGradient, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? EmptyList.f87280a : list, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? null : tabStyle, (i3 & 128) != 0 ? false : z, (i3 & 256) != 0 ? false : z2, (i3 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static Tab a(Tab tab, ColorGradient colorGradient, List list, TabStyle tabStyle, ByteString byteString) {
            String str = tab.name;
            String str2 = tab.image_id;
            String str3 = tab.deep_link;
            int i2 = tab.entity_count;
            boolean z = tab.selected;
            boolean z2 = tab.is_fbt_disabled;
            tab.getClass();
            return new Tab(str, str2, colorGradient, str3, list, i2, tabStyle, z, z2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Tab)) {
                return false;
            }
            Tab tab = (Tab) obj;
            return Intrinsics.e(unknownFields(), tab.unknownFields()) && Intrinsics.e(this.name, tab.name) && Intrinsics.e(this.image_id, tab.image_id) && Intrinsics.e(this.color_gradient, tab.color_gradient) && Intrinsics.e(this.deep_link, tab.deep_link) && Intrinsics.e(this.cards, tab.cards) && this.entity_count == tab.entity_count && Intrinsics.e(this.style, tab.style) && this.selected == tab.selected && this.is_fbt_disabled == tab.is_fbt_disabled;
        }

        @NotNull
        public final List<AnyMessage> getCards() {
            return this.cards;
        }

        public final ColorGradient getColor_gradient() {
            return this.color_gradient;
        }

        @NotNull
        public final String getDeep_link() {
            return this.deep_link;
        }

        public final int getEntity_count() {
            return this.entity_count;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final TabStyle getStyle() {
            return this.style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37, this.image_id);
            ColorGradient colorGradient = this.color_gradient;
            int iB2 = androidx.camera.camera2.internal.l.b(this.entity_count, androidx.camera.camera2.internal.l.d(defpackage.w.b((iB + (colorGradient != null ? colorGradient.hashCode() : 0)) * 37, 37, this.deep_link), 37, this.cards), 37);
            TabStyle tabStyle = this.style;
            int iHashCode = Boolean.hashCode(this.is_fbt_disabled) + defpackage.w.c((iB2 + (tabStyle != null ? tabStyle.hashCode() : 0)) * 37, 37, this.selected);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        /* JADX INFO: renamed from: is_fbt_disabled, reason: from getter */
        public final boolean getIs_fbt_disabled() {
            return this.is_fbt_disabled;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            ColorGradient colorGradient = this.color_gradient;
            if (colorGradient != null) {
                arrayList.add("color_gradient=" + colorGradient);
            }
            com.google.android.gms.internal.ads.a.v("deep_link=", Internal.sanitize(this.deep_link), arrayList);
            if (!this.cards.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
            }
            com.appsflyer.internal.k.q(this.entity_count, "entity_count=", arrayList);
            TabStyle tabStyle = this.style;
            if (tabStyle != null) {
                arrayList.add("style=" + tabStyle);
            }
            com.appsflyer.internal.k.y("selected=", arrayList, this.selected);
            com.appsflyer.internal.k.y("is_fbt_disabled=", arrayList, this.is_fbt_disabled);
            return CollectionsKt.b0(arrayList, ", ", "Tab{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/NavigationCard$Tab$ColorGradient;", "Lcom/squareup/wire/Message;", "", "", "bg_gradient_color_start", "bg_gradient_color_end", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBg_gradient_color_start", "()Ljava/lang/String;", "getBg_gradient_color_end", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class ColorGradient extends Message {

            @NotNull
            public static final ProtoAdapter<ColorGradient> ADAPTER = new c3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ColorGradient.class), "type.googleapis.com/swiggy.im.v1.NavigationCard.Tab.ColorGradient", Syntax.PROTO_3, null, "swiggy/im/v1/navigation_card.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgGradientColorEnd", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String bg_gradient_color_end;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgGradientColorStart", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String bg_gradient_color_start;

            public /* synthetic */ ColorGradient(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
            }

            public static ColorGradient a(ColorGradient colorGradient, ByteString byteString) {
                String str = colorGradient.bg_gradient_color_start;
                String str2 = colorGradient.bg_gradient_color_end;
                colorGradient.getClass();
                return new ColorGradient(str, str2, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ColorGradient)) {
                    return false;
                }
                ColorGradient colorGradient = (ColorGradient) obj;
                return Intrinsics.e(unknownFields(), colorGradient.unknownFields()) && Intrinsics.e(this.bg_gradient_color_start, colorGradient.bg_gradient_color_start) && Intrinsics.e(this.bg_gradient_color_end, colorGradient.bg_gradient_color_end);
            }

            @NotNull
            public final String getBg_gradient_color_end() {
                return this.bg_gradient_color_end;
            }

            @NotNull
            public final String getBg_gradient_color_start() {
                return this.bg_gradient_color_start;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.bg_gradient_color_end.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.bg_gradient_color_start);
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
                com.google.android.gms.internal.ads.a.v("bg_gradient_color_start=", Internal.sanitize(this.bg_gradient_color_start), arrayList);
                com.google.android.gms.internal.ads.a.v("bg_gradient_color_end=", Internal.sanitize(this.bg_gradient_color_end), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "ColorGradient{", "}", null, 56);
            }

            public ColorGradient() {
                this(null, null, null, 7, null);
            }

            public ColorGradient(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.bg_gradient_color_start = str;
                this.bg_gradient_color_end = str2;
            }
        }

        public Tab() {
            this(null, null, null, null, null, 0, null, false, false, null, 1023, null);
        }

        public Tab(@NotNull String str, @NotNull String str2, ColorGradient colorGradient, @NotNull String str3, @NotNull List<AnyMessage> list, int i2, TabStyle tabStyle, boolean z, boolean z2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.name = str;
            this.image_id = str2;
            this.color_gradient = colorGradient;
            this.deep_link = str3;
            this.entity_count = i2;
            this.style = tabStyle;
            this.selected = z;
            this.is_fbt_disabled = z2;
            this.cards = Internal.immutableCopyOf("cards", list);
        }
    }

    public NavigationCard() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public NavigationCard(@NotNull List<Tab> list, Analytics analytics, com.swiggy.gandalf.widgets.v2.Header header, @NotNull ViewType viewType, @NotNull TabType tabType, @NotNull List<DynamicInfoV2> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.analytics = analytics;
        this.header_ = header;
        this.view_type = viewType;
        this.tab_type = tabType;
        this.navigation_tabs = Internal.immutableCopyOf("navigation_tabs", list);
        this.dynamic_info = Internal.immutableCopyOf("dynamic_info", list2);
    }
}
