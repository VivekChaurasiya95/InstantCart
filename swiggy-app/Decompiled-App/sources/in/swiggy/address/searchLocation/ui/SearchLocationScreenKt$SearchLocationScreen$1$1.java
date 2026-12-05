package in.swiggy.address.searchLocation.ui;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.searchLocation.ui.SearchLocationScreenKt$SearchLocationScreen$1$1", f = "SearchLocationScreen.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLocationScreenKt$SearchLocationScreen$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f28630a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28631c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLocationScreenKt$SearchLocationScreen$1$1(Context context, int i2, int i3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f28630a = context;
        this.b = i2;
        this.f28631c = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLocationScreenKt$SearchLocationScreen$1$1(this.f28630a, this.b, this.f28631c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLocationScreenKt$SearchLocationScreen$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
        Context context = this.f28630a;
        coil.g gVarA = coil.a.a(context);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            coil.request.k kVarG = in.swiggy.android.menupage.fragment.g.g(this.b, this.f28631c, context, (String) it.next());
            if (kVarG != null) {
                gVarA.b(kVarG);
            }
        }
        return Unit.f87273a;
    }
}
