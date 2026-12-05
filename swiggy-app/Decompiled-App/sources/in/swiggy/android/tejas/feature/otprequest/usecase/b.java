package in.swiggy.android.tejas.feature.otprequest.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends e {

    @NotNull
    private final in.swiggy.android.tejas.feature.otprequest.repository.a requestOtpRepository;

    public b(in.swiggy.android.tejas.feature.otprequest.repository.b bVar) {
        super(0);
        this.requestOtpRepository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.feature.otprequest.models.a aVar = (in.swiggy.android.tejas.feature.otprequest.models.a) obj;
        aVar.getClass();
        return ((in.swiggy.android.tejas.feature.otprequest.repository.b) this.requestOtpRepository).b(aVar);
    }
}
