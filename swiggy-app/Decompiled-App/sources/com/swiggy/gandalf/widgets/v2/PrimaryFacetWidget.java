package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.messaging.Constants;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003FGHB£\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00106\u001a\u0004\b7\u00108R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010$\u001a\u0004\b<\u0010&R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010@\u001a\u0004\bA\u0010BR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010C\u001a\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$PrimaryFacet;", "facets", "", "id", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet;", "veg_mode_facet", "", "item_spacing", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;", "selection_behaviour", "Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "animation_type", "", "horizontal_facet_threshold", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet;", "see_all_facet", "facet_theme_selected", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "view_type", "", "hide_navigation_tabs", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet;FLcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;Lcom/swiggy/gandalf/widgets/v2/AnimationType;JLcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/ViewType;ZLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet;", "getVeg_mode_facet", "()Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet;", "F", "getItem_spacing", "()F", "Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;", "getSelection_behaviour", "()Lcom/swiggy/gandalf/widgets/v2/FacetSelectionBehaviour;", "Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "getAnimation_type", "()Lcom/swiggy/gandalf/widgets/v2/AnimationType;", "J", "getHorizontal_facet_threshold", "()J", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet;", "getSee_all_facet", "()Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet;", "getFacet_theme_selected", "Lcom/swiggy/gandalf/widgets/v2/ViewType;", "getView_type", "()Lcom/swiggy/gandalf/widgets/v2/ViewType;", "Z", "getHide_navigation_tabs", "()Z", "Ljava/util/List;", "getFacets", "()Ljava/util/List;", "PrimaryFacet", "VegModeFacet", "SeeAllFacet", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrimaryFacetWidget extends Message {

    @NotNull
    public static final ProtoAdapter<PrimaryFacetWidget> ADAPTER = new pi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PrimaryFacetWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationType#ADAPTER", jsonName = "animationType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final AnimationType animation_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "facetThemeSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Layout.Theme facet_theme_selected;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$PrimaryFacet#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<PrimaryFacet> facets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideNavigationTabs", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final boolean hide_navigation_tabs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "horizontalFacetThreshold", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final long horizontal_facet_threshold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final float item_spacing;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$SeeAllFacet#ADAPTER", jsonName = "seeAllFacet", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final SeeAllFacet see_all_facet;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetSelectionBehaviour#ADAPTER", jsonName = "selectionBehaviour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final FacetSelectionBehaviour selection_behaviour;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$VegModeFacet#ADAPTER", jsonName = "vegModeFacet", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final VegModeFacet veg_mode_facet;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final ViewType view_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Padding widget_padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Layout.Theme widget_theme;

    public PrimaryFacetWidget(List list, String str, Layout.Theme theme, Padding padding, VegModeFacet vegModeFacet, float f2, FacetSelectionBehaviour facetSelectionBehaviour, AnimationType animationType, long j2, SeeAllFacet seeAllFacet, Layout.Theme theme2, ViewType viewType, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : theme, (i2 & 8) != 0 ? null : padding, (i2 & 16) != 0 ? null : vegModeFacet, (i2 & 32) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 64) != 0 ? FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE : facetSelectionBehaviour, (i2 & 128) != 0 ? AnimationType.ANIMATION_TYPE_INVALID.INSTANCE : animationType, (i2 & 256) != 0 ? 0L : j2, (i2 & 512) != 0 ? null : seeAllFacet, (i2 & 1024) == 0 ? theme2 : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 4096) != 0 ? false : z, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static PrimaryFacetWidget a(PrimaryFacetWidget primaryFacetWidget, List list, Layout.Theme theme, Padding padding, VegModeFacet vegModeFacet, SeeAllFacet seeAllFacet, Layout.Theme theme2, ByteString byteString) {
        String str = primaryFacetWidget.id;
        float f2 = primaryFacetWidget.item_spacing;
        FacetSelectionBehaviour facetSelectionBehaviour = primaryFacetWidget.selection_behaviour;
        AnimationType animationType = primaryFacetWidget.animation_type;
        long j2 = primaryFacetWidget.horizontal_facet_threshold;
        ViewType viewType = primaryFacetWidget.view_type;
        boolean z = primaryFacetWidget.hide_navigation_tabs;
        primaryFacetWidget.getClass();
        return new PrimaryFacetWidget(list, str, theme, padding, vegModeFacet, f2, facetSelectionBehaviour, animationType, j2, seeAllFacet, theme2, viewType, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrimaryFacetWidget)) {
            return false;
        }
        PrimaryFacetWidget primaryFacetWidget = (PrimaryFacetWidget) obj;
        return Intrinsics.e(unknownFields(), primaryFacetWidget.unknownFields()) && Intrinsics.e(this.facets, primaryFacetWidget.facets) && Intrinsics.e(this.id, primaryFacetWidget.id) && Intrinsics.e(this.widget_theme, primaryFacetWidget.widget_theme) && Intrinsics.e(this.widget_padding, primaryFacetWidget.widget_padding) && Intrinsics.e(this.veg_mode_facet, primaryFacetWidget.veg_mode_facet) && this.item_spacing == primaryFacetWidget.item_spacing && Intrinsics.e(this.selection_behaviour, primaryFacetWidget.selection_behaviour) && Intrinsics.e(this.animation_type, primaryFacetWidget.animation_type) && this.horizontal_facet_threshold == primaryFacetWidget.horizontal_facet_threshold && Intrinsics.e(this.see_all_facet, primaryFacetWidget.see_all_facet) && Intrinsics.e(this.facet_theme_selected, primaryFacetWidget.facet_theme_selected) && Intrinsics.e(this.view_type, primaryFacetWidget.view_type) && this.hide_navigation_tabs == primaryFacetWidget.hide_navigation_tabs;
    }

    @NotNull
    public final AnimationType getAnimation_type() {
        return this.animation_type;
    }

    public final Layout.Theme getFacet_theme_selected() {
        return this.facet_theme_selected;
    }

    @NotNull
    public final List<PrimaryFacet> getFacets() {
        return this.facets;
    }

    public final boolean getHide_navigation_tabs() {
        return this.hide_navigation_tabs;
    }

    public final long getHorizontal_facet_threshold() {
        return this.horizontal_facet_threshold;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final float getItem_spacing() {
        return this.item_spacing;
    }

    public final SeeAllFacet getSee_all_facet() {
        return this.see_all_facet;
    }

    @NotNull
    public final FacetSelectionBehaviour getSelection_behaviour() {
        return this.selection_behaviour;
    }

    public final VegModeFacet getVeg_mode_facet() {
        return this.veg_mode_facet;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    public final Padding getWidget_padding() {
        return this.widget_padding;
    }

    public final Layout.Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.facets), 37, this.id);
        Layout.Theme theme = this.widget_theme;
        int iHashCode = (iB + (theme != null ? theme.hashCode() : 0)) * 37;
        Padding padding = this.widget_padding;
        int iHashCode2 = (iHashCode + (padding != null ? padding.hashCode() : 0)) * 37;
        VegModeFacet vegModeFacet = this.veg_mode_facet;
        int iC = androidx.camera.camera2.internal.l.c((this.animation_type.hashCode() + ((this.selection_behaviour.hashCode() + androidx.appcompat.widget.a1.c(this.item_spacing, (iHashCode2 + (vegModeFacet != null ? vegModeFacet.hashCode() : 0)) * 37, 37)) * 37)) * 37, 37, this.horizontal_facet_threshold);
        SeeAllFacet seeAllFacet = this.see_all_facet;
        int iHashCode3 = (iC + (seeAllFacet != null ? seeAllFacet.hashCode() : 0)) * 37;
        Layout.Theme theme2 = this.facet_theme_selected;
        int iHashCode4 = Boolean.hashCode(this.hide_navigation_tabs) + ((this.view_type.hashCode() + ((iHashCode3 + (theme2 != null ? theme2.hashCode() : 0)) * 37)) * 37);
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
        if (!this.facets.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("facets=", arrayList, this.facets);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Layout.Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        VegModeFacet vegModeFacet = this.veg_mode_facet;
        if (vegModeFacet != null) {
            arrayList.add("veg_mode_facet=" + vegModeFacet);
        }
        com.google.android.gms.internal.ads.a.p("item_spacing=", this.item_spacing, arrayList);
        arrayList.add("selection_behaviour=" + this.selection_behaviour);
        arrayList.add("animation_type=" + this.animation_type);
        com.google.android.gms.internal.ads.a.o(this.horizontal_facet_threshold, "horizontal_facet_threshold=", arrayList);
        SeeAllFacet seeAllFacet = this.see_all_facet;
        if (seeAllFacet != null) {
            arrayList.add("see_all_facet=" + seeAllFacet);
        }
        Layout.Theme theme2 = this.facet_theme_selected;
        if (theme2 != null) {
            arrayList.add("facet_theme_selected=" + theme2);
        }
        arrayList.add("view_type=" + this.view_type);
        com.appsflyer.internal.k.y("hide_navigation_tabs=", arrayList, this.hide_navigation_tabs);
        return CollectionsKt.b0(arrayList, ", ", "PrimaryFacetWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001a\u001bBE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet;", "Lcom/squareup/wire/Message;", "", "", "id", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "veg_mode_type", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo;", "popup_info", "toggle_off_deeplink", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "getVeg_mode_type", "()Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo;", "getPopup_info", "()Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo;", "getToggle_off_deeplink", "VegModeType", "PopupInfo", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class VegModeFacet extends Message {

        @NotNull
        public static final ProtoAdapter<VegModeFacet> ADAPTER = new ui(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VegModeFacet.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget.VegModeFacet", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$VegModeFacet$PopupInfo#ADAPTER", jsonName = "popupInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final PopupInfo popup_info;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "toggleOffDeeplink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String toggle_off_deeplink;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$VegModeFacet$VegModeType#ADAPTER", jsonName = "vegModeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final VegModeType veg_mode_type;

        public /* synthetic */ VegModeFacet(String str, String str2, VegModeType vegModeType, PopupInfo popupInfo, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE : vegModeType, (i2 & 8) != 0 ? null : popupInfo, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static VegModeFacet a(VegModeFacet vegModeFacet, PopupInfo popupInfo, ByteString byteString) {
            String str = vegModeFacet.id;
            String str2 = vegModeFacet.title;
            VegModeType vegModeType = vegModeFacet.veg_mode_type;
            String str3 = vegModeFacet.toggle_off_deeplink;
            vegModeFacet.getClass();
            return new VegModeFacet(str, str2, vegModeType, popupInfo, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VegModeFacet)) {
                return false;
            }
            VegModeFacet vegModeFacet = (VegModeFacet) obj;
            return Intrinsics.e(unknownFields(), vegModeFacet.unknownFields()) && Intrinsics.e(this.id, vegModeFacet.id) && Intrinsics.e(this.title, vegModeFacet.title) && Intrinsics.e(this.veg_mode_type, vegModeFacet.veg_mode_type) && Intrinsics.e(this.popup_info, vegModeFacet.popup_info) && Intrinsics.e(this.toggle_off_deeplink, vegModeFacet.toggle_off_deeplink);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final PopupInfo getPopup_info() {
            return this.popup_info;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getToggle_off_deeplink() {
            return this.toggle_off_deeplink;
        }

        @NotNull
        public final VegModeType getVeg_mode_type() {
            return this.veg_mode_type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.veg_mode_type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.title)) * 37;
            PopupInfo popupInfo = this.popup_info;
            int iHashCode2 = this.toggle_off_deeplink.hashCode() + ((iHashCode + (popupInfo != null ? popupInfo.hashCode() : 0)) * 37);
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
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            arrayList.add("veg_mode_type=" + this.veg_mode_type);
            PopupInfo popupInfo = this.popup_info;
            if (popupInfo != null) {
                arrayList.add("popup_info=" + popupInfo);
            }
            com.google.android.gms.internal.ads.a.v("toggle_off_deeplink=", Internal.sanitize(this.toggle_off_deeplink), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "VegModeFacet{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VEG_MODE_TYPE_INVALID", "VEG_MODE_TYPE_NONE", "VEG_MODE_TYPE_VEG_ITEM", "VEG_MODE_TYPE_PURE_VEG", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$VEG_MODE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$VEG_MODE_TYPE_NONE;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$VEG_MODE_TYPE_PURE_VEG;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$VEG_MODE_TYPE_VEG_ITEM;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class VegModeType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<VegModeType> ADAPTER = new yi(kotlin.jvm.internal.q.a(VegModeType.class), Syntax.PROTO_3, VEG_MODE_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26783a;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static VegModeType a(int i2) {
                    if (i2 == 0) {
                        return VEG_MODE_TYPE_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return VEG_MODE_TYPE_NONE.INSTANCE;
                    }
                    if (i2 != 2) {
                        return i2 != 3 ? new Unrecognized(i2) : VEG_MODE_TYPE_PURE_VEG.INSTANCE;
                    }
                    return VEG_MODE_TYPE_VEG_ITEM.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends VegModeType {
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

                @Override // com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget.VegModeFacet.VegModeType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26783a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$VEG_MODE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VEG_MODE_TYPE_INVALID extends VegModeType {

                @NotNull
                public static final VEG_MODE_TYPE_INVALID INSTANCE = new VEG_MODE_TYPE_INVALID();

                private VEG_MODE_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VEG_MODE_TYPE_INVALID);
                }

                public final int hashCode() {
                    return 1488715982;
                }

                public final String toString() {
                    return "VEG_MODE_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$VEG_MODE_TYPE_NONE;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VEG_MODE_TYPE_NONE extends VegModeType {

                @NotNull
                public static final VEG_MODE_TYPE_NONE INSTANCE = new VEG_MODE_TYPE_NONE();

                private VEG_MODE_TYPE_NONE() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VEG_MODE_TYPE_NONE);
                }

                public final int hashCode() {
                    return -232202335;
                }

                public final String toString() {
                    return "VEG_MODE_TYPE_NONE";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$VEG_MODE_TYPE_PURE_VEG;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VEG_MODE_TYPE_PURE_VEG extends VegModeType {

                @NotNull
                public static final VEG_MODE_TYPE_PURE_VEG INSTANCE = new VEG_MODE_TYPE_PURE_VEG();

                private VEG_MODE_TYPE_PURE_VEG() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VEG_MODE_TYPE_PURE_VEG);
                }

                public final int hashCode() {
                    return 27640218;
                }

                public final String toString() {
                    return "VEG_MODE_TYPE_PURE_VEG";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType$VEG_MODE_TYPE_VEG_ITEM;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$VegModeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class VEG_MODE_TYPE_VEG_ITEM extends VegModeType {

                @NotNull
                public static final VEG_MODE_TYPE_VEG_ITEM INSTANCE = new VEG_MODE_TYPE_VEG_ITEM();

                private VEG_MODE_TYPE_VEG_ITEM() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof VEG_MODE_TYPE_VEG_ITEM);
                }

                public final int hashCode() {
                    return 287844195;
                }

                public final String toString() {
                    return "VEG_MODE_TYPE_VEG_ITEM";
                }
            }

            private VegModeType(int i2) {
                this.f26783a = i2;
            }

            @NotNull
            public static final VegModeType fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26783a() {
                return this.f26783a;
            }

            public /* synthetic */ VegModeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dBQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo$Options;", "options", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo$CheckboxOptions;", "checkbox_options", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getImage", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "getCheckbox_options", "Options", "CheckboxOptions", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class PopupInfo extends Message {

            @NotNull
            public static final ProtoAdapter<PopupInfo> ADAPTER = new wi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopupInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget.VegModeFacet.PopupInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$VegModeFacet$PopupInfo$CheckboxOptions#ADAPTER", jsonName = "checkboxOptions", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
            @NotNull
            private final List<CheckboxOptions> checkbox_options;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final Cta cta;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String image;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$VegModeFacet$PopupInfo$Options#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
            @NotNull
            private final List<Options> options;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String title;

            public PopupInfo(String str, String str2, Cta cta, List list, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
            }

            public static PopupInfo a(PopupInfo popupInfo, Cta cta, List list, List list2, ByteString byteString) {
                String str = popupInfo.title;
                String str2 = popupInfo.image;
                popupInfo.getClass();
                return new PopupInfo(str, str2, cta, list, list2, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof PopupInfo)) {
                    return false;
                }
                PopupInfo popupInfo = (PopupInfo) obj;
                return Intrinsics.e(unknownFields(), popupInfo.unknownFields()) && Intrinsics.e(this.title, popupInfo.title) && Intrinsics.e(this.image, popupInfo.image) && Intrinsics.e(this.cta, popupInfo.cta) && Intrinsics.e(this.options, popupInfo.options) && Intrinsics.e(this.checkbox_options, popupInfo.checkbox_options);
            }

            @NotNull
            public final List<CheckboxOptions> getCheckbox_options() {
                return this.checkbox_options;
            }

            public final Cta getCta() {
                return this.cta;
            }

            @NotNull
            public final String getImage() {
                return this.image;
            }

            @NotNull
            public final List<Options> getOptions() {
                return this.options;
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
                int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.image);
                Cta cta = this.cta;
                int iHashCode = this.checkbox_options.hashCode() + androidx.camera.camera2.internal.l.d((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.options);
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
                com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
                com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
                Cta cta = this.cta;
                if (cta != null) {
                    com.appsflyer.internal.k.u("cta=", cta, arrayList);
                }
                if (!this.options.isEmpty()) {
                    com.google.android.gms.internal.ads.a.w("options=", arrayList, this.options);
                }
                if (!this.checkbox_options.isEmpty()) {
                    com.google.android.gms.internal.ads.a.w("checkbox_options=", arrayList, this.checkbox_options);
                }
                return CollectionsKt.b0(arrayList, ", ", "PopupInfo{", "}", null, 56);
            }

            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo$CheckboxOptions;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "field_", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getField_", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class CheckboxOptions extends Message {

                @NotNull
                public static final ProtoAdapter<CheckboxOptions> ADAPTER = new vi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CheckboxOptions.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
                private static final long serialVersionUID = 0;

                @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "field", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
                @NotNull
                private final String field_;

                @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
                @NotNull
                private final String text;

                public /* synthetic */ CheckboxOptions(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
                }

                public static CheckboxOptions a(CheckboxOptions checkboxOptions, ByteString byteString) {
                    String str = checkboxOptions.text;
                    String str2 = checkboxOptions.field_;
                    checkboxOptions.getClass();
                    return new CheckboxOptions(str, str2, byteString);
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof CheckboxOptions)) {
                        return false;
                    }
                    CheckboxOptions checkboxOptions = (CheckboxOptions) obj;
                    return Intrinsics.e(unknownFields(), checkboxOptions.unknownFields()) && Intrinsics.e(this.text, checkboxOptions.text) && Intrinsics.e(this.field_, checkboxOptions.field_);
                }

                @NotNull
                public final String getField_() {
                    return this.field_;
                }

                @NotNull
                public final String getText() {
                    return this.text;
                }

                public final int hashCode() {
                    int i2 = this.hashCode;
                    if (i2 != 0) {
                        return i2;
                    }
                    int iHashCode = this.field_.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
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
                    com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                    com.google.android.gms.internal.ads.a.v("field_=", Internal.sanitize(this.field_), arrayList);
                    return CollectionsKt.b0(arrayList, ", ", "CheckboxOptions{", "}", null, 56);
                }

                public CheckboxOptions() {
                    this(null, null, null, 7, null);
                }

                public CheckboxOptions(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
                    super(ADAPTER, byteString);
                    this.text = str;
                    this.field_ = str2;
                }
            }

            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$VegModeFacet$PopupInfo$Options;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "action_deeplink", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getAction_deeplink", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Options extends Message {

                @NotNull
                public static final ProtoAdapter<Options> ADAPTER = new xi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Options.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget.VegModeFacet.PopupInfo.Options", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
                private static final long serialVersionUID = 0;

                @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "actionDeeplink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
                @NotNull
                private final String action_deeplink;

                @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
                @NotNull
                private final String text;

                public /* synthetic */ Options(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
                }

                public static Options a(Options options, ByteString byteString) {
                    String str = options.text;
                    String str2 = options.action_deeplink;
                    options.getClass();
                    return new Options(str, str2, byteString);
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof Options)) {
                        return false;
                    }
                    Options options = (Options) obj;
                    return Intrinsics.e(unknownFields(), options.unknownFields()) && Intrinsics.e(this.text, options.text) && Intrinsics.e(this.action_deeplink, options.action_deeplink);
                }

                @NotNull
                public final String getAction_deeplink() {
                    return this.action_deeplink;
                }

                @NotNull
                public final String getText() {
                    return this.text;
                }

                public final int hashCode() {
                    int i2 = this.hashCode;
                    if (i2 != 0) {
                        return i2;
                    }
                    int iHashCode = this.action_deeplink.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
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
                    com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                    com.google.android.gms.internal.ads.a.v("action_deeplink=", Internal.sanitize(this.action_deeplink), arrayList);
                    return CollectionsKt.b0(arrayList, ", ", "Options{", "}", null, 56);
                }

                public Options() {
                    this(null, null, null, 7, null);
                }

                public Options(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
                    super(ADAPTER, byteString);
                    this.text = str;
                    this.action_deeplink = str2;
                }
            }

            public PopupInfo() {
                this(null, null, null, null, null, null, 63, null);
            }

            public PopupInfo(@NotNull String str, @NotNull String str2, Cta cta, @NotNull List<Options> list, @NotNull List<CheckboxOptions> list2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.title = str;
                this.image = str2;
                this.cta = cta;
                this.options = Internal.immutableCopyOf("options", list);
                this.checkbox_options = Internal.immutableCopyOf("checkbox_options", list2);
            }
        }

        public VegModeFacet() {
            this(null, null, null, null, null, null, 63, null);
        }

        public VegModeFacet(@NotNull String str, @NotNull String str2, @NotNull VegModeType vegModeType, PopupInfo popupInfo, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.title = str2;
            this.veg_mode_type = vegModeType;
            this.popup_info = popupInfo;
            this.toggle_off_deeplink = str3;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&Bo\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b$\u0010\u0016¨\u0006'"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet;", "Lcom/squareup/wire/Message;", "", "", Constants.ScionAnalytics.PARAM_LABEL, "id", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "media_details", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "behaviour", "tab_text_colour", "tab_background_colour", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$HalfCardDetails;", "half_card_details", "unselected_tab_text_colour", "tab_stroke_colour", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$HalfCardDetails;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "getId", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "getMedia_details", "()Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "getBehaviour", "()Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "getTab_text_colour", "getTab_background_colour", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$HalfCardDetails;", "getHalf_card_details", "()Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$HalfCardDetails;", "getUnselected_tab_text_colour", "getTab_stroke_colour", "HalfCardDetails", "GridStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SeeAllFacet extends Message {

        @NotNull
        public static final ProtoAdapter<SeeAllFacet> ADAPTER = new ri(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SeeAllFacet.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget.SeeAllFacet", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetBehaviour#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final FacetBehaviour behaviour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$SeeAllFacet$HalfCardDetails#ADAPTER", jsonName = "halfCardDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final HalfCardDetails half_card_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String label;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$MediaDetails#ADAPTER", jsonName = "mediaDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Tab.MediaDetails media_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabBackgroundColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String tab_background_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabStrokeColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String tab_stroke_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String tab_text_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTabTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final String unselected_tab_text_colour;

        public /* synthetic */ SeeAllFacet(String str, String str2, Tab.MediaDetails mediaDetails, FacetBehaviour facetBehaviour, String str3, String str4, HalfCardDetails halfCardDetails, String str5, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : mediaDetails, (i2 & 8) != 0 ? FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE : facetBehaviour, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? null : halfCardDetails, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static SeeAllFacet a(SeeAllFacet seeAllFacet, Tab.MediaDetails mediaDetails, HalfCardDetails halfCardDetails, ByteString byteString) {
            String str = seeAllFacet.label;
            String str2 = seeAllFacet.id;
            FacetBehaviour facetBehaviour = seeAllFacet.behaviour;
            String str3 = seeAllFacet.tab_text_colour;
            String str4 = seeAllFacet.tab_background_colour;
            String str5 = seeAllFacet.unselected_tab_text_colour;
            String str6 = seeAllFacet.tab_stroke_colour;
            seeAllFacet.getClass();
            return new SeeAllFacet(str, str2, mediaDetails, facetBehaviour, str3, str4, halfCardDetails, str5, str6, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SeeAllFacet)) {
                return false;
            }
            SeeAllFacet seeAllFacet = (SeeAllFacet) obj;
            return Intrinsics.e(unknownFields(), seeAllFacet.unknownFields()) && Intrinsics.e(this.label, seeAllFacet.label) && Intrinsics.e(this.id, seeAllFacet.id) && Intrinsics.e(this.media_details, seeAllFacet.media_details) && Intrinsics.e(this.behaviour, seeAllFacet.behaviour) && Intrinsics.e(this.tab_text_colour, seeAllFacet.tab_text_colour) && Intrinsics.e(this.tab_background_colour, seeAllFacet.tab_background_colour) && Intrinsics.e(this.half_card_details, seeAllFacet.half_card_details) && Intrinsics.e(this.unselected_tab_text_colour, seeAllFacet.unselected_tab_text_colour) && Intrinsics.e(this.tab_stroke_colour, seeAllFacet.tab_stroke_colour);
        }

        @NotNull
        public final FacetBehaviour getBehaviour() {
            return this.behaviour;
        }

        public final HalfCardDetails getHalf_card_details() {
            return this.half_card_details;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        public final Tab.MediaDetails getMedia_details() {
            return this.media_details;
        }

        @NotNull
        public final String getTab_background_colour() {
            return this.tab_background_colour;
        }

        @NotNull
        public final String getTab_stroke_colour() {
            return this.tab_stroke_colour;
        }

        @NotNull
        public final String getTab_text_colour() {
            return this.tab_text_colour;
        }

        @NotNull
        public final String getUnselected_tab_text_colour() {
            return this.unselected_tab_text_colour;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.label), 37, this.id);
            Tab.MediaDetails mediaDetails = this.media_details;
            int iB2 = defpackage.w.b(defpackage.w.b((this.behaviour.hashCode() + ((iB + (mediaDetails != null ? mediaDetails.hashCode() : 0)) * 37)) * 37, 37, this.tab_text_colour), 37, this.tab_background_colour);
            HalfCardDetails halfCardDetails = this.half_card_details;
            int iHashCode = this.tab_stroke_colour.hashCode() + defpackage.w.b((iB2 + (halfCardDetails != null ? halfCardDetails.hashCode() : 0)) * 37, 37, this.unselected_tab_text_colour);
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
            com.google.android.gms.internal.ads.a.v("label=", Internal.sanitize(this.label), arrayList);
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            Tab.MediaDetails mediaDetails = this.media_details;
            if (mediaDetails != null) {
                arrayList.add("media_details=" + mediaDetails);
            }
            arrayList.add("behaviour=" + this.behaviour);
            com.google.android.gms.internal.ads.a.v("tab_text_colour=", Internal.sanitize(this.tab_text_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("tab_background_colour=", Internal.sanitize(this.tab_background_colour), arrayList);
            HalfCardDetails halfCardDetails = this.half_card_details;
            if (halfCardDetails != null) {
                arrayList.add("half_card_details=" + halfCardDetails);
            }
            com.google.android.gms.internal.ads.a.v("unselected_tab_text_colour=", Internal.sanitize(this.unselected_tab_text_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("tab_stroke_colour=", Internal.sanitize(this.tab_stroke_colour), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "SeeAllFacet{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$HalfCardDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$GridStyle;", "grid_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$GridStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$GridStyle;", "getGrid_style", "()Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$GridStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class HalfCardDetails extends Message {

            @NotNull
            public static final ProtoAdapter<HalfCardDetails> ADAPTER = new ti(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HalfCardDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget.SeeAllFacet.HalfCardDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget$SeeAllFacet$GridStyle#ADAPTER", jsonName = "gridStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final GridStyle grid_style;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final Header header_;

            public /* synthetic */ HalfCardDetails(Header header, GridStyle gridStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? null : gridStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof HalfCardDetails)) {
                    return false;
                }
                HalfCardDetails halfCardDetails = (HalfCardDetails) obj;
                return Intrinsics.e(unknownFields(), halfCardDetails.unknownFields()) && Intrinsics.e(this.header_, halfCardDetails.header_) && Intrinsics.e(this.grid_style, halfCardDetails.grid_style);
            }

            public final GridStyle getGrid_style() {
                return this.grid_style;
            }

            public final Header getHeader_() {
                return this.header_;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = unknownFields().hashCode() * 37;
                Header header = this.header_;
                int iHashCode2 = (iHashCode + (header != null ? header.hashCode() : 0)) * 37;
                GridStyle gridStyle = this.grid_style;
                int iHashCode3 = iHashCode2 + (gridStyle != null ? gridStyle.hashCode() : 0);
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
                Header header = this.header_;
                if (header != null) {
                    h.x("header_=", header, arrayList);
                }
                GridStyle gridStyle = this.grid_style;
                if (gridStyle != null) {
                    arrayList.add("grid_style=" + gridStyle);
                }
                return CollectionsKt.b0(arrayList, ", ", "HalfCardDetails{", "}", null, 56);
            }

            public HalfCardDetails() {
                this(null, null, null, 7, null);
            }

            public HalfCardDetails(Header header, GridStyle gridStyle, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.header_ = header;
                this.grid_style = gridStyle;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$SeeAllFacet$GridStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/gandalf/widgets/v2/Style;", "item_style", "", "support_even_items_only", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/gandalf/widgets/v2/Style;ZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "Z", "getSupport_even_items_only", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class GridStyle extends Message {

            @NotNull
            public static final ProtoAdapter<GridStyle> ADAPTER = new si(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GridStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget.SeeAllFacet.GridStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final Style item_style;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final Layout layout;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "supportEvenItemsOnly", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final boolean support_even_items_only;

            public /* synthetic */ GridStyle(Layout layout, Style style, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : layout, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
            }

            public static GridStyle a(GridStyle gridStyle, Layout layout, Style style, ByteString byteString) {
                boolean z = gridStyle.support_even_items_only;
                gridStyle.getClass();
                return new GridStyle(layout, style, z, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof GridStyle)) {
                    return false;
                }
                GridStyle gridStyle = (GridStyle) obj;
                return Intrinsics.e(unknownFields(), gridStyle.unknownFields()) && Intrinsics.e(this.layout, gridStyle.layout) && Intrinsics.e(this.item_style, gridStyle.item_style) && this.support_even_items_only == gridStyle.support_even_items_only;
            }

            public final Style getItem_style() {
                return this.item_style;
            }

            public final Layout getLayout() {
                return this.layout;
            }

            public final boolean getSupport_even_items_only() {
                return this.support_even_items_only;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = unknownFields().hashCode() * 37;
                Layout layout = this.layout;
                int iHashCode2 = (iHashCode + (layout != null ? layout.hashCode() : 0)) * 37;
                Style style = this.item_style;
                int iHashCode3 = Boolean.hashCode(this.support_even_items_only) + ((iHashCode2 + (style != null ? style.hashCode() : 0)) * 37);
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
                Layout layout = this.layout;
                if (layout != null) {
                    arrayList.add("layout=" + layout);
                }
                Style style = this.item_style;
                if (style != null) {
                    arrayList.add("item_style=" + style);
                }
                com.appsflyer.internal.k.y("support_even_items_only=", arrayList, this.support_even_items_only);
                return CollectionsKt.b0(arrayList, ", ", "GridStyle{", "}", null, 56);
            }

            public GridStyle() {
                this(null, null, false, null, 15, null);
            }

            public GridStyle(Layout layout, Style style, boolean z, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.layout = layout;
                this.item_style = style;
                this.support_even_items_only = z;
            }
        }

        public SeeAllFacet() {
            this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }

        public SeeAllFacet(@NotNull String str, @NotNull String str2, Tab.MediaDetails mediaDetails, @NotNull FacetBehaviour facetBehaviour, @NotNull String str3, @NotNull String str4, HalfCardDetails halfCardDetails, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.label = str;
            this.id = str2;
            this.media_details = mediaDetails;
            this.behaviour = facetBehaviour;
            this.tab_text_colour = str3;
            this.tab_background_colour = str4;
            this.half_card_details = halfCardDetails;
            this.unselected_tab_text_colour = str5;
            this.tab_stroke_colour = str6;
        }
    }

    public PrimaryFacetWidget() {
        this(null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0L, null, null, null, false, null, 16383, null);
    }

    public PrimaryFacetWidget(@NotNull List<PrimaryFacet> list, @NotNull String str, Layout.Theme theme, Padding padding, VegModeFacet vegModeFacet, float f2, @NotNull FacetSelectionBehaviour facetSelectionBehaviour, @NotNull AnimationType animationType, long j2, SeeAllFacet seeAllFacet, Layout.Theme theme2, @NotNull ViewType viewType, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.widget_theme = theme;
        this.widget_padding = padding;
        this.veg_mode_facet = vegModeFacet;
        this.item_spacing = f2;
        this.selection_behaviour = facetSelectionBehaviour;
        this.animation_type = animationType;
        this.horizontal_facet_threshold = j2;
        this.see_all_facet = seeAllFacet;
        this.facet_theme_selected = theme2;
        this.view_type = viewType;
        this.hide_navigation_tabs = z;
        this.facets = Internal.immutableCopyOf("facets", list);
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÅ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b\b\u0010%R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b/\u0010%R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b0\u0010!R \u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u0012\u0004\b2\u00103\u001a\u0004\b1\u0010!R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b4\u0010!R \u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u001f\u0012\u0004\b6\u00103\u001a\u0004\b5\u0010!R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00107\u001a\u0004\b:\u00109R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b>\u0010!R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b?\u0010!¨\u0006@"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PrimaryFacetWidget$PrimaryFacet;", "Lcom/squareup/wire/Message;", "", "", Constants.ScionAnalytics.PARAM_LABEL, "id", "query", "", "is_selected", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "media_details", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "behaviour", "default_facet", "tab_text_colour", "tab_background_colour", "unselected_tab_text_colour", "tab_stroke_colour", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "stroke_gradient", "Lcom/swiggy/gandalf/widgets/v2/TextInfoWithBackground;", "text_info_tag", "operator_", "placeholder_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/TextInfoWithBackground;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "getId", "getQuery", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "getMedia_details", "()Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "getBehaviour", "()Lcom/swiggy/gandalf/widgets/v2/FacetBehaviour;", "getDefault_facet", "getTab_text_colour", "getTab_background_colour", "getTab_background_colour$annotations", "()V", "getUnselected_tab_text_colour", "getTab_stroke_colour", "getTab_stroke_colour$annotations", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getStroke_gradient", "Lcom/swiggy/gandalf/widgets/v2/TextInfoWithBackground;", "getText_info_tag", "()Lcom/swiggy/gandalf/widgets/v2/TextInfoWithBackground;", "getOperator_", "getPlaceholder_text", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PrimaryFacet extends Message {

        @NotNull
        public static final ProtoAdapter<PrimaryFacet> ADAPTER = new qi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PrimaryFacet.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PrimaryFacetWidget.PrimaryFacet", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/primary_facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetBehaviour#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final FacetBehaviour behaviour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "defaultFacet", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final boolean default_facet;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        private final LinearGradient gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final boolean is_selected;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String label;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$MediaDetails#ADAPTER", jsonName = "mediaDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Tab.MediaDetails media_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "operator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
        @NotNull
        private final String operator_;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "placeholderText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
        @NotNull
        private final String placeholder_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String query;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "strokeGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
        private final LinearGradient stroke_gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabBackgroundColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final String tab_background_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabStrokeColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        @NotNull
        private final String tab_stroke_colour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String tab_text_colour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfoWithBackground#ADAPTER", jsonName = "textInfoTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
        private final TextInfoWithBackground text_info_tag;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTabTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        @NotNull
        private final String unselected_tab_text_colour;

        public /* synthetic */ PrimaryFacet(String str, String str2, String str3, boolean z, Tab.MediaDetails mediaDetails, Cta cta, FacetBehaviour facetBehaviour, boolean z2, String str4, String str5, String str6, String str7, LinearGradient linearGradient, LinearGradient linearGradient2, TextInfoWithBackground textInfoWithBackground, String str8, String str9, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : mediaDetails, (i2 & 32) != 0 ? null : cta, (i2 & 64) != 0 ? FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE : facetBehaviour, (i2 & 128) == 0 ? z2 : false, (i2 & 256) != 0 ? "" : str4, (i2 & 512) != 0 ? "" : str5, (i2 & 1024) != 0 ? "" : str6, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str7, (i2 & 4096) != 0 ? null : linearGradient, (i2 & 8192) != 0 ? null : linearGradient2, (i2 & 16384) != 0 ? null : textInfoWithBackground, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str8, (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? str9 : "", (i2 & 131072) != 0 ? ByteString.f88811d : byteString);
        }

        public static PrimaryFacet a(PrimaryFacet primaryFacet, Tab.MediaDetails mediaDetails, Cta cta, LinearGradient linearGradient, LinearGradient linearGradient2, TextInfoWithBackground textInfoWithBackground, ByteString byteString) {
            String str = primaryFacet.label;
            String str2 = primaryFacet.id;
            String str3 = primaryFacet.query;
            boolean z = primaryFacet.is_selected;
            FacetBehaviour facetBehaviour = primaryFacet.behaviour;
            boolean z2 = primaryFacet.default_facet;
            String str4 = primaryFacet.tab_text_colour;
            String str5 = primaryFacet.tab_background_colour;
            String str6 = primaryFacet.unselected_tab_text_colour;
            String str7 = primaryFacet.tab_stroke_colour;
            String str8 = primaryFacet.operator_;
            String str9 = primaryFacet.placeholder_text;
            primaryFacet.getClass();
            return new PrimaryFacet(str, str2, str3, z, mediaDetails, cta, facetBehaviour, z2, str4, str5, str6, str7, linearGradient, linearGradient2, textInfoWithBackground, str8, str9, byteString);
        }

        @kotlin.d
        public static /* synthetic */ void getTab_background_colour$annotations() {
        }

        @kotlin.d
        public static /* synthetic */ void getTab_stroke_colour$annotations() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PrimaryFacet)) {
                return false;
            }
            PrimaryFacet primaryFacet = (PrimaryFacet) obj;
            return Intrinsics.e(unknownFields(), primaryFacet.unknownFields()) && Intrinsics.e(this.label, primaryFacet.label) && Intrinsics.e(this.id, primaryFacet.id) && Intrinsics.e(this.query, primaryFacet.query) && this.is_selected == primaryFacet.is_selected && Intrinsics.e(this.media_details, primaryFacet.media_details) && Intrinsics.e(this.cta, primaryFacet.cta) && Intrinsics.e(this.behaviour, primaryFacet.behaviour) && this.default_facet == primaryFacet.default_facet && Intrinsics.e(this.tab_text_colour, primaryFacet.tab_text_colour) && Intrinsics.e(this.tab_background_colour, primaryFacet.tab_background_colour) && Intrinsics.e(this.unselected_tab_text_colour, primaryFacet.unselected_tab_text_colour) && Intrinsics.e(this.tab_stroke_colour, primaryFacet.tab_stroke_colour) && Intrinsics.e(this.gradient, primaryFacet.gradient) && Intrinsics.e(this.stroke_gradient, primaryFacet.stroke_gradient) && Intrinsics.e(this.text_info_tag, primaryFacet.text_info_tag) && Intrinsics.e(this.operator_, primaryFacet.operator_) && Intrinsics.e(this.placeholder_text, primaryFacet.placeholder_text);
        }

        @NotNull
        public final FacetBehaviour getBehaviour() {
            return this.behaviour;
        }

        public final Cta getCta() {
            return this.cta;
        }

        public final boolean getDefault_facet() {
            return this.default_facet;
        }

        public final LinearGradient getGradient() {
            return this.gradient;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        public final Tab.MediaDetails getMedia_details() {
            return this.media_details;
        }

        @NotNull
        public final String getOperator_() {
            return this.operator_;
        }

        @NotNull
        public final String getPlaceholder_text() {
            return this.placeholder_text;
        }

        @NotNull
        public final String getQuery() {
            return this.query;
        }

        public final LinearGradient getStroke_gradient() {
            return this.stroke_gradient;
        }

        @NotNull
        public final String getTab_background_colour() {
            return this.tab_background_colour;
        }

        @NotNull
        public final String getTab_stroke_colour() {
            return this.tab_stroke_colour;
        }

        @NotNull
        public final String getTab_text_colour() {
            return this.tab_text_colour;
        }

        public final TextInfoWithBackground getText_info_tag() {
            return this.text_info_tag;
        }

        @NotNull
        public final String getUnselected_tab_text_colour() {
            return this.unselected_tab_text_colour;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.label), 37, this.id), 37, this.query), 37, this.is_selected);
            Tab.MediaDetails mediaDetails = this.media_details;
            int iHashCode = (iC + (mediaDetails != null ? mediaDetails.hashCode() : 0)) * 37;
            Cta cta = this.cta;
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c((this.behaviour.hashCode() + ((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37)) * 37, 37, this.default_facet), 37, this.tab_text_colour), 37, this.tab_background_colour), 37, this.unselected_tab_text_colour), 37, this.tab_stroke_colour);
            LinearGradient linearGradient = this.gradient;
            int iHashCode2 = (iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
            LinearGradient linearGradient2 = this.stroke_gradient;
            int iHashCode3 = (iHashCode2 + (linearGradient2 != null ? linearGradient2.hashCode() : 0)) * 37;
            TextInfoWithBackground textInfoWithBackground = this.text_info_tag;
            int iHashCode4 = this.placeholder_text.hashCode() + defpackage.w.b((iHashCode3 + (textInfoWithBackground != null ? textInfoWithBackground.hashCode() : 0)) * 37, 37, this.operator_);
            this.hashCode = iHashCode4;
            return iHashCode4;
        }

        /* JADX INFO: renamed from: is_selected, reason: from getter */
        public final boolean getIs_selected() {
            return this.is_selected;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("label=", Internal.sanitize(this.label), arrayList);
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("query=", Internal.sanitize(this.query), arrayList);
            com.appsflyer.internal.k.y("is_selected=", arrayList, this.is_selected);
            Tab.MediaDetails mediaDetails = this.media_details;
            if (mediaDetails != null) {
                arrayList.add("media_details=" + mediaDetails);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            arrayList.add("behaviour=" + this.behaviour);
            com.appsflyer.internal.k.y("default_facet=", arrayList, this.default_facet);
            com.google.android.gms.internal.ads.a.v("tab_text_colour=", Internal.sanitize(this.tab_text_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("tab_background_colour=", Internal.sanitize(this.tab_background_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_tab_text_colour=", Internal.sanitize(this.unselected_tab_text_colour), arrayList);
            com.google.android.gms.internal.ads.a.v("tab_stroke_colour=", Internal.sanitize(this.tab_stroke_colour), arrayList);
            LinearGradient linearGradient = this.gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
            }
            LinearGradient linearGradient2 = this.stroke_gradient;
            if (linearGradient2 != null) {
                com.appsflyer.internal.k.w("stroke_gradient=", linearGradient2, arrayList);
            }
            TextInfoWithBackground textInfoWithBackground = this.text_info_tag;
            if (textInfoWithBackground != null) {
                arrayList.add("text_info_tag=" + textInfoWithBackground);
            }
            com.google.android.gms.internal.ads.a.v("operator_=", Internal.sanitize(this.operator_), arrayList);
            com.google.android.gms.internal.ads.a.v("placeholder_text=", Internal.sanitize(this.placeholder_text), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "PrimaryFacet{", "}", null, 56);
        }

        public PrimaryFacet() {
            this(null, null, null, false, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 262143, null);
        }

        public PrimaryFacet(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, Tab.MediaDetails mediaDetails, Cta cta, @NotNull FacetBehaviour facetBehaviour, boolean z2, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, LinearGradient linearGradient, LinearGradient linearGradient2, TextInfoWithBackground textInfoWithBackground, @NotNull String str8, @NotNull String str9, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.label = str;
            this.id = str2;
            this.query = str3;
            this.is_selected = z;
            this.media_details = mediaDetails;
            this.cta = cta;
            this.behaviour = facetBehaviour;
            this.default_facet = z2;
            this.tab_text_colour = str4;
            this.tab_background_colour = str5;
            this.unselected_tab_text_colour = str6;
            this.tab_stroke_colour = str7;
            this.gradient = linearGradient;
            this.stroke_gradient = linearGradient2;
            this.text_info_tag = textInfoWithBackground;
            this.operator_ = str8;
            this.placeholder_text = str9;
        }
    }
}
