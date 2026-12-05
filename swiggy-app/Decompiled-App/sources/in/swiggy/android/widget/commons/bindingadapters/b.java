package in.swiggy.android.widget.commons.bindingadapters;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69521a;
    public final /* synthetic */ MaterialCardView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f69522c;

    public /* synthetic */ b(MaterialCardView materialCardView, o oVar, int i2) {
        this.f69521a = i2;
        this.b = materialCardView;
        this.f69522c = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f69521a;
        o oVar = this.f69522c;
        MaterialCardView materialCardView = this.b;
        switch (i2) {
            case 0:
                m mVarE = materialCardView.getShapeAppearanceModel().e();
                mVarE.f22330e = oVar.f22342e;
                mVarE.f22331f = oVar.f22343f;
                mVarE.f22333h = oVar.f22345h;
                mVarE.f22332g = oVar.f22344g;
                materialCardView.setShapeAppearanceModel(mVarE.a());
                break;
            default:
                m mVarE2 = materialCardView.getShapeAppearanceModel().e();
                mVarE2.f22330e = oVar.f22342e;
                mVarE2.f22331f = oVar.f22343f;
                mVarE2.f22333h = oVar.f22345h;
                mVarE2.f22332g = oVar.f22344g;
                materialCardView.setShapeAppearanceModel(mVarE2.a());
                break;
        }
    }
}
