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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;", "Lcom/squareup/wire/Message;", "", "", "lottie_url", "lottie_thumbnail", "dish_image", "offer_lottie_url", "offer_thumbnail", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLottie_url", "()Ljava/lang/String;", "getLottie_thumbnail", "getDish_image", "getOffer_lottie_url", "getOffer_thumbnail", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishOfTheDayPresentation extends Message {

    @NotNull
    public static final ProtoAdapter<DishOfTheDayPresentation> ADAPTER = new h3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishOfTheDayPresentation.class), "type.googleapis.com/swiggy.presentation.food.v2.DishOfTheDayPresentation", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dishImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String dish_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieThumbnail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String lottie_thumbnail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String lottie_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerLottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String offer_lottie_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerThumbnail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String offer_thumbnail;

    public /* synthetic */ DishOfTheDayPresentation(String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static DishOfTheDayPresentation a(DishOfTheDayPresentation dishOfTheDayPresentation, ByteString byteString) {
        String str = dishOfTheDayPresentation.lottie_url;
        String str2 = dishOfTheDayPresentation.lottie_thumbnail;
        String str3 = dishOfTheDayPresentation.dish_image;
        String str4 = dishOfTheDayPresentation.offer_lottie_url;
        String str5 = dishOfTheDayPresentation.offer_thumbnail;
        dishOfTheDayPresentation.getClass();
        return new DishOfTheDayPresentation(str, str2, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DishOfTheDayPresentation)) {
            return false;
        }
        DishOfTheDayPresentation dishOfTheDayPresentation = (DishOfTheDayPresentation) obj;
        return Intrinsics.e(unknownFields(), dishOfTheDayPresentation.unknownFields()) && Intrinsics.e(this.lottie_url, dishOfTheDayPresentation.lottie_url) && Intrinsics.e(this.lottie_thumbnail, dishOfTheDayPresentation.lottie_thumbnail) && Intrinsics.e(this.dish_image, dishOfTheDayPresentation.dish_image) && Intrinsics.e(this.offer_lottie_url, dishOfTheDayPresentation.offer_lottie_url) && Intrinsics.e(this.offer_thumbnail, dishOfTheDayPresentation.offer_thumbnail);
    }

    @NotNull
    public final String getDish_image() {
        return this.dish_image;
    }

    @NotNull
    public final String getLottie_thumbnail() {
        return this.lottie_thumbnail;
    }

    @NotNull
    public final String getLottie_url() {
        return this.lottie_url;
    }

    @NotNull
    public final String getOffer_lottie_url() {
        return this.offer_lottie_url;
    }

    @NotNull
    public final String getOffer_thumbnail() {
        return this.offer_thumbnail;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.offer_thumbnail.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.lottie_url), 37, this.lottie_thumbnail), 37, this.dish_image), 37, this.offer_lottie_url);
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
        com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
        com.google.android.gms.internal.ads.a.v("lottie_thumbnail=", Internal.sanitize(this.lottie_thumbnail), arrayList);
        com.google.android.gms.internal.ads.a.v("dish_image=", Internal.sanitize(this.dish_image), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_lottie_url=", Internal.sanitize(this.offer_lottie_url), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_thumbnail=", Internal.sanitize(this.offer_thumbnail), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DishOfTheDayPresentation{", "}", null, 56);
    }

    public DishOfTheDayPresentation() {
        this(null, null, null, null, null, null, 63, null);
    }

    public DishOfTheDayPresentation(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.lottie_url = str;
        this.lottie_thumbnail = str2;
        this.dish_image = str3;
        this.offer_lottie_url = str4;
        this.offer_thumbnail = str5;
    }
}
