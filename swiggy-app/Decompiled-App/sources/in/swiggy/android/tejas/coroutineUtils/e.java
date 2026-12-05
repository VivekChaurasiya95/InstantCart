package in.swiggy.android.tejas.coroutineUtils;

import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    @NotNull
    private final z coroutineDispatcher;

    public /* synthetic */ e(int i2) {
        this(in.swiggy.android.commons.utils.f.b().R0());
    }

    public abstract kotlinx.coroutines.flow.g a(Object obj);

    public final kotlinx.coroutines.flow.g b(Object obj) {
        return i.n(new n(a(obj), new FlowUseCase$invoke$1(3, null), 1), this.coroutineDispatcher);
    }

    public e() {
        this(0);
    }

    public e(z zVar) {
        zVar.getClass();
        this.coroutineDispatcher = zVar;
    }
}
