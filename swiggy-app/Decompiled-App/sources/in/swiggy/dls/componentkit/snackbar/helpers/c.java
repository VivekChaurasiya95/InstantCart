package in.swiggy.dls.componentkit.snackbar.helpers;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import com.google.android.material.snackbar.Snackbar$SnackbarLayout;
import com.google.android.material.snackbar.k;
import com.google.android.material.snackbar.n;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.dls.bottomhalfcards.l;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.snackbar.datamodels.SnackbarItem;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;
import in.swiggy.dls.do_component_kit.databinding.r1;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;
import java.util.WeakHashMap;
import kotlin.coroutines.h;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import kotlin.time.Instant;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.dls.imageloading.f, h, kotlin.time.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82067a;

    public /* synthetic */ c(int i2) {
        this.f82067a = i2;
    }

    public static final int b(String str) {
        int length = str.length();
        int lowerCase = 0;
        for (int i2 = 0; i2 < length; i2++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i2));
        }
        return lowerCase;
    }

    public static int c(View view) {
        androidx.core.graphics.c cVarG;
        view.getClass();
        if (Build.VERSION.SDK_INT <= 29) {
            Context context = view.getContext();
            context.getClass();
            return u.A(context);
        }
        WeakHashMap weakHashMap = x0.f10008a;
        k2 k2VarA = p0.a(view);
        if (k2VarA == null || (cVarG = k2VarA.f9964a.g(2)) == null) {
            return 0;
        }
        return cVarG.f9753d;
    }

    public static e d(View view, g gVar, View view2, float f2, boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z2;
        view.getClass();
        gVar.getClass();
        View view3 = view;
        ViewGroup viewGroup3 = null;
        while (true) {
            if (view3 instanceof CoordinatorLayout) {
                viewGroup = (ViewGroup) view3;
            } else {
                if (view3 instanceof FrameLayout) {
                    if (((FrameLayout) view3).getId() == 16908290) {
                        viewGroup = (ViewGroup) view3;
                    } else {
                        viewGroup3 = (ViewGroup) view3;
                    }
                }
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
                if (view3 == null) {
                    viewGroup2 = viewGroup3;
                    break;
                }
            }
            viewGroup2 = viewGroup;
            break;
        }
        if (viewGroup2 == null) {
            com.google.gson.internal.c.t("No suitable parent found from the given view. Please provide a valid view.");
            return null;
        }
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(i.dls_ck_custom_snackbar_layout, viewGroup2, false);
        viewInflate.getClass();
        SnackbarItem snackbarItem = (SnackbarItem) viewInflate;
        snackbarItem.setDataModel(gVar);
        int i2 = view.getContext().getResources().getConfiguration().smallestScreenWidthDp;
        Context context = view.getContext();
        context.getClass();
        try {
            Object applicationContext = context.getApplicationContext();
            z2 = (applicationContext instanceof l ? (l) applicationContext : null) != null;
        } catch (Exception unused) {
        }
        if (i2 >= 580 && z2) {
            int i3 = (int) (500.0f * view.getContext().getResources().getDisplayMetrics().density);
            ViewGroup.LayoutParams layoutParams = snackbarItem.getLayoutParams();
            if (layoutParams instanceof androidx.coordinatorlayout.widget.e) {
                androidx.coordinatorlayout.widget.e eVar = (androidx.coordinatorlayout.widget.e) layoutParams;
                ((ViewGroup.MarginLayoutParams) eVar).width = i3;
                eVar.f9568c = 81;
                snackbarItem.setLayoutParams(layoutParams);
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = i3;
                layoutParams2.gravity = 81;
                snackbarItem.setLayoutParams(layoutParams);
            } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = i3;
                snackbarItem.setLayoutParams(layoutParams);
            }
        }
        return new e(viewGroup2, snackbarItem, view2, f2 + (z ? c(view) : 0), gVar.f82058d);
    }

    public static /* synthetic */ e e(View view, g gVar, View view2, float f2, boolean z, int i2) {
        if ((i2 & 4) != 0) {
            view2 = null;
        }
        if ((i2 & 8) != 0) {
            f2 = view.getContext().getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
        }
        if ((i2 & 16) != 0) {
            z = true;
        }
        return d(view, gVar, view2, f2, z);
    }

    public static void u(IMProductRating iMProductRating, in.swiggy.dls.im.componentkit.items.productRating.b bVar, View view, boolean z) {
        iMProductRating.setVisibility((bVar == null || bVar.f83962a <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 8 : 0);
        if (bVar != null) {
            iMProductRating.setDataModel(bVar);
        }
        boolean z2 = view != null && view.getVisibility() == 0;
        if (z) {
            ViewGroup.LayoutParams layoutParams = iMProductRating.getLayoutParams();
            if (!(layoutParams instanceof androidx.constraintlayout.widget.e)) {
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    int i2 = z2 ? 8388629 : 8388627;
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    if (layoutParams2.gravity != i2) {
                        layoutParams2.gravity = i2;
                        iMProductRating.setLayoutParams(layoutParams);
                        return;
                    }
                    return;
                }
                return;
            }
            int i3 = z2 ? -1 : 0;
            int i4 = z2 ? 0 : -1;
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            if (eVar.t == i3 && eVar.v == i4) {
                return;
            }
            eVar.t = i3;
            eVar.v = i4;
            eVar.s = -1;
            iMProductRating.setLayoutParams(layoutParams);
        }
    }

    public static void v(View view, String str) {
        str.getClass();
        n nVar = in.swiggy.dls.do_component_kit.view.customtoast.a.f83279a;
        if (nVar != null) {
            nVar.b(3);
        }
        in.swiggy.dls.do_component_kit.view.customtoast.a.f83279a = n.m(view, "", -1);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
        int i2 = r1.y;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        r1 r1Var = (r1) z.s(layoutInflaterFrom, in.swiggy.dls.do_component_kit.g.do_ck_custom_toast, null, false, null);
        r1Var.getClass();
        r1Var.w.setText(str);
        n nVar2 = in.swiggy.dls.do_component_kit.view.customtoast.a.f83279a;
        k kVar = nVar2 != null ? nVar2.f22417c : null;
        Snackbar$SnackbarLayout snackbar$SnackbarLayout = kVar instanceof Snackbar$SnackbarLayout ? (Snackbar$SnackbarLayout) kVar : null;
        if (snackbar$SnackbarLayout != null) {
            snackbar$SnackbarLayout.setPadding((int) 16.0f, (int) in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) 16.0f, (int) 200.0f);
        }
        if (snackbar$SnackbarLayout != null) {
            snackbar$SnackbarLayout.setBackgroundColor(0);
        }
        if (snackbar$SnackbarLayout != null) {
            snackbar$SnackbarLayout.addView(r1Var.f10142e, 0);
        }
        n nVar3 = in.swiggy.dls.do_component_kit.view.customtoast.a.f83279a;
        if (nVar3 != null) {
            nVar3.h();
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f82067a;
    }

    @Override // kotlin.time.c
    public Instant a() {
        Instant instant = Instant.f87569c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis / 1000;
        if ((jCurrentTimeMillis ^ 1000) < 0 && j2 * 1000 != jCurrentTimeMillis) {
            j2--;
        }
        long j3 = jCurrentTimeMillis % 1000;
        int i2 = (int) ((j3 + (1000 & (((j3 ^ 1000) & ((-j3) | j3)) >> 63))) * Constants.Network.MAX_PAYLOAD_SIZE);
        if (j2 < -31557014167219200L) {
            return Instant.f87569c;
        }
        return j2 > 31556889864403199L ? Instant.f87570d : m.p(j2, i2);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f82067a;
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void s() {
    }

    private final void t() {
    }
}
