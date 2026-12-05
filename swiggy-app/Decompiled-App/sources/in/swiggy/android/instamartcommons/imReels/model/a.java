package in.swiggy.android.instamartcommons.imReels.model;

import androidx.databinding.ObservableField;
import defpackage.w;
import in.swiggy.android.tejas.im.reels.ImReelWidgetEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55177a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f55178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImReelWidgetEntity f55179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f55180e;

    public a(String str, String str2, in.swiggy.android.dls.imageloading.e eVar, ImReelWidgetEntity imReelWidgetEntity) {
        str.getClass();
        str2.getClass();
        this.f55177a = str;
        this.b = str2;
        this.f55178c = eVar;
        this.f55179d = imReelWidgetEntity;
        this.f55180e = new ObservableField(ReelItemState.THUMBNAIL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f55177a, aVar.f55177a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f55178c, aVar.f55178c) && this.f55179d.equals(aVar.f55179d);
    }

    public final int hashCode() {
        int iB = w.b(this.f55177a.hashCode() * 31, 31, this.b);
        in.swiggy.android.dls.imageloading.e eVar = this.f55178c;
        return this.f55179d.hashCode() + ((iB + (eVar == null ? 0 : eVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("VideoFeedItem(id=", this.f55177a, ", videoUrl=", this.b, ", thumbnailImageData=");
        sbW.append(this.f55178c);
        sbW.append(", reelEntity=");
        sbW.append(this.f55179d);
        sbW.append(")");
        return sbW.toString();
    }
}
