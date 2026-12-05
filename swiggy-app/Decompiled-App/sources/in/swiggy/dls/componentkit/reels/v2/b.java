package in.swiggy.dls.componentkit.reels.v2;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81705a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f81705a = i2;
        this.b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f81705a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                int i3 = BytesDetailOverlayLayout.f81693e;
                cVar.r.invoke();
                break;
            case 1:
                int i4 = BytesDetailOverlayLayout.f81693e;
                cVar.u.invoke();
                break;
            case 2:
                int i5 = BytesDetailOverlayLayout.f81693e;
                cVar.v.invoke();
                break;
            case 3:
                int i6 = FoodReelView.f81697h;
                cVar.q.invoke();
                break;
            case 4:
                int i7 = FoodReelView.f81697h;
                cVar.r.invoke();
                break;
            case 5:
                int i8 = FoodReelView.f81697h;
                cVar.u.invoke();
                break;
            default:
                int i9 = FoodReelView.f81697h;
                cVar.v.invoke();
                break;
        }
    }
}
