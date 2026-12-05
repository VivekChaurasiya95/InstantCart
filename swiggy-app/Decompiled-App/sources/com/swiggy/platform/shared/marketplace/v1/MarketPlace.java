package com.swiggy.platform.shared.marketplace.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/MarketPlace;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "id", "", "Lcom/swiggy/platform/shared/marketplace/v1/Category;", g.CATEGORIES_XP_KEY, "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "business_lines", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;Ljava/util/List;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "getId", "()Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "getBusiness_lines", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MarketPlace extends Message {

    @NotNull
    public static final ProtoAdapter<MarketPlace> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, q.a(MarketPlace.class), "type.googleapis.com/swiggy.platform.shared.marketplace.v1.MarketPlace", Syntax.PROTO_3, null, "swiggy/platform/shared/marketplace/v1/marketplace.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.BusinessLine#ADAPTER", jsonName = "businessLines", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<BusinessLine> business_lines;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.Category#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Category> categories;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.MarketPlaceId#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final MarketPlaceId id;

    public MarketPlace(MarketPlaceId marketPlaceId, List list, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE : marketPlaceId, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static MarketPlace a(MarketPlace marketPlace, ByteString byteString) {
        MarketPlaceId marketPlaceId = marketPlace.id;
        List<Category> list = marketPlace.categories;
        List<BusinessLine> list2 = marketPlace.business_lines;
        marketPlace.getClass();
        return new MarketPlace(marketPlaceId, list, list2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarketPlace)) {
            return false;
        }
        MarketPlace marketPlace = (MarketPlace) obj;
        return Intrinsics.e(unknownFields(), marketPlace.unknownFields()) && Intrinsics.e(this.id, marketPlace.id) && Intrinsics.e(this.categories, marketPlace.categories) && Intrinsics.e(this.business_lines, marketPlace.business_lines);
    }

    @NotNull
    public final List<BusinessLine> getBusiness_lines() {
        return this.business_lines;
    }

    @NotNull
    public final List<Category> getCategories() {
        return this.categories;
    }

    @NotNull
    public final MarketPlaceId getId() {
        return this.id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.business_lines.hashCode() + l.d((this.id.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.categories);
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
        arrayList.add("id=" + this.id);
        if (!this.categories.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("categories=", arrayList, this.categories);
        }
        if (!this.business_lines.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("business_lines=", arrayList, this.business_lines);
        }
        return CollectionsKt.b0(arrayList, ", ", "MarketPlace{", "}", null, 56);
    }

    public MarketPlace() {
        this(null, null, null, null, 15, null);
    }

    public MarketPlace(@NotNull MarketPlaceId marketPlaceId, @NotNull List<? extends Category> list, @NotNull List<? extends BusinessLine> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = marketPlaceId;
        this.categories = Internal.immutableCopyOf(g.CATEGORIES_XP_KEY, list);
        this.business_lines = Internal.immutableCopyOf("business_lines", list2);
    }
}
