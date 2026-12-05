package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.gandalf.widgets.v2.TooltipInfo;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/dinersone/v1/OffersTab;", "offers_tab", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "tab_style", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "tooltip", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "tab_corner_radius", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Tab;Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "getTab_style", "()Lcom/swiggy/gandalf/widgets/v2/Tab;", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "getTooltip", "()Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getTab_corner_radius", "Ljava/util/List;", "getOffers_tab", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabsOfferInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TabsOfferInfo> ADAPTER = new p3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TabsOfferInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.TabsOfferInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/offers_section.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Layout.CornerRadius corner_radius;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OffersTab#ADAPTER", jsonName = "offersTab", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<OffersTab> offers_tab;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "tabCornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Layout.CornerRadius tab_corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab#ADAPTER", jsonName = "tabStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Tab tab_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TooltipInfo tooltip;

    public TabsOfferInfo(List list, Tab tab, TooltipInfo tooltipInfo, Layout.CornerRadius cornerRadius, Layout.CornerRadius cornerRadius2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : tab, (i2 & 4) != 0 ? null : tooltipInfo, (i2 & 8) != 0 ? null : cornerRadius, (i2 & 16) != 0 ? null : cornerRadius2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TabsOfferInfo)) {
            return false;
        }
        TabsOfferInfo tabsOfferInfo = (TabsOfferInfo) obj;
        return Intrinsics.e(unknownFields(), tabsOfferInfo.unknownFields()) && Intrinsics.e(this.offers_tab, tabsOfferInfo.offers_tab) && Intrinsics.e(this.tab_style, tabsOfferInfo.tab_style) && Intrinsics.e(this.tooltip, tabsOfferInfo.tooltip) && Intrinsics.e(this.corner_radius, tabsOfferInfo.corner_radius) && Intrinsics.e(this.tab_corner_radius, tabsOfferInfo.tab_corner_radius);
    }

    public final Layout.CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    @NotNull
    public final List<OffersTab> getOffers_tab() {
        return this.offers_tab;
    }

    public final Layout.CornerRadius getTab_corner_radius() {
        return this.tab_corner_radius;
    }

    public final Tab getTab_style() {
        return this.tab_style;
    }

    public final TooltipInfo getTooltip() {
        return this.tooltip;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.offers_tab);
        Tab tab = this.tab_style;
        int iHashCode = (iD + (tab != null ? tab.hashCode() : 0)) * 37;
        TooltipInfo tooltipInfo = this.tooltip;
        int iHashCode2 = (iHashCode + (tooltipInfo != null ? tooltipInfo.hashCode() : 0)) * 37;
        Layout.CornerRadius cornerRadius = this.corner_radius;
        int iHashCode3 = (iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37;
        Layout.CornerRadius cornerRadius2 = this.tab_corner_radius;
        int iHashCode4 = iHashCode3 + (cornerRadius2 != null ? cornerRadius2.hashCode() : 0);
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
        if (!this.offers_tab.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers_tab=", arrayList, this.offers_tab);
        }
        Tab tab = this.tab_style;
        if (tab != null) {
            arrayList.add("tab_style=" + tab);
        }
        TooltipInfo tooltipInfo = this.tooltip;
        if (tooltipInfo != null) {
            arrayList.add("tooltip=" + tooltipInfo);
        }
        Layout.CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        Layout.CornerRadius cornerRadius2 = this.tab_corner_radius;
        if (cornerRadius2 != null) {
            arrayList.add("tab_corner_radius=" + cornerRadius2);
        }
        return CollectionsKt.b0(arrayList, ", ", "TabsOfferInfo{", "}", null, 56);
    }

    public TabsOfferInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public TabsOfferInfo(@NotNull List<OffersTab> list, Tab tab, TooltipInfo tooltipInfo, Layout.CornerRadius cornerRadius, Layout.CornerRadius cornerRadius2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.tab_style = tab;
        this.tooltip = tooltipInfo;
        this.corner_radius = cornerRadius;
        this.tab_corner_radius = cornerRadius2;
        this.offers_tab = Internal.immutableCopyOf("offers_tab", list);
    }
}
