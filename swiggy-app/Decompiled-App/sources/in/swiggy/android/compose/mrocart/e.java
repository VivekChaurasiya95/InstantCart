package in.swiggy.android.compose.mrocart;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements in.swiggy.android.commonsui.ui.fragment.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f33777a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33779d;

    public e(x xVar, String str, String str2, String str3) {
        this.f33777a = xVar;
        this.b = str;
        this.f33778c = str2;
        this.f33779d = str3;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public final void c() {
        x xVar = this.f33777a;
        xVar.j(this.b, this.f33778c, null, true);
        if (xVar.q) {
            return;
        }
        if (!xVar.n || ((t) xVar.f33827l.getValue()).f33807c == null) {
            kotlinx.coroutines.n.w(xVar.f33825j, null, null, new MroCartViewModel$clearAllMroCarts$1(xVar, null), 3);
        } else {
            xVar.s(new MroCartViewModel$confirmMroClearAll$1(0, xVar, x.class, "clearAllMroCarts", "clearAllMroCarts()V", 0));
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public final void e() {
        this.f33777a.j(this.f33779d, this.f33778c, null, true);
    }
}
