package in.swiggy.android.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m2;
import in.swiggy.android.databinding.r1;
import in.swiggy.android.q;
import in.swiggy.android.t;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class DineoutScenesToolbar extends Toolbar {
    public final r1 U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesToolbar(Context context) {
        super(context);
        context.getClass();
        this.U = (r1) androidx.databinding.h.d(LayoutInflater.from(context), t.layout_dineout_scenes_toolbar, this, true, null);
        setNavigationIcon((Drawable) null);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        m2Var.f757e = 0;
        m2Var.f754a = 0;
        m2Var.f758f = 0;
        m2Var.b = 0;
    }

    public final AddressSelectorItem getAddressBarView() {
        r1 r1Var = this.U;
        if (r1Var != null) {
            return r1Var.w;
        }
        return null;
    }

    public final int getInitialSearchBarHeight() {
        return this.V;
    }

    public final View getLeftView() {
        r1 r1Var = this.U;
        if (r1Var != null) {
            return r1Var.w;
        }
        return null;
    }

    public final View getProfileView() {
        AddressSelectorItem addressSelectorItem;
        r1 r1Var = this.U;
        if (r1Var == null || (addressSelectorItem = r1Var.w) == null) {
            return null;
        }
        return addressSelectorItem.findViewById(in.swiggy.dls.componentkit.g.profile_iv);
    }

    public final void setAddressBarDataModel(@NotNull in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar) {
        AddressSelectorItem addressSelectorItem;
        AddressSelectorItem addressSelectorItem2;
        aVar.getClass();
        r1 r1Var = this.U;
        if (r1Var != null && (addressSelectorItem2 = r1Var.w) != null) {
            addressSelectorItem2.setDataModel(aVar);
        }
        if (r1Var == null || (addressSelectorItem = r1Var.w) == null) {
            return;
        }
        BaseAddressSelectorItem.x(addressSelectorItem, true, null, 6);
    }

    public final void setAddressBarProfileInfo(@NotNull in.swiggy.dls.componentkit.addressSelector.datamodel.h hVar) {
        AddressSelectorItem addressSelectorItem;
        hVar.getClass();
        r1 r1Var = this.U;
        if (r1Var == null || (addressSelectorItem = r1Var.w) == null) {
            return;
        }
        addressSelectorItem.q(hVar);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon((Drawable) null);
    }

    public final void setNavigationUpClickListener(Function0<Unit> function0) {
        AppCompatImageView appCompatImageView;
        r1 r1Var = this.U;
        if (r1Var == null || (appCompatImageView = r1Var.x) == null) {
            return;
        }
        appCompatImageView.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(16, (Object) this, (Function0) function0));
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (i2 != 0 && getVisibility() == 0) {
            com.swiggy.gandalf.widgets.v2.h.g(animate().translationY(-getResources().getDimensionPixelSize(q.action_bar_size))).setListener(new in.swiggy.android.dash.tracking.map.i(this, i2, 2)).setDuration(300L).getClass();
        } else if (i2 != 0 || getVisibility() == 0) {
            super.setVisibility(i2);
        } else {
            setTranslationY(-getResources().getDimensionPixelSize(q.action_bar_size));
            animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setInterpolator(new AccelerateInterpolator()).setListener(new in.swiggy.android.dash.timeline.list.viewModel.a(this, 6)).setDuration(300L).getClass();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i2) {
        super.setNavigationIcon((Drawable) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.U = (r1) androidx.databinding.h.d(LayoutInflater.from(context), t.layout_dineout_scenes_toolbar, this, true, null);
        setNavigationIcon((Drawable) null);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        m2Var.f757e = 0;
        m2Var.f754a = 0;
        m2Var.f758f = 0;
        m2Var.b = 0;
    }
}
