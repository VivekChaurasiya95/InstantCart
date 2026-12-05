package in.swiggy.android.widget.instamart.item.kit.helpers;

import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f74384a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f74385c;

    public a(ObservableField observableField, ObservableField observableField2, in.swiggy.android.mvvm.services.k kVar) {
        kVar.getClass();
        observableField.getClass();
        this.f74384a = kVar;
        this.b = observableField;
        this.f74385c = observableField2;
    }

    public final void a(boolean z) {
        int i2 = in.swiggy.dls.im.componentkit.g.im_ck_wishlist_button;
        in.swiggy.android.mvvm.services.k kVar = this.f74384a;
        this.b.f(kVar.getString(i2));
        ObservableField observableField = this.f74385c;
        if (z) {
            if (observableField != null) {
                observableField.f(kVar.getString(in.swiggy.dls.im.componentkit.g.im_ck_remove_from_wishlist_action));
            }
        } else if (observableField != null) {
            observableField.f(kVar.getString(in.swiggy.dls.im.componentkit.g.im_ck_add_as_wishlist_action));
        }
    }
}
