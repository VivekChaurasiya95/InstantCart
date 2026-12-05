package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b#\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b+\u0010\u001fR\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b,\u0010\u001aR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b-\u0010\u001a¨\u0006."}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BlPathwaysWidgetItem;", "Lcom/squareup/wire/Message;", "", "", "banner_id", EntityTileTextContainer.TITLE, "tab_id", "", "selected_tab", "Lcom/swiggy/gandalf/widgets/v2/GridElements;", "prefix_asset", "suffix_asset", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "contains_badge", "collapsed_text", "tab_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/GridElements;Lcom/swiggy/gandalf/widgets/v2/GridElements;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;ZLjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBanner_id", "()Ljava/lang/String;", "getTitle", "getTab_id", "Z", "getSelected_tab", "()Z", "Lcom/swiggy/gandalf/widgets/v2/GridElements;", "getPrefix_asset", "()Lcom/swiggy/gandalf/widgets/v2/GridElements;", "getSuffix_asset", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getContains_badge", "getCollapsed_text", "getTab_type", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BlPathwaysWidgetItem extends Message {

    @NotNull
    public static final ProtoAdapter<BlPathwaysWidgetItem> ADAPTER = new c1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BlPathwaysWidgetItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BlPathwaysWidgetItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bl_pathways_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collapsedText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String collapsed_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "containsBadge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean contains_badge;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridElements#ADAPTER", jsonName = "prefixAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final GridElements prefix_asset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "selectedTab", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean selected_tab;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridElements#ADAPTER", jsonName = "suffixAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final GridElements suffix_asset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public /* synthetic */ BlPathwaysWidgetItem(String str, String str2, String str3, boolean z, GridElements gridElements, GridElements gridElements2, Cta cta, String str4, FrequencyCapping frequencyCapping, boolean z2, String str5, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : gridElements, (i2 & 32) != 0 ? null : gridElements2, (i2 & 64) != 0 ? null : cta, (i2 & 128) != 0 ? "" : str4, (i2 & 256) == 0 ? frequencyCapping : null, (i2 & 512) == 0 ? z2 : false, (i2 & 1024) != 0 ? "" : str5, (i2 & Barcode.FORMAT_PDF417) == 0 ? str6 : "", (i2 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static BlPathwaysWidgetItem a(BlPathwaysWidgetItem blPathwaysWidgetItem, GridElements gridElements, GridElements gridElements2, Cta cta, FrequencyCapping frequencyCapping, ByteString byteString) {
        String str = blPathwaysWidgetItem.banner_id;
        String str2 = blPathwaysWidgetItem.title;
        String str3 = blPathwaysWidgetItem.tab_id;
        boolean z = blPathwaysWidgetItem.selected_tab;
        String str4 = blPathwaysWidgetItem.entity_type;
        boolean z2 = blPathwaysWidgetItem.contains_badge;
        String str5 = blPathwaysWidgetItem.collapsed_text;
        String str6 = blPathwaysWidgetItem.tab_type;
        blPathwaysWidgetItem.getClass();
        return new BlPathwaysWidgetItem(str, str2, str3, z, gridElements, gridElements2, cta, str4, frequencyCapping, z2, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BlPathwaysWidgetItem)) {
            return false;
        }
        BlPathwaysWidgetItem blPathwaysWidgetItem = (BlPathwaysWidgetItem) obj;
        return Intrinsics.e(unknownFields(), blPathwaysWidgetItem.unknownFields()) && Intrinsics.e(this.banner_id, blPathwaysWidgetItem.banner_id) && Intrinsics.e(this.title, blPathwaysWidgetItem.title) && Intrinsics.e(this.tab_id, blPathwaysWidgetItem.tab_id) && this.selected_tab == blPathwaysWidgetItem.selected_tab && Intrinsics.e(this.prefix_asset, blPathwaysWidgetItem.prefix_asset) && Intrinsics.e(this.suffix_asset, blPathwaysWidgetItem.suffix_asset) && Intrinsics.e(this.cta, blPathwaysWidgetItem.cta) && Intrinsics.e(this.entity_type, blPathwaysWidgetItem.entity_type) && Intrinsics.e(this.frequency_capping, blPathwaysWidgetItem.frequency_capping) && this.contains_badge == blPathwaysWidgetItem.contains_badge && Intrinsics.e(this.collapsed_text, blPathwaysWidgetItem.collapsed_text) && Intrinsics.e(this.tab_type, blPathwaysWidgetItem.tab_type);
    }

    @NotNull
    public final String getBanner_id() {
        return this.banner_id;
    }

    @NotNull
    public final String getCollapsed_text() {
        return this.collapsed_text;
    }

    public final boolean getContains_badge() {
        return this.contains_badge;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    public final GridElements getPrefix_asset() {
        return this.prefix_asset;
    }

    public final boolean getSelected_tab() {
        return this.selected_tab;
    }

    public final GridElements getSuffix_asset() {
        return this.suffix_asset;
    }

    @NotNull
    public final String getTab_id() {
        return this.tab_id;
    }

    @NotNull
    public final String getTab_type() {
        return this.tab_type;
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
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.banner_id), 37, this.title), 37, this.tab_id), 37, this.selected_tab);
        GridElements gridElements = this.prefix_asset;
        int iHashCode = (iC + (gridElements != null ? gridElements.hashCode() : 0)) * 37;
        GridElements gridElements2 = this.suffix_asset;
        int iHashCode2 = (iHashCode + (gridElements2 != null ? gridElements2.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iB = defpackage.w.b((iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.entity_type);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iHashCode3 = this.tab_type.hashCode() + defpackage.w.b(defpackage.w.c((iB + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.contains_badge), 37, this.collapsed_text);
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
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("tab_id=", Internal.sanitize(this.tab_id), arrayList);
        com.appsflyer.internal.k.y("selected_tab=", arrayList, this.selected_tab);
        GridElements gridElements = this.prefix_asset;
        if (gridElements != null) {
            arrayList.add("prefix_asset=" + gridElements);
        }
        GridElements gridElements2 = this.suffix_asset;
        if (gridElements2 != null) {
            arrayList.add("suffix_asset=" + gridElements2);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.appsflyer.internal.k.y("contains_badge=", arrayList, this.contains_badge);
        com.google.android.gms.internal.ads.a.v("collapsed_text=", Internal.sanitize(this.collapsed_text), arrayList);
        com.google.android.gms.internal.ads.a.v("tab_type=", Internal.sanitize(this.tab_type), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "BlPathwaysWidgetItem{", "}", null, 56);
    }

    public BlPathwaysWidgetItem() {
        this(null, null, null, false, null, null, null, null, null, false, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public BlPathwaysWidgetItem(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, GridElements gridElements, GridElements gridElements2, Cta cta, @NotNull String str4, FrequencyCapping frequencyCapping, boolean z2, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.banner_id = str;
        this.title = str2;
        this.tab_id = str3;
        this.selected_tab = z;
        this.prefix_asset = gridElements;
        this.suffix_asset = gridElements2;
        this.cta = cta;
        this.entity_type = str4;
        this.frequency_capping = frequencyCapping;
        this.contains_badge = z2;
        this.collapsed_text = str5;
        this.tab_type = str6;
    }
}
