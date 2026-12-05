package in.swiggy.android.feature.print.viewmodels;

import in.juspay.hyper.constants.LogSubCategory;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49855a;
    public final /* synthetic */ z b;

    public /* synthetic */ x(z zVar, int i2) {
        this.f49855a = i2;
        this.b = zVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49855a;
        int i3 = 2;
        z zVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.ic_error_icon, "", null, new x(zVar, i3), new x(zVar, 3));
                dagger.b bVar = zVar.f49865l;
                if (bVar != null) {
                    bVar.injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("errorVmFactoryMembersInjector");
                throw null;
            case 1:
                p pVar = new p(zVar.f49859f);
                dagger.b bVar2 = zVar.f49864k;
                if (bVar2 != null) {
                    bVar2.injectMembers(pVar);
                    return pVar;
                }
                Intrinsics.l("printCartCroutonMembersInjector");
                throw null;
            case 2:
                zVar.Y3();
                return Unit.f87273a;
            default:
                dagger.a aVar = zVar.p;
                if (aVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj, "login", null, p0.e(new Pair("screen_name", "store-menu-print-customize-instamart")), 2);
                io.reactivex.disposables.a aVar2 = zVar.y;
                if (aVar2 != null) {
                    aVar2.dispose();
                }
                io.reactivex.disposables.a aVar3 = new io.reactivex.disposables.a();
                zVar.y = aVar3;
                dagger.a aVar4 = zVar.q;
                if (aVar4 != null) {
                    aVar3.b(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar4.get())).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).k(new t(new u(zVar, 1))));
                    return Unit.f87273a;
                }
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
        }
    }
}
