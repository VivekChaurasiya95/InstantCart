package in.swiggy.android.imOverlay.multivariant.viewmodel;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52655a;
    public final dagger.internal.c b;

    public /* synthetic */ t(dagger.internal.c cVar, int i2) {
        this.f52655a = i2;
        this.b = cVar;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f52655a;
        dagger.internal.c cVar = this.b;
        switch (i2) {
            case 0:
                ((s) obj).f52653l = dagger.internal.b.a(cVar);
                break;
            case 1:
                ((in.swiggy.android.mxn.feature.dineout.entityTile.b) obj).f58477f = (dagger.b) cVar.f27364a;
                break;
            case 2:
                ((in.swiggy.android.mxn.feature.home.offer.b) obj).p = (dagger.b) cVar.f27364a;
                break;
            case 3:
                ((in.swiggy.android.mxn.gifting.grid.viewmodel.section.a) obj).f59342c = (dagger.b) cVar.f27364a;
                break;
            default:
                ((in.swiggy.android.mxn.relevance.d) obj).f60043f = (dagger.b) cVar.f27364a;
                break;
        }
    }
}
