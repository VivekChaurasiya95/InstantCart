package com.swiggy.gandalf.widgets.v2;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014R\u001a\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SortConfig;", "Lcom/squareup/wire/Message;", "", "", PayU3DS2Constants.KEY, EntityTileTextContainer.TITLE, "", "selected", "default_selection", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "icon", "open_sort_label", "open_sort", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "getTitle", "Z", "getSelected", "()Z", "getDefault_selection", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getIcon", "getOpen_sort_label", "getOpen_sort", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SortConfig extends Message {

    @NotNull
    public static final ProtoAdapter<SortConfig> ADAPTER = new vl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SortConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SortConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "defaultSelection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean default_selection;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "openSort", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean open_sort;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "openSortLabel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String open_sort_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public /* synthetic */ SortConfig(String str, String str2, boolean z, boolean z2, Analytics analytics, String str3, String str4, boolean z3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? false : z3, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static SortConfig a(SortConfig sortConfig, Analytics analytics, ByteString byteString) {
        String str = sortConfig.key;
        String str2 = sortConfig.title;
        boolean z = sortConfig.selected;
        boolean z2 = sortConfig.default_selection;
        String str3 = sortConfig.icon;
        String str4 = sortConfig.open_sort_label;
        boolean z3 = sortConfig.open_sort;
        sortConfig.getClass();
        return new SortConfig(str, str2, z, z2, analytics, str3, str4, z3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SortConfig)) {
            return false;
        }
        SortConfig sortConfig = (SortConfig) obj;
        return Intrinsics.e(unknownFields(), sortConfig.unknownFields()) && Intrinsics.e(this.key, sortConfig.key) && Intrinsics.e(this.title, sortConfig.title) && this.selected == sortConfig.selected && this.default_selection == sortConfig.default_selection && Intrinsics.e(this.analytics, sortConfig.analytics) && Intrinsics.e(this.icon, sortConfig.icon) && Intrinsics.e(this.open_sort_label, sortConfig.open_sort_label) && this.open_sort == sortConfig.open_sort;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final boolean getDefault_selection() {
        return this.default_selection;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final boolean getOpen_sort() {
        return this.open_sort;
    }

    @NotNull
    public final String getOpen_sort_label() {
        return this.open_sort_label;
    }

    public final boolean getSelected() {
        return this.selected;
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
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.key), 37, this.title), 37, this.selected), 37, this.default_selection);
        Analytics analytics = this.analytics;
        int iHashCode = Boolean.hashCode(this.open_sort) + defpackage.w.b(defpackage.w.b((iC + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.icon), 37, this.open_sort_label);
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
        com.google.android.gms.internal.ads.a.v("key=", Internal.sanitize(this.key), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.appsflyer.internal.k.y("selected=", arrayList, this.selected);
        com.appsflyer.internal.k.y("default_selection=", arrayList, this.default_selection);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.google.android.gms.internal.ads.a.v("open_sort_label=", Internal.sanitize(this.open_sort_label), arrayList);
        com.appsflyer.internal.k.y("open_sort=", arrayList, this.open_sort);
        return CollectionsKt.b0(arrayList, ", ", "SortConfig{", "}", null, 56);
    }

    public SortConfig() {
        this(null, null, false, false, null, null, null, false, null, 511, null);
    }

    public SortConfig(@NotNull String str, @NotNull String str2, boolean z, boolean z2, Analytics analytics, @NotNull String str3, @NotNull String str4, boolean z3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.title = str2;
        this.selected = z;
        this.default_selection = z2;
        this.analytics = analytics;
        this.icon = str3;
        this.open_sort_label = str4;
        this.open_sort = z3;
    }
}
