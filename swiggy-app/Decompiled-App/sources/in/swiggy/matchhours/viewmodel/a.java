package in.swiggy.matchhours.viewmodel;

import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.deal.and.offer.compose.kit.c;
import in.swiggy.matchhours.data.ObserveState;
import in.swiggy.matchhours.utils.g;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85330a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f85331c;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f85330a = i2;
        this.b = obj;
        this.f85331c = obj2;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, d dVar) {
        int i2 = this.f85330a;
        Object obj2 = this.f85331c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ObserveState observeState = (ObserveState) obj;
                b bVar = (b) obj3;
                if (observeState == ObserveState.TRUE && ((Boolean) bVar.f85342l.invoke(g.f85316a)).booleanValue()) {
                    ((Function0) obj2).invoke();
                } else if (observeState == ObserveState.RESET && bVar.p != null) {
                    bVar.n();
                }
                break;
            default:
                c cVar = (c) CollectionsKt.W(((Number) obj).intValue(), (List) obj3);
                if (cVar != null) {
                    ((y) obj2).f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.d(cVar.f70088a));
                }
                break;
        }
        return Unit.f87273a;
    }
}
