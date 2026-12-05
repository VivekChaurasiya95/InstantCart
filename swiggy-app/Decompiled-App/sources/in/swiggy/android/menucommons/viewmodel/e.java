package in.swiggy.android.menucommons.viewmodel;

import androidx.databinding.ObservableBoolean;
import com.facebook.appevents.j;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56181a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f56183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f56184e;

    public e(String str, boolean z, boolean z2, TextColor textColor) {
        textColor.getClass();
        this.f56181a = str;
        this.b = z;
        this.f56182c = z2;
        this.f56183d = textColor;
        this.f56184e = new ObservableBoolean(j.C(Boolean.valueOf(str == null || str.length() == 0)));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public /* synthetic */ e(String str, int i2) {
        this(str, (i2 & 2) == 0, false, TextColor.TEXT_COLOR_MED_EMPHASIS);
    }
}
