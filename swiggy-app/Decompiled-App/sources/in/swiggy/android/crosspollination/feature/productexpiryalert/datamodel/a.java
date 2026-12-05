package in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.composer.feature.referral.ui.n;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39172a;
    public final CrossButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f39173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f39174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f39175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f39176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f39177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f39178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f39179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f39180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f39181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f39182l;

    public a(String str, CrossButton crossButton, e eVar, e eVar2, long j2, g gVar, g gVar2, h hVar, n nVar, t tVar, Function0 function0, in.swiggy.android.accounts.fragmentservices.impl.e eVar3) {
        crossButton.getClass();
        this.f39172a = str;
        this.b = crossButton;
        this.f39173c = eVar;
        this.f39174d = eVar2;
        this.f39175e = j2;
        this.f39176f = gVar;
        this.f39177g = gVar2;
        this.f39178h = hVar;
        this.f39179i = nVar;
        this.f39180j = tVar;
        this.f39181k = function0;
        this.f39182l = eVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f39172a.equals(aVar.f39172a) && Intrinsics.e(this.b, aVar.b) && this.f39173c.equals(aVar.f39173c) && this.f39174d.equals(aVar.f39174d) && this.f39175e == aVar.f39175e && this.f39176f.equals(aVar.f39176f) && this.f39177g.equals(aVar.f39177g) && this.f39178h.equals(aVar.f39178h) && this.f39179i == aVar.f39179i && this.f39180j == aVar.f39180j && this.f39181k.equals(aVar.f39181k) && this.f39182l == aVar.f39182l;
        }
        return false;
    }

    public final int hashCode() {
        return this.f39182l.hashCode() + androidx.activity.a.e(this.f39181k, (this.f39180j.hashCode() + ((this.f39179i.hashCode() + ((this.f39178h.hashCode() + ((this.f39177g.hashCode() + ((this.f39176f.hashCode() + l.c(o6.a(o6.a((this.b.hashCode() + (this.f39172a.hashCode() * 31)) * 31, 31, this.f39173c), 31, this.f39174d), 31, this.f39175e)) * 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "ProductExpiryAlertDataModel(id=" + this.f39172a + ", crossButton=" + this.b + ", productImage=" + this.f39173c + ", productBackground=" + this.f39174d + ", expiresIn=" + this.f39175e + ", mainText=" + this.f39176f + ", subtext=" + this.f39177g + ", timerStyle=" + this.f39178h + ", onClick=" + this.f39179i + ", onDismiss=" + this.f39180j + ", onExpire=" + this.f39181k + ", analyticsCallBack=" + this.f39182l + ")";
    }
}
