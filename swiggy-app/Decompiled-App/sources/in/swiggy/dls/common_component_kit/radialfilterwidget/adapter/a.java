package in.swiggy.dls.common_component_kit.radialfilterwidget.adapter;

import android.view.View;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.accounts.components.ui.screen.c;
import in.swiggy.android.dinersone.dineoutHalfCard.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.d;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends w1 {
    public final DlsTextView u;

    public a(e eVar, View view) {
        super(view);
        View viewFindViewById = view.findViewById(d.textItem);
        viewFindViewById.getClass();
        this.u = (DlsTextView) viewFindViewById;
        view.setOnClickListener(new c(24, this, eVar));
    }
}
