package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaCard;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f41217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f41218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f41219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f41220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f41221i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MediaCard mediaCard, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, boolean z, boolean z2, in.swiggy.android.analytics.interfaces.a aVar2, int i2, SharedPreferences sharedPreferences) {
        int iD;
        int iN;
        String title;
        super(mediaCard, aVar, aVar2, i2, sharedPreferences);
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f41217e = z;
        this.f41218f = z2;
        CTA cta = mediaCard.getCta();
        boolean z3 = false;
        if (cta != null && (title = cta.getTitle()) != null && title.length() > 0) {
            z3 = true;
        }
        this.f41219g = new ObservableBoolean(z3);
        if (z) {
            iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        } else {
            iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_60dp);
        }
        int i3 = iD - iN;
        this.f41220h = i3;
        int i4 = (int) (i3 / 1.28f);
        String creativeId = mediaCard.getCreativeId();
        this.f41221i = creativeId != null ? in.swiggy.android.commons.utils.contextservice.c.l(cVar, i4, i3, creativeId, null, 56) : null;
    }
}
