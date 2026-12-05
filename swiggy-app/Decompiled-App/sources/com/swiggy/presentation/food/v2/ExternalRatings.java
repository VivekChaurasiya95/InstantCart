package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/ExternalRatings;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/AggregatedRating;", "aggregated_rating", "", "source", "source_icon_image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/AggregatedRating;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/AggregatedRating;", "getAggregated_rating", "()Lcom/swiggy/presentation/food/v2/AggregatedRating;", "Ljava/lang/String;", "getSource", "()Ljava/lang/String;", "getSource_icon_image_id", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExternalRatings extends Message {

    @NotNull
    public static final ProtoAdapter<ExternalRatings> ADAPTER = new d4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ExternalRatings.class), "type.googleapis.com/swiggy.presentation.food.v2.ExternalRatings", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/external_ratings.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AggregatedRating#ADAPTER", jsonName = "aggregatedRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final AggregatedRating aggregated_rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "sourceIconImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String source_icon_image_id;

    public /* synthetic */ ExternalRatings(AggregatedRating aggregatedRating, String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : aggregatedRating, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ExternalRatings a(ExternalRatings externalRatings, AggregatedRating aggregatedRating, ByteString byteString) {
        String str = externalRatings.source;
        String str2 = externalRatings.source_icon_image_id;
        externalRatings.getClass();
        return new ExternalRatings(aggregatedRating, str, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExternalRatings)) {
            return false;
        }
        ExternalRatings externalRatings = (ExternalRatings) obj;
        return Intrinsics.e(unknownFields(), externalRatings.unknownFields()) && Intrinsics.e(this.aggregated_rating, externalRatings.aggregated_rating) && Intrinsics.e(this.source, externalRatings.source) && Intrinsics.e(this.source_icon_image_id, externalRatings.source_icon_image_id);
    }

    public final AggregatedRating getAggregated_rating() {
        return this.aggregated_rating;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final String getSource_icon_image_id() {
        return this.source_icon_image_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        AggregatedRating aggregatedRating = this.aggregated_rating;
        int iHashCode2 = this.source_icon_image_id.hashCode() + defpackage.w.b((iHashCode + (aggregatedRating != null ? aggregatedRating.hashCode() : 0)) * 37, 37, this.source);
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
        AggregatedRating aggregatedRating = this.aggregated_rating;
        if (aggregatedRating != null) {
            arrayList.add("aggregated_rating=" + aggregatedRating);
        }
        com.google.android.gms.internal.ads.a.v("source=", Internal.sanitize(this.source), arrayList);
        com.google.android.gms.internal.ads.a.v("source_icon_image_id=", Internal.sanitize(this.source_icon_image_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ExternalRatings{", "}", null, 56);
    }

    public ExternalRatings() {
        this(null, null, null, null, 15, null);
    }

    public ExternalRatings(AggregatedRating aggregatedRating, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.aggregated_rating = aggregatedRating;
        this.source = str;
        this.source_icon_image_id = str2;
    }
}
