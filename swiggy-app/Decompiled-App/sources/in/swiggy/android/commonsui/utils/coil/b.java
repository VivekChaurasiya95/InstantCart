package in.swiggy.android.commonsui.utils.coil;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.s0;
import coil.decode.DataSource;
import coil.fetch.h;
import coil.request.n;
import coil.request.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.target.i;
import com.bumptech.glide.util.f;
import in.swiggy.android.commonsui.glide.e;
import java.io.File;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.m;
import okio.e0;
import okio.o;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32559a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f32560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f32561d;

    public b(String str, n nVar) {
        str.getClass();
        nVar.getClass();
        this.f32559a = str;
        this.b = nVar;
        this.f32560c = nVar.f13364a.getApplicationContext();
        this.f32561d = new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.fetch.h
    public final Object a(d dVar) {
        GlideSourceFetcher$fetch$1 glideSourceFetcher$fetch$1;
        Object failure;
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue;
        Object failure2;
        Object obj;
        if (dVar instanceof GlideSourceFetcher$fetch$1) {
            glideSourceFetcher$fetch$1 = (GlideSourceFetcher$fetch$1) dVar;
            int i2 = glideSourceFetcher$fetch$1.f32555c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                glideSourceFetcher$fetch$1.f32555c = i2 - Integer.MIN_VALUE;
            } else {
                glideSourceFetcher$fetch$1 = new GlideSourceFetcher$fetch$1(this, (ContinuationImpl) dVar);
            }
        } else {
            glideSourceFetcher$fetch$1 = new GlideSourceFetcher$fetch$1(this, (ContinuationImpl) dVar);
        }
        Object objS = glideSourceFetcher$fetch$1.f32554a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = glideSourceFetcher$fetch$1.f32555c;
        if (i3 == 0) {
            l.b(objS);
            p pVar = (p) this.b.f13373k.f13378a.get("swiggy_glide_bucket");
            String str = (String) (pVar == null ? null : pVar.f13377a);
            if (str != null) {
                try {
                    k kVar = Result.b;
                    failure = BucketKey$BucketKeyValue.valueOf(str);
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                bucketKey$BucketKeyValue = (BucketKey$BucketKeyValue) failure;
                if (bucketKey$BucketKeyValue == null) {
                    try {
                        k kVar3 = Result.b;
                        failure2 = BucketKey$BucketKeyValue.valueOf("AGGRESSIVE");
                    } catch (Throwable th2) {
                        k kVar4 = Result.b;
                        failure2 = new Result.Failure(th2);
                    }
                    obj = BucketKey$BucketKeyValue.AGGRESSIVE;
                    if (failure2 instanceof Result.Failure) {
                        failure2 = obj;
                    }
                    bucketKey$BucketKeyValue = (BucketKey$BucketKeyValue) failure2;
                }
            } else {
                k kVar5 = Result.b;
                failure2 = BucketKey$BucketKeyValue.valueOf("AGGRESSIVE");
                obj = BucketKey$BucketKeyValue.AGGRESSIVE;
                if (failure2 instanceof Result.Failure) {
                    failure2 = obj;
                }
                bucketKey$BucketKeyValue = (BucketKey$BucketKeyValue) failure2;
            }
            glideSourceFetcher$fetch$1.f32555c = 1;
            m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(glideSourceFetcher$fetch$1));
            mVar.t();
            i aVar = new a(mVar, this);
            mVar.v(new s0(10, this, aVar));
            com.bumptech.glide.l lVarI = ((e) com.bumptech.glide.c.d(this.f32560c)).i(File.class);
            if (g.w == null) {
                g.w = (g) ((g) new g().D(true)).b();
            }
            in.swiggy.android.commonsui.glide.d dVarF0 = ((in.swiggy.android.commonsui.glide.d) ((in.swiggy.android.commonsui.glide.d) lVarI.a(g.w)).Y(this.f32559a)).p0(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue)).q0().h0().f0(new in.swiggy.android.commonsui.glide.b());
            dVarF0.Q(aVar, null, dVarF0, f.f15609a);
            objS = mVar.s();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objS == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objS);
        }
        String str2 = e0.b;
        return new coil.fetch.l(in.swiggy.android.feature.egregiouscart.d.r(in.swiggy.dls.componentkit.view.recycler.c.g((File) objS), o.SYSTEM, 12), null, DataSource.NETWORK);
    }
}
