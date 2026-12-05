package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B{\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u0007\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/swiggy/im/v1/StackedDiscoveryWidget;", "Lcom/squareup/wire/Message;", "", "", "theme_id", EntityTileTextContainer.TITLE, "", "is_minimized_initially", "Lcom/swiggy/im/v1/CreativeAsset;", "background_asset", "", "Lcom/swiggy/im/v1/StackedDiscoveryEntity;", "entities", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/im/v1/TabConfig;", "tab_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/im/v1/CreativeAsset;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/im/v1/TabConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getTheme_id", "()Ljava/lang/String;", "getTitle", "Z", "()Z", "Lcom/swiggy/im/v1/CreativeAsset;", "getBackground_asset", "()Lcom/swiggy/im/v1/CreativeAsset;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/im/v1/TabConfig;", "getTab_config", "()Lcom/swiggy/im/v1/TabConfig;", "Ljava/util/List;", "getEntities", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedDiscoveryWidget extends Message {

    @NotNull
    public static final ProtoAdapter<StackedDiscoveryWidget> ADAPTER = new x4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedDiscoveryWidget.class), "type.googleapis.com/swiggy.im.v1.StackedDiscoveryWidget", Syntax.PROTO_3, null, "swiggy/im/v1/stacked_discovery_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.im.v1.CreativeAsset#ADAPTER", jsonName = "backgroundAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CreativeAsset background_asset;

    @WireField(adapter = "com.swiggy.im.v1.StackedDiscoveryEntity#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<StackedDiscoveryEntity> entities;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final com.swiggy.gandalf.widgets.v2.Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isMinimizedInitially", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_minimized_initially;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Layout layout;

    @WireField(adapter = "com.swiggy.im.v1.TabConfig#ADAPTER", jsonName = "tabConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final TabConfig tab_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "themeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public StackedDiscoveryWidget(String str, String str2, boolean z, CreativeAsset creativeAsset, List list, Analytics analytics, com.swiggy.gandalf.widgets.v2.Header header, Layout layout, TabConfig tabConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : creativeAsset, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? null : header, (i2 & 128) != 0 ? null : layout, (i2 & 256) != 0 ? null : tabConfig, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedDiscoveryWidget a(StackedDiscoveryWidget stackedDiscoveryWidget, CreativeAsset creativeAsset, List list, Analytics analytics, com.swiggy.gandalf.widgets.v2.Header header, Layout layout, TabConfig tabConfig, ByteString byteString) {
        String str = stackedDiscoveryWidget.theme_id;
        String str2 = stackedDiscoveryWidget.title;
        boolean z = stackedDiscoveryWidget.is_minimized_initially;
        stackedDiscoveryWidget.getClass();
        return new StackedDiscoveryWidget(str, str2, z, creativeAsset, list, analytics, header, layout, tabConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedDiscoveryWidget)) {
            return false;
        }
        StackedDiscoveryWidget stackedDiscoveryWidget = (StackedDiscoveryWidget) obj;
        return Intrinsics.e(unknownFields(), stackedDiscoveryWidget.unknownFields()) && Intrinsics.e(this.theme_id, stackedDiscoveryWidget.theme_id) && Intrinsics.e(this.title, stackedDiscoveryWidget.title) && this.is_minimized_initially == stackedDiscoveryWidget.is_minimized_initially && Intrinsics.e(this.background_asset, stackedDiscoveryWidget.background_asset) && Intrinsics.e(this.entities, stackedDiscoveryWidget.entities) && Intrinsics.e(this.analytics, stackedDiscoveryWidget.analytics) && Intrinsics.e(this.header_, stackedDiscoveryWidget.header_) && Intrinsics.e(this.layout, stackedDiscoveryWidget.layout) && Intrinsics.e(this.tab_config, stackedDiscoveryWidget.tab_config);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final CreativeAsset getBackground_asset() {
        return this.background_asset;
    }

    @NotNull
    public final List<StackedDiscoveryEntity> getEntities() {
        return this.entities;
    }

    public final com.swiggy.gandalf.widgets.v2.Header getHeader_() {
        return this.header_;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final TabConfig getTab_config() {
        return this.tab_config;
    }

    @NotNull
    public final String getTheme_id() {
        return this.theme_id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.theme_id), 37, this.title), 37, this.is_minimized_initially);
        CreativeAsset creativeAsset = this.background_asset;
        int iD = androidx.camera.camera2.internal.l.d((iC + (creativeAsset != null ? creativeAsset.hashCode() : 0)) * 37, 37, this.entities);
        Analytics analytics = this.analytics;
        int iHashCode = (iD + (analytics != null ? analytics.hashCode() : 0)) * 37;
        com.swiggy.gandalf.widgets.v2.Header header = this.header_;
        int iHashCode2 = (iHashCode + (header != null ? header.hashCode() : 0)) * 37;
        Layout layout = this.layout;
        int iHashCode3 = (iHashCode2 + (layout != null ? layout.hashCode() : 0)) * 37;
        TabConfig tabConfig = this.tab_config;
        int iHashCode4 = iHashCode3 + (tabConfig != null ? tabConfig.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    /* JADX INFO: renamed from: is_minimized_initially, reason: from getter */
    public final boolean getIs_minimized_initially() {
        return this.is_minimized_initially;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("theme_id=", Internal.sanitize(this.theme_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.appsflyer.internal.k.y("is_minimized_initially=", arrayList, this.is_minimized_initially);
        CreativeAsset creativeAsset = this.background_asset;
        if (creativeAsset != null) {
            arrayList.add("background_asset=" + creativeAsset);
        }
        if (!this.entities.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("entities=", arrayList, this.entities);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.swiggy.gandalf.widgets.v2.Header header = this.header_;
        if (header != null) {
            com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        TabConfig tabConfig = this.tab_config;
        if (tabConfig != null) {
            arrayList.add("tab_config=" + tabConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackedDiscoveryWidget{", "}", null, 56);
    }

    public StackedDiscoveryWidget() {
        this(null, null, false, null, null, null, null, null, null, null, 1023, null);
    }

    public StackedDiscoveryWidget(@NotNull String str, @NotNull String str2, boolean z, CreativeAsset creativeAsset, @NotNull List<StackedDiscoveryEntity> list, Analytics analytics, com.swiggy.gandalf.widgets.v2.Header header, Layout layout, TabConfig tabConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme_id = str;
        this.title = str2;
        this.is_minimized_initially = z;
        this.background_asset = creativeAsset;
        this.analytics = analytics;
        this.header_ = header;
        this.layout = layout;
        this.tab_config = tabConfig;
        this.entities = Internal.immutableCopyOf("entities", list);
    }
}
