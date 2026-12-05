package in.swiggy.android.swiggylocation.location;

import android.content.Context;
import android.location.LocationManager;
import defpackage.w;
import in.swiggy.android.tejas.feature.address.v2.LocationGps;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylocation.location.LocationUtilsKt$locationFlow$1", f = "LocationUtils.kt", l = {308}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/swiggylocation/location/LocationEvent;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class LocationUtilsKt$locationFlow$1 extends SuspendLambda implements Function2<h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64738a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LocationGps f64739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.location.b f64740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f64741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LocationManager f64742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f64743g;

    /* JADX INFO: renamed from: in.swiggy.android.swiggylocation.location.LocationUtilsKt$locationFlow$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylocation.location.LocationUtilsKt$locationFlow$1$1", f = "LocationUtils.kt", l = {298, 305, 305}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/swiggylocation/location/LocationEvent;", "", "cause", "", "attempt", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64744a;
        public /* synthetic */ h b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Throwable f64745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ long f64746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ q0 f64747e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f64748f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f64749g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(q0 q0Var, int i2, long j2, kotlin.coroutines.d dVar) {
            super(4, dVar);
            this.f64747e = q0Var;
            this.f64748f = i2;
            this.f64749g = j2;
        }

        @Override // kotlin.jvm.functions.d
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            long jLongValue = ((Number) obj3).longValue();
            int i2 = this.f64748f;
            long j2 = this.f64749g;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f64747e, i2, j2, (kotlin.coroutines.d) obj4);
            anonymousClass1.b = (h) obj;
            anonymousClass1.f64745c = (Throwable) obj2;
            anonymousClass1.f64746d = jLongValue;
            return anonymousClass1.invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
        
            if (kotlinx.coroutines.n.l(r7, r16) == r5) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0098, code lost:
        
            if (r1.emit(r2, r16) == r5) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00ad, code lost:
        
            if (r1.emit(r7, r16) == r5) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            h hVar = this.b;
            Throwable th = this.f64745c;
            long j2 = this.f64746d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f64744a;
            long j3 = this.f64749g;
            int i3 = this.f64748f;
            q0 q0Var = this.f64747e;
            if (i2 == 0) {
                l.b(obj);
                q0Var.l(null, new Integer(((int) j2) + 1));
                if (j2 < i3) {
                    this.b = null;
                    this.f64745c = th;
                    this.f64746d = j2;
                    this.f64744a = 1;
                } else if (th instanceof InvalidLocation) {
                    this.b = null;
                    this.f64745c = null;
                    this.f64746d = j2;
                    this.f64744a = 2;
                } else {
                    InvalidLocation invalidLocation = new InvalidLocation(null, th, 1);
                    this.b = null;
                    this.f64745c = null;
                    this.f64746d = j2;
                    this.f64744a = 3;
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    l.b(obj);
                    return Boolean.FALSE;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            Object value = q0Var.getValue();
            StringBuilder sbS = w.s(j3, "interval ", " attempt ");
            sbS.append(j2);
            sbS.append(" currentAttempt ");
            sbS.append(value);
            sbS.append(" totalAttempts ");
            sbS.append(i3);
            sbS.append(" cause ");
            sbS.append(th);
            sbS.append(" ");
            in.swiggy.android.commons.utils.w.e("LOCRES", sbS.toString());
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationUtilsKt$locationFlow$1(long j2, Context context, LocationManager locationManager, com.google.android.gms.location.b bVar, LocationGps locationGps, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f64739c = locationGps;
        this.f64740d = bVar;
        this.f64741e = context;
        this.f64742f = locationManager;
        this.f64743g = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        LocationUtilsKt$locationFlow$1 locationUtilsKt$locationFlow$1 = new LocationUtilsKt$locationFlow$1(this.f64743g, this.f64741e, this.f64742f, this.f64740d, this.f64739c, dVar);
        locationUtilsKt$locationFlow$1.b = obj;
        return locationUtilsKt$locationFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationUtilsKt$locationFlow$1) create((h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h hVar = (h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64738a;
        if (i2 == 0) {
            l.b(obj);
            LocationGps locationGps = this.f64739c;
            int locAttempts = locationGps.getLocAttempts() - 1;
            long locInterval = locationGps.getLocInterval();
            q0 q0VarA = i.a(new Integer(1));
            Context context = this.f64741e;
            context.getClass();
            LocationManager locationManager = this.f64742f;
            locationManager.getClass();
            n nVar = new n(i.f(new LocationUtilsKt$singleLocation$1(this.f64743g, context, locationManager, this.f64740d, locationGps, null)), new AnonymousClass1(q0VarA, locAttempts, locInterval, null), 2);
            com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(23, hVar, q0VarA);
            this.b = null;
            this.f64738a = 1;
            if (nVar.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
