package in.swiggy.koordinates.compass.impl;

import android.location.Location;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.nux.onboarding.viewmodel.d;
import in.swiggy.koordinates.compass.core.dataModels.e;
import in.swiggy.koordinates.compass.core.dataModels.f;
import in.swiggy.koordinates.compass.core.dataModels.g;
import in.swiggy.koordinates.compass.core.dataModels.i;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.h1;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzbp f85002a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h1 f85003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h1 f85004d;
    public i b = new in.swiggy.koordinates.compass.core.dataModels.c(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f85005e = new d(this);

    public b(zzbp zzbpVar) {
        this.f85002a = zzbpVar;
    }

    public static final int a(b bVar, i iVar, i iVar2) {
        iVar.getClass();
        if (iVar2 instanceof f) {
            return -1;
        }
        return iVar instanceof f ? 1 : 0;
    }

    public static final i b(b bVar, Location location, int i2, in.swiggy.koordinates.compass.core.dataModels.b bVar2, long j2) {
        bVar.getClass();
        if (location == null) {
            return new in.swiggy.koordinates.compass.core.dataModels.c(null);
        }
        if (location.getLatitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && location.getLatitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return e.f84860a;
        }
        in.swiggy.koordinates.compass.core.dataModels.a aVar = new in.swiggy.koordinates.compass.core.dataModels.a(new in.swiggy.koordinates.core.e(location.getLatitude(), location.getLongitude()), location.getAccuracy(), location.getTime(), location.getElapsedRealtimeNanos(), i2, System.currentTimeMillis() - j2, System.currentTimeMillis() - location.getTime(), location.getSpeed(), Build.VERSION.SDK_INT >= 31 ? location.isMock() : location.isFromMockProvider());
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
        if (location.getAccuracy() > bVar2.f84857d) {
            return new in.swiggy.koordinates.compass.core.dataModels.d(aVar);
        }
        return jElapsedRealtimeNanos - elapsedRealtimeNanos > bVar2.f84856c * Constants.Network.MAX_PAYLOAD_SIZE ? new g(aVar) : new f(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(b bVar, f fVar, a aVar, ContinuationImpl continuationImpl) {
        AndroidGoogleGpsProvider$handleFinalResult$1 androidGoogleGpsProvider$handleFinalResult$1;
        if (continuationImpl instanceof AndroidGoogleGpsProvider$handleFinalResult$1) {
            androidGoogleGpsProvider$handleFinalResult$1 = (AndroidGoogleGpsProvider$handleFinalResult$1) continuationImpl;
            int i2 = androidGoogleGpsProvider$handleFinalResult$1.f84991c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidGoogleGpsProvider$handleFinalResult$1.f84991c = i2 - Integer.MIN_VALUE;
            } else {
                androidGoogleGpsProvider$handleFinalResult$1 = new AndroidGoogleGpsProvider$handleFinalResult$1(bVar, continuationImpl);
            }
        } else {
            androidGoogleGpsProvider$handleFinalResult$1 = new AndroidGoogleGpsProvider$handleFinalResult$1(bVar, continuationImpl);
        }
        Object obj = androidGoogleGpsProvider$handleFinalResult$1.f84990a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = androidGoogleGpsProvider$handleFinalResult$1.f84991c;
        if (i3 == 0) {
            l.b(obj);
            bVar.b = fVar;
            h1 h1Var = bVar.f85004d;
            if (h1Var != null) {
                h1Var.e(null);
            }
            Task taskRemoveLocationUpdates = bVar.f85002a.removeLocationUpdates(aVar);
            taskRemoveLocationUpdates.getClass();
            androidGoogleGpsProvider$handleFinalResult$1.f84991c = 1;
            if (s.b(taskRemoveLocationUpdates, androidGoogleGpsProvider$handleFinalResult$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        h1 h1Var2 = bVar.f85003c;
        if (h1Var2 != null) {
            h1Var2.e(null);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:52:0x020e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0251  */
    /* JADX WARN: Code duplicated, block: B:60:0x027e  */
    /* JADX WARN: Code duplicated, block: B:64:0x028b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlinx.coroutines.h1, kotlinx.coroutines.m1] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r15v4, types: [kotlin.coroutines.d, kotlinx.coroutines.h1] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x027e -> B:61:0x0284). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(in.swiggy.koordinates.compass.core.dataModels.b r55, kotlin.coroutines.jvm.internal.ContinuationImpl r56) {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.koordinates.compass.impl.b.d(in.swiggy.koordinates.compass.core.dataModels.b, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
