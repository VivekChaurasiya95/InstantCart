package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RemoveFilter;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "title_pre_string", "title_post_string", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/FilterType;", "filter_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/FilterType;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle_pre_string", "getTitle_post_string", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/FilterType;", "getFilter_type", "()Lcom/swiggy/gandalf/widgets/v2/FilterType;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RemoveFilter extends Message {

    @NotNull
    public static final ProtoAdapter<RemoveFilter> ADAPTER = new ck(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RemoveFilter.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RemoveFilter", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/remove_filter.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FilterType#ADAPTER", jsonName = "filterType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final FilterType filter_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titlePostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titlePreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title_pre_string;

    public /* synthetic */ RemoveFilter(String str, String str2, String str3, Cta cta, FilterType filterType, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? FilterType.FILTER_TYPE_INVALID.INSTANCE : filterType, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static RemoveFilter a(RemoveFilter removeFilter, Cta cta, Analytics analytics, ByteString byteString) {
        String str = removeFilter.title;
        String str2 = removeFilter.title_pre_string;
        String str3 = removeFilter.title_post_string;
        FilterType filterType = removeFilter.filter_type;
        removeFilter.getClass();
        return new RemoveFilter(str, str2, str3, cta, filterType, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemoveFilter)) {
            return false;
        }
        RemoveFilter removeFilter = (RemoveFilter) obj;
        return Intrinsics.e(unknownFields(), removeFilter.unknownFields()) && Intrinsics.e(this.title, removeFilter.title) && Intrinsics.e(this.title_pre_string, removeFilter.title_pre_string) && Intrinsics.e(this.title_post_string, removeFilter.title_post_string) && Intrinsics.e(this.cta, removeFilter.cta) && Intrinsics.e(this.filter_type, removeFilter.filter_type) && Intrinsics.e(this.analytics, removeFilter.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final FilterType getFilter_type() {
        return this.filter_type;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_post_string() {
        return this.title_post_string;
    }

    @NotNull
    public final String getTitle_pre_string() {
        return this.title_pre_string;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.title_pre_string), 37, this.title_post_string);
        Cta cta = this.cta;
        int iHashCode = (this.filter_type.hashCode() + ((iB + (cta != null ? cta.hashCode() : 0)) * 37)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = iHashCode + (analytics != null ? analytics.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("title_pre_string=", Internal.sanitize(this.title_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("title_post_string=", Internal.sanitize(this.title_post_string), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        arrayList.add("filter_type=" + this.filter_type);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "RemoveFilter{", "}", null, 56);
    }

    public RemoveFilter() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public RemoveFilter(@NotNull String str, @NotNull String str2, @NotNull String str3, Cta cta, @NotNull FilterType filterType, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.title_pre_string = str2;
        this.title_post_string = str3;
        this.cta = cta;
        this.filter_type = filterType;
        this.analytics = analytics;
    }
}
