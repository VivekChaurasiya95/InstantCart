package in.swiggy.android.menupage.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f56927a;
    public final /* synthetic */ String b;

    public p(s sVar, String str) {
        this.f56927a = sVar;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c9, code lost:
    
        if (r0.b(r3) == r4) goto L33;
     */
    @Override // kotlinx.coroutines.flow.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
        MenuFragmentViewModel$initWithBrandId$1$1$emit$1 menuFragmentViewModel$initWithBrandId$1$1$emit$1;
        String restaurantId;
        if (dVar instanceof MenuFragmentViewModel$initWithBrandId$1$1$emit$1) {
            menuFragmentViewModel$initWithBrandId$1$1$emit$1 = (MenuFragmentViewModel$initWithBrandId$1$1$emit$1) dVar;
            int i2 = menuFragmentViewModel$initWithBrandId$1$1$emit$1.f56861c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuFragmentViewModel$initWithBrandId$1$1$emit$1.f56861c = i2 - Integer.MIN_VALUE;
            } else {
                menuFragmentViewModel$initWithBrandId$1$1$emit$1 = new MenuFragmentViewModel$initWithBrandId$1$1$emit$1(this, dVar);
            }
        } else {
            menuFragmentViewModel$initWithBrandId$1$1$emit$1 = new MenuFragmentViewModel$initWithBrandId$1$1$emit$1(this, dVar);
        }
        Object obj = menuFragmentViewModel$initWithBrandId$1$1$emit$1.f56860a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuFragmentViewModel$initWithBrandId$1$1$emit$1.f56861c;
        s sVar = this.f56927a;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            sVar.N2 = true;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
            MenuFragmentViewModel$initWithBrandId$1$1$2 menuFragmentViewModel$initWithBrandId$1$1$2 = new MenuFragmentViewModel$initWithBrandId$1$1$2(sVar, fVar, null);
            menuFragmentViewModel$initWithBrandId$1$1$emit$1.f56861c = 1;
            if (kotlinx.coroutines.n.D(dVar2, menuFragmentViewModel$initWithBrandId$1$1$2, menuFragmentViewModel$initWithBrandId$1$1$emit$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        in.swiggy.android.tejas.feature.menu.swiggydirect.model.b bVar = (in.swiggy.android.tejas.feature.menu.swiggydirect.model.b) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
        if (bVar != null && (restaurantId = bVar.getRestaurantId()) != null) {
            sVar.l4 = restaurantId;
            sVar.s4(restaurantId);
            sVar.z5(sVar.l4);
            String subSource = sVar.f5().getSubSource();
            in.swiggy.android.analytics.attribution.a aVar = new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, this.b, null, null, null, null, null, null, null, null, 16351);
            if (subSource == null) {
                subSource = "";
            }
            sVar.b4().k(new in.swiggy.android.analytics.attribution.b("swiggy-direct", (String) null, (String) null, subSource, aVar, 38));
        }
        in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a aVarK4 = sVar.K4();
        menuFragmentViewModel$initWithBrandId$1$1$emit$1.f56861c = 2;
    }
}
