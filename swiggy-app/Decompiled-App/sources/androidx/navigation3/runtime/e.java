package androidx.navigation3.runtime;

import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    @NotNull
    public final <T> KSerializer serializer(@NotNull KSerializer kSerializer) {
        return new androidx.navigation3.runtime.serialization.a(kSerializer, 0);
    }
}
