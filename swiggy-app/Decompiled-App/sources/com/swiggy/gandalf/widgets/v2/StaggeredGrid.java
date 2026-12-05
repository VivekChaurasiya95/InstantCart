package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b+\u0010,R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StaggeredGrid;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/StaggeredMediaLayoutCard;", "info", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "", "id", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig;", "select_config", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Layout;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/SelectionConfig;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/SelectionConfig;", "getSelect_config", "()Lcom/swiggy/gandalf/widgets/v2/SelectionConfig;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StaggeredGrid extends Message {

    @NotNull
    public static final ProtoAdapter<StaggeredGrid> ADAPTER = new cm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StaggeredGrid.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StaggeredGrid", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media_info_layout_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final AnimationConfig animation_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StaggeredMediaLayoutCard#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<StaggeredMediaLayoutCard> info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SelectionConfig#ADAPTER", jsonName = "selectConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final SelectionConfig select_config;

    public StaggeredGrid(List list, Layout layout, String str, Header header, ScrollAnchor scrollAnchor, Analytics analytics, SelectionConfig selectionConfig, AnimationConfig animationConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : header, (i2 & 16) != 0 ? null : scrollAnchor, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? null : selectionConfig, (i2 & 128) != 0 ? null : animationConfig, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static StaggeredGrid a(StaggeredGrid staggeredGrid, List list, Layout layout, Header header, ScrollAnchor scrollAnchor, Analytics analytics, SelectionConfig selectionConfig, AnimationConfig animationConfig, ByteString byteString) {
        String str = staggeredGrid.id;
        staggeredGrid.getClass();
        return new StaggeredGrid(list, layout, str, header, scrollAnchor, analytics, selectionConfig, animationConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaggeredGrid)) {
            return false;
        }
        StaggeredGrid staggeredGrid = (StaggeredGrid) obj;
        return Intrinsics.e(unknownFields(), staggeredGrid.unknownFields()) && Intrinsics.e(this.info, staggeredGrid.info) && Intrinsics.e(this.layout, staggeredGrid.layout) && Intrinsics.e(this.id, staggeredGrid.id) && Intrinsics.e(this.header_, staggeredGrid.header_) && Intrinsics.e(this.scroll_anchor, staggeredGrid.scroll_anchor) && Intrinsics.e(this.analytics, staggeredGrid.analytics) && Intrinsics.e(this.select_config, staggeredGrid.select_config) && Intrinsics.e(this.animation_config, staggeredGrid.animation_config);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final AnimationConfig getAnimation_config() {
        return this.animation_config;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<StaggeredMediaLayoutCard> getInfo() {
        return this.info;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    public final SelectionConfig getSelect_config() {
        return this.select_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info);
        Layout layout = this.layout;
        int iB = defpackage.w.b((iD + (layout != null ? layout.hashCode() : 0)) * 37, 37, this.id);
        Header header = this.header_;
        int iHashCode = (iB + (header != null ? header.hashCode() : 0)) * 37;
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode2 = (iHashCode + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        SelectionConfig selectionConfig = this.select_config;
        int iHashCode4 = (iHashCode3 + (selectionConfig != null ? selectionConfig.hashCode() : 0)) * 37;
        AnimationConfig animationConfig = this.animation_config;
        int iHashCode5 = iHashCode4 + (animationConfig != null ? animationConfig.hashCode() : 0);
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
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Header header = this.header_;
        if (header != null) {
            h.x("header_=", header, arrayList);
        }
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        SelectionConfig selectionConfig = this.select_config;
        if (selectionConfig != null) {
            arrayList.add("select_config=" + selectionConfig);
        }
        AnimationConfig animationConfig = this.animation_config;
        if (animationConfig != null) {
            arrayList.add("animation_config=" + animationConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "StaggeredGrid{", "}", null, 56);
    }

    public StaggeredGrid() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public StaggeredGrid(@NotNull List<StaggeredMediaLayoutCard> list, Layout layout, @NotNull String str, Header header, ScrollAnchor scrollAnchor, Analytics analytics, SelectionConfig selectionConfig, AnimationConfig animationConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.layout = layout;
        this.id = str;
        this.header_ = header;
        this.scroll_anchor = scrollAnchor;
        this.analytics = analytics;
        this.select_config = selectionConfig;
        this.animation_config = animationConfig;
        this.info = Internal.immutableCopyOf("info", list);
    }
}
