package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import com.swiggy.platform.shared.marketplace.v1.MarketPlaceId;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/RequestCtx;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "market_place_id", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "marketplace_business_line", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ClientCtx;", "client_ctx", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;Lcom/swiggy/locationplatform/centraladdressservice/v1/ClientCtx;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "getMarket_place_id", "()Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "getMarketplace_business_line", "()Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ClientCtx;", "getClient_ctx", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/ClientCtx;", "Ljava/lang/String;", "getRequest_id", "()Ljava/lang/String;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RequestCtx extends Message {

    @NotNull
    public static final ProtoAdapter<RequestCtx> ADAPTER = new t0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RequestCtx.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.RequestCtx", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.ClientCtx#ADAPTER", jsonName = "clientCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ClientCtx client_ctx;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.MarketPlaceId#ADAPTER", jsonName = "marketPlaceId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final MarketPlaceId market_place_id;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.BusinessLine#ADAPTER", jsonName = SubscriptionPurchaseResolver.QUERY_PARAM_BL, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final BusinessLine marketplace_business_line;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "requestId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String request_id;

    public /* synthetic */ RequestCtx(MarketPlaceId marketPlaceId, BusinessLine businessLine, ClientCtx clientCtx, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MarketPlaceId.MARKET_PLACE_ID_INVALID.INSTANCE : marketPlaceId, (i2 & 2) != 0 ? BusinessLine.BUSINESS_LINE_INVALID.INSTANCE : businessLine, (i2 & 4) != 0 ? null : clientCtx, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RequestCtx a(RequestCtx requestCtx, ClientCtx clientCtx, ByteString byteString) {
        MarketPlaceId marketPlaceId = requestCtx.market_place_id;
        BusinessLine businessLine = requestCtx.marketplace_business_line;
        String str = requestCtx.request_id;
        requestCtx.getClass();
        return new RequestCtx(marketPlaceId, businessLine, clientCtx, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RequestCtx)) {
            return false;
        }
        RequestCtx requestCtx = (RequestCtx) obj;
        return Intrinsics.e(unknownFields(), requestCtx.unknownFields()) && Intrinsics.e(this.market_place_id, requestCtx.market_place_id) && Intrinsics.e(this.marketplace_business_line, requestCtx.marketplace_business_line) && Intrinsics.e(this.client_ctx, requestCtx.client_ctx) && Intrinsics.e(this.request_id, requestCtx.request_id);
    }

    public final ClientCtx getClient_ctx() {
        return this.client_ctx;
    }

    @NotNull
    public final MarketPlaceId getMarket_place_id() {
        return this.market_place_id;
    }

    @NotNull
    public final BusinessLine getMarketplace_business_line() {
        return this.marketplace_business_line;
    }

    @NotNull
    public final String getRequest_id() {
        return this.request_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.marketplace_business_line.hashCode() + ((this.market_place_id.hashCode() + (unknownFields().hashCode() * 37)) * 37)) * 37;
        ClientCtx clientCtx = this.client_ctx;
        int iHashCode2 = this.request_id.hashCode() + ((iHashCode + (clientCtx != null ? clientCtx.hashCode() : 0)) * 37);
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
        arrayList.add("market_place_id=" + this.market_place_id);
        arrayList.add("marketplace_business_line=" + this.marketplace_business_line);
        ClientCtx clientCtx = this.client_ctx;
        if (clientCtx != null) {
            arrayList.add("client_ctx=" + clientCtx);
        }
        com.google.android.gms.internal.ads.a.v("request_id=", Internal.sanitize(this.request_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RequestCtx{", "}", null, 56);
    }

    public RequestCtx() {
        this(null, null, null, null, null, 31, null);
    }

    public RequestCtx(@NotNull MarketPlaceId marketPlaceId, @NotNull BusinessLine businessLine, ClientCtx clientCtx, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.market_place_id = marketPlaceId;
        this.marketplace_business_line = businessLine;
        this.client_ctx = clientCtx;
        this.request_id = str;
    }
}
