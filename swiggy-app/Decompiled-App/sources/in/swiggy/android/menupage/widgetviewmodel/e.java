package in.swiggy.android.menupage.widgetviewmodel;

import android.graphics.drawable.Drawable;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.view.filtergroup.u;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f57003a;
    public final FilterUiType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f57005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f57007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f57008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f57009h;

    public e(String str, String str2, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, FilterUiType filterUiType) {
        filterUiType.getClass();
        this.f57003a = kVar;
        this.b = filterUiType;
        this.f57004c = str == null ? androidx.compose.ui.unit.a.g() : str;
        this.f57005d = str2;
        this.f57006e = kVar.a(in.swiggy.android.dls.g.teal3);
        this.f57007f = new d(this);
        this.f57008g = in.swiggy.android.dls.q.TextAppearance_Swiggy_Body2_Medium;
        this.f57009h = kVar.f(in.swiggy.android.dls.i.dls_ic_pure_veg_16dp);
    }
}
