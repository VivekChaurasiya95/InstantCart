package androidx.compose.animation;

import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f2710a;

    public g(l lVar) {
        this.f2710a = lVar;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((androidx.compose.ui.layout.y0) list.get(0)).b(i2));
            int i3 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.y0) list.get(i3)).b(i2));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i3 == size) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((androidx.compose.ui.layout.y0) list.get(0)).O(i2));
            int i3 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.y0) list.get(i3)).O(i2));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i3 == size) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        androidx.compose.ui.layout.t1 t1Var;
        int i2;
        androidx.compose.ui.layout.t1 t1Var2;
        final int i3;
        final int i4;
        int size = list.size();
        final androidx.compose.ui.layout.t1[] t1VarArr = new androidx.compose.ui.layout.t1[size];
        List list2 = list;
        int size2 = list2.size();
        long j3 = 0;
        int i5 = 0;
        while (true) {
            t1Var = null;
            i2 = 1;
            if (i5 >= size2) {
                break;
            }
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i5);
            Object objM = y0Var.m();
            i iVar = objM instanceof i ? (i) objM : null;
            if (iVar != null && ((Boolean) ((w2) iVar.b).getValue()).booleanValue()) {
                androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
                long j4 = (((long) t1VarR.b) & 4294967295L) | (((long) t1VarR.f7711a) << 32);
                t1VarArr[i5] = t1VarR;
                j3 = j4;
            }
            i5++;
        }
        int size3 = list2.size();
        for (int i6 = 0; i6 < size3; i6++) {
            androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list.get(i6);
            if (t1VarArr[i6] == null) {
                t1VarArr[i6] = y0Var2.R(j2);
            }
        }
        if (b1Var.M()) {
            i3 = (int) (j3 >> 32);
        } else {
            if (size != 0) {
                t1Var2 = t1VarArr[0];
                int i7 = size - 1;
                if (i7 != 0) {
                    int i8 = t1Var2 != null ? t1Var2.f7711a : 0;
                    if (1 <= i7) {
                        int i9 = 1;
                        while (true) {
                            androidx.compose.ui.layout.t1 t1Var3 = t1VarArr[i9];
                            int i10 = t1Var3 != null ? t1Var3.f7711a : 0;
                            if (i8 < i10) {
                                t1Var2 = t1Var3;
                                i8 = i10;
                            }
                            if (i9 == i7) {
                                break;
                            }
                            i9++;
                        }
                    }
                }
            } else {
                t1Var2 = null;
            }
            i3 = t1Var2 != null ? t1Var2.f7711a : 0;
        }
        if (b1Var.M()) {
            i4 = (int) (j3 & 4294967295L);
        } else {
            if (size != 0) {
                t1Var = t1VarArr[0];
                int i11 = size - 1;
                if (i11 != 0) {
                    int i12 = t1Var != null ? t1Var.b : 0;
                    if (1 <= i11) {
                        while (true) {
                            androidx.compose.ui.layout.t1 t1Var4 = t1VarArr[i2];
                            int i13 = t1Var4 != null ? t1Var4.b : 0;
                            if (i12 < i13) {
                                t1Var = t1Var4;
                                i12 = i13;
                            }
                            if (i2 == i11) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
            i4 = t1Var != null ? t1Var.b : 0;
        }
        if (!b1Var.M()) {
            ((w2) this.f2710a.f2805d).setValue(new androidx.compose.ui.unit.m((((long) i3) << 32) | (((long) i4) & 4294967295L)));
        }
        return b1Var.c0(i3, i4, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                for (androidx.compose.ui.layout.t1 t1Var5 : t1VarArr) {
                    if (t1Var5 != null) {
                        long jA = this.f2710a.b.a((((long) t1Var5.f7711a) << 32) | (((long) t1Var5.b) & 4294967295L), (((long) i3) << 32) | (((long) i4) & 4294967295L), LayoutDirection.Ltr);
                        s1Var.f(t1Var5, (int) (jA >> 32), (int) (jA & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                }
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((androidx.compose.ui.layout.y0) list.get(0)).y(i2));
            int i3 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.y0) list.get(i3)).y(i2));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i3 == size) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((androidx.compose.ui.layout.y0) list.get(0)).H(i2));
            int i3 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.y0) list.get(i3)).H(i2));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i3 == size) {
                        break;
                    }
                    i3++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
