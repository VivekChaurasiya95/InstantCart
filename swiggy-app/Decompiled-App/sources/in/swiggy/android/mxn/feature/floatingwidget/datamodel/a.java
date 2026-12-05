package in.swiggy.android.mxn.feature.floatingwidget.datamodel;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.feature.floatingwidget.c;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58838a;
    public final CrossButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f58839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a f58840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaCreativeType f58841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f58842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LottieStyle f58844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f58845i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e f58846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f58847k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f58848l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f58849m;

    public a(String str, CrossButton crossButton, e eVar, in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVar, MediaCreativeType mediaCreativeType, e eVar2, String str2, LottieStyle lottieStyle, List list, in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e eVar3, x xVar, c cVar, ObservableBoolean observableBoolean) {
        str.getClass();
        crossButton.getClass();
        mediaCreativeType.getClass();
        this.f58838a = str;
        this.b = crossButton;
        this.f58839c = eVar;
        this.f58840d = aVar;
        this.f58841e = mediaCreativeType;
        this.f58842f = eVar2;
        this.f58843g = str2;
        this.f58844h = lottieStyle;
        this.f58845i = list;
        this.f58846j = eVar3;
        this.f58847k = xVar;
        this.f58848l = cVar;
        this.f58849m = observableBoolean;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f58838a, aVar.f58838a) && Intrinsics.e(this.b, aVar.b) && this.f58839c.equals(aVar.f58839c) && Intrinsics.e(this.f58840d, aVar.f58840d) && this.f58841e == aVar.f58841e && Intrinsics.e(this.f58842f, aVar.f58842f) && Intrinsics.e(this.f58843g, aVar.f58843g) && Intrinsics.e(this.f58844h, aVar.f58844h) && Intrinsics.e(this.f58845i, aVar.f58845i) && this.f58846j == aVar.f58846j && this.f58847k == aVar.f58847k && this.f58848l == aVar.f58848l && Intrinsics.e(this.f58849m, aVar.f58849m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = o6.a((this.b.hashCode() + (this.f58838a.hashCode() * 31)) * 31, 31, this.f58839c);
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVar = this.f58840d;
        int iHashCode = (this.f58841e.hashCode() + ((iA + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31;
        e eVar = this.f58842f;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str = this.f58843g;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        LottieStyle lottieStyle = this.f58844h;
        int iHashCode4 = (iHashCode3 + (lottieStyle == null ? 0 : lottieStyle.hashCode())) * 31;
        List list = this.f58845i;
        int iHashCode5 = (this.f58848l.hashCode() + ((this.f58847k.hashCode() + ((this.f58846j.hashCode() + ((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31)) * 31)) * 31)) * 31;
        ObservableBoolean observableBoolean = this.f58849m;
        return iHashCode5 + (observableBoolean != null ? observableBoolean.hashCode() : 0);
    }

    public final String toString() {
        return "FloatyWidgetDataModel(id=" + this.f58838a + ", crossButton=" + this.b + ", crossButtonData=" + this.f58839c + ", containerStyle=" + this.f58840d + ", mediaType=" + this.f58841e + ", mediaData=" + this.f58842f + ", lottieId=" + this.f58843g + ", lottieStyle=" + this.f58844h + ", dynamicData=" + this.f58845i + ", onClick=" + this.f58846j + ", onDismiss=" + this.f58847k + ", analyticsCallBack=" + this.f58848l + ", isCartCroutonVisible=" + this.f58849m + ")";
    }
}
