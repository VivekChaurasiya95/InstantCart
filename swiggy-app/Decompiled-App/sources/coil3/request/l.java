package coil3.request;

import android.content.Context;
import coil3.size.Precision;
import coil3.size.Scale;
import kotlin.jvm.internal.Intrinsics;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13830a;
    public final coil3.size.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Scale f13831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Precision f13832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f13833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f13834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CachePolicy f13835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CachePolicy f13836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CachePolicy f13837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final coil3.i f13838j;

    public l(Context context, coil3.size.f fVar, Scale scale, Precision precision, String str, o oVar, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, coil3.i iVar) {
        this.f13830a = context;
        this.b = fVar;
        this.f13831c = scale;
        this.f13832d = precision;
        this.f13833e = str;
        this.f13834f = oVar;
        this.f13835g = cachePolicy;
        this.f13836h = cachePolicy2;
        this.f13837i = cachePolicy3;
        this.f13838j = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f13830a, lVar.f13830a) && Intrinsics.e(this.b, lVar.b) && this.f13831c == lVar.f13831c && this.f13832d == lVar.f13832d && Intrinsics.e(this.f13833e, lVar.f13833e) && Intrinsics.e(this.f13834f, lVar.f13834f) && this.f13835g == lVar.f13835g && this.f13836h == lVar.f13836h && this.f13837i == lVar.f13837i && Intrinsics.e(this.f13838j, lVar.f13838j);
    }

    public final int hashCode() {
        int iHashCode = (this.f13832d.hashCode() + ((this.f13831c.hashCode() + ((this.b.hashCode() + (this.f13830a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.f13833e;
        return this.f13838j.f13608a.hashCode() + ((this.f13837i.hashCode() + ((this.f13836h.hashCode() + ((this.f13835g.hashCode() + ((this.f13834f.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(context=" + this.f13830a + ", size=" + this.b + ", scale=" + this.f13831c + ", precision=" + this.f13832d + ", diskCacheKey=" + this.f13833e + ", fileSystem=" + this.f13834f + ", memoryCachePolicy=" + this.f13835g + ", diskCachePolicy=" + this.f13836h + ", networkCachePolicy=" + this.f13837i + ", extras=" + this.f13838j + ")";
    }
}
