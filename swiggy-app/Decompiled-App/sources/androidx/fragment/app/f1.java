package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10709a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f10711d;

    public f1(FragmentManager fragmentManager, String str, int i2, int i3) {
        this.f10711d = fragmentManager;
        this.f10709a = str;
        this.b = i2;
        this.f10710c = i3;
    }

    @Override // androidx.fragment.app.e1
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        FragmentManager fragmentManager = this.f10711d;
        Fragment fragment = fragmentManager.mPrimaryNav;
        if (fragment != null && this.b < 0 && this.f10709a == null && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return false;
        }
        return fragmentManager.popBackStackState(arrayList, arrayList2, this.f10709a, this.b, this.f10710c);
    }
}
