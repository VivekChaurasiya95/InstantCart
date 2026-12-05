package in.swiggy.android.menupage.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.robinhood.ticker.TickerView;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s extends androidx.databinding.z {
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final TickerView D;
    public final DlsTextView E;
    public final View F;
    public in.swiggy.android.mvvm.viewmodels.l G;
    public final DlsTextView w;
    public final LinearLayout x;
    public final DlsStrikethroughTextView y;
    public final AppCompatImageView z;

    public s(androidx.databinding.g gVar, View view, DlsTextView dlsTextView, LinearLayout linearLayout, DlsStrikethroughTextView dlsStrikethroughTextView, AppCompatImageView appCompatImageView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, DlsTextView dlsTextView4, TickerView tickerView, DlsTextView dlsTextView5, View view2) {
        super(20, view, gVar);
        this.w = dlsTextView;
        this.x = linearLayout;
        this.y = dlsStrikethroughTextView;
        this.z = appCompatImageView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = dlsTextView4;
        this.D = tickerView;
        this.E = dlsTextView5;
        this.F = view2;
    }

    public abstract void Z(in.swiggy.android.mvvm.viewmodels.l lVar);
}
