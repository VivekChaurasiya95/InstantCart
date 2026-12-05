package in.swiggy.android.tejas.feature.menu.usecase.impl;

import in.swiggy.android.tejas.feature.menu.search.PostableSearchRequest;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final in.swiggy.android.tejas.feature.menu.repository.interfaces.a menuListingRepository;

    public b(in.swiggy.android.tejas.feature.menu.repository.interfaces.a aVar) {
        aVar.getClass();
        this.menuListingRepository = aVar;
    }

    public final Object a(PostableSearchRequest postableSearchRequest, double d2, double d3, String str, d dVar) {
        return ((in.swiggy.android.tejas.feature.menu.repository.impl.a) this.menuListingRepository).d(postableSearchRequest, d2, d3, str, dVar);
    }
}
