package in.swiggy.android.feature.collection;

import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48152a;
    public final /* synthetic */ CollectionFragment b;

    public /* synthetic */ s(CollectionFragment collectionFragment, int i2) {
        this.f48152a = i2;
        this.b = collectionFragment;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        ObservableBoolean observableBoolean;
        int i3 = this.f48152a;
        CollectionFragment collectionFragment = this.b;
        switch (i3) {
            case 0:
                CollectionFragment.A1(collectionFragment);
                break;
            default:
                in.swiggy.android.feature.landing.viewmodel.k0 k0Var = ((k0) collectionFragment.u1()).N3;
                if (k0Var == null || (observableBoolean = k0Var.k2) == null || !observableBoolean.b) {
                    collectionFragment.k2 = 0;
                    ((k0) collectionFragment.u1()).E7(0);
                }
                break;
        }
    }
}
