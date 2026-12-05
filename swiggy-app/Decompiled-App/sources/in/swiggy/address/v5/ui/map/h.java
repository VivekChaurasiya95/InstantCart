package in.swiggy.address.v5.ui.map;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.u;
import androidx.compose.foundation.lazy.v;
import androidx.compose.foundation.lazy.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.x;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.discovery.facets.compose.r;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.g0;
import kotlin.collections.t0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29168a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f29169c;

    public /* synthetic */ h(d0 d0Var, h1 h1Var, int i2) {
        this.f29168a = i2;
        this.b = d0Var;
        this.f29169c = h1Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x0117  */
    /* JADX WARN: Code duplicated, block: B:49:0x011c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:2: B:25:0x00c5->B:67:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer num;
        h0 h0Var;
        long j2;
        Iterator it;
        ListIterator listIterator;
        int iIntValue;
        long j3;
        Integer numValueOf;
        Object next;
        int i2 = this.f29168a;
        h1 h1Var = this.f29169c;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                return new q(d0Var.f3759e.a(), d0Var.f3764j.a(), ((Boolean) h1Var.getValue()).booleanValue());
            case 1:
                u uVarI = d0Var.i();
                z zVar = d0Var.f3759e;
                Iterator it2 = g0.G(uVarI.f4270k).iterator();
                do {
                    ListIterator listIterator2 = ((t0) it2).f87350a;
                    num = null;
                    if (listIterator2.hasPrevious()) {
                        v vVar = (v) listIterator2.previous();
                        x xVar = in.swiggy.android.compose.search.screen.v.f37435a;
                        Iterator it3 = ((List) h1Var.getValue()).iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                String str = ((h0) next).f69891d;
                                if (str == null || !str.equals(vVar.f4282k)) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        h0Var = (h0) next;
                    } else {
                        h0Var = null;
                    }
                    Integer numValueOf2 = Integer.valueOf(zVar.a());
                    Integer numValueOf3 = Integer.valueOf(zVar.b());
                    u uVarI2 = d0Var.i();
                    x xVar2 = in.swiggy.android.compose.search.screen.v.f37435a;
                    List list = (List) h1Var.getValue();
                    uVarI2.getClass();
                    list.getClass();
                    int i3 = uVarI2.f4271l;
                    j2 = ((long) i3) + ((long) (-i3));
                    long j4 = ((long) uVarI2.f4272m) - ((long) uVarI2.p);
                    it = g0.G(uVarI2.f4270k).iterator();
                    while (true) {
                        listIterator = ((t0) it).f87350a;
                        if (listIterator.hasPrevious()) {
                            v vVar2 = (v) listIterator.previous();
                            j3 = vVar2.o;
                            if (j3 >= j2 || j3 + ((long) vVar2.p) > j4) {
                                numValueOf = null;
                            } else {
                                Iterator it4 = list.iterator();
                                int i4 = 0;
                                while (true) {
                                    if (it4.hasNext()) {
                                        String str2 = ((h0) it4.next()).f69891d;
                                        if (str2 == null || !str2.equals(vVar2.f4282k)) {
                                            i4++;
                                        }
                                    } else {
                                        i4 = -1;
                                    }
                                }
                                numValueOf = Integer.valueOf(i4);
                                if (i4 < 0) {
                                    numValueOf = null;
                                }
                            }
                            if (numValueOf != null) {
                                num = numValueOf;
                            }
                        }
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    return new Triple(numValueOf2, numValueOf3, new Pair(h0Var, Integer.valueOf(iIntValue)));
                } while (h0Var == null);
                Integer numValueOf4 = Integer.valueOf(zVar.a());
                Integer numValueOf5 = Integer.valueOf(zVar.b());
                u uVarI3 = d0Var.i();
                x xVar3 = in.swiggy.android.compose.search.screen.v.f37435a;
                List list2 = (List) h1Var.getValue();
                uVarI3.getClass();
                list2.getClass();
                int i5 = uVarI3.f4271l;
                j2 = ((long) i5) + ((long) (-i5));
                long j5 = ((long) uVarI3.f4272m) - ((long) uVarI3.p);
                it = g0.G(uVarI3.f4270k).iterator();
                while (true) {
                    listIterator = ((t0) it).f87350a;
                    if (listIterator.hasPrevious()) {
                        v vVar3 = (v) listIterator.previous();
                        j3 = vVar3.o;
                        if (j3 >= j2) {
                            numValueOf = null;
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            num = numValueOf;
                        }
                    }
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                return new Triple(numValueOf4, numValueOf5, new Pair(h0Var, Integer.valueOf(iIntValue)));
            case 2:
                return new r(d0Var.f3764j.a(), in.swiggy.android.widget.discovery.facets.compose.q.k(d0Var, (List) h1Var.getValue()));
            default:
                boolean zA = d0Var.f3764j.a();
                List list3 = in.swiggy.android.widget.primary.filters.compose.l.f76400a;
                return new in.swiggy.android.widget.primary.filters.compose.a(zA, in.swiggy.android.widget.primary.filters.compose.l.o(d0Var, (List) h1Var.getValue()));
        }
    }
}
