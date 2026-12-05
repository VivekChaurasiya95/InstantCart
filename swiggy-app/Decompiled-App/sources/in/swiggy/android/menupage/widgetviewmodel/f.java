package in.swiggy.android.menupage.widgetviewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f57010a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f57011c = new ObservableField("");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f57012d = new ObservableField("");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f57013e = new ObservableField("");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f57014f = new ObservableBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f57015g = new ObservableField("");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f57016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.menu.impl.a f57017i;

    public f(in.swiggy.android.commons.utils.contextservice.c cVar, String str) {
        this.f57010a = cVar;
        this.b = str;
    }

    public final in.swiggy.android.mvvm.services.k a() {
        in.swiggy.android.mvvm.services.k kVar = this.f57016h;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        a().f(com.bumptech.glide.d.Q()).getClass();
        int iN = a().n(in.swiggy.android.commonsui.ui.g.dimen_200dp);
        this.f57015g.f(in.swiggy.android.commons.utils.contextservice.c.l(this.f57010a, iN, iN, "Toing/filters.png", null, 56));
        String str = this.b;
        this.f57014f.f(str == null);
        ObservableField observableField = this.f57011c;
        ObservableField observableField2 = this.f57012d;
        if (str == null) {
            observableField.f(a().getString(in.swiggy.android.menupage.k.empty_menu_title));
            observableField2.f(a().getString(in.swiggy.android.menupage.k.empty_menu_subtitle));
            return;
        }
        boolean zEquals = str.equals("multi_filter");
        ObservableField observableField3 = this.f57013e;
        if (zEquals) {
            observableField.f(a().getString(in.swiggy.android.menupage.k.empty_filter_multiple_filter_title));
            observableField2.f(a().getString(in.swiggy.android.menupage.k.empty_multi_filter_subtitle));
            observableField3.f(a().getString(in.swiggy.android.menupage.k.remove_all_filter));
        } else if (str.equals("single_inline_filter")) {
            observableField.f(a().getString(in.swiggy.android.menupage.k.empty_filter_single_inline_filter_title));
            observableField2.f(a().getString(in.swiggy.android.menupage.k.empty_single_filter_subtitle));
            observableField3.f(a().getString(in.swiggy.android.menupage.k.remove_filter));
        } else {
            observableField.f(a().d(in.swiggy.android.menupage.k.empty_filter_single_filter_title, str));
            observableField2.f(a().getString(in.swiggy.android.menupage.k.empty_single_filter_subtitle));
            observableField3.f(a().getString(in.swiggy.android.menupage.k.remove_filter));
        }
    }
}
