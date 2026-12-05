package in.swiggy.android.tejas.print.usecase;

import in.swiggy.android.tejas.print.data.a0;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final in.swiggy.android.tejas.print.repository.a printRepository;

    public b(in.swiggy.android.tejas.print.repository.b bVar) {
        super(0);
        this.printRepository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        a0 a0Var = (a0) obj;
        a0Var.getClass();
        return ((in.swiggy.android.tejas.print.repository.b) this.printRepository).c(a0Var);
    }
}
