package in.swiggy.android.tejas.deliveryInstructions.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends e {

    @NotNull
    private final in.swiggy.android.tejas.deliveryInstructions.repository.a diUpdateRepo;

    public a(in.swiggy.android.tejas.deliveryInstructions.repository.a aVar) {
        super(0);
        this.diUpdateRepo = aVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.deliveryInstructions.e eVar = (in.swiggy.android.tejas.deliveryInstructions.e) obj;
        eVar.getClass();
        return this.diUpdateRepo.a(eVar);
    }
}
