package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9940a = new ArrayList();
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.core.graphics.c f9941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.core.graphics.c f9942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9944f;

    public c(g gVar, ArrayList arrayList) {
        androidx.core.graphics.c cVar = androidx.core.graphics.c.f9750e;
        this.f9941c = cVar;
        this.f9942d = cVar;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = gVar.b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            androidx.core.graphics.c cVar2 = gVar.f9951c;
            androidx.core.graphics.c cVar3 = gVar.f9952d;
            this.f9941c = cVar2;
            this.f9942d = cVar3;
            c();
            b(gVar.f9953e);
        }
        this.b = gVar;
    }

    public final void a(List list, boolean z) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = (a) list.get(i2);
            aVar.getClass();
            if (true == z) {
                c cVar = aVar.f9928e;
                if (cVar != null) {
                    throw new IllegalStateException(aVar + " is already controlled by " + cVar);
                }
                aVar.f9928e = this;
                this.f9940a.add(aVar);
            }
        }
    }

    public final void b(int i2) {
        ArrayList arrayList = this.f9940a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (!aVar.f9930g) {
                ColorDrawable colorDrawable = aVar.f9929f;
                if (aVar.f9931h != i2) {
                    aVar.f9931h = i2;
                    colorDrawable.setColor(i2);
                    b bVar = aVar.b;
                    bVar.f9935e = colorDrawable;
                    androidx.work.impl.model.c cVar = bVar.f9939i;
                    if (cVar != null) {
                        ((View) cVar.b).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i2;
        androidx.core.graphics.c cVarC;
        ArrayList arrayList = this.f9940a;
        androidx.core.graphics.c cVar = androidx.core.graphics.c.f9750e;
        androidx.core.graphics.c cVarA = cVar;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            androidx.core.graphics.c cVar2 = this.f9941c;
            androidx.core.graphics.c cVar3 = this.f9942d;
            aVar.f9926c = cVar2;
            b bVar = aVar.b;
            aVar.f9927d = cVar3;
            if (!bVar.f9933c.equals(cVarA)) {
                bVar.f9933c = cVarA;
                androidx.work.impl.model.c cVar4 = bVar.f9939i;
                if (cVar4 != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cVar4.f12620a;
                    layoutParams.leftMargin = cVarA.f9751a;
                    layoutParams.topMargin = cVarA.b;
                    layoutParams.rightMargin = cVarA.f9752c;
                    layoutParams.bottomMargin = cVarA.f9753d;
                    ((View) cVar4.b).setLayoutParams(layoutParams);
                }
            }
            int i3 = aVar.f9925a;
            if (i3 == 1) {
                i2 = aVar.f9926c.f9751a;
                int i4 = aVar.f9927d.f9751a;
                if (bVar.f9932a != i4) {
                    bVar.f9932a = i4;
                    androidx.work.impl.model.c cVar5 = bVar.f9939i;
                    if (cVar5 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) cVar5.f12620a;
                        layoutParams2.width = i4;
                        ((View) cVar5.b).setLayoutParams(layoutParams2);
                    }
                }
                cVarC = androidx.core.graphics.c.c(i2, 0, 0, 0);
            } else if (i3 == 2) {
                i2 = aVar.f9926c.b;
                int i5 = aVar.f9927d.b;
                if (bVar.b != i5) {
                    bVar.b = i5;
                    androidx.work.impl.model.c cVar6 = bVar.f9939i;
                    if (cVar6 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) cVar6.f12620a;
                        layoutParams3.height = i5;
                        ((View) cVar6.b).setLayoutParams(layoutParams3);
                    }
                }
                cVarC = androidx.core.graphics.c.c(0, i2, 0, 0);
            } else if (i3 == 4) {
                i2 = aVar.f9926c.f9752c;
                int i6 = aVar.f9927d.f9752c;
                if (bVar.f9932a != i6) {
                    bVar.f9932a = i6;
                    androidx.work.impl.model.c cVar7 = bVar.f9939i;
                    if (cVar7 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) cVar7.f12620a;
                        layoutParams4.width = i6;
                        ((View) cVar7.b).setLayoutParams(layoutParams4);
                    }
                }
                cVarC = androidx.core.graphics.c.c(0, 0, i2, 0);
            } else if (i3 != 8) {
                cVarC = cVar;
                i2 = 0;
            } else {
                i2 = aVar.f9926c.f9753d;
                int i7 = aVar.f9927d.f9753d;
                if (bVar.b != i7) {
                    bVar.b = i7;
                    androidx.work.impl.model.c cVar8 = bVar.f9939i;
                    if (cVar8 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) cVar8.f12620a;
                        layoutParams5.height = i7;
                        ((View) cVar8.b).setLayoutParams(layoutParams5);
                    }
                }
                cVarC = androidx.core.graphics.c.c(0, 0, 0, i2);
            }
            boolean z = i2 > 0;
            if (bVar.f9934d != z) {
                bVar.f9934d = z;
                androidx.work.impl.model.c cVar9 = bVar.f9939i;
                if (cVar9 != null) {
                    ((View) cVar9.b).setVisibility(z ? 0 : 4);
                }
            }
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            aVar.a(i2 > 0 ? 1.0f : 0.0f);
            if (i2 > 0) {
                f2 = 1.0f;
            }
            aVar.b(f2);
            cVarA = androidx.core.graphics.c.a(cVarA, cVarC);
        }
    }
}
