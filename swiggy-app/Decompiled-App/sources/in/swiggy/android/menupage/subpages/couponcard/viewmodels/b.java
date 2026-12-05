package in.swiggy.android.menupage.subpages.couponcard.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextStyle;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56572a;
    public final TextStyle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f56574d = new ObservableField("");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f56575e = new ObservableField(TextStyle.HEADER5);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f56576f = new ObservableBoolean();

    public b(String str, TextStyle textStyle, boolean z) {
        this.f56572a = str;
        this.b = textStyle;
        this.f56573c = z;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f56574d.f(this.f56572a);
        TextStyle textStyle = this.b;
        if (textStyle != null) {
            this.f56575e.f(textStyle);
        }
        this.f56576f.f(this.f56573c);
    }
}
