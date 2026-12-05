package in.swiggy.android.dovoucher.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c extends z {
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public k D;
    public final CardContainer w;
    public final LinearLayout x;
    public final DlsTextView y;
    public final DlsTextView z;

    public c(g gVar, View view, CardContainer cardContainer, LinearLayout linearLayout, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, DlsTextView dlsTextView4, DlsTextView dlsTextView5) {
        super(2, view, gVar);
        this.w = cardContainer;
        this.x = linearLayout;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = dlsTextView3;
        this.B = dlsTextView4;
        this.C = dlsTextView5;
    }

    public abstract void Z(k kVar);
}
