package com.swiggy.just.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/just/v1/ListingVariantInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle;", "display_style", "", "Lcom/swiggy/just/v1/ListingVariantOption;", "options", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/just/v1/ListingVariantDisplayStyle;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/just/v1/ListingVariantDisplayStyle;", "getDisplay_style", "()Lcom/swiggy/just/v1/ListingVariantDisplayStyle;", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ListingVariantInfo extends Message {

    @NotNull
    public static final ProtoAdapter<ListingVariantInfo> ADAPTER = new q(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ListingVariantInfo.class), "type.googleapis.com/swiggy.just.v1.ListingVariantInfo", Syntax.PROTO_3, null, "swiggy/just/v1/item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.just.v1.ListingVariantDisplayStyle#ADAPTER", jsonName = "displayStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ListingVariantDisplayStyle display_style;

    @WireField(adapter = "com.swiggy.just.v1.ListingVariantOption#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<ListingVariantOption> options;

    public ListingVariantInfo(ListingVariantDisplayStyle listingVariantDisplayStyle, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ListingVariantDisplayStyle.LISTING_VARIANT_DISPLAY_STYLE_INVALID.INSTANCE : listingVariantDisplayStyle, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static ListingVariantInfo a(ListingVariantInfo listingVariantInfo, List list, ByteString byteString) {
        ListingVariantDisplayStyle listingVariantDisplayStyle = listingVariantInfo.display_style;
        listingVariantInfo.getClass();
        return new ListingVariantInfo(listingVariantDisplayStyle, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ListingVariantInfo)) {
            return false;
        }
        ListingVariantInfo listingVariantInfo = (ListingVariantInfo) obj;
        return Intrinsics.e(unknownFields(), listingVariantInfo.unknownFields()) && Intrinsics.e(this.display_style, listingVariantInfo.display_style) && Intrinsics.e(this.options, listingVariantInfo.options);
    }

    @NotNull
    public final ListingVariantDisplayStyle getDisplay_style() {
        return this.display_style;
    }

    @NotNull
    public final List<ListingVariantOption> getOptions() {
        return this.options;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.options.hashCode() + ((this.display_style.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
        arrayList.add("display_style=" + this.display_style);
        if (!this.options.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("options=", arrayList, this.options);
        }
        return CollectionsKt.b0(arrayList, ", ", "ListingVariantInfo{", "}", null, 56);
    }

    public ListingVariantInfo() {
        this(null, null, null, 7, null);
    }

    public ListingVariantInfo(@NotNull ListingVariantDisplayStyle listingVariantDisplayStyle, @NotNull List<ListingVariantOption> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.display_style = listingVariantDisplayStyle;
        this.options = Internal.immutableCopyOf("options", list);
    }
}
