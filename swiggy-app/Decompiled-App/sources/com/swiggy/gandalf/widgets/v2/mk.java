package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ReviewSummary.AggregatedRating aggregatedRatingDecode = null;
        ReviewSummary.RatingsPresentationConfig ratingsPresentationConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReviewSummary.Ratings(aggregatedRatingDecode, ratingsPresentationConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                aggregatedRatingDecode = ReviewSummary.AggregatedRating.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ratingsPresentationConfigDecode = ReviewSummary.RatingsPresentationConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewSummary.Ratings ratings = (ReviewSummary.Ratings) obj;
        if (ratings.getAggregated_rating() != null) {
            ReviewSummary.AggregatedRating.ADAPTER.encodeWithTag(protoWriter, 1, ratings.getAggregated_rating());
        }
        if (ratings.getRatings_presentation_config() != null) {
            ReviewSummary.RatingsPresentationConfig.ADAPTER.encodeWithTag(protoWriter, 2, ratings.getRatings_presentation_config());
        }
        protoWriter.writeBytes(ratings.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewSummary.Ratings ratings = (ReviewSummary.Ratings) obj;
        int iE = ratings.unknownFields().e();
        if (ratings.getAggregated_rating() != null) {
            iE += ReviewSummary.AggregatedRating.ADAPTER.encodedSizeWithTag(1, ratings.getAggregated_rating());
        }
        return ratings.getRatings_presentation_config() != null ? ReviewSummary.RatingsPresentationConfig.ADAPTER.encodedSizeWithTag(2, ratings.getRatings_presentation_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReviewSummary.Ratings ratings = (ReviewSummary.Ratings) obj;
        ReviewSummary.AggregatedRating aggregated_rating = ratings.getAggregated_rating();
        ReviewSummary.AggregatedRating aggregatedRatingRedact = aggregated_rating != null ? ReviewSummary.AggregatedRating.ADAPTER.redact(aggregated_rating) : null;
        ReviewSummary.RatingsPresentationConfig ratings_presentation_config = ratings.getRatings_presentation_config();
        return new ReviewSummary.Ratings(aggregatedRatingRedact, ratings_presentation_config != null ? ReviewSummary.RatingsPresentationConfig.ADAPTER.redact(ratings_presentation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewSummary.Ratings ratings = (ReviewSummary.Ratings) obj;
        reverseProtoWriter.writeBytes(ratings.unknownFields());
        if (ratings.getRatings_presentation_config() != null) {
            ReviewSummary.RatingsPresentationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, ratings.getRatings_presentation_config());
        }
        if (ratings.getAggregated_rating() != null) {
            ReviewSummary.AggregatedRating.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ratings.getAggregated_rating());
        }
    }
}
