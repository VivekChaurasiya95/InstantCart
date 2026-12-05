package in.swiggy.android.web.intentChooser;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68572a;
    public final Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f68573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f68574d;

    public e(String str, Drawable drawable, Intent intent) {
        str.getClass();
        drawable.getClass();
        this.f68572a = str;
        this.b = drawable;
        this.f68573c = intent;
        this.f68574d = new ObservableInt(0);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
