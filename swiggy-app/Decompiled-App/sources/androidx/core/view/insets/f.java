package androidx.core.view.insets;

import android.graphics.RectF;
import android.view.View;
import androidx.compose.foundation.text.input.internal.n;
import androidx.core.view.j1;
import androidx.core.view.k2;
import androidx.core.view.s1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f9948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f9949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0, 0);
        this.f9949d = gVar;
        this.f9948c = new HashMap();
    }

    @Override // androidx.core.view.j1
    public final void e(s1 s1Var) {
        ArrayList arrayList = this.f9949d.b;
        if ((s1Var.f9993a.d() & 519) != 0) {
            this.f9948c.remove(s1Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) arrayList.get(size);
                int i2 = cVar.f9943e;
                boolean z = i2 > 0;
                int i3 = i2 - 1;
                cVar.f9943e = i3;
                if (z && i3 == 0) {
                    cVar.c();
                }
            }
        }
    }

    @Override // androidx.core.view.j1
    public final void f(s1 s1Var) {
        ArrayList arrayList = this.f9949d.b;
        if ((s1Var.f9993a.d() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((c) arrayList.get(size)).f9943e++;
            }
        }
    }

    @Override // androidx.core.view.j1
    public final k2 g(k2 k2Var, List list) {
        ArrayList arrayList = this.f9949d.b;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i2 = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            s1 s1Var = (s1) list.get(size);
            Integer num = (Integer) this.f9948c.get(s1Var);
            if (num != null) {
                int iIntValue = num.intValue();
                float fA = s1Var.f9993a.a();
                if ((iIntValue & 1) != 0) {
                    rectF.left = fA;
                }
                if ((iIntValue & 2) != 0) {
                    rectF.top = fA;
                }
                if ((iIntValue & 4) != 0) {
                    rectF.right = fA;
                }
                if ((iIntValue & 8) != 0) {
                    rectF.bottom = fA;
                }
                i2 |= iIntValue;
            }
        }
        androidx.core.graphics.c cVarB = androidx.core.graphics.c.b(k2Var.f9964a.g(519), k2Var.f9964a.g(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            androidx.core.graphics.c cVar2 = cVar.f9942d;
            ArrayList arrayList2 = cVar.f9940a;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                a aVar = (a) arrayList2.get(size3);
                int i3 = aVar.f9925a;
                if ((i3 & i2) != 0) {
                    b bVar = aVar.b;
                    if (!bVar.f9934d) {
                        bVar.f9934d = true;
                        androidx.work.impl.model.c cVar3 = bVar.f9939i;
                        if (cVar3 != null) {
                            ((View) cVar3.b).setVisibility(0);
                        }
                    }
                    if (i3 == 1) {
                        int i4 = cVar2.f9751a;
                        if (i4 > 0) {
                            aVar.b(cVarB.f9751a / i4);
                        }
                        aVar.a(rectF.left);
                    } else if (i3 == 2) {
                        int i5 = cVar2.b;
                        if (i5 > 0) {
                            aVar.b(cVarB.b / i5);
                        }
                        aVar.a(rectF.top);
                    } else if (i3 == 4) {
                        int i6 = cVar2.f9752c;
                        if (i6 > 0) {
                            aVar.b(cVarB.f9752c / i6);
                        }
                        aVar.a(rectF.right);
                    } else if (i3 == 8) {
                        int i7 = cVar2.f9753d;
                        if (i7 > 0) {
                            aVar.b(cVarB.f9753d / i7);
                        }
                        aVar.a(rectF.bottom);
                    }
                }
            }
        }
        return k2Var;
    }

    @Override // androidx.core.view.j1
    public final n i(s1 s1Var, n nVar) {
        if ((s1Var.f9993a.d() & 519) != 0) {
            androidx.core.graphics.c cVar = (androidx.core.graphics.c) nVar.f4810c;
            androidx.core.graphics.c cVar2 = (androidx.core.graphics.c) nVar.b;
            int i2 = cVar.f9751a != cVar2.f9751a ? 1 : 0;
            if (cVar.b != cVar2.b) {
                i2 |= 2;
            }
            if (cVar.f9752c != cVar2.f9752c) {
                i2 |= 4;
            }
            if (cVar.f9753d != cVar2.f9753d) {
                i2 |= 8;
            }
            this.f9948c.put(s1Var, Integer.valueOf(i2));
        }
        return nVar;
    }
}
