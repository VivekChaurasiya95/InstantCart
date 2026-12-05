package in.swiggy.android.tejas.print.usecase;

import in.swiggy.android.tejas.print.data.g0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    public static final c Companion = new c(0);
    private static final long POLLING_DURATION_MS = 30000;
    private static final long POLLING_INTERVAL_MS = 2000;

    @NotNull
    private static final String TAG = "ValidateDocumentUseCase";

    @NotNull
    private final in.swiggy.android.tejas.print.repository.a printRepository;

    public e(in.swiggy.android.tejas.print.repository.b bVar) {
        super(0);
        this.printRepository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        g0 g0Var = (g0) obj;
        g0Var.getClass();
        return new f0(new ValidateDocumentUseCase$execute$1(g0Var, this, null));
    }
}
