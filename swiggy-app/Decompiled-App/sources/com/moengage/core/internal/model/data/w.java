package com.moengage.core.internal.model.data;

import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class w {
    @NotNull
    public final KSerializer serializer() {
        return (KSerializer) DeviceAttributeType.$cachedSerializer$delegate.getF87262a();
    }
}
