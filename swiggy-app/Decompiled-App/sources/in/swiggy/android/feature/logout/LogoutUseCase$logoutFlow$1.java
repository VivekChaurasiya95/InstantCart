package in.swiggy.android.feature.logout;

import android.content.Context;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.e0;
import androidx.work.impl.q;
import androidx.work.multiprocess.p;
import androidx.work.t;
import androidx.work.u;
import com.facebook.appevents.j;
import defpackage.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.services.UserLogoutWorker;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.logout.LogoutUseCase$logoutFlow$1", f = "LogoutUseCase.kt", l = {179, 180}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class LogoutUseCase$logoutFlow$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49538a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f49539c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoutUseCase$logoutFlow$1(Context context, b bVar, d dVar) {
        super(2, dVar);
        this.b = context;
        this.f49539c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LogoutUseCase$logoutFlow$1(this.b, this.f49539c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LogoutUseCase$logoutFlow$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
    
        if (r4.b(r5, r21) == r1) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49538a;
        b bVar = this.f49539c;
        Context context = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        IFeatureFlags iFeatureFlags = bVar.o;
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("use_remote_work");
        boolean zO = j.O("true", true);
        if (value != null) {
            zO = StringsKt.T(value) ? false : j.O(value, zO);
        }
        if (zO) {
            objE = p.c(applicationContext);
        } else {
            objE = q.e(applicationContext);
            objE.getClass();
        }
        if (System.currentTimeMillis() - UserLogoutWorker.f64318j >= 1000) {
            UserLogoutWorker.f64318j = System.currentTimeMillis();
            NetworkType networkType = NetworkType.NOT_REQUIRED;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NetworkType networkType2 = NetworkType.CONNECTED;
            androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
            t tVar = new t(UserLogoutWorker.class);
            tVar.f12388c.f12662j = eVar;
            u uVar = (u) tVar.b();
            ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.REPLACE;
            existingWorkPolicy.getClass();
            if (objE instanceof p) {
                ((p) objE).b("UserLogoutWorker", existingWorkPolicy, uVar);
            } else if (objE instanceof e0) {
                ((e0) objE).c("UserLogoutWorker", existingWorkPolicy, uVar);
            }
        }
        this.f49538a = 1;
        if (n.l(500L, this) != coroutineSingletons) {
        }
        return coroutineSingletons;
        this.f49538a = 2;
    }
}
