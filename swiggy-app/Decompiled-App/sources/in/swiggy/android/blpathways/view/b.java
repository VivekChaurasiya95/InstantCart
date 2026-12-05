package in.swiggy.android.blpathways.view;

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30683a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f30683a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.Throwable] */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f30683a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = AdaptiveBlPathwaysTabRow.o;
                ((l) obj).invoke();
                return;
            case 1:
                ((i) obj).a();
                return;
            case 2:
                r rVar = (r) obj;
                rVar.p();
                p pVar = rVar.b;
                pVar.removeAllViews();
                ArrayList arrayList = rVar.f30732e;
                arrayList.clear();
                ArrayList arrayList2 = rVar.f30733f;
                arrayList2.clear();
                androidx.databinding.q qVar = rVar.f30731d;
                if (qVar == null || qVar.isEmpty()) {
                    rVar.t();
                    return;
                }
                int i4 = 0;
                in.swiggy.android.blpathways.viewmodel.c cVar = null;
                if (qVar.size() == 3) {
                    int i5 = 0;
                    for (Object obj2 : qVar) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.mvvm.aarch.a aVar = (in.swiggy.android.mvvm.aarch.a) obj2;
                        aVar.getClass();
                        View viewR = rVar.r(aVar);
                        if (viewR == null) {
                            View view = new View(rVar.getContext());
                            view.setVisibility(8);
                            arrayList2.add(view);
                        } else {
                            boolean z = aVar instanceof in.swiggy.android.blpathways.viewmodel.c;
                            if (z) {
                                viewR.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
                                LinearLayout linearLayout = viewR instanceof LinearLayout ? (LinearLayout) viewR : null;
                                if (linearLayout != null) {
                                    linearLayout.setGravity(17);
                                }
                            }
                            pVar.addView(viewR);
                            arrayList2.add(viewR);
                            if (z) {
                                arrayList.add(new q(viewR, ((in.swiggy.android.blpathways.viewmodel.c) aVar).f30751l.f(), i5));
                            }
                            aVar.init();
                        }
                        i5 = i6;
                    }
                    rVar.t();
                    return;
                }
                int dimensionPixelSize = rVar.getResources().getDimensionPixelSize(in.swiggy.android.blpathways.h.bl_pathways_horizontal_inset);
                Object objW = CollectionsKt.W(0, qVar);
                rVar.o(dimensionPixelSize, objW instanceof in.swiggy.android.blpathways.viewmodel.c ? (in.swiggy.android.blpathways.viewmodel.c) objW : null);
                for (Object obj3 : qVar) {
                    int i7 = i4 + 1;
                    if (i4 < 0) {
                        ?? r17 = cVar;
                        a0.p();
                        throw r17;
                    }
                    in.swiggy.android.mvvm.aarch.a aVar2 = (in.swiggy.android.mvvm.aarch.a) obj3;
                    aVar2.getClass();
                    View viewR2 = rVar.r(aVar2);
                    if (viewR2 != null) {
                        if (rVar.f30729a && i4 == 0 && (aVar2 instanceof in.swiggy.android.blpathways.viewmodel.c)) {
                            int dimensionPixelSize2 = rVar.getResources().getDimensionPixelSize(in.swiggy.android.blpathways.h.bl_pathways_pinned_tab_horizontal_spacing);
                            viewR2.setPaddingRelative(viewR2.getPaddingStart() + dimensionPixelSize2, viewR2.getPaddingTop(), viewR2.getPaddingEnd() + dimensionPixelSize2, viewR2.getPaddingBottom());
                        }
                        pVar.addView(viewR2);
                        arrayList2.add(viewR2);
                        if (aVar2 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                            arrayList.add(new q(viewR2, ((in.swiggy.android.blpathways.viewmodel.c) aVar2).f30751l.f(), i4));
                        }
                        aVar2.init();
                    } else {
                        cVar = cVar;
                        View view2 = new View(rVar.getContext());
                        view2.setVisibility(8);
                        arrayList2.add(view2);
                    }
                    in.swiggy.android.blpathways.viewmodel.c cVar2 = aVar2 instanceof in.swiggy.android.blpathways.viewmodel.c ? (in.swiggy.android.blpathways.viewmodel.c) aVar2 : cVar;
                    if (cVar2 == null) {
                        Object objW2 = CollectionsKt.W(i7, qVar);
                        cVar2 = objW2 instanceof in.swiggy.android.blpathways.viewmodel.c ? (in.swiggy.android.blpathways.viewmodel.c) objW2 : cVar;
                    }
                    rVar.o(dimensionPixelSize, cVar2);
                    cVar = cVar;
                    i4 = i7;
                }
                rVar.t();
                return;
            case 3:
                ((Function0) obj).invoke();
                return;
            case 4:
                in.swiggy.android.utils.toolargetool.d.A((BlPathwaysIndicatorView) obj).c();
                return;
            default:
                BlPathwaysFadeContainer blPathwaysFadeContainer = (BlPathwaysFadeContainer) obj;
                blPathwaysFadeContainer.b();
                blPathwaysFadeContainer.invalidate();
                return;
        }
    }
}
