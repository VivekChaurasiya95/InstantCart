package com.squareup.wire.internal;

import androidx.collection.d1;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import in.swiggy.android.network.interceptors.v;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006\u001a,\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0010\u0010\u0007\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006\"'\u0010\t\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\n*\u00020\u000b*\b\u0012\u0004\u0012\u0002H\n0\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"redactElements", "", "T", "list", "", "adapter", "Lcom/squareup/wire/ProtoAdapter;", "map", "", "identityOrNull", "E", "Lcom/squareup/wire/WireEnum;", "Ljava/lang/Class;", "getIdentityOrNull", "(Ljava/lang/Class;)Lcom/squareup/wire/WireEnum;", "wire-runtime"}, k = 5, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE, xs = "com/squareup/wire/internal/Internal")
final /* synthetic */ class Internal__InternalJvmKt {
    public static final <E extends WireEnum> E getIdentityOrNull(@NotNull Class<E> cls) throws IllegalAccessException {
        cls.getClass();
        E[] enumConstants = cls.getEnumConstants();
        if (enumConstants != null) {
            for (E e2 : enumConstants) {
                e2.getClass();
                if (e2.getF26884a() == 0) {
                    return e2;
                }
            }
        } else {
            d1 d1VarU = v.u(cls.getDeclaredClasses());
            while (d1VarU.hasNext()) {
                Field[] declaredFields = ((Class) d1VarU.next()).getDeclaredFields();
                declaredFields.getClass();
                Field field = (Field) x.y(declaredFields);
                if (field != null && Intrinsics.e(field.getName(), "INSTANCE")) {
                    Object obj = field.get(null);
                    E e3 = obj instanceof WireEnum ? (E) obj : null;
                    if (e3 != null && e3.getF26884a() == 0) {
                        return e3;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void redactElements(@NotNull Map<?, T> map, @NotNull ProtoAdapter<T> protoAdapter) {
        map.getClass();
        protoAdapter.getClass();
        for (Map.Entry entry : map.entrySet()) {
            entry.setValue(protoAdapter.redact(entry.getValue()));
        }
    }

    public static final <T> void redactElements(@NotNull List<T> list, @NotNull ProtoAdapter<T> protoAdapter) {
        list.getClass();
        protoAdapter.getClass();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            list.set(i2, protoAdapter.redact(list.get(i2)));
        }
    }
}
