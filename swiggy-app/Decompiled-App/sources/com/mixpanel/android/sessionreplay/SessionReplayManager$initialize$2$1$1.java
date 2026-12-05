package com.mixpanel.android.sessionreplay;

import android.view.View;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.mixpanel.android.sessionreplay.sensitive_views.AutoMaskedView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.SessionReplayManager$initialize$2$1$1", f = "MPSessionReplay.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class SessionReplayManager$initialize$2$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f23616a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionReplayManager$initialize$2$1$1(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f23616a = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SessionReplayManager$initialize$2$1$1(this.f23616a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SessionReplayManager$initialize$2$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h hVar = this.f23616a;
        hVar.getClass();
        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Session Replay pre-initialization cleanup called");
        curtains.a.a().remove(hVar.q);
        Iterator it = curtains.a.b().iterator();
        while (it.hasNext()) {
            hVar.b((View) it.next());
        }
        LinkedHashSet linkedHashSet = com.mixpanel.android.sessionreplay.sensitive_views.c.f23729a;
        AutoMaskedView.Companion.getClass();
        com.mixpanel.android.sessionreplay.sensitive_views.c.c(x.U(new AutoMaskedView[]{AutoMaskedView.Text, AutoMaskedView.Image, AutoMaskedView.Web}));
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().removeObserver(new f(hVar));
        if (hVar.f23640m) {
            hVar.f();
        }
        u1 u1Var = hVar.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        hVar.t = null;
        com.mixpanel.android.sessionreplay.services.a aVar = hVar.f23634g;
        u1 u1Var2 = aVar.f23770h;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        aVar.f23770h = null;
        io.ktor.client.plugins.api.c cVar = hVar.f23633f;
        com.mixpanel.android.sessionreplay.tracking.b bVar = (com.mixpanel.android.sessionreplay.tracking.b) cVar.b;
        if (bVar != null) {
            com.mixpanel.android.sessionreplay.tracking.c cVar2 = bVar.b;
            cVar2.getClass();
            cVar2.f23802a.remove(bVar);
            ExecutorService executorService = bVar.f23801c;
            if (executorService == null) {
                Intrinsics.l("eventSerialQueue");
                throw null;
            }
            executorService.shutdown();
        }
        cVar.b = null;
        ReentrantReadWriteLock.WriteLock writeLock = ((ReentrantReadWriteLock) cVar.f85984d).writeLock();
        writeLock.getClass();
        writeLock.lock();
        try {
            ((ArrayList) cVar.f85983c).clear();
            writeLock.unlock();
            com.mixpanel.android.sessionreplay.tracking.g.f23808c.c();
            return Unit.f87273a;
        } catch (Throwable th) {
            writeLock.unlock();
            throw th;
        }
    }
}
