package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/Ratings;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/AggregatedRating;", "aggregated_rating", "Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;", "ratings_presentation_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/AggregatedRating;Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/AggregatedRating;", "getAggregated_rating", "()Lcom/swiggy/presentation/food/v2/AggregatedRating;", "Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;", "getRatings_presentation_config", "()Lcom/swiggy/presentation/food/v2/RatingsPresentationConfig;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Ratings extends Message {

    @NotNull
    public static final ProtoAdapter<Ratings> ADAPTER = new g9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Ratings.class), "type.googleapis.com/swiggy.presentation.food.v2.Ratings", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/ratings.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AggregatedRating#ADAPTER", jsonName = "aggregatedRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final AggregatedRating aggregated_rating;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RatingsPresentationConfig#ADAPTER", jsonName = "ratingsPresentationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final RatingsPresentationConfig ratings_presentation_config;

    public /* synthetic */ Ratings(AggregatedRating aggregatedRating, RatingsPresentationConfig ratingsPresentationConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : aggregatedRating, (i2 & 2) != 0 ? null : ratingsPresentationConfig, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Ratings)) {
            return false;
        }
        Ratings ratings = (Ratings) obj;
        return Intrinsics.e(unknownFields(), ratings.unknownFields()) && Intrinsics.e(this.aggregated_rating, ratings.aggregated_rating) && Intrinsics.e(this.ratings_presentation_config, ratings.ratings_presentation_config);
    }

    public final AggregatedRating getAggregated_rating() {
        return this.aggregated_rating;
    }

    public final RatingsPresentationConfig getRatings_presentation_config() {
        return this.ratings_presentation_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        AggregatedRating aggregatedRating = this.aggregated_rating;
        int iHashCode2 = (iHashCode + (aggregatedRating != null ? aggregatedRating.hashCode() : 0)) * 37;
        RatingsPresentationConfig ratingsPresentationConfig = this.ratings_presentation_config;
        int iHashCode3 = iHashCode2 + (ratingsPresentationConfig != null ? ratingsPresentationConfig.hashCode() : 0);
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
        AggregatedRating aggregatedRating = this.aggregated_rating;
        if (aggregatedRating != null) {
            arrayList.add("aggregated_rating=" + aggregatedRating);
        }
        RatingsPresentationConfig ratingsPresentationConfig = this.ratings_presentation_config;
        if (ratingsPresentationConfig != null) {
            arrayList.add("ratings_presentation_config=" + ratingsPresentationConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "Ratings{", "}", null, 56);
    }

    public Ratings() {
        this(null, null, null, 7, null);
    }

    public Ratings(AggregatedRating aggregatedRating, RatingsPresentationConfig ratingsPresentationConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.aggregated_rating = aggregatedRating;
        this.ratings_presentation_config = ratingsPresentationConfig;
    }
}
