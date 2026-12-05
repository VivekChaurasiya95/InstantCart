package in.swiggy.android.mxn.instamart.grid.viewModel.marker;

import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59830a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f59830a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f59830a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                return bVar.n;
            default:
                in.swiggy.android.commons.utils.contextservice.c cVar = bVar.f59838k;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                int iC = (int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()) * 0.335d);
                k kVar = bVar.f59831d;
                if (kVar != null) {
                    return Integer.valueOf(iC - kVar.n(g.dimen_92dp));
                }
                Intrinsics.l("resourcesService");
                throw null;
        }
    }
}
