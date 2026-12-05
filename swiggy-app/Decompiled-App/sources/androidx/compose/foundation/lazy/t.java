package androidx.compose.foundation.lazy;

import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.s1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4257a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f4258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f4259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4260e;

    public /* synthetic */ t(h1 h1Var, ArrayList arrayList, List list, boolean z, int i2) {
        this.f4257a = i2;
        this.b = h1Var;
        this.f4258c = arrayList;
        this.f4259d = list;
        this.f4260e = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4257a;
        boolean z = this.f4260e;
        List list = this.f4259d;
        ArrayList arrayList = this.f4258c;
        h1 h1Var = this.b;
        s1 s1Var = (s1) obj;
        switch (i2) {
            case 0:
                s1Var.f7697a = true;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((v) arrayList.get(i3)).l(s1Var, z);
                }
                int size2 = list.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((v) list.get(i4)).l(s1Var, z);
                }
                s1Var.f7697a = false;
                h1Var.getValue();
                break;
            default:
                s1Var.f7697a = true;
                int size3 = arrayList.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    ((androidx.compose.foundation.lazy.grid.q) arrayList.get(i5)).k(s1Var, z);
                }
                int size4 = list.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    ((androidx.compose.foundation.lazy.grid.q) list.get(i6)).k(s1Var, z);
                }
                s1Var.f7697a = false;
                h1Var.getValue();
                break;
        }
        return Unit.f87273a;
    }
}
