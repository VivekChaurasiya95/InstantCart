package in.swiggy.android.tejas.feature.referee;

import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends e {

    @NotNull
    private final in.swiggy.android.tejas.feature.referee.repository.b giftIntrigueRepository;

    public a(in.swiggy.android.tejas.feature.referee.repository.a aVar) {
        super(0);
        this.giftIntrigueRepository = aVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.feature.referee.models.a aVar = (in.swiggy.android.tejas.feature.referee.models.a) obj;
        aVar.getClass();
        return ((in.swiggy.android.tejas.feature.referee.repository.a) this.giftIntrigueRepository).a(aVar);
    }
}
