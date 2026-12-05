package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b8 extends c8 {

    @NotNull
    public static final b8 INSTANCE = new b8();
    public static final /* synthetic */ Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a8(0));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof b8);
    }

    public final int hashCode() {
        return -532408667;
    }

    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) b.getF87262a();
    }

    public final String toString() {
        return "WrapContent";
    }
}
