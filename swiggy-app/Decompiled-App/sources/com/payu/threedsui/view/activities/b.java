package com.payu.threedsui.view.activities;

import android.content.Intent;
import android.os.Bundle;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25304a;
    public final /* synthetic */ FallbackActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f25305c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FallbackActivity fallbackActivity, kotlin.coroutines.d dVar, boolean z) {
        super(2, dVar);
        this.b = fallbackActivity;
        this.f25305c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new b(this.b, dVar, this.f25305c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (kotlinx.coroutines.n.D(r11, r1, r10) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Bundle extras;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f25304a;
        FallbackActivity fallbackActivity = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        Intent intent = fallbackActivity.getIntent();
        long j2 = (intent == null || (extras = intent.getExtras()) == null) ? 0 : extras.getInt(APIConstants.MERCHANT_RESPONSE_TIMEOUT);
        if (j2 > 0) {
            this.f25304a = 1;
            if (n.l(j2, this) != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = m.f88127a.f87714d;
        a aVar = new a(fallbackActivity, null, this.f25305c);
        this.f25304a = 2;
    }
}
