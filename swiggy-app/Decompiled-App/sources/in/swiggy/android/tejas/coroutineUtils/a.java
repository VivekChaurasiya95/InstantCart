package in.swiggy.android.tejas.coroutineUtils;

import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    @NotNull
    private final z coroutineDispatcher;

    public a(int i2) {
        z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
        zVarR0.getClass();
        this.coroutineDispatcher = zVarR0;
    }

    public abstract n a(Object obj);

    public final kotlinx.coroutines.flow.g b(Object obj) {
        return i.n(new n(new n(a(obj), new ChatFlowUseCase$invoke$1(), 0), new ChatFlowUseCase$invoke$2(), 1), this.coroutineDispatcher);
    }

    public a() {
        this(0);
    }
}
