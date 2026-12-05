package in.swiggy.android.commonsui.glide;

import android.content.Context;
import androidx.activity.f0;
import androidx.appcompat.app.w;
import androidx.compose.foundation.text.d0;
import com.bumptech.glide.j;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.load.engine.o;
import in.swiggy.android.CommonAppApplication;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.u;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/commonsui/glide/GlideModuleConfiguration;", "Lkotlin/jvm/internal/u;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GlideModuleConfiguration extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f32264a = Math.min((int) (Runtime.getRuntime().maxMemory() / 8), 67108864);

    public static void l0(HashMap map, Context context, BucketKey$BucketKeyValue bucketKey$BucketKeyValue, long j2) {
        File file = new File(context.getCacheDir(), bucketKey$BucketKeyValue.toString());
        n nVar = new n();
        nVar.f15273a = file;
        nVar.b = j2;
        map.put(bucketKey$BucketKeyValue, nVar);
    }

    @Override // kotlin.jvm.internal.u
    public final void X(Context context, com.bumptech.glide.c cVar, j jVar) {
        Object applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        CommonAppApplication commonAppApplication = (CommonAppApplication) ((f) applicationContext);
        ArrayList arrayList = new ArrayList();
        dagger.a aVar = commonAppApplication.y;
        if (aVar == null) {
            Intrinsics.l("baseUrlInterceptor");
            throw null;
        }
        arrayList.add(aVar.get());
        dagger.a aVar2 = commonAppApplication.x;
        if (aVar2 == null) {
            Intrinsics.l("glideImageSizeInterceptor");
            throw null;
        }
        arrayList.add(aVar2.get());
        dagger.a aVar3 = commonAppApplication.I;
        if (aVar3 == null) {
            Intrinsics.l("mediaRequestMetadataInterceptor");
            throw null;
        }
        arrayList.add(aVar3.get());
        dagger.a aVar4 = commonAppApplication.M;
        if (aVar4 == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        ((in.swiggy.android.commoninterfaces.d) aVar4.get()).getClass();
        dagger.a aVar5 = commonAppApplication.F;
        if (aVar5 == null) {
            Intrinsics.l("networkConfigUtils");
            throw null;
        }
        ((in.swiggy.android.tejas.network.retrofit.utils.d) aVar5.get()).getClass();
        dagger.a aVar6 = commonAppApplication.z;
        if (aVar6 == null) {
            Intrinsics.l("okHttpClient");
            throw null;
        }
        Object obj = aVar6.get();
        obj.getClass();
        new d0(jVar, this, context, cVar).invoke(arrayList, (OkHttpClient.Builder) obj);
    }

    @Override // kotlin.jvm.internal.u
    public final void e(Context context, com.bumptech.glide.g gVar) {
        context.getClass();
        long j2 = in.swiggy.android.feature.logout.a.F(context.getApplicationContext()).getLong("image_cache_config", 104857600L);
        long j3 = j2 >= 104857600 ? j2 : 104857600L;
        com.facebook.appevents.j.H("DEVICE_SPECIFICATIONS", p0.i(new Pair("glide_disk_cache_size", Long.valueOf(j3))));
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        HashMap map = new HashMap();
        ref$ObjectRef.f87429a = map;
        double d2 = j3;
        long j4 = (long) (0.35d * d2);
        l0(map, context, BucketKey$BucketKeyValue.AGGRESSIVE, j4);
        l0((HashMap) ref$ObjectRef.f87429a, context, BucketKey$BucketKeyValue.MODERATE_HIGH, j4);
        l0((HashMap) ref$ObjectRef.f87429a, context, BucketKey$BucketKeyValue.MODERATE_LOW, (long) (0.2d * d2));
        l0((HashMap) ref$ObjectRef.f87429a, context, BucketKey$BucketKeyValue.PASSIVE, (long) (d2 * 0.1d));
        b bVar = new b();
        DecodeFormat decodeFormat = DecodeFormat.DEFAULT;
        com.bumptech.glide.e.g(decodeFormat);
        gVar.f15038m = new w((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) bVar.B(com.bumptech.glide.load.resource.bitmap.n.f15419f, decodeFormat).B(com.bumptech.glide.load.resource.gif.f.f15486a, decodeFormat)).g(o.b));
        gVar.f15032g = new com.bumptech.glide.load.engine.executor.e(com.bumptech.glide.load.engine.executor.g.f15230c);
        gVar.f15037l = 4;
        gVar.f15034i = new f0(ref$ObjectRef, 19);
        gVar.f15031f = new com.bumptech.glide.load.engine.cache.f(f32264a);
    }
}
