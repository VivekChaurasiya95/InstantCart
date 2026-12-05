package in.swiggy.android.tejas.coroutineUtils;

import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    @NotNull
    private final z coroutineDispatcher;

    public f(int i2) {
        z zVarR0 = in.swiggy.android.commons.utils.f.b().R0();
        zVarR0.getClass();
        this.coroutineDispatcher = zVarR0;
    }

    public abstract in.swiggy.android.tejas.feature.crosspollination.usecase.b a(in.swiggy.android.tejas.feature.crosspollination.model.a aVar);

    public final n b(in.swiggy.android.tejas.feature.crosspollination.model.a aVar, long j2) {
        return new n(i.s(i.n(a(aVar), this.coroutineDispatcher), j2), new RetryableFlowUseCase$invoke$1(3, null), 1);
    }

    public f() {
        this(0);
    }
}
