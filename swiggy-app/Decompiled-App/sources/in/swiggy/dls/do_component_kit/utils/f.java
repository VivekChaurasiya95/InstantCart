package in.swiggy.dls.do_component_kit.utils;

import android.os.CountDownTimer;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.dls.do_component_kit.databinding.y0;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends w1 {
    public final y0 u;
    public final in.swiggy.dls.do_component_kit.offerwidget.v3.d v;
    public final int w;
    public CountDownTimer x;
    public final /* synthetic */ in.swiggy.android.fragments.outletTiming.a y;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(in.swiggy.android.fragments.outletTiming.a aVar, y0 y0Var) {
        this.y = aVar;
        View view = y0Var.f10142e;
        super(view);
        this.u = y0Var;
        this.v = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(this, 1);
        this.w = (int) androidx.compose.ui.contentcapture.b.c(16.0f, view.getContext());
    }

    public final void Q(in.swiggy.android.dls.imageloading.e eVar) {
        h hVar;
        String strB = (eVar == null || (hVar = eVar.b) == null) ? null : hVar.b(this.w, -1, eVar.f45173a);
        if (strB == null || strB.length() <= 0) {
            return;
        }
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        AppCompatImageView appCompatImageView = this.u.w;
        appCompatImageView.getClass();
        gVar.a(strB, appCompatImageView, this.v);
    }
}
