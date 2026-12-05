package in.swiggy.android.discovery.reorder;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.reorder.SearchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1", f = "SearchOnReorderViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SearchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42322a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f42323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f42324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f42325e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, u uVar, ArrayList arrayList, String str, boolean z) {
        super(2, dVar);
        this.b = uVar;
        this.f42323c = arrayList;
        this.f42324d = str;
        this.f42325e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1 searchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1 = new SearchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f42323c, this.f42324d, this.f42325e);
        searchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1.f42322a = obj;
        return searchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchOnReorderViewModel$filterItems$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        u uVar = this.b;
        ObservableInt observableInt = uVar.H;
        ObservableBoolean observableBoolean = uVar.t;
        ObservableArrayList observableArrayList = uVar.s;
        observableArrayList.clear();
        observableArrayList.addAll(this.f42323c);
        ObservableBoolean observableBoolean2 = uVar.G;
        observableBoolean2.f(true);
        observableBoolean2.b();
        String str = this.f42324d;
        if (str.length() <= 1 || !observableArrayList.isEmpty()) {
            observableBoolean.f(false);
        } else {
            uVar.u.f(uVar.f42357f.d(in.swiggy.android.searchcommons.l.search_no_match_found, str));
            observableBoolean.f(true);
        }
        if (this.f42325e) {
            observableInt.f(0);
            observableInt.b();
        }
        return Unit.f87273a;
    }
}
