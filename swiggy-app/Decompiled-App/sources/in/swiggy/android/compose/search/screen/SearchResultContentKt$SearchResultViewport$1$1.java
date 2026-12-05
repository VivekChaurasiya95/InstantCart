package in.swiggy.android.compose.search.screen;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import in.swiggy.android.compose.search.core.j0;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchResultContentKt$SearchResultViewport$1$1", f = "SearchResultContent.kt", l = {314, 317, 321}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultContentKt$SearchResultViewport$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h0 f37246a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f37248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f37249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f37250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.f0 f37251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f37252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f37253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f37254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h1 f37255k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultContentKt$SearchResultViewport$1$1(h0 h0Var, y2 y2Var, boolean z, in.swiggy.android.compose.search.result.f0 f0Var, androidx.compose.foundation.lazy.d0 d0Var, int i2, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f37248d = h0Var;
        this.f37249e = y2Var;
        this.f37250f = z;
        this.f37251g = f0Var;
        this.f37252h = d0Var;
        this.f37253i = i2;
        this.f37254j = h1Var;
        this.f37255k = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultContentKt$SearchResultViewport$1$1(this.f37248d, this.f37249e, this.f37250f, this.f37251g, this.f37252h, this.f37253i, this.f37254j, this.f37255k, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultContentKt$SearchResultViewport$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        in.swiggy.android.compose.search.result.f0 f0Var;
        int i2;
        h0 h0Var2;
        int iIntValue;
        int i3;
        h0 h0Var3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f37247c;
        androidx.compose.foundation.lazy.d0 d0Var = this.f37252h;
        h1 h1Var = this.f37254j;
        if (i4 != 0) {
            if (i4 == 1) {
                i2 = this.b;
                h0Var = this.f37246a;
                kotlin.l.b(obj);
            } else {
                if (i4 == 2) {
                    i2 = this.b;
                    h0Var2 = this.f37246a;
                    kotlin.l.b(obj);
                    iIntValue = ((Number) obj).intValue();
                    androidx.compose.runtime.x xVar = v.f37435a;
                    if (CollectionsKt.W(i2, (List) h1Var.getValue()) != h0Var2) {
                        return Unit.f87273a;
                    }
                    i3 = (-(this.f37253i - iIntValue)) / 2;
                    this.f37246a = h0Var2;
                    this.b = i2;
                    this.f37247c = 3;
                    if (d0Var.k(i2, i3, this) != coroutineSingletons) {
                        h0Var3 = h0Var2;
                    }
                    return coroutineSingletons;
                }
                if (i4 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                h0Var3 = this.f37246a;
                kotlin.l.b(obj);
            }
            androidx.compose.runtime.x xVar2 = v.f37435a;
            ((Function1) this.f37255k.getValue()).invoke(new j0(h0Var3));
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        h0Var = this.f37248d;
        if (h0Var == null) {
            return Unit.f87273a;
        }
        if (!((Boolean) this.f37249e.getValue()).booleanValue() || !this.f37250f || (f0Var = this.f37251g) == null || f0Var.f36595f) {
            return Unit.f87273a;
        }
        androidx.compose.runtime.x xVar3 = v.f37435a;
        Iterator it = ((List) h1Var.getValue()).iterator();
        int i5 = 0;
        while (true) {
            if (!it.hasNext()) {
                i5 = -1;
                break;
            }
            if (((h0) it.next()) == h0Var) {
                break;
            }
            i5++;
        }
        if (i5 < 0) {
            return Unit.f87273a;
        }
        this.f37246a = h0Var;
        this.b = i5;
        this.f37247c = 1;
        androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
        if (d0Var.k(i5, 0, this) != coroutineSingletons) {
            i2 = i5;
        }
        return coroutineSingletons;
        kotlinx.coroutines.flow.s sVar = new kotlinx.coroutines.flow.s(androidx.compose.runtime.t.y(new in.swiggy.android.accounts.components.ui.screen.n(d0Var, i2, 1)), 1);
        this.f37246a = h0Var;
        this.b = i2;
        this.f37247c = 2;
        obj = kotlinx.coroutines.flow.i.k(sVar, this);
        if (obj != coroutineSingletons) {
            h0Var2 = h0Var;
            iIntValue = ((Number) obj).intValue();
            androidx.compose.runtime.x xVar4 = v.f37435a;
            if (CollectionsKt.W(i2, (List) h1Var.getValue()) != h0Var2) {
                return Unit.f87273a;
            }
            i3 = (-(this.f37253i - iIntValue)) / 2;
            this.f37246a = h0Var2;
            this.b = i2;
            this.f37247c = 3;
            if (d0Var.k(i2, i3, this) != coroutineSingletons) {
                h0Var3 = h0Var2;
                androidx.compose.runtime.x xVar5 = v.f37435a;
                ((Function1) this.f37255k.getValue()).invoke(new j0(h0Var3));
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }
}
