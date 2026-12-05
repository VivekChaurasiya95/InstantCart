package in.swiggy.android.commonapp.search.compose.result.filters;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.x;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements in.swiggy.localsearch.searchable.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.b f31528a;

    public g(in.swiggy.android.compose.search.result.filters.b bVar) {
        bVar.getClass();
        this.f31528a = bVar;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final String getItemId() {
        return this.f31528a.f36676a;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getNestedProperties() {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getProperties() {
        in.swiggy.localsearch.searchable.f fVar = new in.swiggy.localsearch.searchable.f(1.0f, 0.5f, 0.25f);
        return z.c(new in.swiggy.localsearch.text.b(this.f31528a.f36677c.f36667c, 1.0f, x.U(new in.swiggy.localsearch.searchable.g[]{new in.swiggy.localsearch.searchable.a(fVar), new in.swiggy.localsearch.searchable.c(fVar), new in.swiggy.localsearch.searchable.b(fVar)})));
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final float getWeight() {
        return 1.0f;
    }
}
