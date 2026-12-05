package androidx.compose.ui.window;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements z0 {
    public static final b b = new b(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f8829c = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8830a;

    public /* synthetic */ b(int i2) {
        this.f8830a = i2;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        int i2 = 0;
        switch (this.f8830a) {
            case 0:
                final ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iK = 0;
                int iJ = 0;
                while (i2 < size) {
                    t1 t1VarR = ((y0) list.get(i2)).R(j2);
                    iK = Math.max(iK, t1VarR.f7711a);
                    iJ = Math.max(iJ, t1VarR.b);
                    arrayList.add(t1VarR);
                    i2++;
                }
                if (list.isEmpty()) {
                    iK = androidx.compose.ui.unit.b.k(j2);
                    iJ = androidx.compose.ui.unit.b.j(j2);
                }
                return b1Var.c0(iK, iJ, p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        s1 s1Var = (s1) obj;
                        ArrayList arrayList2 = arrayList;
                        int size2 = arrayList2.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            s1.k(s1Var, (t1) arrayList2.get(i3), 0, 0);
                        }
                        return Unit.f87273a;
                    }
                });
            default:
                int size2 = list.size();
                if (size2 == 0) {
                    return b1Var.c0(0, 0, p0.c(), AndroidPopup_androidKt$SimpleStack$1$1$1.b);
                }
                if (size2 == 1) {
                    final t1 t1VarR2 = ((y0) list.get(0)).R(j2);
                    return b1Var.c0(t1VarR2.f7711a, t1VarR2.b, p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$1$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            s1.k((s1) obj, t1VarR2, 0, 0);
                            return Unit.f87273a;
                        }
                    });
                }
                final ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                while (i2 < size3) {
                    t1 t1VarR3 = ((y0) list.get(i2)).R(j2);
                    iMax = Math.max(iMax, t1VarR3.f7711a);
                    iMax2 = Math.max(iMax2, t1VarR3.b);
                    arrayList2.add(t1VarR3);
                    i2++;
                }
                return b1Var.c0(iMax, iMax2, p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        s1 s1Var = (s1) obj;
                        ArrayList arrayList3 = arrayList2;
                        int size4 = arrayList3.size() - 1;
                        if (size4 >= 0) {
                            int i3 = 0;
                            while (true) {
                                s1.k(s1Var, (t1) arrayList3.get(i3), 0, 0);
                                if (i3 == size4) {
                                    break;
                                }
                                i3++;
                            }
                        }
                        return Unit.f87273a;
                    }
                });
        }
    }
}
