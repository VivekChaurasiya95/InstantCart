package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.PassPriceSmall;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PassPriceSmall f83661a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f83662c;

    public i(PassPriceSmall passPriceSmall, View view, DlsTextView dlsTextView) {
        this.f83661a = passPriceSmall;
        this.b = view;
        this.f83662c = dlsTextView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83661a;
    }
}
