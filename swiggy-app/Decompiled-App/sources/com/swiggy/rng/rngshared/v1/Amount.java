package com.swiggy.rng.rngshared.v1;

import com.appsflyer.internal.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.platform.shared.money.v1.CurrencyCode;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/rng/rngshared/v1/Amount;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/platform/shared/money/v1/CurrencyCode;", FirebaseAnalytics.Param.CURRENCY, "", "value_", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/platform/shared/money/v1/CurrencyCode;DLokio/ByteString;)V", "Lcom/swiggy/platform/shared/money/v1/CurrencyCode;", "getCurrency", "()Lcom/swiggy/platform/shared/money/v1/CurrencyCode;", "D", "getValue_", "()D", "rng-shared"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Amount extends Message {

    @NotNull
    public static final ProtoAdapter<Amount> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(Amount.class), "type.googleapis.com/swiggy.rng.rngshared.v1.Amount", Syntax.PROTO_3, null, "swiggy/rng/rngshared/v1/rng_shared.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.platform.shared.money.v1.CurrencyCode#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final CurrencyCode currency;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final double value_;

    public /* synthetic */ Amount(CurrencyCode currencyCode, double d2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CurrencyCode.CURRENCY_CODE_INVALID.INSTANCE : currencyCode, (i2 & 2) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Amount a(Amount amount, ByteString byteString) {
        CurrencyCode currencyCode = amount.currency;
        double d2 = amount.value_;
        amount.getClass();
        return new Amount(currencyCode, d2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Amount)) {
            return false;
        }
        Amount amount = (Amount) obj;
        return Intrinsics.e(unknownFields(), amount.unknownFields()) && Intrinsics.e(this.currency, amount.currency) && this.value_ == amount.value_;
    }

    @NotNull
    public final CurrencyCode getCurrency() {
        return this.currency;
    }

    public final double getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Double.hashCode(this.value_) + ((this.currency.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
        arrayList.add("currency=" + this.currency);
        k.t("value_=", this.value_, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Amount{", "}", null, 56);
    }

    public Amount() {
        this(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 7, null);
    }

    public Amount(@NotNull CurrencyCode currencyCode, double d2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.currency = currencyCode;
        this.value_ = d2;
    }
}
