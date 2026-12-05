package com.moengage.core.model.data;

import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) UserAttributeLevel.$cachedSerializer$delegate.getF87262a();
    }
}
