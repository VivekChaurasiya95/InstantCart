package in.swiggy.android.widget.multisizemxn.view;

import android.view.View;
import androidx.databinding.z;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.transitioningsearchbar.views.TransitioningSearchBar;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75998a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f75999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f76000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f76001e;

    public /* synthetic */ c(b bVar, z zVar, d dVar, int i2) {
        this.f75999c = bVar;
        this.f76000d = zVar;
        this.f76001e = dVar;
        this.b = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a aVar;
        int i2 = this.f75998a;
        Object obj = this.f76001e;
        int i3 = this.b;
        Object obj2 = this.f76000d;
        Object obj3 = this.f75999c;
        switch (i2) {
            case 0:
                b bVar = (b) obj3;
                z zVar = (z) obj2;
                d dVar = (d) obj;
                if (bVar instanceof in.swiggy.android.mvvm.recyclerview.adapter.f) {
                    in.swiggy.android.mvvm.recyclerview.adapter.f fVar = (in.swiggy.android.mvvm.recyclerview.adapter.f) bVar;
                    if (fVar.g2()) {
                        View view2 = zVar.f10142e;
                        view2.getClass();
                        in.swiggy.android.widget.grid.meals.view.di.a.C(view2, fVar.P2());
                    }
                }
                in.swiggy.android.feature.scenes.viewmodel.a aVar2 = dVar.f76006f;
                if (aVar2 != null) {
                    aVar2.a(i3, bVar);
                }
                break;
            default:
                TransitioningSearchBar transitioningSearchBar = (TransitioningSearchBar) obj3;
                List list = (List) obj2;
                List list2 = (List) obj;
                int currentState = transitioningSearchBar.viewBinding.f80703f.getCurrentState();
                int i4 = g.bl_visibles;
                if (currentState == i4) {
                    transitioningSearchBar.viewBinding.f80703f.C(i4, ((Number) list.get(i3)).intValue());
                    transitioningSearchBar.viewBinding.f80703f.E();
                    in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar = transitioningSearchBar.model;
                    if (cVar != null && (aVar = (in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) CollectionsKt.W(i3, cVar.f82214a)) != null) {
                        transitioningSearchBar.viewBinding.f80702e.setHint(aVar.b);
                        cVar.f82219g.invoke(aVar.f82207a.f82211e);
                    }
                } else if (!transitioningSearchBar.a()) {
                    transitioningSearchBar.blId = (Integer) list2.get(i3);
                }
                break;
        }
    }

    public /* synthetic */ c(TransitioningSearchBar transitioningSearchBar, List list, int i2, List list2) {
        this.f75999c = transitioningSearchBar;
        this.f76000d = list;
        this.b = i2;
        this.f76001e = list2;
    }
}
