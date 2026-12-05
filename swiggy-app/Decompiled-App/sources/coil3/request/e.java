package coil3.request;

import coil3.size.Precision;
import coil3.size.Scale;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f13799a;
    public final CoroutineContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoroutineContext f13800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f13801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f13802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f13803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final coil3.size.g f13804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Scale f13805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Precision f13806i;

    public e(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, Function1 function1, Function1 function2, Function1 function3, coil3.size.g gVar, Scale scale, Precision precision) {
        this.f13799a = coroutineContext;
        this.b = coroutineContext2;
        this.f13800c = coroutineContext3;
        this.f13801d = function1;
        this.f13802e = function2;
        this.f13803f = function3;
        this.f13804g = gVar;
        this.f13805h = scale;
        this.f13806i = precision;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f13799a, eVar.f13799a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f13800c, eVar.f13800c) && Intrinsics.e(this.f13801d, eVar.f13801d) && Intrinsics.e(this.f13802e, eVar.f13802e) && Intrinsics.e(this.f13803f, eVar.f13803f) && Intrinsics.e(this.f13804g, eVar.f13804g) && this.f13805h == eVar.f13805h && this.f13806i == eVar.f13806i;
    }

    public final int hashCode() {
        CoroutineContext coroutineContext = this.f13799a;
        int iHashCode = (coroutineContext == null ? 0 : coroutineContext.hashCode()) * 31;
        CoroutineContext coroutineContext2 = this.b;
        int iHashCode2 = (iHashCode + (coroutineContext2 == null ? 0 : coroutineContext2.hashCode())) * 31;
        CoroutineContext coroutineContext3 = this.f13800c;
        int iHashCode3 = (iHashCode2 + (coroutineContext3 == null ? 0 : coroutineContext3.hashCode())) * 923521;
        Function1 function1 = this.f13801d;
        int iHashCode4 = (iHashCode3 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function2 = this.f13802e;
        int iHashCode5 = (iHashCode4 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1 function3 = this.f13803f;
        int iHashCode6 = (iHashCode5 + (function3 == null ? 0 : function3.hashCode())) * 31;
        coil3.size.g gVar = this.f13804g;
        int iHashCode7 = (iHashCode6 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        Scale scale = this.f13805h;
        int iHashCode8 = (iHashCode7 + (scale == null ? 0 : scale.hashCode())) * 31;
        Precision precision = this.f13806i;
        return iHashCode8 + (precision != null ? precision.hashCode() : 0);
    }

    public final String toString() {
        return "Defined(fileSystem=null, interceptorCoroutineContext=" + this.f13799a + ", fetcherCoroutineContext=" + this.b + ", decoderCoroutineContext=" + this.f13800c + ", memoryCachePolicy=null, diskCachePolicy=null, networkCachePolicy=null, placeholderFactory=" + this.f13801d + ", errorFactory=" + this.f13802e + ", fallbackFactory=" + this.f13803f + ", sizeResolver=" + this.f13804g + ", scale=" + this.f13805h + ", precision=" + this.f13806i + ")";
    }
}
