package in.swiggy.dls.componentkit.tabs.viewholders;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.w1;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.blpathways.databinding.h;
import in.swiggy.android.clusterwidget.databinding.g;
import in.swiggy.android.commonsui.ui.databinding.j;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.componentkit.tabs.b;
import in.swiggy.dls.componentkit.tabs.i;
import in.swiggy.dls.componentkit.tabs.m;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.c;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends w1 {
    public final /* synthetic */ int u = 0;
    public final ArrayList v;
    public final c w;
    public final b x;
    public final androidx.viewbinding.a y;
    public final Function0 z;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(g gVar, ArrayList arrayList, c cVar, m mVar, b bVar) {
        Integer num;
        cVar.getClass();
        bVar.getClass();
        ConstraintLayout constraintLayout = (ConstraintLayout) gVar.b;
        constraintLayout.getClass();
        super(constraintLayout);
        this.y = gVar;
        this.v = arrayList;
        this.w = cVar;
        this.z = mVar;
        this.x = bVar;
        MaterialCardView materialCardView = (MaterialCardView) gVar.f31142d;
        ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            throw null;
        }
        i iVar = (i) CollectionsKt.firstOrNull(arrayList);
        layoutParams.height = (iVar == null || (num = iVar.f82146g) == null) ? materialCardView.getContext().getResources().getDimensionPixelSize(e.dls_ck_dimen_30dp) : num.intValue();
        materialCardView.setLayoutParams(layoutParams);
        constraintLayout.setOnClickListener(new q(this, 4));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(h hVar, ArrayList arrayList, c cVar, m mVar, b bVar) {
        cVar.getClass();
        bVar.getClass();
        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.b;
        constraintLayout.getClass();
        super(constraintLayout);
        this.y = hVar;
        this.v = arrayList;
        this.w = cVar;
        this.z = mVar;
        this.x = bVar;
        constraintLayout.setOnClickListener(new q(this, 3));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(j jVar, ArrayList arrayList, c cVar, m mVar, b bVar) {
        cVar.getClass();
        bVar.getClass();
        ConstraintLayout constraintLayout = (ConstraintLayout) jVar.b;
        constraintLayout.getClass();
        super(constraintLayout);
        this.y = jVar;
        this.v = arrayList;
        this.w = cVar;
        this.z = mVar;
        this.x = bVar;
        MaterialCardView materialCardView = (MaterialCardView) jVar.f32420c;
        ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = materialCardView.getContext().getResources().getDimensionPixelSize(e.dls_ck_dimen_40dp);
            materialCardView.setLayoutParams(layoutParams);
            constraintLayout.setOnClickListener(new q(this, 5));
            return;
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        throw null;
    }
}
