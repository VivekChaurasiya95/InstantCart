package in.swiggy.android.view;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import in.swiggy.android.dls.haptics.Haptic;

/* JADX INFO: loaded from: classes7.dex */
public class SwiggyVegToggle extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68178a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f68180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f68181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f68182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f68183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f68184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.filtergroup.d f68185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f68186j;

    public SwiggyVegToggle(Context context) {
        super(context);
        this.f68178a = 0;
        this.f68186j = true;
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(in.swiggy.android.filters.g.veg_toggle_layout, (ViewGroup) this, true);
        this.f68183g = findViewById(in.swiggy.android.filters.f.toggle_on_bg);
        this.f68184h = findViewById(in.swiggy.android.filters.f.toggle_off_bg);
        this.f68180d = findViewById(in.swiggy.android.filters.f.toggle_indicator);
        this.f68181e = findViewById(in.swiggy.android.filters.f.toggle_indicator_off);
        this.f68182f = findViewById(in.swiggy.android.filters.f.toggle_indicator_on);
        this.f68180d = findViewById(in.swiggy.android.filters.f.toggle_indicator);
        this.b = getResources().getDimensionPixelSize(in.swiggy.android.filters.d.toggle_width);
        this.f68179c = getResources().getDimensionPixelSize(in.swiggy.android.filters.d.toggle_fg_size);
        viewInflate.setOnClickListener(this);
        b();
    }

    public final void b() {
        if (isInEditMode()) {
            return;
        }
        int i2 = this.f68178a;
        View view = this.f68180d;
        if (i2 == 0) {
            view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            this.f68182f.setVisibility(8);
            this.f68181e.setVisibility(0);
            this.f68183g.setVisibility(8);
            this.f68184h.setVisibility(0);
            return;
        }
        view.setTranslationX(this.b - this.f68179c);
        this.f68182f.setVisibility(0);
        this.f68181e.setVisibility(8);
        this.f68183g.setVisibility(0);
        this.f68184h.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f68178a == 1) {
            this.f68178a = 0;
        } else {
            this.f68178a = 1;
        }
        if (this.f68186j) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
        } else {
            this.f68186j = true;
        }
        int i2 = this.f68178a;
        View view2 = this.f68180d;
        if (i2 == 0) {
            view2.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).start();
        } else {
            view2.animate().translationX(this.b - this.f68179c).setDuration(200L).start();
        }
        in.swiggy.android.filtergroup.d dVar = this.f68185i;
        if (dVar != null) {
            ((in.swiggy.android.menupage.widgetviewmodel.n) ((com.google.android.material.snackbar.e) dVar).b).a(this.f68178a);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f68178a = bundle.getInt("veg_toggle_state");
            b();
            parcelable = bundle.getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        bundle.putInt("veg_toggle_state", this.f68178a);
        return bundle;
    }

    public void setState(int i2) {
        this.f68178a = i2;
        b();
    }

    public void setStateChangeListener(in.swiggy.android.filtergroup.d dVar) {
        this.f68185i = dVar;
    }

    public void setType(int i2) {
        View view = this.f68183g;
        if (i2 == 0) {
            view.setBackground(getResources().getDrawable(in.swiggy.android.filters.e.toggle_green_bg));
            this.f68182f.setBackground(getResources().getDrawable(in.swiggy.android.dls.i.dls_ic_veg_16dp));
            this.f68181e.setBackground(getResources().getDrawable(in.swiggy.android.dls.i.dls_ic_veg_16dp));
        } else {
            view.setBackground(getResources().getDrawable(in.swiggy.android.filters.e.toggle_nonveg_red_bg));
            this.f68182f.setBackground(getResources().getDrawable(in.swiggy.android.dls.i.dls_ic_non_veg_16dp));
            this.f68181e.setBackground(getResources().getDrawable(in.swiggy.android.dls.i.dls_ic_non_veg_16dp));
        }
    }

    public SwiggyVegToggle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68178a = 0;
        this.f68186j = true;
        a(context);
    }

    public SwiggyVegToggle(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f68178a = 0;
        this.f68186j = true;
        a(context);
    }

    public SwiggyVegToggle(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f68178a = 0;
        this.f68186j = true;
        a(context);
    }
}
