package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneBanner;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80567a;
    public final MaterialTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageCard f80568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.blpathways.databinding.g f80569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewStub f80570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OneBanner f80571f;

    public l0(ViewGroup viewGroup, MaterialTextView materialTextView, ImageCard imageCard, in.swiggy.android.blpathways.databinding.g gVar, ViewStub viewStub, OneBanner oneBanner) {
        this.f80567a = viewGroup;
        this.b = materialTextView;
        this.f80568c = imageCard;
        this.f80569d = gVar;
        this.f80570e = viewStub;
        this.f80571f = oneBanner;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80567a;
    }
}
