package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/presentation/food/v2/FilterAttributes;", "Lcom/squareup/wire/Message;", "", "", "display_text", "Lcom/swiggy/presentation/food/v2/FilterToolTip;", "tooltip", "display_image", "unselected_display_image", "match_text", "", "disable_cross_sell_on_selection", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/FilterToolTip;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getDisplay_text", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/FilterToolTip;", "getTooltip", "()Lcom/swiggy/presentation/food/v2/FilterToolTip;", "getDisplay_image", "getUnselected_display_image", "getMatch_text", "Z", "getDisable_cross_sell_on_selection", "()Z", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FilterAttributes extends Message {

    @NotNull
    public static final ProtoAdapter<FilterAttributes> ADAPTER = new m4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FilterAttributes.class), "type.googleapis.com/swiggy.presentation.food.v2.FilterAttributes", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_veg_filter_and_badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disableCrossSellOnSelection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean disable_cross_sell_on_selection;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String display_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String display_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "matchText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String match_text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FilterToolTip#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final FilterToolTip tooltip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedDisplayImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String unselected_display_image;

    public /* synthetic */ FilterAttributes(String str, FilterToolTip filterToolTip, String str2, String str3, String str4, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : filterToolTip, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static FilterAttributes a(FilterAttributes filterAttributes, FilterToolTip filterToolTip, ByteString byteString) {
        String str = filterAttributes.display_text;
        String str2 = filterAttributes.display_image;
        String str3 = filterAttributes.unselected_display_image;
        String str4 = filterAttributes.match_text;
        boolean z = filterAttributes.disable_cross_sell_on_selection;
        filterAttributes.getClass();
        return new FilterAttributes(str, filterToolTip, str2, str3, str4, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FilterAttributes)) {
            return false;
        }
        FilterAttributes filterAttributes = (FilterAttributes) obj;
        return Intrinsics.e(unknownFields(), filterAttributes.unknownFields()) && Intrinsics.e(this.display_text, filterAttributes.display_text) && Intrinsics.e(this.tooltip, filterAttributes.tooltip) && Intrinsics.e(this.display_image, filterAttributes.display_image) && Intrinsics.e(this.unselected_display_image, filterAttributes.unselected_display_image) && Intrinsics.e(this.match_text, filterAttributes.match_text) && this.disable_cross_sell_on_selection == filterAttributes.disable_cross_sell_on_selection;
    }

    public final boolean getDisable_cross_sell_on_selection() {
        return this.disable_cross_sell_on_selection;
    }

    @NotNull
    public final String getDisplay_image() {
        return this.display_image;
    }

    @NotNull
    public final String getDisplay_text() {
        return this.display_text;
    }

    @NotNull
    public final String getMatch_text() {
        return this.match_text;
    }

    public final FilterToolTip getTooltip() {
        return this.tooltip;
    }

    @NotNull
    public final String getUnselected_display_image() {
        return this.unselected_display_image;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.display_text);
        FilterToolTip filterToolTip = this.tooltip;
        int iHashCode = Boolean.hashCode(this.disable_cross_sell_on_selection) + defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (filterToolTip != null ? filterToolTip.hashCode() : 0)) * 37, 37, this.display_image), 37, this.unselected_display_image), 37, this.match_text);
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
        com.google.android.gms.internal.ads.a.v("display_text=", Internal.sanitize(this.display_text), arrayList);
        FilterToolTip filterToolTip = this.tooltip;
        if (filterToolTip != null) {
            arrayList.add("tooltip=" + filterToolTip);
        }
        com.google.android.gms.internal.ads.a.v("display_image=", Internal.sanitize(this.display_image), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_display_image=", Internal.sanitize(this.unselected_display_image), arrayList);
        com.google.android.gms.internal.ads.a.v("match_text=", Internal.sanitize(this.match_text), arrayList);
        com.appsflyer.internal.k.y("disable_cross_sell_on_selection=", arrayList, this.disable_cross_sell_on_selection);
        return CollectionsKt.b0(arrayList, ", ", "FilterAttributes{", "}", null, 56);
    }

    public FilterAttributes() {
        this(null, null, null, null, null, false, null, 127, null);
    }

    public FilterAttributes(@NotNull String str, FilterToolTip filterToolTip, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.display_text = str;
        this.tooltip = filterToolTip;
        this.display_image = str2;
        this.unselected_display_image = str3;
        this.match_text = str4;
        this.disable_cross_sell_on_selection = z;
    }
}
