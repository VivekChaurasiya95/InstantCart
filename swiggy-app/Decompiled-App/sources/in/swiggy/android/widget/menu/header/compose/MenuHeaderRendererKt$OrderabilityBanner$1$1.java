package in.swiggy.android.widget.menu.header.compose;

import androidx.compose.animation.core.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.header.compose.MenuHeaderRendererKt$OrderabilityBanner$1$1", f = "MenuHeaderRenderer.kt", l = {614, 623}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuHeaderRendererKt$OrderabilityBanner$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75371a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.animation.core.b f75372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f75374e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderRendererKt$OrderabilityBanner$1$1(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f75374e = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuHeaderRendererKt$OrderabilityBanner$1$1(this.f75374e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHeaderRendererKt$OrderabilityBanner$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (androidx.compose.animation.core.b.c(r6, r7, r8, null, null, r11, 12) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
    
        if (androidx.compose.animation.core.b.c(r11.f75374e, r8, r9, null, null, r11, 12) == r0) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0059 -> B:21:0x005c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        androidx.compose.animation.core.b bVar;
        int i3;
        float f2;
        MenuHeaderRendererKt$OrderabilityBanner$1$1 menuHeaderRendererKt$OrderabilityBanner$1$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f75373d;
        if (i4 == 0) {
            kotlin.l.b(obj);
            i2 = 11;
            bVar = this.f75374e;
            i3 = 0;
            if (i3 >= i2) {
                MenuHeaderRendererKt$OrderabilityBanner$1$1 menuHeaderRendererKt$OrderabilityBanner$1$2 = this;
                Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI = androidx.compose.animation.core.c.i(500, 0, null, 6);
                menuHeaderRendererKt$OrderabilityBanner$1$2.f75372c = null;
                menuHeaderRendererKt$OrderabilityBanner$1$2.f75373d = 2;
            } else {
                if (i3 % 2 == 0) {
                    f2 = -10.0f;
                } else {
                    f2 = 10.0f;
                }
                Float f4 = new Float(f2);
                w1 w1VarI2 = androidx.compose.animation.core.c.i(1000, 0, null, 6);
                this.f75372c = bVar;
                this.f75371a = i2;
                this.b = i3;
                this.f75373d = 1;
                menuHeaderRendererKt$OrderabilityBanner$1$1 = this;
            }
            return coroutineSingletons;
        }
        if (i4 == 1) {
            i3 = this.b;
            int i5 = this.f75371a;
            androidx.compose.animation.core.b bVar2 = this.f75372c;
            kotlin.l.b(obj);
            menuHeaderRendererKt$OrderabilityBanner$1$1 = this;
            i2 = i5;
            bVar = bVar2;
            i3++;
            this = menuHeaderRendererKt$OrderabilityBanner$1$1;
            if (i3 >= i2) {
                MenuHeaderRendererKt$OrderabilityBanner$1$1 menuHeaderRendererKt$OrderabilityBanner$1$3 = this;
                Float f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI3 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                menuHeaderRendererKt$OrderabilityBanner$1$3.f75372c = null;
                menuHeaderRendererKt$OrderabilityBanner$1$3.f75373d = 2;
            } else {
                if (i3 % 2 == 0) {
                    f2 = -10.0f;
                } else {
                    f2 = 10.0f;
                }
                Float f6 = new Float(f2);
                w1 w1VarI4 = androidx.compose.animation.core.c.i(1000, 0, null, 6);
                this.f75372c = bVar;
                this.f75371a = i2;
                this.b = i3;
                this.f75373d = 1;
                menuHeaderRendererKt$OrderabilityBanner$1$1 = this;
            }
            return coroutineSingletons;
        }
        if (i4 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        return Unit.f87273a;
    }
}
