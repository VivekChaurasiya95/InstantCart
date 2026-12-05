package in.swiggy.android.categoryTab;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31074a;
    public final /* synthetic */ TopNavigationTabBarV2 b;

    public /* synthetic */ f(TopNavigationTabBarV2 topNavigationTabBarV2, int i2) {
        this.f31074a = i2;
        this.b = topNavigationTabBarV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f31074a;
        TopNavigationTabBarV2 topNavigationTabBarV2 = this.b;
        switch (i2) {
            case 0:
                int i3 = TopNavigationTabBarV2.B;
                topNavigationTabBarV2.scrollTo(0, 0);
                break;
            case 1:
                in.swiggy.android.commonsui.bindingadapters.h hVar = topNavigationTabBarV2.r;
                if (hVar != null) {
                    int size = topNavigationTabBarV2.f31051d.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        hVar.b(i4);
                    }
                    break;
                }
                break;
            default:
                int i5 = TopNavigationTabBarV2.B;
                topNavigationTabBarV2.scrollTo(0, 0);
                break;
        }
    }
}
