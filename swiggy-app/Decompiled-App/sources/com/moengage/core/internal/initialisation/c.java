package com.moengage.core.internal.initialisation;

import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    @NotNull
    public final KSerializer serializer() {
        return new androidx.navigation3.runtime.serialization.b(1);
    }
}
