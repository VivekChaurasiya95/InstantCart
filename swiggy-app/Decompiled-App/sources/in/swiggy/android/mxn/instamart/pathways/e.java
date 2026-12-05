package in.swiggy.android.mxn.instamart.pathways;

import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f59909e;

    public e(int i2, int i3) {
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b = new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b("#ffffff", "#ffffff", "#ffffff", GradientDrawable.Orientation.TOP_BOTTOM);
        this.f59908d = (i3 & 2) != 0 ? 0 : i2;
        this.f59909e = new ObservableField(c0105b);
    }

    public e() {
        this(0, 3);
    }
}
