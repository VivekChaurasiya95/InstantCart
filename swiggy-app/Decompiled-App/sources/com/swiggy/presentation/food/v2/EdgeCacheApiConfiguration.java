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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/presentation/food/v2/EdgeCacheApiConfiguration;", "Lcom/squareup/wire/Message;", "", "", "id", "", "Lcom/swiggy/presentation/food/v2/EdgeCacheApiHeaders;", "edge_cache_api_headers", "", "enable_menu_edge_cache", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/Map;ZLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Z", "getEnable_menu_edge_cache", "()Z", "Ljava/util/Map;", "getEdge_cache_api_headers", "()Ljava/util/Map;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EdgeCacheApiConfiguration extends Message {

    @NotNull
    public static final ProtoAdapter<EdgeCacheApiConfiguration> ADAPTER = new r3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EdgeCacheApiConfiguration.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.EdgeCacheApiHeaders#ADAPTER", jsonName = "edgeCacheApiHeaders", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 1, tag = 2)
    @NotNull
    private final Map<String, EdgeCacheApiHeaders> edge_cache_api_headers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "enableMenuEdgeCache", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean enable_menu_edge_cache;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    public /* synthetic */ EdgeCacheApiConfiguration(String str, Map map, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? kotlin.collections.p0.c() : map, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static EdgeCacheApiConfiguration a(EdgeCacheApiConfiguration edgeCacheApiConfiguration, Map map, ByteString byteString) {
        String str = edgeCacheApiConfiguration.id;
        boolean z = edgeCacheApiConfiguration.enable_menu_edge_cache;
        edgeCacheApiConfiguration.getClass();
        return new EdgeCacheApiConfiguration(str, map, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EdgeCacheApiConfiguration)) {
            return false;
        }
        EdgeCacheApiConfiguration edgeCacheApiConfiguration = (EdgeCacheApiConfiguration) obj;
        return Intrinsics.e(unknownFields(), edgeCacheApiConfiguration.unknownFields()) && Intrinsics.e(this.id, edgeCacheApiConfiguration.id) && Intrinsics.e(this.edge_cache_api_headers, edgeCacheApiConfiguration.edge_cache_api_headers) && this.enable_menu_edge_cache == edgeCacheApiConfiguration.enable_menu_edge_cache;
    }

    @NotNull
    public final Map<String, EdgeCacheApiHeaders> getEdge_cache_api_headers() {
        return this.edge_cache_api_headers;
    }

    public final boolean getEnable_menu_edge_cache() {
        return this.enable_menu_edge_cache;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.enable_menu_edge_cache) + androidx.activity.a.d(this.edge_cache_api_headers, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        if (!this.edge_cache_api_headers.isEmpty()) {
            com.swiggy.assure.v1.x0.A("edge_cache_api_headers=", this.edge_cache_api_headers, arrayList);
        }
        com.appsflyer.internal.k.y("enable_menu_edge_cache=", arrayList, this.enable_menu_edge_cache);
        return CollectionsKt.b0(arrayList, ", ", "EdgeCacheApiConfiguration{", "}", null, 56);
    }

    public EdgeCacheApiConfiguration() {
        this(null, null, false, null, 15, null);
    }

    public EdgeCacheApiConfiguration(@NotNull String str, @NotNull Map<String, EdgeCacheApiHeaders> map, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.enable_menu_edge_cache = z;
        this.edge_cache_api_headers = Internal.immutableCopyOf("edge_cache_api_headers", map);
    }
}
