package in.swiggy.android.analytics.firebase;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends io.reactivex.subscribers.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29998a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f29998a = i2;
        this.b = obj;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        int i2 = this.f29998a;
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        switch (this.f29998a) {
            case 0:
                break;
            default:
                th.getClass();
                w.l("LocalCartService", th);
                break;
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        int i2 = this.f29998a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((b) obj2).c();
                break;
            default:
                MenuItemInCart menuItemInCart = (MenuItemInCart) obj;
                in.swiggy.android.customisationsheets.cart.b bVar = (in.swiggy.android.customisationsheets.cart.b) obj2;
                HashMap map = bVar.b;
                if (menuItemInCart != null && menuItemInCart.m() != null && map.containsKey(menuItemInCart.m().mId)) {
                    io.reactivex.processors.c cVar = (io.reactivex.processors.c) map.get(menuItemInCart.m().mId);
                    if (cVar != null) {
                        cVar.onNext(menuItemInCart);
                    }
                    bVar.f39211c.onNext(menuItemInCart);
                    break;
                }
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void d(Throwable th) {
    }
}
