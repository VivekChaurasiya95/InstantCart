package in.swiggy.android.tejas.feature.referee;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.feature.referee.repository.c;
import in.swiggy.android.tejas.feature.referee.repository.d;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    @NotNull
    private final d giftRevealRepository;

    public b(c cVar) {
        super(0);
        this.giftRevealRepository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.feature.referee.models.a aVar = (in.swiggy.android.tejas.feature.referee.models.a) obj;
        aVar.getClass();
        return ((c) this.giftRevealRepository).a(aVar);
    }
}
