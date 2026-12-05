package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ScreenTimeStamps;", "Lcom/squareup/wire/Message;", "", "", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/TimestampList;", "ts_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/Map;Lokio/ByteString;)V", "Ljava/util/Map;", "getTs_list", "()Ljava/util/Map;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScreenTimeStamps extends Message {

    @NotNull
    public static final ProtoAdapter<ScreenTimeStamps> ADAPTER = new v0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScreenTimeStamps.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.TimestampList#ADAPTER", jsonName = "tsList", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 0, tag = 1)
    @NotNull
    private final Map<String, TimestampList> ts_list;

    public /* synthetic */ ScreenTimeStamps(Map map, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? kotlin.collections.p0.c() : map, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScreenTimeStamps)) {
            return false;
        }
        ScreenTimeStamps screenTimeStamps = (ScreenTimeStamps) obj;
        return Intrinsics.e(unknownFields(), screenTimeStamps.unknownFields()) && Intrinsics.e(this.ts_list, screenTimeStamps.ts_list);
    }

    @NotNull
    public final Map<String, TimestampList> getTs_list() {
        return this.ts_list;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.ts_list.hashCode() + (unknownFields().hashCode() * 37);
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
        if (!this.ts_list.isEmpty()) {
            com.swiggy.assure.v1.x0.A("ts_list=", this.ts_list, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ScreenTimeStamps{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenTimeStamps() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ScreenTimeStamps(@NotNull Map<String, TimestampList> map, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.ts_list = Internal.immutableCopyOf("ts_list", map);
    }
}
