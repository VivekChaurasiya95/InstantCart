package com.swiggy.storefront.checkout.foodbl.v1;

import com.appsflyer.internal.k;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/storefront/checkout/foodbl/v1/DiscoverCartOrderabilityResponse;", "Lcom/squareup/wire/Message;", "", "", "applicable", "Lcom/swiggy/storefront/checkout/foodbl/v1/CartOrderabilityParameters;", "parameters", "Lcom/swiggy/storefront/checkout/foodbl/v1/Presentation;", "presentation", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLcom/swiggy/storefront/checkout/foodbl/v1/CartOrderabilityParameters;Lcom/swiggy/storefront/checkout/foodbl/v1/Presentation;Lokio/ByteString;)V", "Z", "getApplicable", "()Z", "Lcom/swiggy/storefront/checkout/foodbl/v1/CartOrderabilityParameters;", "getParameters", "()Lcom/swiggy/storefront/checkout/foodbl/v1/CartOrderabilityParameters;", "Lcom/swiggy/storefront/checkout/foodbl/v1/Presentation;", "getPresentation", "()Lcom/swiggy/storefront/checkout/foodbl/v1/Presentation;", "food-bl"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoverCartOrderabilityResponse extends Message {

    @NotNull
    public static final ProtoAdapter<DiscoverCartOrderabilityResponse> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, q.a(DiscoverCartOrderabilityResponse.class), "type.googleapis.com/swiggy.storefront.checkout.foodbl.v1.DiscoverCartOrderabilityResponse", Syntax.PROTO_3, null, "swiggy/storefront/checkout/foodbl/v1/cart_orderability_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean applicable;

    @WireField(adapter = "com.swiggy.storefront.checkout.foodbl.v1.CartOrderabilityParameters#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CartOrderabilityParameters parameters;

    @WireField(adapter = "com.swiggy.storefront.checkout.foodbl.v1.Presentation#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Presentation presentation;

    public /* synthetic */ DiscoverCartOrderabilityResponse(boolean z, CartOrderabilityParameters cartOrderabilityParameters, Presentation presentation, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : cartOrderabilityParameters, (i2 & 4) != 0 ? null : presentation, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static DiscoverCartOrderabilityResponse a(DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse, CartOrderabilityParameters cartOrderabilityParameters, Presentation presentation, ByteString byteString) {
        boolean z = discoverCartOrderabilityResponse.applicable;
        discoverCartOrderabilityResponse.getClass();
        return new DiscoverCartOrderabilityResponse(z, cartOrderabilityParameters, presentation, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscoverCartOrderabilityResponse)) {
            return false;
        }
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse = (DiscoverCartOrderabilityResponse) obj;
        return Intrinsics.e(unknownFields(), discoverCartOrderabilityResponse.unknownFields()) && this.applicable == discoverCartOrderabilityResponse.applicable && Intrinsics.e(this.parameters, discoverCartOrderabilityResponse.parameters) && Intrinsics.e(this.presentation, discoverCartOrderabilityResponse.presentation);
    }

    public final boolean getApplicable() {
        return this.applicable;
    }

    public final CartOrderabilityParameters getParameters() {
        return this.parameters;
    }

    public final Presentation getPresentation() {
        return this.presentation;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = w.c(unknownFields().hashCode() * 37, 37, this.applicable);
        CartOrderabilityParameters cartOrderabilityParameters = this.parameters;
        int iHashCode = (iC + (cartOrderabilityParameters != null ? cartOrderabilityParameters.hashCode() : 0)) * 37;
        Presentation presentation = this.presentation;
        int iHashCode2 = iHashCode + (presentation != null ? presentation.hashCode() : 0);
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
        k.y("applicable=", arrayList, this.applicable);
        CartOrderabilityParameters cartOrderabilityParameters = this.parameters;
        if (cartOrderabilityParameters != null) {
            arrayList.add("parameters=" + cartOrderabilityParameters);
        }
        Presentation presentation = this.presentation;
        if (presentation != null) {
            arrayList.add("presentation=" + presentation);
        }
        return CollectionsKt.b0(arrayList, ", ", "DiscoverCartOrderabilityResponse{", "}", null, 56);
    }

    public DiscoverCartOrderabilityResponse() {
        this(false, null, null, null, 15, null);
    }

    public DiscoverCartOrderabilityResponse(boolean z, CartOrderabilityParameters cartOrderabilityParameters, Presentation presentation, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.applicable = z;
        this.parameters = cartOrderabilityParameters;
        this.presentation = presentation;
    }
}
