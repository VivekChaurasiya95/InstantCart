package in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel;

import androidx.appcompat.widget.a1;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.composer.feature.referral.ui.n;
import in.swiggy.android.crosspollination.feature.bottommediasheet.d;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39128a;
    public final CrossButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f39129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCreativeType f39130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f39131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f39132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f39133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a f39134h;

    public a(String str, CrossButton crossButton, float f2, MediaCreativeType mediaCreativeType, n nVar, d dVar, e eVar, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        str.getClass();
        crossButton.getClass();
        mediaCreativeType.getClass();
        this.f39128a = str;
        this.b = crossButton;
        this.f39129c = f2;
        this.f39130d = mediaCreativeType;
        this.f39131e = nVar;
        this.f39132f = dVar;
        this.f39133g = eVar;
        this.f39134h = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Intrinsics.e(this.f39128a, aVar.f39128a) && Intrinsics.e(this.b, aVar.b) && Float.compare(this.f39129c, aVar.f39129c) == 0 && this.f39130d == aVar.f39130d && this.f39131e == aVar.f39131e && this.f39132f == aVar.f39132f && this.f39133g.equals(aVar.f39133g) && this.f39134h == aVar.f39134h;
        }
        return false;
    }

    public final int hashCode() {
        return this.f39134h.hashCode() + o6.a((this.f39132f.hashCode() + ((this.f39131e.hashCode() + ((this.f39130d.hashCode() + a1.c(this.f39129c, (this.b.hashCode() + (this.f39128a.hashCode() * 31)) * 31, 31)) * 31)) * 31)) * 31, 31, this.f39133g);
    }

    public final String toString() {
        return "BottomMediaSheetDataModel(id=" + this.f39128a + ", crossButton=" + this.b + ", aspectRatio=" + this.f39129c + ", mediaType=" + this.f39130d + ", onClick=" + this.f39131e + ", onDismiss=" + this.f39132f + ", mediaData=" + this.f39133g + ", analyticsCallBack=" + this.f39134h + ")";
    }
}
