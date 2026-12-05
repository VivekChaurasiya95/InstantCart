package com.swiggy.lynx.model.response;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Lazy f26940a = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) EmptyLynxResponsePayload$$cachedSerializer$delegate$1.b);

    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) f26940a.getF87262a();
    }
}
