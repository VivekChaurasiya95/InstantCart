package in.swiggy.dls.do_component_kit.categoryChipsWidget;

import android.media.AudioManager;
import android.view.View;
import androidx.compose.animation.core.w1;
import defpackage.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.categoryChipsWidget.CategoryChipsWidgetKt$ManualCurvedLayout$1$1$1$1", f = "CategoryChipsWidget.kt", l = {124, 128}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CategoryChipsWidgetKt$ManualCurvedLayout$1$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82451a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f82452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f82453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f82454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AudioManager f82455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f82456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f82457h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryChipsWidgetKt$ManualCurvedLayout$1$1$1$1(List list, int i2, int i3, View view, AudioManager audioManager, List list2, int i4, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = list;
        this.f82452c = i2;
        this.f82453d = i3;
        this.f82454e = view;
        this.f82455f = audioManager;
        this.f82456g = list2;
        this.f82457h = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CategoryChipsWidgetKt$ManualCurvedLayout$1$1$1$1(this.b, this.f82452c, this.f82453d, this.f82454e, this.f82455f, this.f82456g, this.f82457h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CategoryChipsWidgetKt$ManualCurvedLayout$1$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
    
        if (androidx.compose.animation.core.b.c(r5, r6, r7, null, null, r12, 12) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f82451a;
        int i3 = this.f82452c;
        if (i2 == 0) {
            l.b(obj);
            long size = ((this.b.size() - 1) - i3) * this.f82453d;
            this.f82451a = 1;
            if (n.l(size, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        this.f82454e.performHapticFeedback(4);
        this.f82455f.playSoundEffect(8);
        androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) this.f82456g.get(i3);
        Float f2 = new Float(1.0f);
        w1 w1VarI = androidx.compose.animation.core.c.i(this.f82457h, 0, null, 6);
        this.f82451a = 2;
    }
}
