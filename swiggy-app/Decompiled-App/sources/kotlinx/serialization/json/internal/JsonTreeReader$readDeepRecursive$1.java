package kotlinx.serialization.json.internal;

import androidx.compose.ui.node.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {113}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/b;", "", "Lkotlinx/serialization/json/l;", "it", "<anonymous>", "(Lkotlin/DeepRecursiveScope;V)Lkotlinx/serialization/json/JsonElement;"}, k = 3, mv = {2, 3, 0})
final class JsonTreeReader$readDeepRecursive$1 extends RestrictedSuspendLambda implements kotlin.jvm.functions.c {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ kotlin.b f88631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f88632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeReader$readDeepRecursive$1(t tVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f88632d = tVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        JsonTreeReader$readDeepRecursive$1 jsonTreeReader$readDeepRecursive$1 = new JsonTreeReader$readDeepRecursive$1(this.f88632d, (kotlin.coroutines.d) obj3);
        jsonTreeReader$readDeepRecursive$1.f88631c = (kotlin.b) obj;
        return jsonTreeReader$readDeepRecursive$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        t tVar = this.f88632d;
        w1 w1Var = (w1) tVar.f88683c;
        kotlin.b bVar = this.f88631c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            byte bW = w1Var.w();
            if (bW == 1) {
                return tVar.e(true);
            }
            if (bW == 0) {
                return tVar.e(false);
            }
            if (bW != 6) {
                if (bW == 8) {
                    return tVar.d();
                }
                w1.q(w1Var, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f88631c = null;
            this.b = 1;
            obj = t.a(tVar, bVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return (kotlinx.serialization.json.l) obj;
    }
}
