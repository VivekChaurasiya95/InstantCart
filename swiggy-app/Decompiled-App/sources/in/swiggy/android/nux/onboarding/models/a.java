package in.swiggy.android.nux.onboarding.models;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60883a;
    public final int b;

    public a(String str, int i2) {
        this.f60883a = str;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f60883a.equals(aVar.f60883a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + w.b(-859603086, 29791, this.f60883a);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.b, "LottieImageAssetUpdateParams(assetImageId=image_2, newImageUrl=", this.f60883a, ", outWidth=null, outHeight=null, fallbackDrawable=", ")");
    }
}
