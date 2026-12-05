package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10833a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f10834c;

    public /* synthetic */ z0(FragmentManager fragmentManager, String str, int i2) {
        this.f10833a = i2;
        this.f10834c = fragmentManager;
        this.b = str;
    }

    @Override // androidx.fragment.app.e1
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        int i2 = this.f10833a;
        String str = this.b;
        FragmentManager fragmentManager = this.f10834c;
        switch (i2) {
            case 0:
                return fragmentManager.clearBackStackState(arrayList, arrayList2, str);
            case 1:
                return fragmentManager.restoreBackStackState(arrayList, arrayList2, str);
            default:
                return fragmentManager.saveBackStackState(arrayList, arrayList2, str);
        }
    }
}
