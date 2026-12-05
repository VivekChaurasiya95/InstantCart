package androidx.compose.foundation.interaction;

import androidx.compose.runtime.h1;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3504a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f3505c;

    public /* synthetic */ d(ArrayList arrayList, h1 h1Var, int i2) {
        this.f3504a = i2;
        this.b = arrayList;
        this.f3505c = h1Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f3504a;
        h1 h1Var = this.f3505c;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) obj;
                if (kVar instanceof b) {
                    arrayList.add(kVar);
                } else if (kVar instanceof c) {
                    arrayList.remove(((c) kVar).f3503a);
                } else if (kVar instanceof a) {
                    arrayList.remove(((a) kVar).f3502a);
                }
                h1Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                k kVar2 = (k) obj;
                if (kVar2 instanceof f) {
                    arrayList.add(kVar2);
                } else if (kVar2 instanceof g) {
                    arrayList.remove(((g) kVar2).f3506a);
                }
                h1Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                k kVar3 = (k) obj;
                if (kVar3 instanceof n) {
                    arrayList.add(kVar3);
                } else if (kVar3 instanceof o) {
                    arrayList.remove(((o) kVar3).f3511a);
                } else if (kVar3 instanceof m) {
                    arrayList.remove(((m) kVar3).f3509a);
                }
                h1Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return Unit.f87273a;
    }
}
