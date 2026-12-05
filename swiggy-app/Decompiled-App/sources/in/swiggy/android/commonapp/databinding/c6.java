package in.swiggy.android.commonapp.databinding;

import in.swiggy.dls.componentkit.ratingbar.CustomRatingBar;

/* JADX INFO: loaded from: classes4.dex */
public final class c6 implements androidx.databinding.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d6 f31317a;

    @Override // androidx.databinding.i
    public void b() {
        d6 d6Var = this.f31317a;
        float rating = ((CustomRatingBar) d6Var.B).getRating();
        in.swiggy.android.feature.rating.viewmodel.i iVar = (in.swiggy.android.feature.rating.viewmodel.i) d6Var.F;
        if (iVar != null) {
            iVar.o.f(rating);
        }
    }
}
