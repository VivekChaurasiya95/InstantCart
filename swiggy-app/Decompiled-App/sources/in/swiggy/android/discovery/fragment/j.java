package in.swiggy.android.discovery.fragment;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.fragments.SearchFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41921a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41922c;

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.f41921a = i2;
        this.b = obj;
        this.f41922c = obj2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f41921a;
        Object obj = this.f41922c;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                ((DiscoveryFragment) obj2).t2.invoke(Integer.valueOf(((ConstraintLayout) obj).getHeight()));
                return;
            case 1:
                in.swiggy.android.commonapp_kit.databinding.b bVar = (in.swiggy.android.commonapp_kit.databinding.b) obj;
                int i11 = SearchFragment.y2;
                dagger.a aVar = ((in.swiggy.android.feature.search.v) ((SearchFragment) obj2).u1()).Y1;
                if (aVar != null) {
                    ((in.swiggy.android.discovery.contextualtrigger.triggers.d) aVar.get()).f41726k.invoke(Integer.valueOf(bVar.f10142e.getHeight()));
                    return;
                } else {
                    Intrinsics.l("contextualTriggerMarginManager");
                    throw null;
                }
            default:
                Function1 function1 = (Function1) obj2;
                View view2 = (View) obj;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(view2.getHeight()));
                    return;
                }
                return;
        }
    }
}
