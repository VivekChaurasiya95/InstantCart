package com.swiggy.android.dw.state;

import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.state.StateManagerKt$manageState$inputs$1", f = "StateManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/swiggy/android/dw/state/j;", "widgetState", "", "selectedTheme", "Lcom/swiggy/android/dw/schema/model/v2/SystemTheme;", "appearance", "Lcom/swiggy/android/dw/state/g;", "<anonymous>", "(Lcom/swiggy/android/dw/state/j;Ljava/lang/String;Lcom/swiggy/android/dw/schema/model/v2/SystemTheme;)Lcom/swiggy/android/dw/state/g;"}, k = 3, mv = {2, 2, 0})
final class StateManagerKt$manageState$inputs$1 extends SuspendLambda implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ j f26313a;
    public /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ SystemTheme f26314c;

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        StateManagerKt$manageState$inputs$1 stateManagerKt$manageState$inputs$1 = new StateManagerKt$manageState$inputs$1(4, (kotlin.coroutines.d) obj4);
        stateManagerKt$manageState$inputs$1.f26313a = (j) obj;
        stateManagerKt$manageState$inputs$1.b = (String) obj2;
        stateManagerKt$manageState$inputs$1.f26314c = (SystemTheme) obj3;
        return stateManagerKt$manageState$inputs$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        j jVar = this.f26313a;
        String str = this.b;
        SystemTheme systemTheme = this.f26314c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return new g(jVar, str, systemTheme);
    }
}
