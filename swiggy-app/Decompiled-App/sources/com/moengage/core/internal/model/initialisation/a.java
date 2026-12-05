package com.moengage.core.internal.model.initialisation;

import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) InitialisationConfigSource.$cachedSerializer$delegate.getF87262a();
    }
}
