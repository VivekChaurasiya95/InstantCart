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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;", "Lcom/squareup/wire/Message;", "", "", "title_string", "date", "rating", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle_string", "()Ljava/lang/String;", "getDate", "getRating", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserLastRatingDetails extends Message {

    @NotNull
    public static final ProtoAdapter<UserLastRatingDetails> ADAPTER = new nd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UserLastRatingDetails.class), "type.googleapis.com/swiggy.presentation.food.v2.UserLastRatingDetails", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String date;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title_string;

    public /* synthetic */ UserLastRatingDetails(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static UserLastRatingDetails a(UserLastRatingDetails userLastRatingDetails, ByteString byteString) {
        String str = userLastRatingDetails.title_string;
        String str2 = userLastRatingDetails.date;
        String str3 = userLastRatingDetails.rating;
        userLastRatingDetails.getClass();
        return new UserLastRatingDetails(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserLastRatingDetails)) {
            return false;
        }
        UserLastRatingDetails userLastRatingDetails = (UserLastRatingDetails) obj;
        return Intrinsics.e(unknownFields(), userLastRatingDetails.unknownFields()) && Intrinsics.e(this.title_string, userLastRatingDetails.title_string) && Intrinsics.e(this.date, userLastRatingDetails.date) && Intrinsics.e(this.rating, userLastRatingDetails.rating);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String getRating() {
        return this.rating;
    }

    @NotNull
    public final String getTitle_string() {
        return this.title_string;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.rating.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title_string), 37, this.date);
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
        com.google.android.gms.internal.ads.a.v("title_string=", Internal.sanitize(this.title_string), arrayList);
        com.google.android.gms.internal.ads.a.v("date=", Internal.sanitize(this.date), arrayList);
        com.google.android.gms.internal.ads.a.v("rating=", Internal.sanitize(this.rating), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "UserLastRatingDetails{", "}", null, 56);
    }

    public UserLastRatingDetails() {
        this(null, null, null, null, 15, null);
    }

    public UserLastRatingDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title_string = str;
        this.date = str2;
        this.rating = str3;
    }
}
