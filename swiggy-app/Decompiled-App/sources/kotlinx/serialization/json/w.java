package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g(with = x.class)
public final class w extends d0 {

    @NotNull
    public static final w INSTANCE = new w();

    @Override // kotlinx.serialization.json.d0
    public final String a() {
        return "null";
    }

    @Override // kotlinx.serialization.json.d0
    public final boolean b() {
        return false;
    }

    @NotNull
    public final KSerializer serializer() {
        return x.f88704a;
    }
}
