package in.swiggy.dls.do_component_kit.dineout.datamodel;

import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dodineoutwidgets.viewmodels.footer.c;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f82688a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f82690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CtaState f82692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CardThemeColor f82693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f82694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DoTextInfoV2 f82695i;

    public a(b bVar, DoTextInfoV2 doTextInfoV2, String str, c cVar, boolean z, CtaState ctaState, CardThemeColor cardThemeColor, k kVar, DoTextInfoV2 doTextInfoV3) {
        ctaState.getClass();
        cardThemeColor.getClass();
        this.f82688a = bVar;
        this.b = doTextInfoV2;
        this.f82689c = str;
        this.f82690d = cVar;
        this.f82691e = z;
        this.f82692f = ctaState;
        this.f82693g = cardThemeColor;
        this.f82694h = kVar;
        this.f82695i = doTextInfoV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f82688a, aVar.f82688a) && this.b.equals(aVar.b) && this.f82689c.equals(aVar.f82689c) && this.f82690d == aVar.f82690d && this.f82691e == aVar.f82691e && this.f82692f == aVar.f82692f && this.f82693g == aVar.f82693g && Intrinsics.e(this.f82694h, aVar.f82694h) && this.f82695i.equals(aVar.f82695i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        b bVar = this.f82688a;
        int iHashCode = (this.f82693g.hashCode() + ((this.f82692f.hashCode() + w.c((this.f82690d.hashCode() + w.b(n0.a(this.b, (bVar == null ? 0 : bVar.hashCode()) * 31, 31), 31, this.f82689c)) * 31, 31, this.f82691e)) * 31)) * 31;
        k kVar = this.f82694h;
        return this.f82695i.hashCode() + ((iHashCode + (kVar != null ? kVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "EdpBookNowDataModel(text=" + this.f82688a + ", subtext=" + this.b + ", buttonText=" + this.f82689c + ", onClick=" + this.f82690d + ", isButtonDisabled=" + this.f82691e + ", ctaState=" + this.f82692f + ", backgroundColor=" + this.f82693g + ", nudgeData=" + this.f82694h + ", description=" + this.f82695i + ")";
    }
}
