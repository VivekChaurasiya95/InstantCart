package in.swiggy.android.compose.search.result.filters;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.filters.SearchMoreFilterChipKt$SearchMoreFilterChip$3$1", f = "SearchMoreFilterChip.kt", l = {260}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchMoreFilterChipKt$SearchMoreFilterChip$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36634a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f36635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f36636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f36637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f36638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f36639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f36640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f36641i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(boolean z, b bVar, h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, h1 h1Var5, h1 h1Var6, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f36635c = bVar;
        this.f36636d = h1Var;
        this.f36637e = h1Var2;
        this.f36638f = h1Var3;
        this.f36639g = h1Var4;
        this.f36640h = h1Var5;
        this.f36641i = h1Var6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchMoreFilterChipKt$SearchMoreFilterChip$3$1(this.b, this.f36635c, this.f36636d, this.f36637e, this.f36638f, this.f36639g, this.f36640h, this.f36641i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchMoreFilterChipKt$SearchMoreFilterChip$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36634a;
        h1 h1Var = this.f36637e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.b && this.f36635c == null && ((Boolean) this.f36636d.getValue()).booleanValue() && !((Boolean) h1Var.getValue()).booleanValue() && !((Boolean) this.f36638f.getValue()).booleanValue()) {
                this.f36634a = 1;
                if (kotlinx.coroutines.n.l(200L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        if (((Boolean) ((Function0) this.f36639g.getValue()).invoke()).booleanValue() && !((Boolean) h1Var.getValue()).booleanValue()) {
            h1 h1Var2 = this.f36640h;
            if (((Boolean) h1Var2.getValue()).booleanValue()) {
                ((Function0) this.f36641i.getValue()).invoke();
            } else {
                h1Var2.setValue(Boolean.TRUE);
            }
        }
        return Unit.f87273a;
    }
}
