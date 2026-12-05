package in.swiggy.android.feature.header;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.pageviewmodels.n;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.feature.header.model.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f48918a;
    public final androidx.work.impl.model.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f48919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f48920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f48921e = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 2));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f48922f = new ObservableBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f48923g;

    public e(d dVar, androidx.work.impl.model.e eVar, c0 c0Var, in.swiggy.android.commons.utils.a aVar) {
        this.f48918a = dVar;
        this.b = eVar;
        this.f48919c = c0Var;
        this.f48920d = aVar;
        this.f48923g = dVar.f48908d;
    }

    public final void a() {
        boolean zB = b();
        ObservableBoolean observableBoolean = this.f48922f;
        if (zB) {
            if (observableBoolean.b) {
                observableBoolean.f(false);
            }
        } else {
            c0 c0Var = this.f48919c;
            if (c0Var.d() != observableBoolean.b) {
                observableBoolean.f(c0Var.d());
            }
        }
    }

    public final boolean b() {
        return ((Boolean) this.f48921e.getF87262a()).booleanValue();
    }

    public final void c(List list, BusinessLine businessLine, boolean z) {
        businessLine.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.tejas.feature.header.model.c) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.tejas.feature.header.model.c cVar = (in.swiggy.android.tejas.feature.header.model.c) CollectionsKt.firstOrNull(arrayList);
        g gVarD = cVar != null ? cVar.d() : null;
        d dVar = this.f48918a;
        if (gVarD == null || businessLine != dVar.f48914j) {
            return;
        }
        if (z || !dVar.f48917m.contains(businessLine)) {
            boolean z2 = n.f42264a;
            n.f42266d = true;
        }
    }

    public final void d() {
        in.swiggy.android.tejas.feature.header.model.d dVarB;
        if (b()) {
            return;
        }
        q0 q0Var = this.f48918a.f48907c;
        in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) q0Var.getValue();
        if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
            dVarB = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b();
        } else if (!(gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c)) {
            return;
        } else {
            dVarB = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b();
        }
        in.swiggy.android.tejas.feature.header.model.a aVarA = gVar.a();
        if (dVarB == null) {
            return;
        }
        q0Var.l(null, d.k(dVarB, aVarA));
    }

    public final Object e(SuspendLambda suspendLambda) {
        Object objH;
        if (b()) {
            return Unit.f87273a;
        }
        d dVar = this.f48918a;
        dVar.f48910f = false;
        if (dVar.f48911g || dVar.d() || (objH = dVar.h(suspendLambda)) != CoroutineSingletons.COROUTINE_SUSPENDED) {
            objH = Unit.f87273a;
        }
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f87273a;
    }

    public final void f(BusinessLine businessLine) {
        businessLine.getClass();
        if (b()) {
            return;
        }
        d dVar = this.f48918a;
        dVar.f48915k.remove(businessLine);
        dVar.f48917m.remove(businessLine);
        if (businessLine == dVar.f48914j) {
            boolean z = n.f42264a;
            n.f42266d = false;
            q0 q0Var = dVar.f48907c;
            in.swiggy.android.commonapp_kit.feature.header.b bVar = new in.swiggy.android.commonapp_kit.feature.header.b(null);
            q0Var.getClass();
            q0Var.l(null, bVar);
        }
    }

    public final void g() {
        in.swiggy.android.tejas.feature.header.model.d dVarB;
        if (b()) {
            return;
        }
        d dVar = this.f48918a;
        in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) dVar.f48908d.f87960a.getValue();
        if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
            dVarB = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b();
        } else {
            dVarB = gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c ? ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b() : null;
        }
        if (dVarB != null) {
            dVar.b.c(dVarB, CappingMode.CLICK);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ed, code lost:
    
        if (r8.f48918a.g(r10, r3, r11, r5, r6, r7) == r0) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(List list, BusinessLine businessLine, boolean z, ContinuationImpl continuationImpl) {
        HeaderWidgetUseCase$processHeaderSection$1 headerWidgetUseCase$processHeaderSection$1;
        in.swiggy.android.tejas.feature.header.model.c cVar;
        in.swiggy.android.tejas.feature.header.model.e eVarE;
        in.swiggy.android.tejas.feature.header.model.b bVarC;
        if (continuationImpl instanceof HeaderWidgetUseCase$processHeaderSection$1) {
            headerWidgetUseCase$processHeaderSection$1 = (HeaderWidgetUseCase$processHeaderSection$1) continuationImpl;
            int i2 = headerWidgetUseCase$processHeaderSection$1.f48901f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                headerWidgetUseCase$processHeaderSection$1.f48901f = i2 - Integer.MIN_VALUE;
            } else {
                headerWidgetUseCase$processHeaderSection$1 = new HeaderWidgetUseCase$processHeaderSection$1(this, continuationImpl);
            }
        } else {
            headerWidgetUseCase$processHeaderSection$1 = new HeaderWidgetUseCase$processHeaderSection$1(this, continuationImpl);
        }
        HeaderWidgetUseCase$processHeaderSection$1 headerWidgetUseCase$processHeaderSection$2 = headerWidgetUseCase$processHeaderSection$1;
        Object obj = headerWidgetUseCase$processHeaderSection$2.f48899d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = headerWidgetUseCase$processHeaderSection$2.f48901f;
        if (i3 == 0) {
            l.b(obj);
            if (b()) {
                return Unit.f87273a;
            }
            headerWidgetUseCase$processHeaderSection$2.f48897a = list;
            headerWidgetUseCase$processHeaderSection$2.b = businessLine;
            headerWidgetUseCase$processHeaderSection$2.f48898c = z;
            headerWidgetUseCase$processHeaderSection$2.f48901f = 1;
            if (kotlinx.coroutines.n.E(headerWidgetUseCase$processHeaderSection$2) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            z = headerWidgetUseCase$processHeaderSection$2.f48898c;
            businessLine = headerWidgetUseCase$processHeaderSection$2.b;
            list = headerWidgetUseCase$processHeaderSection$2.f48897a;
            l.b(obj);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            List list2 = headerWidgetUseCase$processHeaderSection$2.f48897a;
            l.b(obj);
        }
        return Unit.f87273a;
        BusinessLine businessLine2 = businessLine;
        boolean z2 = z;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof in.swiggy.android.tejas.feature.header.model.c) {
                    arrayList.add(obj2);
                }
            }
            cVar = (in.swiggy.android.tejas.feature.header.model.c) CollectionsKt.firstOrNull(arrayList);
        } else {
            cVar = null;
        }
        in.swiggy.android.tejas.feature.header.model.d dVarC = cVar != null ? cVar.c() : null;
        g gVarD = cVar != null ? cVar.d() : null;
        in.swiggy.android.tejas.feature.header.model.a aVarB = cVar != null ? cVar.b() : null;
        if (cVar != null && !b()) {
            String strA = (dVarC == null || (bVarC = dVarC.c()) == null) ? null : bVarC.a();
            androidx.work.impl.model.e eVar = this.b;
            eVar.m(strA);
            eVar.m((dVarC == null || (eVarE = dVarC.e()) == null) ? null : eVarE.a());
            eVar.m(gVarD != null ? gVarD.b() : null);
        }
        headerWidgetUseCase$processHeaderSection$2.f48897a = null;
        headerWidgetUseCase$processHeaderSection$2.b = null;
        headerWidgetUseCase$processHeaderSection$2.f48898c = z2;
        headerWidgetUseCase$processHeaderSection$2.f48901f = 2;
    }

    public final void i(boolean z) {
        d dVar = this.f48918a;
        if (dVar.f48911g == z) {
            return;
        }
        dVar.f48911g = z;
        if (z) {
            dVar.m();
        }
    }

    public final void j(boolean z) {
        if (b()) {
            return;
        }
        d dVar = this.f48918a;
        dVar.f48910f = z;
        if (z) {
            dVar.m();
        }
    }
}
