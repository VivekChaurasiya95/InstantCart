package in.swiggy.android.searchresults.aisearchloader;

import androidx.compose.foundation.text.v0;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.dls.j;
import java.util.Map;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.s;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f63941a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.apputils.relevance.a f63942c;

    public g(f fVar, j jVar, in.swiggy.android.apputils.relevance.a aVar) {
        jVar.getClass();
        aVar.getClass();
        this.f63941a = fVar;
        this.b = jVar;
        this.f63942c = aVar;
    }

    public final void a() {
        Map mapA = this.f63941a.a();
        if (mapA.isEmpty()) {
            return;
        }
        try {
            kotlin.sequences.i iVarF = s.f(s.l(CollectionsKt.L(mapA.values()), new in.swiggy.android.nux.login.b(this, LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 28)))), AiSearchLoaderImagePreloader$preload$2.b);
            kotlin.sequences.b bVar = new kotlin.sequences.b(new kotlin.sequences.f(iVarF), new v0(11));
            while (bVar.hasNext()) {
                String str = (String) bVar.next();
                in.swiggy.android.apputils.relevance.a aVar = this.f63942c;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = h.f63943a;
                aVar.getClass();
                str.getClass();
                bucketKey$BucketKeyValue.getClass();
                in.swiggy.android.commonsui.glide.d dVarM0 = ((in.swiggy.android.commonsui.glide.d) ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(aVar.f30387a)).y().Y(str)).p0(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue)).m0(336, 336);
                dVarM0.Q(com.bumptech.glide.request.target.h.i(dVarM0.x, 336, 336), null, dVarM0, com.bumptech.glide.util.f.f15609a);
            }
        } catch (Exception e2) {
            w.l("AiSearchLoaderPreloader", e2);
        }
    }
}
