package in.swiggy.android.feature.rating.viewmodel;

import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.mndutils.interfaces.p;
import java.util.Optional;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50013a;
    public final /* synthetic */ f b;

    public /* synthetic */ d(f fVar, int i2) {
        this.f50013a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50013a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                Optional optional = fVar.f50020i;
                if (!optional.isPresent()) {
                    optional = null;
                }
                if (optional != null) {
                    return (in.swiggy.android.services.c) optional.get();
                }
                return null;
            case 1:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", null, new d(fVar, 2), new d(fVar, 3));
                dagger.b bVar = fVar.p;
                if (bVar != null) {
                    bVar.injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            case 2:
                if (((in.swiggy.android.commons.utils.contextservice.b) fVar.f50019h).J()) {
                    fVar.T3();
                }
                return Unit.f87273a;
            default:
                Object obj = fVar.f50023l.get();
                obj.getClass();
                ((p) obj).q("store-rating-instamart", false);
                io.reactivex.disposables.a aVar = fVar.A;
                if (aVar != null) {
                    aVar.dispose();
                }
                io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
                fVar.A = aVar2;
                dagger.a aVar3 = fVar.q;
                if (aVar3 != null) {
                    aVar2.b(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar3.get())).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a()).k(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.dodigitalmenu.navigator.b(fVar, 24), 15)));
                    return Unit.f87273a;
                }
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
        }
    }
}
