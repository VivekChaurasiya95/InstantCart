package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b \u0010\u001fR&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Navigation;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "tab", "Lcom/swiggy/gandalf/widgets/v2/CategorySelection;", in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, "", "hide_tab", "", "", "meta", "inactive_tab_text_color_on_badge_selection", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;", "navigation_view_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;Lokio/ByteString;)V", "Z", "getHide_tab", "()Z", "Ljava/lang/String;", "getInactive_tab_text_color_on_badge_selection", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;", "getNavigation_view_type", "()Lcom/swiggy/gandalf/widgets/v2/NavigationViewType;", "Ljava/util/List;", "getTab", "()Ljava/util/List;", "getCategories", "Ljava/util/Map;", "getMeta", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Navigation extends Message {

    @NotNull
    public static final ProtoAdapter<Navigation> ADAPTER = new ag(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Navigation.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CategorySelection#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<CategorySelection> categories;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideTab", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean hide_tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "inactiveTabTextColorOnBadgeSelection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String inactive_tab_text_color_on_badge_selection;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 3, tag = 4)
    @NotNull
    private final Map<String, String> meta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.NavigationViewType#ADAPTER", jsonName = "navigationViewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final NavigationViewType navigation_view_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Tab> tab;

    public Navigation(List list, List list2, boolean z, Map map, String str, NavigationViewType navigationViewType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? EmptyList.f87280a : list2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? kotlin.collections.p0.c() : map, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? NavigationViewType.NAVIGATION_VIEW_TYPE_INVALID.INSTANCE : navigationViewType, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static Navigation a(Navigation navigation, List list, List list2, ByteString byteString) {
        boolean z = navigation.hide_tab;
        Map<String, String> map = navigation.meta;
        String str = navigation.inactive_tab_text_color_on_badge_selection;
        NavigationViewType navigationViewType = navigation.navigation_view_type;
        navigation.getClass();
        return new Navigation(list, list2, z, map, str, navigationViewType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Navigation)) {
            return false;
        }
        Navigation navigation = (Navigation) obj;
        return Intrinsics.e(unknownFields(), navigation.unknownFields()) && Intrinsics.e(this.tab, navigation.tab) && Intrinsics.e(this.categories, navigation.categories) && this.hide_tab == navigation.hide_tab && Intrinsics.e(this.meta, navigation.meta) && Intrinsics.e(this.inactive_tab_text_color_on_badge_selection, navigation.inactive_tab_text_color_on_badge_selection) && Intrinsics.e(this.navigation_view_type, navigation.navigation_view_type);
    }

    @NotNull
    public final List<CategorySelection> getCategories() {
        return this.categories;
    }

    public final boolean getHide_tab() {
        return this.hide_tab;
    }

    @NotNull
    public final String getInactive_tab_text_color_on_badge_selection() {
        return this.inactive_tab_text_color_on_badge_selection;
    }

    @NotNull
    public final Map<String, String> getMeta() {
        return this.meta;
    }

    @NotNull
    public final NavigationViewType getNavigation_view_type() {
        return this.navigation_view_type;
    }

    @NotNull
    public final List<Tab> getTab() {
        return this.tab;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.navigation_view_type.hashCode() + defpackage.w.b(androidx.activity.a.d(this.meta, defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.tab), 37, this.categories), 37, this.hide_tab), 37), 37, this.inactive_tab_text_color_on_badge_selection);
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
        if (!this.tab.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tab=", arrayList, this.tab);
        }
        if (!this.categories.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("categories=", arrayList, this.categories);
        }
        com.appsflyer.internal.k.y("hide_tab=", arrayList, this.hide_tab);
        if (!this.meta.isEmpty()) {
            com.swiggy.assure.v1.x0.A("meta=", this.meta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("inactive_tab_text_color_on_badge_selection=", Internal.sanitize(this.inactive_tab_text_color_on_badge_selection), arrayList);
        arrayList.add("navigation_view_type=" + this.navigation_view_type);
        return CollectionsKt.b0(arrayList, ", ", "Navigation{", "}", null, 56);
    }

    public Navigation(@NotNull List<Tab> list, @NotNull List<CategorySelection> list2, boolean z, @NotNull Map<String, String> map, @NotNull String str, @NotNull NavigationViewType navigationViewType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.hide_tab = z;
        this.inactive_tab_text_color_on_badge_selection = str;
        this.navigation_view_type = navigationViewType;
        this.tab = Internal.immutableCopyOf("tab", list);
        this.categories = Internal.immutableCopyOf(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, list2);
        this.meta = Internal.immutableCopyOf("meta", map);
    }

    public Navigation() {
        this(null, null, false, null, null, null, null, 127, null);
    }
}
