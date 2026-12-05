package in.swiggy.android.compose.mrocart;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f33780a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mrocrouton.a f33782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f33783e;

    public f(x xVar, String str, String str2, in.swiggy.android.mrocrouton.a aVar, String str3) {
        this.f33780a = xVar;
        this.b = str;
        this.f33781c = str2;
        this.f33782d = aVar;
        this.f33783e = str3;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public final void c() {
        in.swiggy.android.mrocrouton.a aVar = this.f33782d;
        String str = aVar.f57477a;
        x xVar = this.f33780a;
        xVar.j(this.b, this.f33781c, str, false);
        String str2 = aVar.f57477a;
        str2.getClass();
        in.swiggy.android.commons.utils.w.e(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "MRO delete confirmed for restaurantId=".concat(str2));
        kotlinx.coroutines.n.w(xVar.f33825j, null, null, new MroCartViewModel$confirmDeleteMroCart$1(xVar, str2, null), 3);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public final void e() {
        this.f33780a.j(this.f33783e, this.f33781c, this.f33782d.f57477a, false);
    }
}
