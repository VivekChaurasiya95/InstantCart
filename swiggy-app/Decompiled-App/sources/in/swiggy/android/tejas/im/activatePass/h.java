package in.swiggy.android.tejas.im.activatePass;

import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements e {

    @NotNull
    private final IPassApi passApi;

    public h(IPassApi iPassApi) {
        this.passApi = iPassApi;
    }

    public final n b(b bVar, String str) {
        return r.d(r.INSTANCE, new f0(new PassRepositoryImpl$activatePass$1(this, bVar, str, null)), null, null, null, null, null, 126);
    }
}
