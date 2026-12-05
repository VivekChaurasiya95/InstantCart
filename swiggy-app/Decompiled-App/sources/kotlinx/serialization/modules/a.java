package kotlinx.serialization.modules;

import java.util.List;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f88706a;

    public a(KSerializer kSerializer) {
        this.f88706a = kSerializer;
    }

    @Override // kotlinx.serialization.modules.c
    public final KSerializer a(List list) {
        list.getClass();
        return this.f88706a;
    }

    public final KSerializer b() {
        return this.f88706a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).f88706a.equals(this.f88706a);
    }

    public final int hashCode() {
        return this.f88706a.hashCode();
    }
}
