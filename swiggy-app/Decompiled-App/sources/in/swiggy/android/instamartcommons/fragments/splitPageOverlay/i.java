package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import in.swiggy.android.feature.search.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55113a;
    public final /* synthetic */ j b;

    public /* synthetic */ i(j jVar, int i2) {
        this.f55113a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f55113a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                return jVar.f55116f;
            case 1:
                return jVar.f55116f;
            case 2:
                dagger.a aVar = jVar.f55120j;
                if (aVar != null) {
                    return ((j0) aVar.get()).b();
                }
                Intrinsics.l("searchViewProvider");
                throw null;
            default:
                return new in.swiggy.android.mxn.grid.helpers.f(jVar.f55123m, null, null, null, 30);
        }
    }
}
