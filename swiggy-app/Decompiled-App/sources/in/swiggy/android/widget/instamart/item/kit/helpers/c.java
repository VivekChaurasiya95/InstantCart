package in.swiggy.android.widget.instamart.item.kit.helpers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74387a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f74387a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74387a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                d dVar2 = this.b;
                return new in.swiggy.dls.im.componentkit.models.k(new in.swiggy.android.dls.c(dVar2.b.b, new InstamartFavUseCase$wishlistInfo$2$1(0, dVar2, d.class, "onWishlistIconClicked", "onWishlistIconClicked()V", 0), new c(dVar2, 1), new c(dVar2, 2)), ((Boolean) dVar2.f74394h.getF87262a()).booleanValue());
            case 1:
                return new in.swiggy.android.dls.a(String.valueOf(dVar.f74391e.b), String.valueOf(dVar.f74392f.b));
            default:
                return String.valueOf(dVar.f74391e.b);
        }
    }
}
