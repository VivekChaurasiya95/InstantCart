package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f4 extends i4 {

    @NotNull
    public static final f4 INSTANCE = new f4();
    public static final /* synthetic */ Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(5));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof f4);
    }

    public final int hashCode() {
        return 136157400;
    }

    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) b.getF87262a();
    }

    public final String toString() {
        return "Loop";
    }
}
