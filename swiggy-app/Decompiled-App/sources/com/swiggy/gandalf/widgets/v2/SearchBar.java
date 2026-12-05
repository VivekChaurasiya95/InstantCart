package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SearchBar;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "category", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "has_custom_style", "", ComposeSessionReplayConstants.CSS.HEIGHT, "render_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;ZFLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getPlaceholder", "()Ljava/lang/String;", "getCategory", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Z", "getHas_custom_style", "()Z", "F", "getHeight", "()F", "getRender_type", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchBar extends Message {

    @NotNull
    public static final ProtoAdapter<SearchBar> ADAPTER = new dl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SearchBar.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SearchBar", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/search_bar.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String category;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasCustomStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean has_custom_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String placeholder;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "renderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String render_type;

    public /* synthetic */ SearchBar(String str, String str2, Cta cta, boolean z, float f2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static SearchBar a(SearchBar searchBar, Cta cta, ByteString byteString) {
        String str = searchBar.placeholder;
        String str2 = searchBar.category;
        boolean z = searchBar.has_custom_style;
        float f2 = searchBar.height;
        String str3 = searchBar.render_type;
        searchBar.getClass();
        return new SearchBar(str, str2, cta, z, f2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchBar)) {
            return false;
        }
        SearchBar searchBar = (SearchBar) obj;
        return Intrinsics.e(unknownFields(), searchBar.unknownFields()) && Intrinsics.e(this.placeholder, searchBar.placeholder) && Intrinsics.e(this.category, searchBar.category) && Intrinsics.e(this.cta, searchBar.cta) && this.has_custom_style == searchBar.has_custom_style && this.height == searchBar.height && Intrinsics.e(this.render_type, searchBar.render_type);
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final boolean getHas_custom_style() {
        return this.has_custom_style;
    }

    public final float getHeight() {
        return this.height;
    }

    @NotNull
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    public final String getRender_type() {
        return this.render_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.placeholder), 37, this.category);
        Cta cta = this.cta;
        int iHashCode = this.render_type.hashCode() + androidx.appcompat.widget.a1.c(this.height, defpackage.w.c((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.has_custom_style), 37);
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
        com.google.android.gms.internal.ads.a.v("placeholder=", Internal.sanitize(this.placeholder), arrayList);
        com.google.android.gms.internal.ads.a.v("category=", Internal.sanitize(this.category), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.appsflyer.internal.k.y("has_custom_style=", arrayList, this.has_custom_style);
        com.google.android.gms.internal.ads.a.p("height=", this.height, arrayList);
        com.google.android.gms.internal.ads.a.v("render_type=", Internal.sanitize(this.render_type), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SearchBar{", "}", null, 56);
    }

    public SearchBar() {
        this(null, null, null, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 127, null);
    }

    public SearchBar(@NotNull String str, @NotNull String str2, Cta cta, boolean z, float f2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.placeholder = str;
        this.category = str2;
        this.cta = cta;
        this.has_custom_style = z;
        this.height = f2;
        this.render_type = str3;
    }
}
