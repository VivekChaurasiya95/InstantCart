package in.swiggy.android.tejas.ozone.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    @NotNull
    private final in.swiggy.android.tejas.ozone.repository.a ozoneApiRepository;

    public a(in.swiggy.android.tejas.ozone.repository.b bVar) {
        super(0);
        this.ozoneApiRepository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.ozone.b bVar = (in.swiggy.android.tejas.ozone.b) obj;
        bVar.getClass();
        return ((in.swiggy.android.tejas.ozone.repository.b) this.ozoneApiRepository).b(bVar);
    }
}
