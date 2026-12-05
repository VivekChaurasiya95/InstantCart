package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/presentation/food/v2/ConfigurationGroup;", "Lcom/squareup/wire/Message;", "", "", "id", "", "Lcom/swiggy/presentation/food/v2/ConfigurationGroupInfo;", "generic", "Lcom/swiggy/presentation/food/v2/EdgeCacheApiConfiguration;", "edge_cache_api_configuration", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/presentation/food/v2/EdgeCacheApiConfiguration;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/EdgeCacheApiConfiguration;", "getEdge_cache_api_configuration", "()Lcom/swiggy/presentation/food/v2/EdgeCacheApiConfiguration;", "Ljava/util/List;", "getGeneric", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ConfigurationGroup extends Message {

    @NotNull
    public static final ProtoAdapter<ConfigurationGroup> ADAPTER = new k1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ConfigurationGroup.class), "type.googleapis.com/swiggy.presentation.food.v2.ConfigurationGroup", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/configuration_group.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.EdgeCacheApiConfiguration#ADAPTER", jsonName = "edgeCacheApiConfiguration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final EdgeCacheApiConfiguration edge_cache_api_configuration;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ConfigurationGroupInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<ConfigurationGroupInfo> generic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    public ConfigurationGroup(String str, List list, EdgeCacheApiConfiguration edgeCacheApiConfiguration, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : edgeCacheApiConfiguration, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ConfigurationGroup a(ConfigurationGroup configurationGroup, List list, EdgeCacheApiConfiguration edgeCacheApiConfiguration, ByteString byteString) {
        String str = configurationGroup.id;
        configurationGroup.getClass();
        return new ConfigurationGroup(str, list, edgeCacheApiConfiguration, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConfigurationGroup)) {
            return false;
        }
        ConfigurationGroup configurationGroup = (ConfigurationGroup) obj;
        return Intrinsics.e(unknownFields(), configurationGroup.unknownFields()) && Intrinsics.e(this.id, configurationGroup.id) && Intrinsics.e(this.generic, configurationGroup.generic) && Intrinsics.e(this.edge_cache_api_configuration, configurationGroup.edge_cache_api_configuration);
    }

    public final EdgeCacheApiConfiguration getEdge_cache_api_configuration() {
        return this.edge_cache_api_configuration;
    }

    @NotNull
    public final List<ConfigurationGroupInfo> getGeneric() {
        return this.generic;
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
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.generic);
        EdgeCacheApiConfiguration edgeCacheApiConfiguration = this.edge_cache_api_configuration;
        int iHashCode = iD + (edgeCacheApiConfiguration != null ? edgeCacheApiConfiguration.hashCode() : 0);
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
        if (!this.generic.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("generic=", arrayList, this.generic);
        }
        EdgeCacheApiConfiguration edgeCacheApiConfiguration = this.edge_cache_api_configuration;
        if (edgeCacheApiConfiguration != null) {
            arrayList.add("edge_cache_api_configuration=" + edgeCacheApiConfiguration);
        }
        return CollectionsKt.b0(arrayList, ", ", "ConfigurationGroup{", "}", null, 56);
    }

    public ConfigurationGroup() {
        this(null, null, null, null, 15, null);
    }

    public ConfigurationGroup(@NotNull String str, @NotNull List<ConfigurationGroupInfo> list, EdgeCacheApiConfiguration edgeCacheApiConfiguration, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.edge_cache_api_configuration = edgeCacheApiConfiguration;
        this.generic = Internal.immutableCopyOf("generic", list);
    }
}
