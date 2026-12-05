package in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase;

import in.swiggy.android.tejas.h;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final in.swiggy.android.tejas.feature.discovery.pageskeleton.d repository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(in.swiggy.android.tejas.feature.discovery.pageskeleton.d dVar, in.swiggy.android.commons.utils.a aVar) {
        super(0);
        aVar.getClass();
        this.repository = dVar;
        this.appBuildDetails = aVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.feature.discovery.pageskeleton.model.b bVar = (in.swiggy.android.tejas.feature.discovery.pageskeleton.model.b) obj;
        bVar.getClass();
        c.INSTANCE.getClass();
        c.a();
        e.INSTANCE.getClass();
        e.a();
        int i2 = a.$EnumSwitchMapping$0[((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).a().ordinal()];
        return (i2 == 1 || i2 == 2 || i2 == 3) ? new j(new h(6, (Integer) null, new in.swiggy.android.tejas.feature.discovery.pageskeleton.model.a(null, null, null, null)), 1) : this.repository.a(bVar);
    }
}
