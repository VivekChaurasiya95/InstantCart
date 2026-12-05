package in.swiggy.android.widget.instamart.item.kit.helpers;

import in.swiggy.android.commons.utils.w;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.instamart.item.kit.helpers.PreSelectService$togglePreSelect$1", f = "PreSelectService.kt", l = {44, SkeinParameters.PARAM_TYPE_MESSAGE, 55, 61}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PreSelectService$togglePreSelect$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f74374a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashSet f74375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set f74377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f74378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.listeners.k f74379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f74380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f74381i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreSelectService$togglePreSelect$1(Set set, String str, in.swiggy.android.imCart.listeners.k kVar, Function1 function1, l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f74377e = set;
        this.f74378f = str;
        this.f74379g = kVar;
        this.f74380h = function1;
        this.f74381i = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PreSelectService$togglePreSelect$1(this.f74377e, this.f74378f, this.f74379g, this.f74380h, this.f74381i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreSelectService$togglePreSelect$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: Exception -> 0x0036, TRY_LEAVE, TryCatch #1 {Exception -> 0x0036, blocks: (B:17:0x0032, B:33:0x007c, B:35:0x0084, B:30:0x0064), top: B:51:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00af, code lost:
    
        if (r7.s3(r8, r12) == r0) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r4;
        LinkedHashSet linkedHashSet;
        boolean z;
        boolean zBooleanValue;
        ?? r5;
        boolean z2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r1 = this.f74376d;
        Function1 function1 = this.f74380h;
        in.swiggy.android.imCart.listeners.k kVar = this.f74379g;
        Set set = this.f74377e;
        try {
            if (r1 == 0) {
                kotlin.l.b(obj);
                String str = this.f74378f;
                boolean zContains = set.contains(str);
                LinkedHashSet linkedHashSetG = zContains ? z0.g(set, str) : z0.j(set, str);
                this.f74375c = linkedHashSetG;
                this.f74374a = zContains;
                this.f74376d = 1;
                if (kVar.s3(linkedHashSetG, this) != coroutineSingletons) {
                    linkedHashSet = linkedHashSetG;
                    z = zContains;
                }
                return coroutineSingletons;
            }
            if (r1 != 1) {
                if (r1 == 2) {
                    boolean z3 = this.f74374a;
                    kotlin.l.b(obj);
                    r1 = z3;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    if (!zBooleanValue) {
                        this.f74375c = null;
                        this.f74374a = r1;
                        this.b = zBooleanValue;
                        this.f74376d = 3;
                        if (kVar.s3(set, this) != coroutineSingletons) {
                            r5 = r1;
                            z2 = zBooleanValue;
                            zBooleanValue = z2;
                            r4 = r5;
                        }
                        return coroutineSingletons;
                    }
                    r4 = r1;
                    function1.invoke(Boolean.valueOf(zBooleanValue));
                    return Unit.f87273a;
                }
                if (r1 != 3) {
                    if (r1 != 4) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                    function1.invoke(Boolean.FALSE);
                    return Unit.f87273a;
                }
                z2 = this.b;
                r4 = this.f74374a;
                try {
                    kotlin.l.b(obj);
                    r5 = r4;
                    zBooleanValue = z2;
                    r4 = r5;
                    function1.invoke(Boolean.valueOf(zBooleanValue));
                } catch (Exception e2) {
                    e = e2;
                    w.l("PreSelectService", e);
                    this.f74375c = null;
                    this.f74374a = r4;
                    this.f74376d = 4;
                }
                return Unit.f87273a;
            }
            boolean z4 = this.f74374a;
            linkedHashSet = this.f74375c;
            kotlin.l.b(obj);
            z = z4;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            PreSelectService$togglePreSelect$1$success$1 preSelectService$togglePreSelect$1$success$1 = new PreSelectService$togglePreSelect$1$success$1(this.f74381i, linkedHashSet, null);
            this.f74375c = null;
            this.f74374a = z;
            this.f74376d = 2;
            obj = n.D(dVar, preSelectService$togglePreSelect$1$success$1, this);
            r1 = z;
            if (obj != coroutineSingletons) {
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (!zBooleanValue) {
                    this.f74375c = null;
                    this.f74374a = r1;
                    this.b = zBooleanValue;
                    this.f74376d = 3;
                    if (kVar.s3(set, this) != coroutineSingletons) {
                        r5 = r1;
                        z2 = zBooleanValue;
                        zBooleanValue = z2;
                        r4 = r5;
                    }
                } else {
                    r4 = r1;
                }
                function1.invoke(Boolean.valueOf(zBooleanValue));
                return Unit.f87273a;
            }
        } catch (Exception e3) {
            e = e3;
            r4 = r1;
        }
        return coroutineSingletons;
    }
}
