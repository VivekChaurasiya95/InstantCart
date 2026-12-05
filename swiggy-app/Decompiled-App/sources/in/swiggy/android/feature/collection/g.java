package in.swiggy.android.feature.collection;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48052a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f48052a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f48052a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                ((k) obj).h();
                break;
            case 1:
                ((k) obj).h();
                break;
            case 2:
                ((k) obj).h();
                break;
            default:
                CollectionFragment collectionFragment = (CollectionFragment) obj;
                int i11 = CollectionFragment.w2;
                view.getClass();
                int height = view.getVisibility() == 0 ? view.getHeight() : 0;
                if (height != collectionFragment.k2) {
                    collectionFragment.k2 = height;
                    ((k0) collectionFragment.u1()).E7(height);
                }
                break;
        }
    }
}
