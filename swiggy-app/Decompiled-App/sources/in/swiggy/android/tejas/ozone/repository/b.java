package in.swiggy.android.tejas.ozone.repository;

import in.swiggy.android.tejas.ozone.api.IOzoneApi;
import in.swiggy.android.tejas.ozone.c;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    @NotNull
    private final IOzoneApi ozoneApi;

    public b(IOzoneApi iOzoneApi) {
        this.ozoneApi = iOzoneApi;
    }

    public final n b(in.swiggy.android.tejas.ozone.b bVar) {
        bVar.getClass();
        return r.f(r.INSTANCE, new f0(new OzoneApiRepositoryImpl$refreshAccessToken$1(this, bVar, null)));
    }

    public final n c(c cVar) {
        cVar.getClass();
        return r.f(r.INSTANCE, new f0(new OzoneApiRepositoryImpl$signInWithTid$1(this, cVar, null)));
    }
}
