package com.mixpanel.android.sessionreplay.utils;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.utils.MPTracker$Companion$track$1", f = "MPTracker.kt", l = {GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class MPTracker$Companion$track$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23821a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f23822c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPTracker$Companion$track$1(String str, JSONObject jSONObject, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = str;
        this.f23822c = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MPTracker$Companion$track$1(this.b, this.f23822c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MPTracker$Companion$track$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f23821a;
        if (i2 == 0) {
            l.b(obj);
            a aVar = b.f23823a;
            this.f23821a = 1;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new MPTracker$Companion$sendHttpEvent$2(this.b, this.f23822c, null), this);
            if (objD != obj2) {
                objD = Unit.f87273a;
            }
            if (objD == obj2) {
                return obj2;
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
