package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f77974a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f77979g;

    public v(SwiggyOneInfo swiggyOneInfo, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        String freeDelMessage;
        String exclusiveOfferMessage;
        SwiggyOneLogo logoCtx;
        String text;
        SwiggyOneLogo logoCtx2;
        kVar.getClass();
        cVar.getClass();
        this.f77974a = kVar;
        this.b = in.swiggy.android.commons.utils.contextservice.c.l(cVar, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_69dp), (swiggyOneInfo == null || (logoCtx2 = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx2.getLogo(), null, 56);
        this.f77975c = com.bumptech.glide.d.D0((swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null || (text = logoCtx.getText()) == null) ? "" : text);
        this.f77976d = com.bumptech.glide.d.D0((swiggyOneInfo == null || (exclusiveOfferMessage = swiggyOneInfo.getExclusiveOfferMessage()) == null) ? "" : exclusiveOfferMessage);
        this.f77977e = com.bumptech.glide.d.D0((swiggyOneInfo == null || (freeDelMessage = swiggyOneInfo.getFreeDelMessage()) == null) ? "" : freeDelMessage);
        this.f77978f = com.google.android.play.core.appupdate.b.v0(this.f77976d) || com.google.android.play.core.appupdate.b.v0(this.f77977e);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_11dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_35dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_23dp);
        this.f77979g = com.google.android.play.core.appupdate.b.v0(this.f77977e);
        String str = this.f77976d;
        if (str == null || str.length() == 0) {
            this.f77976d = this.f77977e;
            this.f77977e = "";
            this.f77979g = false;
        } else if (this.f77979g) {
            this.f77977e = defpackage.w.k("+ ", this.f77977e);
        }
    }
}
