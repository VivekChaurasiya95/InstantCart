package in.swiggy.android.menupage.databinding;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56219a;
    public in.swiggy.android.menupage.viewmodel.z b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f56219a) {
            case 0:
                in.swiggy.android.menupage.viewmodel.z zVar = this.b;
                zVar.f56956d.invoke(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "search_feature_position", zVar.w.b ? "menu landing search bar" : "menu header"), "search_state", "scrolled"));
                break;
            default:
                in.swiggy.android.menupage.viewmodel.z zVar2 = this.b;
                zVar2.f56957e.invoke(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "search_feature_position", zVar2.w.b ? "menu landing search bar" : "menu header"), "search_state", "scrolled"));
                break;
        }
        return null;
    }
}
