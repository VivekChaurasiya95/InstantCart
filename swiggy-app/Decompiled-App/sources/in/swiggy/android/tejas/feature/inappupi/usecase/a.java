package in.swiggy.android.tejas.feature.inappupi.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    @NotNull
    private final in.swiggy.android.tejas.feature.inappupi.repository.a inAppUPIApiRepository;

    public a(in.swiggy.android.tejas.feature.inappupi.repository.b bVar) {
        super(0);
        this.inAppUPIApiRepository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        String str = (String) obj;
        str.getClass();
        return ((in.swiggy.android.tejas.feature.inappupi.repository.b) this.inAppUPIApiRepository).b(str);
    }
}
