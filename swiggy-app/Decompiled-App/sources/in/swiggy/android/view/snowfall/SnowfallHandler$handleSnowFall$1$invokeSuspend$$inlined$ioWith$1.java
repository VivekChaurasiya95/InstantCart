package in.swiggy.android.view.snowfall;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.b0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.view.snowfall.SnowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1", f = "SnowfallHandler.kt", l = {81, 87, 89}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class SnowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68306a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f68307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f68308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f68309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f68310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68311g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1(b0 b0Var, d dVar, String str, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f68307c = str;
        this.f68308d = dVar;
        this.f68309e = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SnowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1 snowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1(this.f68309e, this.f68308d, this.f68307c, dVar);
        snowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1.b = obj;
        return snowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnowfallHandler$handleSnowFall$1$invokeSuspend$$inlined$ioWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ba A[PHI: r9 r11
  0x00ba: PHI (r9v1 int) = (r9v0 int), (r9v0 int), (r9v0 int), (r9v3 int) binds: [B:17:0x0059, B:21:0x0063, B:25:0x006f, B:34:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x00ba: PHI (r11v4 in.swiggy.android.view.snowfall.c) = 
  (r11v0 in.swiggy.android.view.snowfall.c)
  (r11v0 in.swiggy.android.view.snowfall.c)
  (r11v0 in.swiggy.android.view.snowfall.c)
  (r11v6 in.swiggy.android.view.snowfall.c)
 binds: [B:17:0x0059, B:21:0x0063, B:25:0x006f, B:34:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
    
        if (kotlinx.coroutines.n.D(r14, r2, r13) == r0) goto L49;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        c cVar;
        c cVar2;
        int i2;
        long j2;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f68306a;
        b0 b0Var = this.f68309e;
        d dVar = this.f68308d;
        int i5 = 0;
        if (i4 != 0) {
            if (i4 == 1) {
                i2 = this.f68311g;
                cVar2 = this.f68310f;
                l.b(obj);
            } else if (i4 == 2) {
                i3 = this.f68311g;
                l.b(obj);
                CoroutineContext coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2(null, dVar, b0Var);
                this.b = null;
                this.f68310f = null;
                this.f68311g = i3;
                this.f68306a = 3;
            } else {
                if (i4 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            String str = this.f68307c;
            aVar.getClass();
            cVar = (c) aVar.b(str, c.Companion.serializer());
        } catch (Exception unused) {
            cVar = new c();
        }
        cVar2 = cVar;
        if (cVar2.f68328a) {
            in.swiggy.android.apputils.bottombar.d dVar2 = dVar.f68332d;
            if (dVar2 == null) {
                Intrinsics.l("dynamicBottomBarHelper");
                throw null;
            }
            if (dVar2.e()) {
                SharedPreferences sharedPreferences = dVar.b;
                if (sharedPreferences == null) {
                    Intrinsics.l("mSharedPreferences");
                    throw null;
                }
                if (sharedPreferences.getInt("shown_count", 0) < cVar2.f68329c) {
                    CoroutineContext coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$1 snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$1 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$1(null, dVar, b0Var);
                    this.b = null;
                    this.f68310f = cVar2;
                    this.f68311g = 0;
                    this.f68306a = 1;
                    if (n.D(coroutineContextQ2, snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$1, this) != coroutineSingletons) {
                        i2 = 0;
                    }
                } else {
                    j2 = ((long) cVar2.b) * 1000;
                    this.b = null;
                    this.f68310f = null;
                    this.f68311g = i5;
                    this.f68306a = 2;
                    if (n.l(j2, this) != coroutineSingletons) {
                        i3 = i5;
                        CoroutineContext coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$3 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2(null, dVar, b0Var);
                        this.b = null;
                        this.f68310f = null;
                        this.f68311g = i3;
                        this.f68306a = 3;
                    }
                }
            } else {
                j2 = ((long) cVar2.b) * 1000;
                this.b = null;
                this.f68310f = null;
                this.f68311g = i5;
                this.f68306a = 2;
                if (n.l(j2, this) != coroutineSingletons) {
                    i3 = i5;
                    CoroutineContext coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                    SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$4 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2(null, dVar, b0Var);
                    this.b = null;
                    this.f68310f = null;
                    this.f68311g = i3;
                    this.f68306a = 3;
                }
            }
        } else {
            j2 = ((long) cVar2.b) * 1000;
            this.b = null;
            this.f68310f = null;
            this.f68311g = i5;
            this.f68306a = 2;
            if (n.l(j2, this) != coroutineSingletons) {
                i3 = i5;
                CoroutineContext coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$5 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2(null, dVar, b0Var);
                this.b = null;
                this.f68310f = null;
                this.f68311g = i3;
                this.f68306a = 3;
            }
        }
        return coroutineSingletons;
        SharedPreferences sharedPreferences2 = dVar.b;
        if (sharedPreferences2 == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        int i6 = sharedPreferences2.getInt("shown_count", 0);
        SharedPreferences sharedPreferences3 = dVar.b;
        if (sharedPreferences3 == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        sharedPreferences3.edit().putInt("shown_count", i6 + 1).apply();
        i5 = i2;
        j2 = ((long) cVar2.b) * 1000;
        this.b = null;
        this.f68310f = null;
        this.f68311g = i5;
        this.f68306a = 2;
        if (n.l(j2, this) != coroutineSingletons) {
            i3 = i5;
            CoroutineContext coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
            SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2 snowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$6 = new SnowfallHandler$handleSnowFall$1$invokeSuspend$lambda$0$$inlined$uiWith$2(null, dVar, b0Var);
            this.b = null;
            this.f68310f = null;
            this.f68311g = i3;
            this.f68306a = 3;
        }
        return coroutineSingletons;
    }
}
