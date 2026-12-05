package in.swiggy.android.tejas.feature.crosspollination.usecase;

import in.swiggy.android.tejas.coroutineUtils.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends f {

    @NotNull
    private final in.swiggy.android.tejas.feature.crosspollination.repository.a repository;

    public c(in.swiggy.android.tejas.feature.crosspollination.repository.b bVar) {
        super(0);
        this.repository = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.f
    public final b a(in.swiggy.android.tejas.feature.crosspollination.model.a aVar) {
        in.swiggy.android.tejas.feature.crosspollination.repository.a aVar2 = this.repository;
        String strB = aVar.b();
        String engagementId = aVar.a().getEngagementId();
        engagementId.getClass();
        String engagementEntityType = aVar.a().getEngagementEntityType();
        engagementEntityType.getClass();
        return new b(((in.swiggy.android.tejas.feature.crosspollination.repository.b) aVar2).b(strB, engagementId, engagementEntityType, aVar.c().getStatus()));
    }
}
