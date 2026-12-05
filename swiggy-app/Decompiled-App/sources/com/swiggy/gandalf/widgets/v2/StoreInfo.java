package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StoreInfo;", "Lcom/squareup/wire/Message;", "", "", "store_id", "Lcom/swiggy/gandalf/widgets/v2/StoreDetails;", "store_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/StoreDetails;Lokio/ByteString;)V", "Ljava/lang/String;", "getStore_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/StoreDetails;", "getStore_details", "()Lcom/swiggy/gandalf/widgets/v2/StoreDetails;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StoreInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StoreInfo> ADAPTER = new ym(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StoreInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StoreInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/store_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StoreDetails#ADAPTER", jsonName = "storeDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StoreDetails store_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "storeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String store_id;

    public /* synthetic */ StoreInfo(String str, StoreDetails storeDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : storeDetails, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static StoreInfo a(StoreInfo storeInfo, StoreDetails storeDetails, ByteString byteString) {
        String str = storeInfo.store_id;
        storeInfo.getClass();
        return new StoreInfo(str, storeDetails, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StoreInfo)) {
            return false;
        }
        StoreInfo storeInfo = (StoreInfo) obj;
        return Intrinsics.e(unknownFields(), storeInfo.unknownFields()) && Intrinsics.e(this.store_id, storeInfo.store_id) && Intrinsics.e(this.store_details, storeInfo.store_details);
    }

    public final StoreDetails getStore_details() {
        return this.store_details;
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
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.store_id);
        StoreDetails storeDetails = this.store_details;
        int iHashCode = iB + (storeDetails != null ? storeDetails.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("store_id=", Internal.sanitize(this.store_id), arrayList);
        StoreDetails storeDetails = this.store_details;
        if (storeDetails != null) {
            arrayList.add("store_details=" + storeDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "StoreInfo{", "}", null, 56);
    }

    public StoreInfo() {
        this(null, null, null, 7, null);
    }

    public StoreInfo(@NotNull String str, StoreDetails storeDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.store_id = str;
        this.store_details = storeDetails;
    }
}
