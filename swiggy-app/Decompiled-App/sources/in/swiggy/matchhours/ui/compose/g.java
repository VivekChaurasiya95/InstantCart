package in.swiggy.matchhours.ui.compose;

import androidx.compose.runtime.h1;
import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.listingkit.handlers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f85288a;

    public g(h1 h1Var) {
        this.f85288a = h1Var;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void T(StaggeredRefreshInfo staggeredRefreshInfo, String str) {
        staggeredRefreshInfo.getClass();
        str.getClass();
        ((Function2) this.f85288a.getValue()).invoke(staggeredRefreshInfo, str);
    }
}
