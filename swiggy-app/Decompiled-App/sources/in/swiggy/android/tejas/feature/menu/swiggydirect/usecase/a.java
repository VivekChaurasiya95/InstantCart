package in.swiggy.android.tejas.feature.menu.swiggydirect.usecase;

import in.swiggy.android.commons.utils.f;
import in.swiggy.android.tejas.feature.menu.swiggydirect.repository.b;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.g0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final b0 _sharedFlow;
    private String brandId;

    @NotNull
    private final in.swiggy.android.tejas.feature.menu.swiggydirect.repository.a repository;

    @NotNull
    private final g0 sharedFlow;

    public a(b bVar) {
        this.repository = bVar;
        j0 j0VarB = k.b(1, 0, null, 6);
        this._sharedFlow = j0VarB;
        this.sharedFlow = j0VarB;
    }

    public final Unit b(d dVar) {
        this.brandId = null;
        this._sharedFlow.e();
        n.r(dVar.getContext()).e(null);
        return Unit.f87273a;
    }

    public final String c() {
        return this.brandId;
    }

    public final g0 d() {
        return this.sharedFlow;
    }

    public final g e(in.swiggy.android.tejas.feature.menu.swiggydirect.model.a aVar) {
        this.brandId = aVar.getBrandId();
        return i.n(new kotlinx.coroutines.flow.n(new q(((b) this.repository).a(aVar.getBrandId(), aVar.getSessionRef()), new FetchRestaurantIDUseCase$invoke$1(this, null), 3), new FetchRestaurantIDUseCase$invoke$2(this, null), 1), f.b().R0());
    }

    public final void f() {
        this.brandId = null;
    }
}
