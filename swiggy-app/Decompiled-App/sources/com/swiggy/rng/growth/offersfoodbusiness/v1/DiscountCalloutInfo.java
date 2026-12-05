package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/DiscountCalloutInfo;", "Lcom/squareup/wire/Message;", "", "", "message", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "logo_ctx", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;Lokio/ByteString;)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "getLogo_ctx", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscountCalloutInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DiscountCalloutInfo> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, q.a(DiscountCalloutInfo.class), "type.googleapis.com/swiggy.rng.growth.offersfoodbusiness.v1.DiscountCalloutInfo", Syntax.PROTO_3, null, "swiggy/rng/growth/offersfoodbusiness/v1/offers_food_business.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx#ADAPTER", jsonName = "logoCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LogoCtx logo_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String message;

    public /* synthetic */ DiscountCalloutInfo(String str, LogoCtx logoCtx, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : logoCtx, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static DiscountCalloutInfo a(DiscountCalloutInfo discountCalloutInfo, LogoCtx logoCtx, ByteString byteString) {
        String str = discountCalloutInfo.message;
        discountCalloutInfo.getClass();
        return new DiscountCalloutInfo(str, logoCtx, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscountCalloutInfo)) {
            return false;
        }
        DiscountCalloutInfo discountCalloutInfo = (DiscountCalloutInfo) obj;
        return Intrinsics.e(unknownFields(), discountCalloutInfo.unknownFields()) && Intrinsics.e(this.message, discountCalloutInfo.message) && Intrinsics.e(this.logo_ctx, discountCalloutInfo.logo_ctx);
    }

    public final LogoCtx getLogo_ctx() {
        return this.logo_ctx;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = w.b(unknownFields().hashCode() * 37, 37, this.message);
        LogoCtx logoCtx = this.logo_ctx;
        int iHashCode = iB + (logoCtx != null ? logoCtx.hashCode() : 0);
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
        LogoCtx logoCtx = this.logo_ctx;
        if (logoCtx != null) {
            arrayList.add("logo_ctx=" + logoCtx);
        }
        return CollectionsKt.b0(arrayList, ", ", "DiscountCalloutInfo{", "}", null, 56);
    }

    public DiscountCalloutInfo() {
        this(null, null, null, 7, null);
    }

    public DiscountCalloutInfo(@NotNull String str, LogoCtx logoCtx, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.message = str;
        this.logo_ctx = logoCtx;
    }
}
