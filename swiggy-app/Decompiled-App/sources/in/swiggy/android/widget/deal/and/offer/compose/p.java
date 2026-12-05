package in.swiggy.android.widget.deal.and.offer.compose;

import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.deal.and.offer.compose.kit.t;
import in.swiggy.android.widget.deal.and.offer.compose.kit.u;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70192a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f70193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f70194d;

    public /* synthetic */ p(ArrayList arrayList, y yVar, t tVar, int i2) {
        this.f70192a = i2;
        this.b = arrayList;
        this.f70193c = yVar;
        this.f70194d = tVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f70192a;
        t tVar = this.f70194d;
        y yVar = this.f70193c;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                u uVar = (u) CollectionsKt.W(((Number) obj).intValue(), arrayList);
                if (uVar != null) {
                    yVar.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.i(tVar.f70155a, uVar.f70158a));
                }
                break;
            default:
                u uVar2 = (u) CollectionsKt.W(((Number) obj).intValue(), arrayList);
                if (uVar2 != null) {
                    yVar.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.i(tVar.f70155a, uVar2.f70158a));
                }
                break;
        }
        return Unit.f87273a;
    }
}
