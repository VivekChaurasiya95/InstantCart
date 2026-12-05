package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.rng.rngshared.v1.Amount;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/NudgeDiscountValue;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/rng/rngshared/v1/Amount;", "amount", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/rng/rngshared/v1/Amount;Lokio/ByteString;)V", "Lcom/swiggy/rng/rngshared/v1/Amount;", "getAmount", "()Lcom/swiggy/rng/rngshared/v1/Amount;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeDiscountValue extends Message {

    @NotNull
    public static final ProtoAdapter<NudgeDiscountValue> ADAPTER = new q7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NudgeDiscountValue.class), "type.googleapis.com/swiggy.presentation.food.v2.NudgeDiscountValue", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offers_menu_progressbar_nudge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.rng.rngshared.v1.Amount#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Amount amount;

    public /* synthetic */ NudgeDiscountValue(Amount amount, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : amount, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NudgeDiscountValue)) {
            return false;
        }
        NudgeDiscountValue nudgeDiscountValue = (NudgeDiscountValue) obj;
        return Intrinsics.e(unknownFields(), nudgeDiscountValue.unknownFields()) && Intrinsics.e(this.amount, nudgeDiscountValue.amount);
    }

    public final Amount getAmount() {
        return this.amount;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Amount amount = this.amount;
        int iHashCode2 = iHashCode + (amount != null ? amount.hashCode() : 0);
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
        Amount amount = this.amount;
        if (amount != null) {
            arrayList.add("amount=" + amount);
        }
        return CollectionsKt.b0(arrayList, ", ", "NudgeDiscountValue{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NudgeDiscountValue() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public NudgeDiscountValue(Amount amount, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.amount = amount;
    }
}
