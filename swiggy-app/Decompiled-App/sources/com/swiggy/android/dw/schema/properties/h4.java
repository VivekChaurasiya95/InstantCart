package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h4 extends i4 {

    @NotNull
    public static final h4 INSTANCE = new h4();
    public static final /* synthetic */ Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(7));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof h4);
    }

    public final int hashCode() {
        return -1728977874;
    }

    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) b.getF87262a();
    }

    public final String toString() {
        return "Reverse";
    }
}
