package in.swiggy.android.mvvm.services;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.customisationsheets.utils.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57918a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MenuItem f57919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f57920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ICartService f57921e;

    public /* synthetic */ e(g gVar, MenuItem menuItem, Ref$ObjectRef ref$ObjectRef, ICartService iCartService, int i2) {
        this.f57918a = i2;
        this.b = gVar;
        this.f57919c = menuItem;
        this.f57920d = ref$ObjectRef;
        this.f57921e = iCartService;
    }

    @Override // in.swiggy.android.customisationsheets.utils.b
    public final void a() {
        int i2 = this.f57918a;
        ICartService iCartService = this.f57921e;
        Ref$ObjectRef ref$ObjectRef = this.f57920d;
        MenuItem menuItem = this.f57919c;
        g gVar = this.b;
        switch (i2) {
            case 0:
                g.C(gVar, menuItem, (String) ref$ObjectRef.f87429a, iCartService);
                break;
            case 1:
                g.C(gVar, menuItem, (String) ref$ObjectRef.f87429a, iCartService);
                break;
            default:
                g.C(gVar, menuItem, (String) ref$ObjectRef.f87429a, iCartService);
                break;
        }
    }
}
