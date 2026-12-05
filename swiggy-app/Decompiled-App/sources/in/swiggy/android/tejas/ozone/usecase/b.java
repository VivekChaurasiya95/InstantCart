package in.swiggy.android.tejas.ozone.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.ozone.c;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    @NotNull
    private final in.swiggy.android.tejas.ozone.repository.a ozoneApiRepository;

    public b(in.swiggy.android.tejas.ozone.repository.b bVar) {
        super(0);
        this.ozoneApiRepository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        return ((in.swiggy.android.tejas.ozone.repository.b) this.ozoneApiRepository).c(cVar);
    }
}
