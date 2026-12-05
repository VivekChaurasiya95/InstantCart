package in.swiggy.android.header_widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.t1;
import androidx.compose.runtime.u1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.header_widget.GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1", f = "GlobalPMMHeaderBridge.kt", l = {221}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/t1;", "Landroid/graphics/drawable/Drawable;", "", "<anonymous>", "(Landroidx/compose/runtime/t1;)V"}, k = 3, mv = {2, 2, 0})
final class GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1 extends SuspendLambda implements Function2<t1, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t1 f51745a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f51746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonapp_kit.feature.header.h f51748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f51749f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1(String str, in.swiggy.android.commonapp_kit.feature.header.h hVar, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51747d = str;
        this.f51748e = hVar;
        this.f51749f = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1 globalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1(this.f51747d, this.f51748e, this.f51749f, dVar);
        globalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1.f51746c = obj;
        return globalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1) create((t1) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        t1 t1Var = (t1) this.f51746c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Drawable drawable = null;
        if (i2 == 0) {
            l.b(obj);
            String strG = this.f51747d;
            if (strG != null) {
                if (StringsKt.T(strG)) {
                    strG = null;
                }
                if (strG != null) {
                    in.swiggy.android.commonapp_kit.feature.header.h hVar = this.f51748e;
                    if (hVar != null) {
                        strG = ((in.swiggy.android.discovery.viewmodels.i) hVar).g(strG);
                    }
                    this.f51746c = null;
                    this.f51745a = t1Var;
                    this.b = 1;
                    obj = f.d(this.f51749f, strG, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            ((u1) t1Var).setValue(drawable);
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        t1Var = this.f51745a;
        l.b(obj);
        drawable = (Drawable) obj;
        ((u1) t1Var).setValue(drawable);
        return Unit.f87273a;
    }
}
