package in.swiggy.android.mxn.grid.helpers;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.o0;
import androidx.recyclerview.widget.s1;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.ranges.r;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/mxn/grid/helpers/ParallaxGridLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ParallaxGridLayoutManager extends LinearLayoutManager {
    public float E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParallaxGridLayoutManager(Context context, int i2, int i3) {
        super(context, i2, false);
        context.getClass();
        this.E = 0.8f;
    }

    public final void A1() {
        float bottom;
        int i2;
        int iH = H();
        for (int i3 = 0; i3 < iH; i3++) {
            View viewG = G(i3);
            if (viewG != null) {
                ((e1) viewG.getLayoutParams()).a();
                Iterator it = a0.j(Integer.valueOf(in.swiggy.android.mxn.k.m_n_image_spec_id), Integer.valueOf(in.swiggy.android.mxn.k.animation_view), Integer.valueOf(in.swiggy.android.mxn.k.video_player_view_container), Integer.valueOf(in.swiggy.android.mxn.k.iv_video_thumbnail)).iterator();
                View viewFindViewById = null;
                while (it.hasNext() && (viewFindViewById = viewG.findViewById(((Number) it.next()).intValue())) == null) {
                }
                if (viewFindViewById != null) {
                    if (this.p == 0) {
                        bottom = (viewG.getRight() + viewG.getLeft()) / 2.0f;
                        i2 = this.n;
                    } else {
                        bottom = (viewG.getBottom() + viewG.getTop()) / 2.0f;
                        i2 = this.o;
                    }
                    float f2 = (bottom - (i2 / 2.0f)) * this.E;
                    if (this.p == 0) {
                        viewFindViewById.setTranslationX(-f2);
                        viewFindViewById.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    } else {
                        viewFindViewById.setTranslationY(-f2);
                        viewFindViewById.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int C0(int i2, l1 l1Var, s1 s1Var) {
        l1Var.getClass();
        s1Var.getClass();
        int iC0 = super.C0(i2, l1Var, s1Var);
        A1();
        return iC0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int E0(int i2, l1 l1Var, s1 s1Var) {
        l1Var.getClass();
        s1Var.getClass();
        int iE0 = super.E0(i2, l1Var, s1Var);
        A1();
        return iE0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void N0(RecyclerView recyclerView, s1 s1Var, int i2) {
        s1Var.getClass();
        o0 o0Var = new o0(this, recyclerView.getContext(), 4);
        o0Var.f11538a = i2;
        O0(o0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void q0(l1 l1Var, s1 s1Var) {
        l1Var.getClass();
        s1Var.getClass();
        super.q0(l1Var, s1Var);
        A1();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void u0(int i2) {
        if (i2 == 0) {
            A1();
        }
    }

    public final void z1() {
        this.E = r.c(0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
    }
}
