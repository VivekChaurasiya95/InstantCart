package in.swiggy.android.tejas.feature.referral;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.feature.referral.repository.c;
import in.swiggy.android.tejas.feature.referral.repository.d;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends e {

    @NotNull
    private final d referralCheckRepo;

    public a(c cVar) {
        super(0);
        this.referralCheckRepo = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        obj.getClass();
        return ((c) this.referralCheckRepo).a();
    }
}
