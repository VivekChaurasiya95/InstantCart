package in.swiggy.klytics.model.output;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f84646a;
    public final m b;

    public /* synthetic */ j(int i2, c cVar, m mVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, h.f84645a.getDescriptor());
            throw null;
        }
        this.f84646a = cVar;
        this.b = mVar;
    }

    public j(c cVar, m mVar) {
        this.f84646a = cVar;
        this.b = mVar;
    }
}
