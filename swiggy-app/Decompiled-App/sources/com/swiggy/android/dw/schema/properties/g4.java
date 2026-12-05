package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g4 extends i4 {

    @NotNull
    public static final g4 INSTANCE = new g4();
    public static final /* synthetic */ Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(6));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof g4);
    }

    public final int hashCode() {
        return 136216940;
    }

    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) b.getF87262a();
    }

    public final String toString() {
        return "None";
    }
}
