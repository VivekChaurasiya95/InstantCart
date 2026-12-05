package in.swiggy.android.imCart.databinding;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52326a;
    public in.swiggy.android.imCart.crouton.j b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f52326a) {
            case 0:
                in.swiggy.android.imCart.crouton.j jVar = this.b;
                jVar.b();
                String str = jVar.f52137g;
                if (str != null) {
                    in.swiggy.android.listingkit.interfaces.k.v(jVar.f52132a, "deeplink", str, null, 4);
                }
                break;
            default:
                this.b.b();
                break;
        }
        return null;
    }
}
