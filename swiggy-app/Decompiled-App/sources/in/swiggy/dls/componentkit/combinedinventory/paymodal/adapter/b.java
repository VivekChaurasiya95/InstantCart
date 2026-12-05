package in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.h;
import in.swiggy.dls.common_component_kit.model.t;
import in.swiggy.dls.componentkit.databinding.g0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends w1 {
    public final g0 u;
    public CountDownTimer v;
    public int w;
    public final /* synthetic */ com.google.android.exoplayer2.ui.g0 x;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(com.google.android.exoplayer2.ui.g0 g0Var, g0 g0Var2) {
        this.x = g0Var;
        View view = g0Var2.f10142e;
        super(view);
        this.u = g0Var2;
        this.w = -1;
        view.addOnAttachStateChangeListener(new androidx.appcompat.view.menu.e(this, 10));
    }

    public final void Q(in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.e eVar) {
        g0 g0Var = this.u;
        DlsTextView dlsTextView = g0Var.z;
        DlsTextView dlsTextView2 = g0Var.z;
        dlsTextView.setText(eVar.f80278a);
        TextColor textColor = eVar.b;
        if (textColor != null) {
            dlsTextView2.setTextColor(textColor);
        }
        TextStyleV2 textStyleV2 = eVar.f80279c;
        if (textStyleV2 != null) {
            dlsTextView2.setTextStyleV2(textStyleV2);
        }
        if (eVar.f80280d) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            g0Var.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a2  */
    public final void R(in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar, int i2, in.swiggy.android.widget.menu.filter.badge.compose.b bVar) {
        in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.f fVar;
        com.google.android.exoplayer2.ui.g0 g0Var;
        com.google.android.exoplayer2.ui.g0 g0Var2 = this.x;
        int i3 = g0Var2.f19407e;
        androidx.compose.ui.input.pointer.util.d dVar2 = (androidx.compose.ui.input.pointer.util.d) g0Var2.f19410h;
        this.w = i2;
        CountDownTimer countDownTimer = this.v;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        LinearLayout.LayoutParams layoutParams = null;
        this.v = null;
        g0 g0Var3 = this.u;
        View view = g0Var3.f10142e;
        LinearLayout linearLayout = g0Var3.x;
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_28dp);
        h hVar = dVar.f80271a;
        DoTextInfoV2 doTextInfoV2 = dVar.b;
        in.swiggy.android.dls.imageloading.e eVar = hVar.b;
        String strB = eVar.b.b(dimensionPixelSize, -1, eVar.f45173a);
        g gVar = eVar.f45174c;
        AppCompatImageView appCompatImageView = g0Var3.w;
        appCompatImageView.getClass();
        int i4 = 24;
        gVar.a(strB, appCompatImageView, new in.swiggy.android.dls.titleBar.delegate.f(this, i4));
        DlsTextView dlsTextView = g0Var3.A;
        DoTextInfoV2 doTextInfoV3 = dVar.f80272c;
        dlsTextView.setText(doTextInfoV2.f79601a);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        dlsTextView.setTextColor(doTextInfoV2.b);
        DlsTextView dlsTextView2 = g0Var3.z;
        dlsTextView2.setText(doTextInfoV3.f79601a);
        dlsTextView2.setTextColor(doTextInfoV3.b);
        dVar2.getClass();
        t tVar = dVar.f80273d;
        if (tVar == null) {
            fVar = null;
        } else {
            Long l2 = tVar.b;
            long jLongValue = l2 != null ? l2.longValue() * 1000 : 0L;
            fVar = new in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.f(tVar, jLongValue - System.currentTimeMillis(), tVar.f79684a, jLongValue < System.currentTimeMillis(), dVar);
        }
        if (fVar == null) {
            g0Var = g0Var2;
        } else {
            dVar2.getClass();
            in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.e eVarE = androidx.compose.ui.input.pointer.util.d.e(fVar);
            if (eVarE != null) {
                Q(eVarE);
            }
            if (!fVar.f80282c || fVar.b <= 0) {
                g0Var = g0Var2;
            } else {
                CountDownTimer countDownTimer2 = this.v;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                }
                long j2 = fVar.b;
                in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.f fVar2 = fVar;
                g0Var = g0Var2;
                this.v = new a(fVar2, this, g0Var, bVar, j2).start();
            }
        }
        linearLayout.setOrientation(i3);
        if (i3 == 0) {
            g0Var3.y.setGravity(17);
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.width = -2;
                layoutParams3.weight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                layoutParams = layoutParams3;
            }
            linearLayout.setLayoutParams(layoutParams);
        }
        g0Var3.f10142e.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(g0Var, i4));
    }
}
