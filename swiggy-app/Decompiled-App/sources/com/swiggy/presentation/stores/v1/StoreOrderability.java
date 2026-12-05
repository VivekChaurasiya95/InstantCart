package com.swiggy.presentation.stores.v1;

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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0006\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreOrderability;", "Lcom/squareup/wire/Message;", "", "", "store_id", "", "is_orderable", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo;", "serviceability_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZLcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getStore_id", "()Ljava/lang/String;", "Z", "()Z", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo;", "getServiceability_info", "()Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo;", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StoreOrderability extends Message {

    @NotNull
    public static final ProtoAdapter<StoreOrderability> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, q.a(StoreOrderability.class), "type.googleapis.com/swiggy.presentation.stores.v1.StoreOrderability", Syntax.PROTO_3, null, "swiggy/presentation/stores/v1/store.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOrderable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_orderable;

    @WireField(adapter = "com.swiggy.presentation.stores.v1.StoreServiceabilityInfo#ADAPTER", jsonName = "serviceabilityInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StoreServiceabilityInfo serviceability_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "storeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String store_id;

    public /* synthetic */ StoreOrderability(String str, boolean z, StoreServiceabilityInfo storeServiceabilityInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : storeServiceabilityInfo, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static StoreOrderability a(StoreOrderability storeOrderability, StoreServiceabilityInfo storeServiceabilityInfo, ByteString byteString) {
        String str = storeOrderability.store_id;
        boolean z = storeOrderability.is_orderable;
        storeOrderability.getClass();
        return new StoreOrderability(str, z, storeServiceabilityInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StoreOrderability)) {
            return false;
        }
        StoreOrderability storeOrderability = (StoreOrderability) obj;
        return Intrinsics.e(unknownFields(), storeOrderability.unknownFields()) && Intrinsics.e(this.store_id, storeOrderability.store_id) && this.is_orderable == storeOrderability.is_orderable && Intrinsics.e(this.serviceability_info, storeOrderability.serviceability_info);
    }

    public final StoreServiceabilityInfo getServiceability_info() {
        return this.serviceability_info;
    }

    @NotNull
    public final String getStore_id() {
        return this.store_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = w.c(w.b(unknownFields().hashCode() * 37, 37, this.store_id), 37, this.is_orderable);
        StoreServiceabilityInfo storeServiceabilityInfo = this.serviceability_info;
        int iHashCode = iC + (storeServiceabilityInfo != null ? storeServiceabilityInfo.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_orderable, reason: from getter */
    public final boolean getIs_orderable() {
        return this.is_orderable;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("store_id=", Internal.sanitize(this.store_id), arrayList);
        k.y("is_orderable=", arrayList, this.is_orderable);
        StoreServiceabilityInfo storeServiceabilityInfo = this.serviceability_info;
        if (storeServiceabilityInfo != null) {
            arrayList.add("serviceability_info=" + storeServiceabilityInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "StoreOrderability{", "}", null, 56);
    }

    public StoreOrderability() {
        this(null, false, null, null, 15, null);
    }

    public StoreOrderability(@NotNull String str, boolean z, StoreServiceabilityInfo storeServiceabilityInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.store_id = str;
        this.is_orderable = z;
        this.serviceability_info = storeServiceabilityInfo;
    }
}
