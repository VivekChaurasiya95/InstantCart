package coil;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.StatFs;
import coil.util.h;
import coil.util.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.InitializedLazyImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.io.m;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.r;
import kotlinx.coroutines.o0;
import okio.e0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13116a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Serializable f13117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f13119e;

    public d(b bVar) {
        this.f13116a = CollectionsKt.G0(bVar.f12982a);
        this.b = CollectionsKt.G0(bVar.b);
        this.f13117c = CollectionsKt.G0(bVar.f12983c);
        this.f13118d = CollectionsKt.G0(bVar.f12984d);
        this.f13119e = CollectionsKt.G0(bVar.f12985e);
    }

    public void a(coil.fetch.g gVar, Class cls) {
        ((ArrayList) this.f13118d).add(new Pair(gVar, cls));
    }

    public void b(coil.map.a aVar, Class cls) {
        ((ArrayList) this.b).add(new Pair(aVar, cls));
    }

    public g c() {
        Context context = (Context) this.f13116a;
        coil.request.b bVar = (coil.request.b) this.b;
        Lazy lazy = LazyKt.lazy(new Function0<coil.memory.b>() { // from class: coil.ImageLoader$Builder$build$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                coil.memory.g dVar;
                int largeMemoryClass;
                Context context2 = (Context) this.b.f13116a;
                Bitmap.Config[] configArr = h.f13422a;
                double d2 = 0.2d;
                try {
                    Object systemService = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d2 = 0.15d;
                    }
                } catch (Exception unused) {
                }
                int i2 = 0;
                coil.memory.f fVar = new coil.memory.f(0);
                if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    Bitmap.Config[] configArr2 = h.f13422a;
                    try {
                        Object systemService2 = context2.getSystemService((Class<Object>) ActivityManager.class);
                        systemService2.getClass();
                        ActivityManager activityManager = (ActivityManager) systemService2;
                        largeMemoryClass = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    } catch (Exception unused2) {
                        largeMemoryClass = 256;
                    }
                    i2 = (int) (d2 * ((double) largeMemoryClass) * 1024.0d * 1024.0d);
                }
                if (i2 > 0) {
                    in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                    aVar.f73254a = fVar;
                    aVar.b = new coil.memory.d(i2, aVar);
                    dVar = aVar;
                } else {
                    dVar = new com.airbnb.lottie.network.d(fVar, 16);
                }
                return new coil.memory.b(dVar, fVar);
            }
        });
        Lazy lazy2 = LazyKt.lazy(new Function0<coil.disk.g>() { // from class: coil.ImageLoader$Builder$build$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                coil.disk.g gVar;
                l lVar = l.f13428a;
                Context context2 = (Context) this.b.f13116a;
                synchronized (lVar) {
                    gVar = l.b;
                    if (gVar == null) {
                        o oVar = o.SYSTEM;
                        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                        Bitmap.Config[] configArr = h.f13422a;
                        File cacheDir = context2.getCacheDir();
                        cacheDir.mkdirs();
                        File fileE = m.e(cacheDir);
                        String str = e0.b;
                        e0 e0VarG = in.swiggy.dls.componentkit.view.recycler.c.g(fileE);
                        long jF = 10485760;
                        try {
                            StatFs statFs = new StatFs(e0VarG.toFile().getAbsolutePath());
                            jF = r.f((long) (0.02d * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), 10485760L, 262144000L);
                        } catch (Exception unused) {
                        }
                        coil.disk.g gVar2 = new coil.disk.g(jF, dVar, oVar, e0VarG);
                        l.b = gVar2;
                        gVar = gVar2;
                    }
                }
                return gVar;
            }
        });
        Lazy lazy3 = (InitializedLazyImpl) this.f13117c;
        if (lazy3 == null) {
            lazy3 = LazyKt.lazy(ImageLoader$Builder$build$3.b);
        }
        b bVar2 = (b) this.f13118d;
        if (bVar2 == null) {
            EmptyList emptyList = EmptyList.f87280a;
            bVar2 = new b(emptyList, emptyList, emptyList, emptyList, emptyList);
        }
        return new g(context, bVar, lazy, lazy2, lazy3, bVar2, (l) this.f13119e);
    }

    public d(Context context) {
        this.f13116a = context.getApplicationContext();
        this.b = coil.util.e.f13419a;
        this.f13117c = null;
        this.f13118d = null;
        this.f13119e = new l();
    }
}
