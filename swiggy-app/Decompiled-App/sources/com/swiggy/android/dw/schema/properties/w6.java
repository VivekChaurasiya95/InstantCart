package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w6 extends y6 {

    @NotNull
    public static final w6 INSTANCE = new w6();
    public static final /* synthetic */ Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(22));

    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) b.getF87262a();
    }
}
