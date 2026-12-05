package in.swiggy.android.tejas.rating.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.rating.repository.b;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends e {

    @NotNull
    private final in.swiggy.android.tejas.rating.repository.a ratingApiRepository;

    public a(b bVar) {
        super(0);
        this.ratingApiRepository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.rating.g gVar = (in.swiggy.android.tejas.rating.g) obj;
        gVar.getClass();
        return ((b) this.ratingApiRepository).a(gVar);
    }
}
