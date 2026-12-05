package in.swiggy.android.discovery.views;

import android.view.View;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends w1 {
    public final DlsTextView u;
    public final View v;

    public a(View view) {
        super(view);
        View viewFindViewById = view.findViewById(k.category_title1);
        viewFindViewById.getClass();
        this.u = (DlsTextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(k.filter_container_item);
        viewFindViewById2.getClass();
        this.v = viewFindViewById2;
    }
}
