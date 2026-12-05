package in.swiggy.android.nux.onboarding.viewmodel;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.searchcommons.s;
import in.swiggy.android.searchsuggestion.g0;
import in.swiggy.android.tejas.commons.error.q;
import kotlin.collections.z;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends kotlin.coroutines.a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60971a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(g0 g0Var) {
        a0 a0Var = a0.f87708a;
        this.b = g0Var;
        super(a0Var);
    }

    @Override // kotlinx.coroutines.b0
    public final void I(Throwable th, CoroutineContext coroutineContext) {
        String name;
        int i2 = this.f60971a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj;
                if (fVar.getClass().isAnonymousClass()) {
                    name = fVar.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = fVar.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, th);
                break;
            case 1:
                g0 g0Var = (g0) obj;
                g0Var.U = false;
                w.i("SearchSuggestionsViewModel", "", th);
                in.swiggy.android.viewmodelfactoryutils.d dVarR4 = g0Var.r4(new q("", null, null, null, null, 30), -1);
                if (dVarR4 != null) {
                    s.Z3((g0) obj, z.c(dVarR4), 0, 0, null, 62);
                }
                break;
            default:
                in.swiggy.koordinates.compass.impl.b bVar = (in.swiggy.koordinates.compass.impl.b) obj;
                if (bVar.b instanceof in.swiggy.koordinates.compass.core.dataModels.c) {
                    bVar.b = new in.swiggy.koordinates.compass.core.dataModels.c(new Exception(th));
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(f fVar) {
        a0 a0Var = a0.f87708a;
        this.b = fVar;
        super(a0Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(in.swiggy.koordinates.compass.impl.b bVar) {
        a0 a0Var = a0.f87708a;
        this.b = bVar;
        super(a0Var);
    }
}
