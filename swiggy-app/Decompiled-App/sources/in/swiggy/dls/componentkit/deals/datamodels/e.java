package in.swiggy.dls.componentkit.deals.datamodels;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f80858a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f80859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f80860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f80861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f80862f;

    public e(in.swiggy.android.dls.imageloading.e eVar, String str, TextColor textColor, List list, DoTextInfoV2 doTextInfoV2, boolean z) {
        str.getClass();
        textColor.getClass();
        list.getClass();
        this.f80858a = eVar;
        this.b = str;
        this.f80859c = textColor;
        this.f80860d = list;
        this.f80861e = doTextInfoV2;
        this.f80862f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f80858a.equals(eVar.f80858a) && Intrinsics.e(this.b, eVar.b) && this.f80859c == eVar.f80859c && Intrinsics.e(this.f80860d, eVar.f80860d) && this.f80861e.equals(eVar.f80861e) && this.f80862f == eVar.f80862f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f80862f) + n0.a(this.f80861e, l.d(x0.c(this.f80859c, w.b(this.f80858a.hashCode() * 31, 31, this.b), 31), 31, this.f80860d), 31);
    }

    public final String toString() {
        return "OfferDetails(offerImage=" + this.f80858a + ", offerText=" + this.b + ", offerTextColor=" + this.f80859c + ", gradientColours=" + this.f80860d + ", rightTextInfo=" + this.f80861e + ", isV2=" + this.f80862f + ")";
    }
}
