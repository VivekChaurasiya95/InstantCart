package in.swiggy.android.dls.filterchip.dropdown;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ui.b0;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f45070a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f45072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f45073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.e f45074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.facebook.appevents.codeless.i f45075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f45076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f45077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f45078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f45079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f45080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonsui.ui.view.quickfilter.e f45081m;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(Context context, n nVar, int i2, int i3, boolean z) {
        View viewU;
        View viewU2;
        Point point;
        View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.android.dls.m.layout_dropdown_window, (ViewGroup) null);
        context.getClass();
        viewInflate.getClass();
        int i4 = 1;
        super(viewInflate, i2, -2, true);
        this.f45070a = context;
        this.b = nVar;
        this.f45071c = i2;
        this.f45072d = i3;
        this.f45073e = z;
        int i5 = in.swiggy.android.dls.k.dropdown_popup_action_button;
        TextButton textButton = (TextButton) com.facebook.appevents.c.u(viewInflate, i5);
        if (textButton != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i5 = in.swiggy.android.dls.k.dropdown_popup_action_button_divider))) != null && (viewU2 = com.facebook.appevents.c.u(viewInflate, (i5 = in.swiggy.android.dls.k.dropdown_window_checkbox_divider))) != null) {
            i5 = in.swiggy.android.dls.k.dropdown_window_checkbox_list;
            RecyclerView recyclerView = (RecyclerView) com.facebook.appevents.c.u(viewInflate, i5);
            if (recyclerView != null) {
                i5 = in.swiggy.android.dls.k.dropdown_window_radio_group;
                RadioGroup radioGroup = (RadioGroup) com.facebook.appevents.c.u(viewInflate, i5);
                if (radioGroup != null) {
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    this.f45074f = new in.swiggy.android.dls.databinding.e(linearLayout, textButton, viewU, viewU2, recyclerView, radioGroup, linearLayout);
                    this.f45079k = LazyKt.lazy(new m(this, 1));
                    d dVar = new d(context, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(5, this, viewInflate));
                    this.f45080l = dVar;
                    this.f45081m = new in.swiggy.android.commonsui.ui.view.quickfilter.e(this, i4);
                    setClippingEnabled(false);
                    recyclerView.setAdapter(dVar);
                    textButton.setOnClickListener(new b0(this, 20));
                    linearLayout.setPadding(linearLayout.getPaddingLeft(), i3 != 2 ? linearLayout.getPaddingTop() : 0, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
                    setElevation(context.getResources().getDimension(in.swiggy.android.dls.h.spacing_xx_small));
                    if (Build.VERSION.SDK_INT >= 30) {
                        Display display = context.getDisplay();
                        point = new Point();
                        if (display != null) {
                            display.getRealSize(point);
                        }
                    } else {
                        Object systemService = context.getSystemService("window");
                        systemService.getClass();
                        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                        point = new Point();
                        if (defaultDisplay != null) {
                            defaultDisplay.getRealSize(point);
                        }
                    }
                    this.f45076h = point.y;
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i5)));
        throw null;
    }

    public static Unit a(q qVar) {
        qVar.f45077i = false;
        super.dismiss();
        return Unit.f87273a;
    }

    public final void b() {
        super.dismiss();
    }

    public final int c(int i2) {
        int i3 = Resources.getSystem().getDisplayMetrics().widthPixels;
        if (i2 < 0) {
            return 0;
        }
        int i4 = i3 - i2;
        int i5 = this.f45071c;
        Context context = this.f45070a;
        return i5 > i4 ? (i3 - i5) - context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small) : i2 - context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small);
    }

    public final void d() {
        com.facebook.appevents.codeless.i iVar = this.f45075g;
        iVar.getClass();
        DropdownChip dropdownChip = (DropdownChip) this.b;
        dropdownChip.getClass();
        k kVar = dropdownChip.f45040c;
        if (kVar != null) {
            l lVar = kVar.f45063c;
            lVar.i(iVar);
            f fVarX = lVar.x(iVar);
            com.facebook.appevents.codeless.i iVar2 = kVar.f45062a;
            iVar2.getClass();
            fVarX.getClass();
            dropdownChip.f45040c = new k(iVar2, fVarX, lVar);
            dropdownChip.m(fVarX);
        }
        dismiss();
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (this.f45077i || !isShowing()) {
            return;
        }
        this.f45077i = true;
        if (!this.f45073e) {
            this.f45077i = false;
            super.dismiss();
            return;
        }
        Function0 function0 = this.f45078j;
        if (function0 != null) {
            function0.invoke();
        }
        this.f45078j = null;
        View contentView = getContentView();
        contentView.getClass();
        contentView.animate().scaleX(0.5f).scaleY(0.5f).alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).setInterpolator(new AccelerateInterpolator()).withEndAction(new in.swiggy.android.commonsui.swipeslider.e(new m(this, 0), 11)).start();
    }

    public final void e() {
        com.facebook.appevents.codeless.i iVar = this.f45075g;
        iVar.getClass();
        DropdownChip dropdownChip = (DropdownChip) this.b;
        dropdownChip.getClass();
        k kVar = dropdownChip.f45040c;
        com.facebook.appevents.codeless.i iVarQ = kVar != null ? kVar.f45063c.q(iVar) : null;
        if (iVarQ != null) {
            this.f45075g = iVarQ;
            f(iVarQ);
        }
    }

    public final void f(com.facebook.appevents.codeless.i iVar) {
        boolean z = iVar instanceof g;
        in.swiggy.android.dls.databinding.e eVar = this.f45074f;
        Context context = this.f45070a;
        if (!z) {
            if (!(iVar instanceof h)) {
                androidx.work.impl.model.p.j();
                return;
            }
            g(((h) iVar).b);
            ((View) eVar.f44986e).setVisibility(8);
            eVar.f44985d.setVisibility(8);
            ((TextButton) eVar.f44984c).setVisibility(8);
            View contentView = getContentView();
            contentView.getClass();
            contentView.setPadding(contentView.getPaddingLeft(), contentView.getPaddingTop(), contentView.getPaddingRight(), context.getResources().getDimensionPixelSize(this.f45072d == 2 ? in.swiggy.android.dls.h.spacing_medium : in.swiggy.android.dls.h.spacing_large));
            return;
        }
        g gVar = (g) iVar;
        i iVar2 = gVar.b;
        g(iVar2);
        ((View) eVar.f44986e).setVisibility(iVar2.f45060a.isEmpty() ? 8 : 0);
        this.f45080l.f11495d.b(gVar.f45058c, null);
        eVar.f44985d.setVisibility(0);
        ((TextButton) eVar.f44984c).setVisibility(0);
        ((TextButton) eVar.f44984c).setText(gVar.f45059d);
        View contentView2 = getContentView();
        contentView2.getClass();
        contentView2.setPadding(contentView2.getPaddingLeft(), contentView2.getPaddingTop(), contentView2.getPaddingRight(), context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_0));
    }

    public final void g(i iVar) {
        in.swiggy.android.dls.databinding.e eVar = this.f45074f;
        ((RadioGroup) eVar.f44987f).removeAllViews();
        ((RadioGroup) eVar.f44987f).setOnCheckedChangeListener(null);
        List list = iVar.f45060a;
        Integer num = iVar.b;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            AppCompatRadioButton appCompatRadioButton = new AppCompatRadioButton(this.f45070a, null, in.swiggy.android.dls.f.dropdownRadioButtonStyle);
            appCompatRadioButton.setText(((j) obj).f45061a);
            androidx.work.impl.utils.a.m(appCompatRadioButton, TextStyleV2.BODY2_NEUTRAL_REGULAR);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
            layoutParams.setMargins(0, appCompatRadioButton.getContext().getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), 0, 0);
            appCompatRadioButton.setLayoutParams(layoutParams);
            int i4 = 1;
            appCompatRadioButton.setEnabled(true);
            appCompatRadioButton.setOnCheckedChangeListener(new a(this, appCompatRadioButton));
            ((RadioGroup) eVar.f44987f).addView(appCompatRadioButton);
            if (num != null && i2 == num.intValue()) {
                ((RadioGroup) eVar.f44987f).check(appCompatRadioButton.getId());
            }
            x0.o(appCompatRadioButton, new in.swiggy.android.commonsui.bindingadapters.n(3, appCompatRadioButton, this));
            appCompatRadioButton.setOnClickListener(new in.swiggy.android.categoryTab.e(this, i2, num, i4));
            i2 = i3;
        }
        ((RadioGroup) eVar.f44987f).setOnCheckedChangeListener(this.f45081m);
    }
}
