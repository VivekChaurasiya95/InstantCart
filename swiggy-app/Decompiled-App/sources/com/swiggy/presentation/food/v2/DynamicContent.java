package com.swiggy.presentation.food.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ExploreMoreCard;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/DynamicContent;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant;", "entity", "Lcom/swiggy/presentation/food/v2/ContentBanner;", "banner", "Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;", "explore_more_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/DineoutRestaurant;Lcom/swiggy/presentation/food/v2/ContentBanner;Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant;", "getEntity", "()Lcom/swiggy/presentation/food/v2/DineoutRestaurant;", "Lcom/swiggy/presentation/food/v2/ContentBanner;", "getBanner", "()Lcom/swiggy/presentation/food/v2/ContentBanner;", "Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;", "getExplore_more_card", "()Lcom/swiggy/gandalf/widgets/v2/ExploreMoreCard;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicContent extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicContent> ADAPTER = new m3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicContent.class), "type.googleapis.com/swiggy.presentation.food.v2.DynamicContent", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ContentBanner#ADAPTER", oneofName = FirebaseAnalytics.Param.CONTENT, schemaIndex = 1, tag = 2)
    private final ContentBanner banner;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DineoutRestaurant#ADAPTER", oneofName = FirebaseAnalytics.Param.CONTENT, schemaIndex = 0, tag = 1)
    private final DineoutRestaurant entity;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ExploreMoreCard#ADAPTER", jsonName = "exploreMoreCard", oneofName = FirebaseAnalytics.Param.CONTENT, schemaIndex = 2, tag = 3)
    private final ExploreMoreCard explore_more_card;

    public /* synthetic */ DynamicContent(DineoutRestaurant dineoutRestaurant, ContentBanner contentBanner, ExploreMoreCard exploreMoreCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dineoutRestaurant, (i2 & 2) != 0 ? null : contentBanner, (i2 & 4) != 0 ? null : exploreMoreCard, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static DynamicContent a(DynamicContent dynamicContent, DineoutRestaurant dineoutRestaurant) {
        return new DynamicContent(dineoutRestaurant, dynamicContent.banner, dynamicContent.explore_more_card, dynamicContent.unknownFields());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicContent)) {
            return false;
        }
        DynamicContent dynamicContent = (DynamicContent) obj;
        return Intrinsics.e(unknownFields(), dynamicContent.unknownFields()) && Intrinsics.e(this.entity, dynamicContent.entity) && Intrinsics.e(this.banner, dynamicContent.banner) && Intrinsics.e(this.explore_more_card, dynamicContent.explore_more_card);
    }

    public final ContentBanner getBanner() {
        return this.banner;
    }

    public final DineoutRestaurant getEntity() {
        return this.entity;
    }

    public final ExploreMoreCard getExplore_more_card() {
        return this.explore_more_card;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DineoutRestaurant dineoutRestaurant = this.entity;
        int iHashCode2 = (iHashCode + (dineoutRestaurant != null ? dineoutRestaurant.hashCode() : 0)) * 37;
        ContentBanner contentBanner = this.banner;
        int iHashCode3 = (iHashCode2 + (contentBanner != null ? contentBanner.hashCode() : 0)) * 37;
        ExploreMoreCard exploreMoreCard = this.explore_more_card;
        int iHashCode4 = iHashCode3 + (exploreMoreCard != null ? exploreMoreCard.hashCode() : 0);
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
        DineoutRestaurant dineoutRestaurant = this.entity;
        if (dineoutRestaurant != null) {
            arrayList.add("entity=" + dineoutRestaurant);
        }
        ContentBanner contentBanner = this.banner;
        if (contentBanner != null) {
            arrayList.add("banner=" + contentBanner);
        }
        ExploreMoreCard exploreMoreCard = this.explore_more_card;
        if (exploreMoreCard != null) {
            arrayList.add("explore_more_card=" + exploreMoreCard);
        }
        return CollectionsKt.b0(arrayList, ", ", "DynamicContent{", "}", null, 56);
    }

    public DynamicContent() {
        this(null, null, null, null, 15, null);
    }

    public DynamicContent(DineoutRestaurant dineoutRestaurant, ContentBanner contentBanner, ExploreMoreCard exploreMoreCard, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.entity = dineoutRestaurant;
        this.banner = contentBanner;
        this.explore_more_card = exploreMoreCard;
        if (Internal.countNonNull(dineoutRestaurant, contentBanner, exploreMoreCard) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of entity, banner, explore_more_card may be non-null");
        throw null;
    }
}
