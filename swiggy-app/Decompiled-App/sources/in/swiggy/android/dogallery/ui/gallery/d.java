package in.swiggy.android.dogallery.ui.gallery;

import android.graphics.drawable.Drawable;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47118a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f47119c;

    public d(String str, k kVar, BusinessLine businessLine, int i2) {
        kVar.getClass();
        businessLine.getClass();
        this.f47118a = i2;
        this.b = str;
        this.f47119c = kVar.f(businessLine == BusinessLine.Events ? in.swiggy.android.dogallery.d.dls_ck_events_placeholder_dark : in.swiggy.android.dogallery.d.dls_ck_bg_dinersone_rx_placeholder_dark);
    }
}
