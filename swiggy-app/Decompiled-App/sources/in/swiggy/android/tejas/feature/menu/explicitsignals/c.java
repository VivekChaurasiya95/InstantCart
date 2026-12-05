package in.swiggy.android.tejas.feature.menu.explicitsignals;

import in.swiggy.android.tejas.feature.user.e;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final IDislikeApi dislikeApi;

    @NotNull
    private final in.swiggy.android.tejas.feature.menu.explicitsignals.transformers.a swiggyBaseResponseTransformer;

    public c(IDislikeApi iDislikeApi, in.swiggy.android.tejas.feature.menu.explicitsignals.transformers.a aVar) {
        this.dislikeApi = iDislikeApi;
        this.swiggyBaseResponseTransformer = aVar;
    }

    public final n a(d dVar) {
        dVar.getClass();
        return r.d(r.INSTANCE, this.dislikeApi.markDislike(dVar), null, this.swiggyBaseResponseTransformer, null, new e(), null, 86);
    }
}
