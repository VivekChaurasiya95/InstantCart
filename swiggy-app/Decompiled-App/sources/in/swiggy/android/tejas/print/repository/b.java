package in.swiggy.android.tejas.print.repository;

import in.swiggy.android.tejas.print.api.IPrintApi;
import in.swiggy.android.tejas.print.api.IS3UploadApi;
import in.swiggy.android.tejas.print.data.a0;
import in.swiggy.android.tejas.print.data.g0;
import in.swiggy.android.tejas.print.data.j;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements a {

    @NotNull
    private final IPrintApi printApi;

    @NotNull
    private final IS3UploadApi s3UploadApi;

    public b(IPrintApi iPrintApi, IS3UploadApi iS3UploadApi) {
        this.printApi = iPrintApi;
        this.s3UploadApi = iS3UploadApi;
    }

    public final n b(j jVar) {
        jVar.getClass();
        return r.d(r.INSTANCE, this.printApi.generatePreSignedURL(jVar), null, null, null, null, null, 126);
    }

    public final f0 c(a0 a0Var) {
        a0Var.getClass();
        return new f0(new PrintRepositoryImpl$uploadMedia$1(this, a0Var, null));
    }

    public final g d(g0 g0Var) {
        g0Var.getClass();
        try {
            return r.d(r.INSTANCE, this.printApi.validateDocument(g0Var), null, null, null, null, null, 126);
        } catch (Exception e2) {
            return new f0(new PrintRepositoryImpl$validateDocument$1(e2, null));
        }
    }
}
