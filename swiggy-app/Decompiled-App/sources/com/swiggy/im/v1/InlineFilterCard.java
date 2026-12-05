package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FacetWidget;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.SortConfig;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/swiggy/im/v1/InlineFilterCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Facet;", "facet_list", "Lcom/swiggy/gandalf/widgets/v2/SortConfig;", "sort_configs", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/gandalf/widgets/v2/Layout;Ljava/util/List;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getFacet_list", "()Ljava/util/List;", "getSort_configs", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InlineFilterCard extends Message {

    @NotNull
    public static final ProtoAdapter<InlineFilterCard> ADAPTER = new f1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineFilterCard.class), "type.googleapis.com/swiggy.im.v1.InlineFilterCard", Syntax.PROTO_3, null, "swiggy/im/v1/inline_filter_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$Facet#ADAPTER", jsonName = "facetList", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<FacetWidget.Facet> facet_list;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final com.swiggy.gandalf.widgets.v2.Header header_;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SortConfig#ADAPTER", jsonName = "sortConfigs", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<SortConfig> sort_configs;

    public InlineFilterCard(com.swiggy.gandalf.widgets.v2.Header header, Layout layout, List list, List list2, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? EmptyList.f87280a : list2, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InlineFilterCard)) {
            return false;
        }
        InlineFilterCard inlineFilterCard = (InlineFilterCard) obj;
        return Intrinsics.e(unknownFields(), inlineFilterCard.unknownFields()) && Intrinsics.e(this.header_, inlineFilterCard.header_) && Intrinsics.e(this.layout, inlineFilterCard.layout) && Intrinsics.e(this.facet_list, inlineFilterCard.facet_list) && Intrinsics.e(this.sort_configs, inlineFilterCard.sort_configs) && Intrinsics.e(this.analytics, inlineFilterCard.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<FacetWidget.Facet> getFacet_list() {
        return this.facet_list;
    }

    public final com.swiggy.gandalf.widgets.v2.Header getHeader_() {
        return this.header_;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    @NotNull
    public final List<SortConfig> getSort_configs() {
        return this.sort_configs;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        com.swiggy.gandalf.widgets.v2.Header header = this.header_;
        int iHashCode2 = (iHashCode + (header != null ? header.hashCode() : 0)) * 37;
        Layout layout = this.layout;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode2 + (layout != null ? layout.hashCode() : 0)) * 37, 37, this.facet_list), 37, this.sort_configs);
        Analytics analytics = this.analytics;
        int iHashCode3 = iD + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.swiggy.gandalf.widgets.v2.Header header = this.header_;
        if (header != null) {
            com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        if (!this.facet_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("facet_list=", arrayList, this.facet_list);
        }
        if (!this.sort_configs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("sort_configs=", arrayList, this.sort_configs);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "InlineFilterCard{", "}", null, 56);
    }

    public InlineFilterCard() {
        this(null, null, null, null, null, null, 63, null);
    }

    public InlineFilterCard(com.swiggy.gandalf.widgets.v2.Header header, Layout layout, @NotNull List<FacetWidget.Facet> list, @NotNull List<SortConfig> list2, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.layout = layout;
        this.analytics = analytics;
        this.facet_list = Internal.immutableCopyOf("facet_list", list);
        this.sort_configs = Internal.immutableCopyOf("sort_configs", list2);
    }
}
