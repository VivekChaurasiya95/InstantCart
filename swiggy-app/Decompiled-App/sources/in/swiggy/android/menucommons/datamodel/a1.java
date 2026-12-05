package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.commonsui.view.storyView.model.BrandPagesState;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BrandPagesState f56041a;

    public a1(BrandPagesState brandPagesState) {
        brandPagesState.getClass();
        this.f56041a = brandPagesState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && this.f56041a == ((a1) obj).f56041a;
    }

    public final int hashCode() {
        return this.f56041a.hashCode() + 1215356747;
    }

    public final String toString() {
        return "UpdateBrandPagesState(tag=MenuFragmentViewModel, state=" + this.f56041a + ")";
    }
}
