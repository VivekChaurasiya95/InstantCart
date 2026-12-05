package in.swiggy.android.dish.dishviewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.instamart_tooltip_kit.l1;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f43673a;
    public final ObservableBoolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f43674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f43675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f43677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f43678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f43679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f43680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f43681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f43682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f43683l;

    public r0(in.swiggy.dls.componentkit.srp.d dVar, in.swiggy.android.mvvm.services.k kVar, l1 l1Var) {
        dVar.getClass();
        kVar.getClass();
        this.f43673a = l1Var;
        boolean z = dVar.f82105h;
        this.b = new ObservableBoolean(z);
        this.f43674c = new ObservableBoolean(!z);
        TextColor textColor = dVar.f82099a;
        this.f43675d = textColor;
        this.f43676e = dVar.b;
        this.f43677f = textColor;
        this.f43678g = dVar.f82100c;
        this.f43679h = dVar.f82101d;
        this.f43680i = dVar.f82102e;
        this.f43681j = in.swiggy.android.dls.h.corner_radius_fifty_percent;
        this.f43682k = new ObservableField(z ? dVar.f82104g : dVar.f82103f);
        this.f43683l = z ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
    }
}
