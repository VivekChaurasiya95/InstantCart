package in.swiggy.dls.do_component_kit.categoryChipsWidget;

import android.media.AudioManager;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.k0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.ranges.r;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.categoryChipsWidget.CategoryChipsWidgetKt$ManualCurvedLayout$1$1", f = "CategoryChipsWidget.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CategoryChipsWidgetKt$ManualCurvedLayout$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f82445a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f82446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f82447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AudioManager f82448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f82449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f82450g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryChipsWidgetKt$ManualCurvedLayout$1$1(List list, int i2, View view, AudioManager audioManager, List list2, int i3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = list;
        this.f82446c = i2;
        this.f82447d = view;
        this.f82448e = audioManager;
        this.f82449f = list2;
        this.f82450g = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        CategoryChipsWidgetKt$ManualCurvedLayout$1$1 categoryChipsWidgetKt$ManualCurvedLayout$1$1 = new CategoryChipsWidgetKt$ManualCurvedLayout$1$1(this.b, this.f82446c, this.f82447d, this.f82448e, this.f82449f, this.f82450g, dVar);
        categoryChipsWidgetKt$ManualCurvedLayout$1$1.f82445a = obj;
        return categoryChipsWidgetKt$ManualCurvedLayout$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CategoryChipsWidgetKt$ManualCurvedLayout$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f82445a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Iterator it = r.i(a0.h(this.b)).iterator();
        while (it.hasNext()) {
            n.w(d0Var, null, null, new CategoryChipsWidgetKt$ManualCurvedLayout$1$1$1$1(this.b, ((k0) it).nextInt(), this.f82446c, this.f82447d, this.f82448e, this.f82449f, this.f82450g, null), 3);
        }
        return Unit.f87273a;
    }
}
