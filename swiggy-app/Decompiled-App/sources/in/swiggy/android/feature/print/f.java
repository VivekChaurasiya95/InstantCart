package in.swiggy.android.feature.print;

import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PrintPreviewFragment f49722a;
    public in.swiggy.dls.componentkit.snackbar.helpers.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f49723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f49724d;

    public f(PrintPreviewFragment printPreviewFragment) {
        printPreviewFragment.getClass();
        this.f49722a = printPreviewFragment;
        this.f49724d = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 6));
    }
}
