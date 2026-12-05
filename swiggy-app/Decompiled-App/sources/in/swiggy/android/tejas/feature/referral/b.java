package in.swiggy.android.tejas.feature.referral;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.feature.referral.repository.g;
import in.swiggy.android.tejas.feature.referral.repository.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends e {

    @NotNull
    private final g renewRepository;

    public b(h hVar) {
        super(0);
        this.renewRepository = hVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        String str = (String) obj;
        str.getClass();
        return ((h) this.renewRepository).a(str);
    }
}
