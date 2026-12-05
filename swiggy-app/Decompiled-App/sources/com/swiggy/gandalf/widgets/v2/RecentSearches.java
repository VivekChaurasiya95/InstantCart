package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RecentSearches;", "Lcom/squareup/wire/Message;", "", "", "id", EntityTileTextContainer.TITLE, "", "min_items_to_display", "max_items_to_display", "", "Lcom/squareup/wire/AnyMessage;", "info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "I", "getMin_items_to_display", "()I", "getMax_items_to_display", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecentSearches extends Message {

    @NotNull
    public static final ProtoAdapter<RecentSearches> ADAPTER = new mj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RecentSearches.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RecentSearches", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/recent_searches.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<AnyMessage> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxItemsToDisplay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int max_items_to_display;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minItemsToDisplay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int min_items_to_display;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public RecentSearches(String str, String str2, int i2, int i3, List list, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? EmptyList.f87280a : list, (i4 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static RecentSearches a(RecentSearches recentSearches, List list, ByteString byteString) {
        String str = recentSearches.id;
        String str2 = recentSearches.title;
        int i2 = recentSearches.min_items_to_display;
        int i3 = recentSearches.max_items_to_display;
        recentSearches.getClass();
        return new RecentSearches(str, str2, i2, i3, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecentSearches)) {
            return false;
        }
        RecentSearches recentSearches = (RecentSearches) obj;
        return Intrinsics.e(unknownFields(), recentSearches.unknownFields()) && Intrinsics.e(this.id, recentSearches.id) && Intrinsics.e(this.title, recentSearches.title) && this.min_items_to_display == recentSearches.min_items_to_display && this.max_items_to_display == recentSearches.max_items_to_display && Intrinsics.e(this.info, recentSearches.info);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<AnyMessage> getInfo() {
        return this.info;
    }

    public final int getMax_items_to_display() {
        return this.max_items_to_display;
    }

    public final int getMin_items_to_display() {
        return this.min_items_to_display;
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
        int iHashCode = this.info.hashCode() + androidx.camera.camera2.internal.l.b(this.max_items_to_display, androidx.camera.camera2.internal.l.b(this.min_items_to_display, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.title), 37), 37);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.appsflyer.internal.k.q(this.min_items_to_display, "min_items_to_display=", arrayList);
        com.appsflyer.internal.k.q(this.max_items_to_display, "max_items_to_display=", arrayList);
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        return CollectionsKt.b0(arrayList, ", ", "RecentSearches{", "}", null, 56);
    }

    public RecentSearches() {
        this(null, null, 0, 0, null, null, 63, null);
    }

    public RecentSearches(@NotNull String str, @NotNull String str2, int i2, int i3, @NotNull List<AnyMessage> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.min_items_to_display = i2;
        this.max_items_to_display = i3;
        this.info = Internal.immutableCopyOf("info", list);
    }
}
