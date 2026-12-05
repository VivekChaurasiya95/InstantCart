package com.swiggy.android.dw.renderer.view.ui.behaviour;

import android.view.View;
import defpackage.e;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.view.ui.behaviour.AnchorEmitter$schedule$1", f = "AnchorEmitter.kt", l = {47}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AnchorEmitter$schedule$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f25703a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f25706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f25707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f25708g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorEmitter$schedule$1(a aVar, View view, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f25707f = aVar;
        this.f25708g = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AnchorEmitter$schedule$1 anchorEmitter$schedule$1 = new AnchorEmitter$schedule$1(this.f25707f, this.f25708g, dVar);
        anchorEmitter$schedule$1.f25706e = obj;
        return anchorEmitter$schedule$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnchorEmitter$schedule$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    /* JADX WARN: Code duplicated, block: B:13:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004a -> B:14:0x004d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j2;
        int[] iArr;
        int i2;
        a aVar = this.f25707f;
        Function1 function1 = aVar.f25712c;
        d0 d0Var = (d0) this.f25706e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f25705d;
        View view = this.f25708g;
        if (i3 == 0) {
            l.b(obj);
            j2 = 0;
            iArr = (int[]) function1.invoke(view);
            i2 = 0;
            if (n.u(d0Var)) {
                return Unit.f87273a;
            }
            this.f25706e = d0Var;
            this.f25703a = iArr;
            this.b = i2;
            this.f25704c = j2;
            this.f25705d = 1;
            if (n.l(16L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = this.f25704c;
            i2 = this.b;
            iArr = this.f25703a;
            l.b(obj);
        }
        j2 += 16;
        if (!((Boolean) aVar.b.invoke(view)).booleanValue()) {
            aVar.a();
            return Unit.f87273a;
        }
        int[] iArr2 = (int[]) function1.invoke(view);
        if (Arrays.equals(iArr2, iArr)) {
            in.swiggy.android.feature.logout.a.g(i2);
            i2++;
        } else {
            i2 = 0;
            iArr = iArr2;
        }
        if (i2 < 1 || j2 >= 1500) {
            aVar.f25711a.invoke(view);
            aVar.a();
            return Unit.f87273a;
        }
        if (n.u(d0Var)) {
            return Unit.f87273a;
        }
        this.f25706e = d0Var;
        this.f25703a = iArr;
        this.b = i2;
        this.f25704c = j2;
        this.f25705d = 1;
        if (n.l(16L, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        j2 += 16;
        if (!((Boolean) aVar.b.invoke(view)).booleanValue()) {
            aVar.a();
            return Unit.f87273a;
        }
        int[] iArr3 = (int[]) function1.invoke(view);
        if (Arrays.equals(iArr3, iArr)) {
            in.swiggy.android.feature.logout.a.g(i2);
            i2++;
        } else {
            i2 = 0;
            iArr = iArr3;
        }
        if (i2 < 1) {
        }
        aVar.f25711a.invoke(view);
        aVar.a();
        return Unit.f87273a;
    }
}
