package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RatingCTAMeta;", "Lcom/squareup/wire/Message;", "", "", "rating_type", "", "rating", "", "rate_all", "rating_title", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getRating_type", "()Ljava/lang/String;", "I", "getRating", "()I", "Z", "getRate_all", "()Z", "getRating_title", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingCTAMeta extends Message {

    @NotNull
    public static final ProtoAdapter<RatingCTAMeta> ADAPTER = new jj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RatingCTAMeta.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RatingCTAMeta", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "rateAll", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean rate_all;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String rating_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String rating_type;

    public /* synthetic */ RatingCTAMeta(String str, int i2, boolean z, String str2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RatingCTAMeta a(RatingCTAMeta ratingCTAMeta, ByteString byteString) {
        String str = ratingCTAMeta.rating_type;
        int i2 = ratingCTAMeta.rating;
        boolean z = ratingCTAMeta.rate_all;
        String str2 = ratingCTAMeta.rating_title;
        ratingCTAMeta.getClass();
        return new RatingCTAMeta(str, i2, z, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RatingCTAMeta)) {
            return false;
        }
        RatingCTAMeta ratingCTAMeta = (RatingCTAMeta) obj;
        return Intrinsics.e(unknownFields(), ratingCTAMeta.unknownFields()) && Intrinsics.e(this.rating_type, ratingCTAMeta.rating_type) && this.rating == ratingCTAMeta.rating && this.rate_all == ratingCTAMeta.rate_all && Intrinsics.e(this.rating_title, ratingCTAMeta.rating_title);
    }

    public final boolean getRate_all() {
        return this.rate_all;
    }

    public final int getRating() {
        return this.rating;
    }

    @NotNull
    public final String getRating_title() {
        return this.rating_title;
    }

    @NotNull
    public final String getRating_type() {
        return this.rating_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.rating_title.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.rating, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.rating_type), 37), 37, this.rate_all);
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
        com.google.android.gms.internal.ads.a.v("rating_type=", Internal.sanitize(this.rating_type), arrayList);
        com.appsflyer.internal.k.q(this.rating, "rating=", arrayList);
        com.appsflyer.internal.k.y("rate_all=", arrayList, this.rate_all);
        com.google.android.gms.internal.ads.a.v("rating_title=", Internal.sanitize(this.rating_title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RatingCTAMeta{", "}", null, 56);
    }

    public RatingCTAMeta() {
        this(null, 0, false, null, null, 31, null);
    }

    public RatingCTAMeta(@NotNull String str, int i2, boolean z, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.rating_type = str;
        this.rating = i2;
        this.rate_all = z;
        this.rating_title = str2;
    }
}
