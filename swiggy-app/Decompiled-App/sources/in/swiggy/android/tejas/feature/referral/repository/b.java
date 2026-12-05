package in.swiggy.android.tejas.feature.referral.repository;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final e referralRepository;

    public b(f fVar) {
        super(0);
        this.referralRepository = fVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        in.swiggy.android.tejas.feature.referral.model.d dVar = (in.swiggy.android.tejas.feature.referral.model.d) obj;
        dVar.getClass();
        return ((f) this.referralRepository).a(dVar);
    }
}
