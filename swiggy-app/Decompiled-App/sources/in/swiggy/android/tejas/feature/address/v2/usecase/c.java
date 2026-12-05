package in.swiggy.android.tejas.feature.address.v2.usecase;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final in.swiggy.android.tejas.feature.address.v2.repository.b repository;

    public c(in.swiggy.android.tejas.feature.address.v2.repository.c cVar) {
        super(0);
        this.repository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        String str = (String) obj;
        str.getClass();
        return this.repository.getAddressById(str);
    }
}
