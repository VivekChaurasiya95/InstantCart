package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class z7 extends c8 {

    @NotNull
    public static final z7 INSTANCE = new z7();
    public static final /* synthetic */ Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(29));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof z7);
    }

    public final int hashCode() {
        return 12699813;
    }

    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) b.getF87262a();
    }

    public final String toString() {
        return "MatchParent";
    }
}
