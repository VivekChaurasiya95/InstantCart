package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/EdgeCacheApiHeaders;", "Lcom/squareup/wire/Message;", "", "", "api_path", "", "headers", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lokio/ByteString;)V", "Ljava/lang/String;", "getApi_path", "()Ljava/lang/String;", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EdgeCacheApiHeaders extends Message {

    @NotNull
    public static final ProtoAdapter<EdgeCacheApiHeaders> ADAPTER = new s3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EdgeCacheApiHeaders.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "apiPath", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String api_path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 1, tag = 2)
    @NotNull
    private final Map<String, String> headers;

    public /* synthetic */ EdgeCacheApiHeaders(String str, Map map, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? kotlin.collections.p0.c() : map, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static EdgeCacheApiHeaders a(EdgeCacheApiHeaders edgeCacheApiHeaders, ByteString byteString) {
        String str = edgeCacheApiHeaders.api_path;
        Map<String, String> map = edgeCacheApiHeaders.headers;
        edgeCacheApiHeaders.getClass();
        return new EdgeCacheApiHeaders(str, map, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EdgeCacheApiHeaders)) {
            return false;
        }
        EdgeCacheApiHeaders edgeCacheApiHeaders = (EdgeCacheApiHeaders) obj;
        return Intrinsics.e(unknownFields(), edgeCacheApiHeaders.unknownFields()) && Intrinsics.e(this.api_path, edgeCacheApiHeaders.api_path) && Intrinsics.e(this.headers, edgeCacheApiHeaders.headers);
    }

    @NotNull
    public final String getApi_path() {
        return this.api_path;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.headers.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.api_path);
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
        com.google.android.gms.internal.ads.a.v("api_path=", Internal.sanitize(this.api_path), arrayList);
        if (!this.headers.isEmpty()) {
            com.swiggy.assure.v1.x0.A("headers=", this.headers, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "EdgeCacheApiHeaders{", "}", null, 56);
    }

    public EdgeCacheApiHeaders() {
        this(null, null, null, 7, null);
    }

    public EdgeCacheApiHeaders(@NotNull String str, @NotNull Map<String, String> map, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.api_path = str;
        this.headers = Internal.immutableCopyOf("headers", map);
    }
}
