package in.swiggy.android.tejas.print.usecase;

import in.swiggy.android.tejas.print.data.j;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final in.swiggy.android.tejas.print.repository.a preSignedUploadURLRepository;

    public a(in.swiggy.android.tejas.print.repository.b bVar) {
        super(0);
        this.preSignedUploadURLRepository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        return ((in.swiggy.android.tejas.print.repository.b) this.preSignedUploadURLRepository).b(jVar);
    }
}
