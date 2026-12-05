package in.swiggy.android.widget.background.layout.compose.factory;

import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.ViewModelInstance;
import in.swiggy.android.rive.j;
import in.swiggy.android.rive.q;
import in.swiggy.android.widget.background.layout.compose.kit.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.background.layout.compose.factory.BackgroundLayoutComposeViewModel$loadRiveIfRequired$1", f = "BackgroundLayoutComposeViewModel.kt", l = {304, 310}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BackgroundLayoutComposeViewModel$loadRiveIfRequired$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68975a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e f68976c;

    /* JADX INFO: renamed from: in.swiggy.android.widget.background.layout.compose.factory.BackgroundLayoutComposeViewModel$loadRiveIfRequired$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.background.layout.compose.factory.BackgroundLayoutComposeViewModel$loadRiveIfRequired$1$1", f = "BackgroundLayoutComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f68977a;
        public final /* synthetic */ in.swiggy.android.tejas.feature.home.grid.service.data.c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e f68978c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, in.swiggy.android.tejas.feature.home.grid.service.data.c cVar, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.f68977a = dVar;
            this.b = cVar;
            this.f68978c = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f68977a, this.b, this.f68978c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File file;
            ViewModelInstance viewModelInstanceCreateDefaultInstance;
            q qVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            d dVar = this.f68977a;
            q0 q0Var = dVar.z;
            boolean z = dVar.f68997m;
            boolean z2 = dVar.w && z;
            in.swiggy.android.tejas.feature.home.grid.service.data.c cVar = this.b;
            if (z) {
                q qVar2 = new q(dVar.f68991g, dVar.r);
                File file2 = new File(cVar.a(), null, qVar2, 2, null);
                viewModelInstanceCreateDefaultInstance = (!z2 || file2.getViewModelCount() <= 0) ? null : file2.getViewModelByIndex(0).createDefaultInstance();
                file = file2;
                qVar = qVar2;
            } else {
                file = null;
                viewModelInstanceCreateDefaultInstance = null;
                qVar = null;
            }
            Object value = q0Var.getValue();
            value.getClass();
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar = this.f68978c;
            m mVarN = m.n((m) value, null, in.swiggy.android.widget.background.layout.compose.kit.e.a(f.a(new in.swiggy.android.widget.background.layout.compose.kit.e(16380, eVar.e(), cVar.a()), eVar), null, null, null, false, null, null, file, viewModelInstanceCreateDefaultInstance, qVar, (j) dVar.x.getF87262a(), z2, new in.swiggy.android.swiggylynx.webchromeclient.a(dVar, 20), 255), null, 4091);
            q0Var.getClass();
            q0Var.l(null, mVarN);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundLayoutComposeViewModel$loadRiveIfRequired$1(d dVar, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f68976c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BackgroundLayoutComposeViewModel$loadRiveIfRequired$1(this.b, this.f68976c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundLayoutComposeViewModel$loadRiveIfRequired$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r4, r8) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f68975a;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.e eVar = this.f68976c;
        d dVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        in.swiggy.android.tejas.feature.home.grid.service.a aVar = dVar.f68991g;
        String strE = eVar.e();
        String strM0 = StringsKt.m0(strE, "?", strE);
        this.f68975a = 1;
        obj = aVar.a(strM0, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        in.swiggy.android.tejas.feature.home.grid.service.data.a aVar2 = (in.swiggy.android.tejas.feature.home.grid.service.data.a) obj;
        if (aVar2 instanceof in.swiggy.android.tejas.feature.home.grid.service.data.c) {
            z zVarZ2 = in.swiggy.android.commons.utils.f.b().Z2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(dVar, (in.swiggy.android.tejas.feature.home.grid.service.data.c) aVar2, eVar, null);
            this.f68975a = 2;
        }
        return Unit.f87273a;
    }
}
