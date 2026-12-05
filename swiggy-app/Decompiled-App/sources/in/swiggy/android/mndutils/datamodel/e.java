package in.swiggy.android.mndutils.datamodel;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57119a;
    public final BucketKey$BucketKeyValue b;

    public e(String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        str.getClass();
        bucketKey$BucketKeyValue.getClass();
        this.f57119a = str;
        this.b = bucketKey$BucketKeyValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f57119a, eVar.f57119a) && this.b == eVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57119a.hashCode() * 31);
    }

    public final String toString() {
        return "Image(url=" + this.f57119a + ", bucketKeyValue=" + this.b + ")";
    }
}
