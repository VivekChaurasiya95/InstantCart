package in.swiggy.android.commonsui.inflater;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.sync.f;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.inflater.BackgroundInflater$inflate$2", f = "SwiggyAsyncLayoutInflater.kt", l = {163}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroid/view/View;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroid/view/View;"}, k = 3, mv = {2, 2, 0})
final class BackgroundInflater$inflate$2 extends SuspendLambda implements Function2<d0, d<? super View>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f32276a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f32277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f32280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f32281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f32282h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundInflater$inflate$2(a aVar, int i2, ViewGroup viewGroup, d dVar) {
        super(2, dVar);
        this.f32280f = aVar;
        this.f32281g = i2;
        this.f32282h = viewGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new BackgroundInflater$inflate$2(this.f32280f, this.f32281g, this.f32282h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundInflater$inflate$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar;
        a aVar;
        ViewGroup viewGroup;
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f32279e;
        View viewInflate = null;
        if (i3 == 0) {
            l.b(obj);
            f fVar2 = a.b;
            this.f32276a = fVar2;
            a aVar2 = this.f32280f;
            this.b = aVar2;
            ViewGroup viewGroup2 = this.f32282h;
            this.f32277c = viewGroup2;
            int i4 = this.f32281g;
            this.f32278d = i4;
            this.f32279e = 1;
            if (fVar2.b(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar = fVar2;
            aVar = aVar2;
            viewGroup = viewGroup2;
            i2 = i4;
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.f32278d;
            viewGroup = this.f32277c;
            aVar = this.b;
            fVar = this.f32276a;
            l.b(obj);
        }
        try {
            try {
                viewInflate = LayoutInflater.from(aVar.f32291a).inflate(i2, viewGroup, false);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return viewInflate;
        } finally {
            fVar.f();
        }
    }
}
