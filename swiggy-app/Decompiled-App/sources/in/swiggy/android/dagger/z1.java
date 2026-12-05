package in.swiggy.android.dagger;

import in.swiggy.android.dogallery.ui.DineoutGalleryFragment;
import in.swiggy.android.dogallery.ui.gallery.tab.DineoutGalleryTabFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class z1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40672a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f40673c;

    public /* synthetic */ z1(w1 w1Var, f0 f0Var, int i2) {
        this.f40672a = i2;
        this.b = w1Var;
        this.f40673c = f0Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40672a;
        f0 f0Var = this.f40673c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                DineoutGalleryFragment dineoutGalleryFragment = (DineoutGalleryFragment) obj;
                dineoutGalleryFragment.getClass();
                return new l1(w1Var, f0Var, dineoutGalleryFragment);
            default:
                ((DineoutGalleryTabFragment) obj).getClass();
                return new c1(w1Var, f0Var);
        }
    }
}
