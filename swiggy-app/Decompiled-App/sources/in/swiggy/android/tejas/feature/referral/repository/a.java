package in.swiggy.android.tejas.feature.referral.repository;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final e referralRepository;

    public a(f fVar) {
        super(0);
        this.referralRepository = fVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        in.swiggy.android.tejas.feature.referral.model.c cVar = (in.swiggy.android.tejas.feature.referral.model.c) obj;
        cVar.getClass();
        return ((f) this.referralRepository).b(cVar);
    }
}
