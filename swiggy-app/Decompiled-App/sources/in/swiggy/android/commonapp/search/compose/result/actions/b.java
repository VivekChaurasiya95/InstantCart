package in.swiggy.android.commonapp.search.compose.result.actions;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.compose.search.state.j;
import in.swiggy.android.imCart.y;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.im.feature.g;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.l;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f31441a;
    public final IMroCartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f31442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f31444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f31445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f31446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.gms.dynamic.d f31447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f31448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f31449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f31450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.databinding.b f31451l;

    public b(y yVar, IMroCartService iMroCartService, g gVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        yVar.getClass();
        iMroCartService.getClass();
        gVar.getClass();
        aVar.getClass();
        bVar.getClass();
        this.f31441a = yVar;
        this.b = iMroCartService;
        this.f31442c = gVar;
        this.f31443d = aVar;
        this.f31444e = bVar;
        ObservableField observableField = new ObservableField();
        this.f31445f = observableField;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f31446g = observableBoolean;
        this.f31447h = new com.google.android.gms.dynamic.d((byte) 0, 17);
        q0 q0VarA = i.a(new in.swiggy.android.compose.search.result.actions.d(false, ""));
        this.f31449j = q0VarA;
        this.f31450k = i.d(q0VarA);
        androidx.databinding.b bVar2 = new androidx.databinding.b(this, 1);
        this.f31451l = bVar2;
        observableBoolean.z(bVar2);
        observableField.z(bVar2);
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final void F0() {
        if (this.f31448i) {
            return;
        }
        super.F0();
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableField H3() {
        return this.f31445f;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableBoolean U2() {
        return this.f31446g;
    }

    public final Object a(j jVar, kotlin.coroutines.d dVar) throws Throwable {
        n.n(dVar.getContext());
        if (this.f31448i || !((Boolean) jVar.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        boolean zW = ((in.swiggy.android.discovery.datamanager.c) this.f31444e).w();
        if (this.f31448i || !((Boolean) jVar.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        if (zW) {
            this.f31441a.o(new in.swiggy.android.imCart.operations.d(false));
            return Unit.f87273a;
        }
        IMroCartService iMroCartService = this.b;
        in.swiggy.android.repositories.cart.interfaces.cart.c instamartCart = iMroCartService.getInstamartCart();
        String str = ((in.swiggy.android.repositories.cart.impl.b) instamartCart).f62768e;
        in.swiggy.android.analytics.interfaces.a aVar = this.f31443d;
        aVar.d(aVar.f(9999, "explore", "click-clear-IM-cart", "-", str));
        n.n(dVar.getContext());
        if (this.f31448i || !((Boolean) jVar.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        ((in.swiggy.android.repositories.cart.impl.b) instamartCart).d();
        iMroCartService.saveInstamartCart();
        n.n(dVar.getContext());
        if (this.f31448i || !((Boolean) jVar.invoke()).booleanValue()) {
            return Unit.f87273a;
        }
        Object objCollect = new kotlinx.coroutines.flow.n(i.n(this.f31442c.a(), in.swiggy.android.commons.utils.e.f31962c), new SearchCartErrorBridge$clearCart$2(3, null), 1).collect(a.f31440a, dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f31448i) {
            return;
        }
        super.F0();
        this.f31448i = true;
        ObservableBoolean observableBoolean = this.f31446g;
        androidx.databinding.b bVar = this.f31451l;
        observableBoolean.y3(bVar);
        this.f31445f.y3(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(in.swiggy.android.compose.search.state.i iVar, in.swiggy.android.compose.search.state.i iVar2, Function0 function0, ContinuationImpl continuationImpl) {
        SearchCartErrorBridge$collectWhileResumed$1 searchCartErrorBridge$collectWhileResumed$1;
        if (continuationImpl instanceof SearchCartErrorBridge$collectWhileResumed$1) {
            searchCartErrorBridge$collectWhileResumed$1 = (SearchCartErrorBridge$collectWhileResumed$1) continuationImpl;
            int i2 = searchCartErrorBridge$collectWhileResumed$1.f31433c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchCartErrorBridge$collectWhileResumed$1.f31433c = i2 - Integer.MIN_VALUE;
            } else {
                searchCartErrorBridge$collectWhileResumed$1 = new SearchCartErrorBridge$collectWhileResumed$1(this, continuationImpl);
            }
        } else {
            searchCartErrorBridge$collectWhileResumed$1 = new SearchCartErrorBridge$collectWhileResumed$1(this, continuationImpl);
        }
        Object obj = searchCartErrorBridge$collectWhileResumed$1.f31432a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchCartErrorBridge$collectWhileResumed$1.f31433c;
        if (i3 == 0) {
            l.b(obj);
            if (this.f31448i || !((Boolean) iVar.invoke()).booleanValue()) {
                return Unit.f87273a;
            }
            j0 j0VarQ = this.f31441a.q();
            SearchCartErrorBridge$collectWhileResumed$2 searchCartErrorBridge$collectWhileResumed$2 = new SearchCartErrorBridge$collectWhileResumed$2(this, iVar, iVar2, function0, null);
            j0VarQ.getClass();
            searchCartErrorBridge$collectWhileResumed$1.f31433c = 1;
            if (i.h(j0VarQ, searchCartErrorBridge$collectWhileResumed$2, searchCartErrorBridge$collectWhileResumed$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        defpackage.e.f("SharedFlow never completes, this call should never return.");
        return null;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final com.google.android.gms.dynamic.d o3() {
        return this.f31447h;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final void u0(String str) {
        str.getClass();
        if (this.f31448i) {
            return;
        }
        super.u0(str);
    }
}
