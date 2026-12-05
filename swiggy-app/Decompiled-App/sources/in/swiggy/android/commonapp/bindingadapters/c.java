package in.swiggy.android.commonapp.bindingadapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.commoninterfaces.k;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.instamart_widgets_kit.bindingadapters.i;
import in.swiggy.android.mxn_common.bindingadapters.e;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends u {
    public static final void l0(RecyclerView recyclerView, int i2, boolean z) {
        recyclerView.getClass();
        if (i2 <= 0 || !recyclerView.isShown()) {
            return;
        }
        recyclerView.post(new i(recyclerView, z));
    }

    public static void m0(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        if (!z || view.getVisibility() == 0) {
            if (z || view.getVisibility() != 0) {
                return;
            }
            view.animate().cancel();
            h.g(view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 1)).setDuration(260L);
            return;
        }
        if (l.z(view.getContext().getResources().getConfiguration().smallestScreenWidthDp) && (layoutParams = view.getLayoutParams()) != null) {
            Context context = view.getContext();
            context.getClass();
            layoutParams.width = com.google.android.play.core.appupdate.b.Q(500.0f, context);
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = 81;
            }
            view.setLayoutParams(layoutParams);
        }
        view.animate().cancel();
        h.g(view.animate().alpha(1.0f)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 0)).setDuration(260L);
    }

    public static void n0(ViewGroup viewGroup, boolean z) {
        float height = viewGroup.getHeight();
        viewGroup.setVisibility(z ? 0 : 4);
        if (z) {
            viewGroup.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            viewGroup.setTranslationY(-height);
        }
    }

    public static void o0(RecyclerView recyclerView, k kVar) {
        v0 adapter = recyclerView.getAdapter();
        if (adapter != null && (adapter instanceof e)) {
            kVar.getClass();
        }
        if (adapter != null && (adapter instanceof in.swiggy.android.mxn_common.common.a)) {
            ((in.swiggy.android.mxn_common.common.a) adapter).f60135m = kVar;
        }
        recyclerView.setTag(-205, kVar);
    }

    public static void p0(ImageView imageView, String str) {
        if (MenuItem.NOT_APPLICABLE.equals(str)) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (MenuItem.NON_VEG.equals(str)) {
            imageView.setImageDrawable(imageView.getContext().getDrawable(in.swiggy.android.dls.i.dls_ic_non_veg_16dp));
        } else if (MenuItem.EGG.equals(str)) {
            imageView.setImageDrawable(imageView.getContext().getDrawable(in.swiggy.android.dls.i.dls_ic_egg_16dp));
        } else {
            imageView.setImageDrawable(imageView.getContext().getDrawable(in.swiggy.android.dls.i.dls_ic_veg_16dp));
        }
    }
}
