package com.squareup.wire;

import com.facebook.appevents.h;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.internal.EnumJsonFormatter;
import com.squareup.wire.internal.ReflectionKt;
import com.squareup.wire.internal.RuntimeMessageAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00002\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\fJ\u0012\u0010\n\u001a\u00020\u00002\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0005J,\u0010\u000e\u001a\n\u0012\u0004\u0012\u0002H\u0010\u0018\u00010\u000f\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0014H\u0016R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/squareup/wire/WireTypeAdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "typeUrlToAdapter", "", "", "Lcom/squareup/wire/ProtoAdapter;", "writeIdentityValues", "", "<init>", "(Ljava/util/Map;Z)V", "plus", "adapters", "", "adapter", CLConstants.CRED_SUB_TYPE_MANDATE_CREATE, "Lcom/google/gson/TypeAdapter;", "T", "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "wire-gson-support"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WireTypeAdapterFactory implements TypeAdapterFactory {

    @NotNull
    private final Map<String, ProtoAdapter<?>> typeUrlToAdapter;
    private final boolean writeIdentityValues;

    public /* synthetic */ WireTypeAdapterFactory(Map map, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? p0.c() : map, (i2 & 2) != 0 ? false : z);
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(@NotNull Gson gson, @NotNull TypeToken<T> type) {
        gson.getClass();
        type.getClass();
        Class<? super T> rawType = type.getRawType();
        if (Intrinsics.e(rawType, AnyMessage.class)) {
            return new AnyMessageTypeAdapter(gson, this.typeUrlToAdapter);
        }
        if (Message.class.isAssignableFrom(rawType)) {
            rawType.getClass();
            RuntimeMessageAdapter runtimeMessageAdapterCreateRuntimeMessageAdapter = ReflectionKt.createRuntimeMessageAdapter(rawType, this.writeIdentityValues, rawType.getClassLoader());
            TypeAdapter<T> typeAdapter = (TypeAdapter<T>) new MessageTypeAdapter(runtimeMessageAdapterCreateRuntimeMessageAdapter, GsonJsonIntegration.INSTANCE.jsonAdapters(runtimeMessageAdapterCreateRuntimeMessageAdapter, gson)).nullSafe();
            typeAdapter.getClass();
            return typeAdapter;
        }
        if (!WireEnum.class.isAssignableFrom(rawType)) {
            return null;
        }
        RuntimeEnumAdapter.Companion companion = RuntimeEnumAdapter.INSTANCE;
        rawType.getClass();
        TypeAdapter<T> typeAdapter2 = (TypeAdapter<T>) new EnumTypeAdapter(new EnumJsonFormatter(companion.create(rawType))).nullSafe();
        typeAdapter2.getClass();
        return typeAdapter2;
    }

    @NotNull
    public final WireTypeAdapterFactory plus(@NotNull List<? extends ProtoAdapter<?>> adapters) {
        adapters.getClass();
        LinkedHashMap linkedHashMapS = p0.s(this.typeUrlToAdapter);
        for (ProtoAdapter<?> protoAdapter : adapters) {
            String typeUrl = protoAdapter.getTypeUrl();
            if (typeUrl == null) {
                h.h(protoAdapter.getType(), "recompile ", " to use it with WireTypeAdapterFactory");
                return null;
            }
            linkedHashMapS.put(typeUrl, protoAdapter);
        }
        return new WireTypeAdapterFactory(linkedHashMapS, this.writeIdentityValues);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WireTypeAdapterFactory(@NotNull Map<String, ? extends ProtoAdapter<?>> map) {
        this(map, false, 2, null);
        map.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WireTypeAdapterFactory(@NotNull Map<String, ? extends ProtoAdapter<?>> map, boolean z) {
        map.getClass();
        this.typeUrlToAdapter = map;
        this.writeIdentityValues = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WireTypeAdapterFactory() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final WireTypeAdapterFactory plus(@NotNull ProtoAdapter<?> adapter) {
        adapter.getClass();
        return plus(z.c(adapter));
    }
}
