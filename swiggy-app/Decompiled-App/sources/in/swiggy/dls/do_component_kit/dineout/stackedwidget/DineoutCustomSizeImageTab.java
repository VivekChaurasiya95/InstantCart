package in.swiggy.dls.do_component_kit.dineout.stackedwidget;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.c;
import in.swiggy.android.dls.databinding.h;
import in.swiggy.android.dls.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.do_component_kit.f;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class DineoutCustomSizeImageTab extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f82826f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f82827a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f82828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.restaurantlist.usecase.a f82830e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutCustomSizeImageTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(g.dls_ck_dineout_custom_size_image_tab, this);
        int i2 = f.root_layout;
        ConstraintLayout constraintLayout = (ConstraintLayout) c.u(this, i2);
        if (constraintLayout != null) {
            i2 = f.tab_image;
            AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(this, i2);
            if (appCompatImageView != null) {
                i2 = f.tab_text;
                DlsTextView dlsTextView = (DlsTextView) c.u(this, i2);
                if (dlsTextView != null) {
                    this.f82827a = new h(this, constraintLayout, appCompatImageView, dlsTextView);
                    this.f82830e = new in.swiggy.dls.componentkit.restaurantlist.usecase.a(2);
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    public final void a() {
        h hVar = this.f82827a;
        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.f44994c;
        Function0 function0 = this.f82828c;
        constraintLayout.setOnClickListener(function0 != null ? new d0(12, this, function0) : null);
        ((ConstraintLayout) hVar.f44994c).setStateListAnimator(this.f82828c != null ? AnimatorInflater.loadStateListAnimator(getContext(), e.scale_down_on_press) : null);
    }

    public final void b(a aVar) {
        in.swiggy.android.dls.imageloading.e eVar = aVar.f82836g;
        aVar.f82836g.f45174c.a(eVar.b.b(aVar.f82837h, aVar.f82838i, eVar.f45173a), (AppCompatImageView) this.f82827a.f44996e, this.f82830e);
        this.f82829d = false;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return isSelected();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a aVar;
        super.onAttachedToWindow();
        a();
        if (!this.f82829d || (aVar = this.b) == null) {
            return;
        }
        b(aVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h hVar = this.f82827a;
        ((ConstraintLayout) hVar.f44994c).setOnClickListener(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) hVar.f44996e;
        com.bumptech.glide.c.e(appCompatImageView).m(appCompatImageView);
        this.f82829d = true;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setSelected(z);
        a aVar = this.b;
        if (aVar != null) {
            h hVar = this.f82827a;
            ((DlsTextView) hVar.b).setTextColor(z ? aVar.f82832c : aVar.f82833d);
            ((DlsTextView) hVar.b).setTextStyleV2(z ? aVar.f82834e : aVar.f82835f);
            aVar.f82840k.invoke(Boolean.valueOf(z));
        }
    }

    public final void setClickListener(Function0<Unit> function0) {
        this.f82828c = function0;
        a();
    }

    public final void setDataModel(@NotNull a aVar) {
        aVar.getClass();
        this.b = aVar;
        h hVar = this.f82827a;
        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.f44994c;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.width = aVar.f82839j;
        constraintLayout.setLayoutParams(layoutParams);
        AppCompatImageView appCompatImageView = (AppCompatImageView) hVar.f44996e;
        ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams2.width = aVar.f82837h;
        layoutParams2.height = aVar.f82838i;
        appCompatImageView.setLayoutParams(layoutParams2);
        ((DlsTextView) hVar.b).setText(aVar.b);
        b(aVar);
        setChecked(aVar.f82831a);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isSelected());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DineoutCustomSizeImageTab(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DineoutCustomSizeImageTab(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
