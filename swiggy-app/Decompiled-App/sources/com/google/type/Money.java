package com.google.type;

import androidx.camera.camera2.internal.l;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.k;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/google/type/Money;", "Lcom/squareup/wire/Message;", "", "", "currency_code", "", "units", "", "nanos", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JILokio/ByteString;)V", "Ljava/lang/String;", "getCurrency_code", "()Ljava/lang/String;", "J", "getUnits", "()J", "I", "getNanos", "()I", "google-types"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Money extends Message {

    @NotNull
    public static final ProtoAdapter<Money> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, q.a(Money.class), "type.googleapis.com/google.type.Money", Syntax.PROTO_3, null, "google/type/money.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = AppsFlyerProperties.CURRENCY_CODE, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String currency_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int nanos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long units;

    public /* synthetic */ Money(String str, long j2, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0L : j2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Money a(Money money, ByteString byteString) {
        String str = money.currency_code;
        long j2 = money.units;
        int i2 = money.nanos;
        money.getClass();
        return new Money(str, j2, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Money)) {
            return false;
        }
        Money money = (Money) obj;
        return Intrinsics.e(unknownFields(), money.unknownFields()) && Intrinsics.e(this.currency_code, money.currency_code) && this.units == money.units && this.nanos == money.nanos;
    }

    @NotNull
    public final String getCurrency_code() {
        return this.currency_code;
    }

    public final int getNanos() {
        return this.nanos;
    }

    public final long getUnits() {
        return this.units;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.nanos) + l.c(w.b(unknownFields().hashCode() * 37, 37, this.currency_code), 37, this.units);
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
        com.google.android.gms.internal.ads.a.v("currency_code=", Internal.sanitize(this.currency_code), arrayList);
        com.google.android.gms.internal.ads.a.o(this.units, "units=", arrayList);
        k.q(this.nanos, "nanos=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Money{", "}", null, 56);
    }

    public Money() {
        this(null, 0L, 0, null, 15, null);
    }

    public Money(@NotNull String str, long j2, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.currency_code = str;
        this.units = j2;
        this.nanos = i2;
    }
}
