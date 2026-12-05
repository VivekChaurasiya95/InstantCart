package com.moengage.core.config;

import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static c a() {
        return new c(-1, -1, "MMM dd, hh:mm a", true);
    }

    @NotNull
    public final KSerializer serializer() {
        return a.f23921a;
    }
}
