package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", f = "AndroidPlatformTextInputSession.android.kt", l = {184}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/s1;", "methodSession", "", "<anonymous>", "(Landroidx/compose/ui/platform/s1;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
final class AndroidPlatformTextInputSession$startInputMethod$3 extends SuspendLambda implements Function2<s1, kotlin.coroutines.d<?>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7940a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0 f7941c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPlatformTextInputSession$startInputMethod$3(i0 i0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f7941c = i0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AndroidPlatformTextInputSession$startInputMethod$3 androidPlatformTextInputSession$startInputMethod$3 = new AndroidPlatformTextInputSession$startInputMethod$3(this.f7941c, dVar);
        androidPlatformTextInputSession$startInputMethod$3.b = obj;
        return androidPlatformTextInputSession$startInputMethod$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidPlatformTextInputSession$startInputMethod$3) create((s1) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f7940a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            final s1 s1Var = (s1) this.b;
            this.b = s1Var;
            this.f7940a = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(this));
            mVar.t();
            final i0 i0Var = this.f7941c;
            androidx.compose.ui.text.input.z zVar = i0Var.b;
            androidx.compose.ui.text.input.t tVar = zVar.f8542a;
            tVar.a();
            zVar.b.set(new androidx.compose.ui.text.input.f0(zVar, tVar));
            mVar.v(new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    androidx.compose.foundation.text.input.internal.u uVar;
                    s1 s1Var2 = s1Var;
                    synchronized (s1Var2.f8130c) {
                        try {
                            s1Var2.f8132e = true;
                            androidx.compose.runtime.collection.c cVar = s1Var2.f8131d;
                            Object[] objArr = cVar.f6310a;
                            int i3 = cVar.f6311c;
                            for (int i4 = 0; i4 < i3; i4++) {
                                androidx.compose.ui.text.input.n nVar = (androidx.compose.ui.text.input.n) ((androidx.compose.ui.node.e2) objArr[i4]).get();
                                if (nVar != null && (uVar = nVar.b) != null) {
                                    uVar.closeConnection();
                                    nVar.b = null;
                                }
                            }
                            s1Var2.f8131d.g();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    androidx.compose.ui.text.input.z zVar2 = i0Var.b;
                    zVar2.b.set(null);
                    zVar2.f8542a.b();
                    return Unit.f87273a;
                }
            });
            if (mVar.s() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}
