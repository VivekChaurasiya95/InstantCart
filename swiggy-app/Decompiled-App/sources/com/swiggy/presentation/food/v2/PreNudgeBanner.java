package com.swiggy.presentation.food.v2;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/swiggy/presentation/food/v2/PreNudgeBanner;", "Lcom/squareup/wire/Message;", "", "", "message", "image_url", "", "mov_amount", "discount_type", "reward_amount", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;DLokio/ByteString;)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "getImage_url", "D", "getMov_amount", "()D", "getDiscount_type", "getReward_amount", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PreNudgeBanner extends Message {

    @NotNull
    public static final ProtoAdapter<PreNudgeBanner> ADAPTER = new u8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PreNudgeBanner.class), "type.googleapis.com/swiggy.presentation.food.v2.PreNudgeBanner", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "discountType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String discount_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "movAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final double mov_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "rewardAmount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final double reward_amount;

    public /* synthetic */ PreNudgeBanner(String str, String str2, double d2, String str3, double d3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0.0d : d2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? 0.0d : d3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static PreNudgeBanner a(PreNudgeBanner preNudgeBanner, ByteString byteString) {
        String str = preNudgeBanner.message;
        String str2 = preNudgeBanner.image_url;
        double d2 = preNudgeBanner.mov_amount;
        String str3 = preNudgeBanner.discount_type;
        double d3 = preNudgeBanner.reward_amount;
        preNudgeBanner.getClass();
        return new PreNudgeBanner(str, str2, d2, str3, d3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreNudgeBanner)) {
            return false;
        }
        PreNudgeBanner preNudgeBanner = (PreNudgeBanner) obj;
        return Intrinsics.e(unknownFields(), preNudgeBanner.unknownFields()) && Intrinsics.e(this.message, preNudgeBanner.message) && Intrinsics.e(this.image_url, preNudgeBanner.image_url) && this.mov_amount == preNudgeBanner.mov_amount && Intrinsics.e(this.discount_type, preNudgeBanner.discount_type) && this.reward_amount == preNudgeBanner.reward_amount;
    }

    @NotNull
    public final String getDiscount_type() {
        return this.discount_type;
    }

    @NotNull
    public final String getImage_url() {
        return this.image_url;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final double getMov_amount() {
        return this.mov_amount;
    }

    public final double getReward_amount() {
        return this.reward_amount;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Double.hashCode(this.reward_amount) + defpackage.w.b(androidx.appcompat.widget.a1.b(this.mov_amount, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.message), 37, this.image_url), 37), 37, this.discount_type);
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
        com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
        com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
        com.appsflyer.internal.k.t("mov_amount=", this.mov_amount, arrayList);
        com.google.android.gms.internal.ads.a.v("discount_type=", Internal.sanitize(this.discount_type), arrayList);
        com.appsflyer.internal.k.t("reward_amount=", this.reward_amount, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PreNudgeBanner{", "}", null, 56);
    }

    public PreNudgeBanner() {
        this(null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 63, null);
    }

    public PreNudgeBanner(@NotNull String str, @NotNull String str2, double d2, @NotNull String str3, double d3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.message = str;
        this.image_url = str2;
        this.mov_amount = d2;
        this.discount_type = str3;
        this.reward_amount = d3;
    }
}
