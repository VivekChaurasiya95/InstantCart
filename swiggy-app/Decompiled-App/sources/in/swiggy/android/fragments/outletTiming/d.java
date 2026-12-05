package in.swiggy.android.fragments.outletTiming;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dlsutils.e;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTextInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutletTextInfo f51439a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f51440c;

    public d(OutletTextInfo outletTextInfo) {
        this.f51439a = outletTextInfo;
        this.b = e.c(outletTextInfo.f81601c, "text_color_high_emphasis");
        this.f51440c = e.c(outletTextInfo.f81602d, "text_color_high_emphasis");
    }
}
