package in.swiggy.android.feature.filters.viewmodel;

import androidx.compose.material.i1;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.filters.viewmodel.FiltersActivityViewModelV3$applySearchFilter$1", f = "FiltersActivityViewModelV3.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FiltersActivityViewModelV3$applySearchFilter$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f48778a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FiltersActivityViewModelV3$applySearchFilter$1(h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f48778a = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FiltersActivityViewModelV3$applySearchFilter$1(this.f48778a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FiltersActivityViewModelV3$applySearchFilter$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        d dVar;
        ObservableField observableField;
        ObservableField observableField2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h hVar = this.f48778a;
        d dVar2 = hVar.K;
        String str = (dVar2 == null || (observableField2 = dVar2.x) == null) ? null : (String) observableField2.b;
        String str2 = (String) hVar.V1.b;
        String string = str2 != null ? StringsKt.u0(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        Set setEntrySet = hVar.O.entrySet();
        setEntrySet.getClass();
        Iterator it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            entry.getClass();
            Object key = entry.getKey();
            key.getClass();
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) key;
            dVar = aVar instanceof d ? (d) aVar : null;
        } while (!Intrinsics.e((dVar == null || (observableField = dVar.x) == null) ? null : (String) observableField.b, str));
        Map.Entry entry2 = (Map.Entry) next;
        List list = entry2 != null ? (List) entry2.getValue() : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        n.w(ViewModelKt.getViewModelScope(hVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new FiltersActivityViewModelV3$applySearchFilter$1$invokeSuspend$$inlined$uiScope$1(null, hVar, arrow.core.extensions.list.functorFilter.a.a(list, new i1(string, 29))), 2);
        return Unit.f87273a;
    }
}
