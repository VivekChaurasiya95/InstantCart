package com.swiggy.storefront.checkout.foodbl.v1;

import com.appsflyer.internal.k;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/storefront/checkout/foodbl/v1/CartOrderabilityParameters;", "Lcom/squareup/wire/Message;", "", "", "mov", "Lokio/ByteString;", "unknownFields", "<init>", "(DLokio/ByteString;)V", "D", "getMov", "()D", "food-bl"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartOrderabilityParameters extends Message {

    @NotNull
    public static final ProtoAdapter<CartOrderabilityParameters> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(CartOrderabilityParameters.class), "type.googleapis.com/swiggy.storefront.checkout.foodbl.v1.CartOrderabilityParameters", Syntax.PROTO_3, null, "swiggy/storefront/checkout/foodbl/v1/cart_orderability_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final double mov;

    public /* synthetic */ CartOrderabilityParameters(double d2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static CartOrderabilityParameters a(CartOrderabilityParameters cartOrderabilityParameters, ByteString byteString) {
        double d2 = cartOrderabilityParameters.mov;
        cartOrderabilityParameters.getClass();
        return new CartOrderabilityParameters(d2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CartOrderabilityParameters)) {
            return false;
        }
        CartOrderabilityParameters cartOrderabilityParameters = (CartOrderabilityParameters) obj;
        return Intrinsics.e(unknownFields(), cartOrderabilityParameters.unknownFields()) && this.mov == cartOrderabilityParameters.mov;
    }

    public final double getMov() {
        return this.mov;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Double.hashCode(this.mov) + (unknownFields().hashCode() * 37);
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
        k.t("mov=", this.mov, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CartOrderabilityParameters{", "}", null, 56);
    }

    public CartOrderabilityParameters() {
        this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 3, null);
    }

    public CartOrderabilityParameters(double d2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.mov = d2;
    }
}
