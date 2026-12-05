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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/ReviewsSummary;", "Lcom/squareup/wire/Message;", "", "", "review_count", "", "summary_title", "summary_text", "", "disable_rating", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLokio/ByteString;)V", "I", "getReview_count", "()I", "Ljava/lang/String;", "getSummary_title", "()Ljava/lang/String;", "getSummary_text", "Z", "getDisable_rating", "()Z", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReviewsSummary extends Message {

    @NotNull
    public static final ProtoAdapter<ReviewsSummary> ADAPTER = new ua(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReviewsSummary.class), "type.googleapis.com/swiggy.presentation.food.v2.ReviewsSummary", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disableRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean disable_rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "reviewCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int review_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "summaryText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String summary_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "summaryTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String summary_title;

    public /* synthetic */ ReviewsSummary(int i2, String str, String str2, boolean z, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ReviewsSummary a(ReviewsSummary reviewsSummary, ByteString byteString) {
        int i2 = reviewsSummary.review_count;
        String str = reviewsSummary.summary_title;
        String str2 = reviewsSummary.summary_text;
        boolean z = reviewsSummary.disable_rating;
        reviewsSummary.getClass();
        return new ReviewsSummary(i2, str, str2, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReviewsSummary)) {
            return false;
        }
        ReviewsSummary reviewsSummary = (ReviewsSummary) obj;
        return Intrinsics.e(unknownFields(), reviewsSummary.unknownFields()) && this.review_count == reviewsSummary.review_count && Intrinsics.e(this.summary_title, reviewsSummary.summary_title) && Intrinsics.e(this.summary_text, reviewsSummary.summary_text) && this.disable_rating == reviewsSummary.disable_rating;
    }

    public final boolean getDisable_rating() {
        return this.disable_rating;
    }

    public final int getReview_count() {
        return this.review_count;
    }

    @NotNull
    public final String getSummary_text() {
        return this.summary_text;
    }

    @NotNull
    public final String getSummary_title() {
        return this.summary_title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.disable_rating) + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.review_count, unknownFields().hashCode() * 37, 37), 37, this.summary_title), 37, this.summary_text);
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
        com.appsflyer.internal.k.q(this.review_count, "review_count=", arrayList);
        com.google.android.gms.internal.ads.a.v("summary_title=", Internal.sanitize(this.summary_title), arrayList);
        com.google.android.gms.internal.ads.a.v("summary_text=", Internal.sanitize(this.summary_text), arrayList);
        com.appsflyer.internal.k.y("disable_rating=", arrayList, this.disable_rating);
        return CollectionsKt.b0(arrayList, ", ", "ReviewsSummary{", "}", null, 56);
    }

    public ReviewsSummary() {
        this(0, null, null, false, null, 31, null);
    }

    public ReviewsSummary(int i2, @NotNull String str, @NotNull String str2, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.review_count = i2;
        this.summary_title = str;
        this.summary_text = str2;
        this.disable_rating = z;
    }
}
