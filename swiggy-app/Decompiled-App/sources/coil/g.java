package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.concurrent.futures.q;
import androidx.lifecycle.Lifecycle;
import coil.fetch.j;
import coil.memory.MemoryCache$Key;
import coil.request.NullRequestDataException;
import coil.request.i;
import coil.request.k;
import coil.request.r;
import coil.request.s;
import coil.request.v;
import coil.util.h;
import coil.util.l;
import java.io.File;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import kotlinx.coroutines.z;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil.request.b f13207a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f13208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f13209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f13210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.ktor.client.plugins.api.c f13211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f13212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f13213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f13214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f13215j;

    public g(Context context, coil.request.b bVar, Lazy lazy, Lazy lazy2, Lazy lazy3, b bVar2, l lVar) {
        this.f13207a = bVar;
        this.b = lazy;
        this.f13208c = lazy2;
        this.f13209d = lazy3;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f13210e = n.a(kotlin.coroutines.g.c(w1VarD, m.f88127a.f87714d).plus(new f(this)));
        lVar.getClass();
        io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(this, new coil.util.m(this, context));
        this.f13211f = cVar;
        this.f13212g = lazy;
        this.f13213h = lazy2;
        d dVar = new d(bVar2);
        int i2 = 1;
        dVar.b(new coil.map.a(i2), HttpUrl.class);
        int i3 = 4;
        dVar.b(new coil.map.a(i3), String.class);
        int i4 = 0;
        dVar.b(new coil.map.a(i4), Uri.class);
        int i5 = 3;
        dVar.b(new coil.map.a(i5), Uri.class);
        int i6 = 2;
        dVar.b(new coil.map.a(i6), Integer.class);
        coil.key.a aVar = new coil.key.a(1);
        Serializable serializable = dVar.f13117c;
        ArrayList arrayList = (ArrayList) serializable;
        arrayList.add(new Pair(aVar, Uri.class));
        arrayList.add(new Pair(new coil.key.a(0), File.class));
        dVar.a(new j(lazy3, lazy2), Uri.class);
        dVar.a(new coil.fetch.a(5), File.class);
        dVar.a(new coil.fetch.a(i4), Uri.class);
        dVar.a(new coil.fetch.a(i5), Uri.class);
        dVar.a(new coil.fetch.a(6), Uri.class);
        dVar.a(new coil.fetch.a(i3), Drawable.class);
        dVar.a(new coil.fetch.a(i2), Bitmap.class);
        dVar.a(new coil.fetch.a(i6), ByteBuffer.class);
        coil.decode.c cVar2 = new coil.decode.c();
        Object obj = dVar.f13119e;
        ((ArrayList) obj).add(cVar2);
        b bVar3 = new b(coil.util.c.c((ArrayList) dVar.f13116a), coil.util.c.c((ArrayList) dVar.b), coil.util.c.c((ArrayList) serializable), coil.util.c.c((ArrayList) dVar.f13118d), coil.util.c.c((ArrayList) obj));
        this.f13214i = bVar3;
        this.f13215j = CollectionsKt.k0(new coil.intercept.b(this, cVar), bVar3.f12982a);
        new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01d8 A[Catch: all -> 0x01ea, TRY_LEAVE, TryCatch #5 {all -> 0x01ea, blocks: (B:105:0x01d4, B:107:0x01d8, B:112:0x01ec, B:113:0x01f4), top: B:124:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01ec A[Catch: all -> 0x01ea, TRY_ENTER, TryCatch #5 {all -> 0x01ea, blocks: (B:105:0x01d4, B:107:0x01d8, B:112:0x01ec, B:113:0x01f4), top: B:124:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0 A[Catch: all -> 0x00dd, PHI: r1 r2 r3 r4
  0x00e0: PHI (r1v15 coil.g) = (r1v3 coil.g), (r1v16 coil.g), (r1v17 coil.g) binds: [B:28:0x0073, B:38:0x00c7, B:40:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r2v17 coil.c) = (r2v5 coil.c), (r2v29 coil.c), (r2v30 coil.c) binds: [B:28:0x0073, B:38:0x00c7, B:40:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r3v10 coil.request.k) = (r3v19 coil.request.k), (r3v20 coil.request.k), (r3v21 coil.request.k) binds: [B:28:0x0073, B:38:0x00c7, B:40:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r4v10 coil.request.r) = (r4v12 coil.request.r), (r4v13 coil.request.r), (r4v14 coil.request.r) binds: [B:28:0x0073, B:38:0x00c7, B:40:0x00d9] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x00dd, blocks: (B:44:0x00e0, B:60:0x0116, B:61:0x0121, B:65:0x0129, B:64:0x0126, B:58:0x0109, B:47:0x00ec, B:55:0x0103, B:50:0x00f2, B:52:0x00fa, B:35:0x00ba, B:37:0x00c4, B:39:0x00c9, B:103:0x01cc, B:104:0x01d3), top: B:125:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ec A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:44:0x00e0, B:60:0x0116, B:61:0x0121, B:65:0x0129, B:64:0x0126, B:58:0x0109, B:47:0x00ec, B:55:0x0103, B:50:0x00f2, B:52:0x00fa, B:35:0x00ba, B:37:0x00c4, B:39:0x00c9, B:103:0x01cc, B:104:0x01d3), top: B:125:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2 A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:44:0x00e0, B:60:0x0116, B:61:0x0121, B:65:0x0129, B:64:0x0126, B:58:0x0109, B:47:0x00ec, B:55:0x0103, B:50:0x00f2, B:52:0x00fa, B:35:0x00ba, B:37:0x00c4, B:39:0x00c9, B:103:0x01cc, B:104:0x01d3), top: B:125:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:44:0x00e0, B:60:0x0116, B:61:0x0121, B:65:0x0129, B:64:0x0126, B:58:0x0109, B:47:0x00ec, B:55:0x0103, B:50:0x00f2, B:52:0x00fa, B:35:0x00ba, B:37:0x00c4, B:39:0x00c9, B:103:0x01cc, B:104:0x01d3), top: B:125:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0102  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103 A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:44:0x00e0, B:60:0x0116, B:61:0x0121, B:65:0x0129, B:64:0x0126, B:58:0x0109, B:47:0x00ec, B:55:0x0103, B:50:0x00f2, B:52:0x00fa, B:35:0x00ba, B:37:0x00c4, B:39:0x00c9, B:103:0x01cc, B:104:0x01d3), top: B:125:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x0109 A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:44:0x00e0, B:60:0x0116, B:61:0x0121, B:65:0x0129, B:64:0x0126, B:58:0x0109, B:47:0x00ec, B:55:0x0103, B:50:0x00f2, B:52:0x00fa, B:35:0x00ba, B:37:0x00c4, B:39:0x00c9, B:103:0x01cc, B:104:0x01d3), top: B:125:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0116 A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:44:0x00e0, B:60:0x0116, B:61:0x0121, B:65:0x0129, B:64:0x0126, B:58:0x0109, B:47:0x00ec, B:55:0x0103, B:50:0x00f2, B:52:0x00fa, B:35:0x00ba, B:37:0x00c4, B:39:0x00c9, B:103:0x01cc, B:104:0x01d3), top: B:125:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126 A[Catch: all -> 0x00dd, TryCatch #6 {all -> 0x00dd, blocks: (B:44:0x00e0, B:60:0x0116, B:61:0x0121, B:65:0x0129, B:64:0x0126, B:58:0x0109, B:47:0x00ec, B:55:0x0103, B:50:0x00f2, B:52:0x00fa, B:35:0x00ba, B:37:0x00c4, B:39:0x00c9, B:103:0x01cc, B:104:0x01d3), top: B:125:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:74:0x016d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0176 A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:75:0x0170, B:77:0x0176, B:86:0x01a1, B:89:0x01a9, B:81:0x0189, B:82:0x018d, B:85:0x019b, B:94:0x01b2, B:96:0x01b6), top: B:116:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0188  */
    /* JADX WARN: Code duplicated, block: B:81:0x0189 A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:75:0x0170, B:77:0x0176, B:86:0x01a1, B:89:0x01a9, B:81:0x0189, B:82:0x018d, B:85:0x019b, B:94:0x01b2, B:96:0x01b6), top: B:116:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x018d A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:75:0x0170, B:77:0x0176, B:86:0x01a1, B:89:0x01a9, B:81:0x0189, B:82:0x018d, B:85:0x019b, B:94:0x01b2, B:96:0x01b6), top: B:116:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x019a  */
    /* JADX WARN: Code duplicated, block: B:85:0x019b A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:75:0x0170, B:77:0x0176, B:86:0x01a1, B:89:0x01a9, B:81:0x0189, B:82:0x018d, B:85:0x019b, B:94:0x01b2, B:96:0x01b6), top: B:116:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a9 A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:75:0x0170, B:77:0x0176, B:86:0x01a1, B:89:0x01a9, B:81:0x0189, B:82:0x018d, B:85:0x019b, B:94:0x01b2, B:96:0x01b6), top: B:116:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b2 A[Catch: all -> 0x01b0, TryCatch #0 {all -> 0x01b0, blocks: (B:75:0x0170, B:77:0x0176, B:86:0x01a1, B:89:0x01a9, B:81:0x0189, B:82:0x018d, B:85:0x019b, B:94:0x01b2, B:96:0x01b6), top: B:116:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01b6 A[Catch: all -> 0x01b0, TRY_LEAVE, TryCatch #0 {all -> 0x01b0, blocks: (B:75:0x0170, B:77:0x0176, B:86:0x01a1, B:89:0x01a9, B:81:0x0189, B:82:0x018d, B:85:0x019b, B:94:0x01b2, B:96:0x01b6), top: B:116:0x0170 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [coil.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [coil.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5, types: [coil.request.k] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [coil.request.r] */
    public static final Object a(g gVar, k kVar, int i2, ContinuationImpl continuationImpl) {
        RealImageLoader$executeMain$1 realImageLoader$executeMain$1;
        ?? r2;
        ?? r1;
        c cVar;
        g gVar2;
        ?? r3;
        ?? r4;
        Bitmap bitmap;
        c cVar2;
        k kVar2;
        r rVar;
        g gVar3;
        g gVar4;
        g gVar5;
        r rVar2;
        k kVar3;
        c cVar3;
        r rVar3;
        k kVar4;
        c cVar4;
        coil.request.l lVar;
        s sVar;
        coil.target.b bVar;
        k kVar5;
        Drawable drawable;
        coil.transition.f fVarA;
        coil.request.j jVar;
        c cVar5;
        Object objD;
        r rVar4;
        k kVar6;
        coil.memory.b bVar2;
        MemoryCache$Key memoryCache$Key;
        coil.memory.a aVarY;
        Bitmap bitmap2;
        Drawable bitmapDrawable;
        coil.target.b bVar3;
        Object objA;
        g gVar6 = gVar;
        k kVar7 = kVar;
        if (continuationImpl instanceof RealImageLoader$executeMain$1) {
            realImageLoader$executeMain$1 = (RealImageLoader$executeMain$1) continuationImpl;
            int i3 = realImageLoader$executeMain$1.f12975h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                realImageLoader$executeMain$1.f12975h = i3 - Integer.MIN_VALUE;
            } else {
                realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(gVar6, continuationImpl);
            }
        } else {
            realImageLoader$executeMain$1 = new RealImageLoader$executeMain$1(gVar6, continuationImpl);
        }
        RealImageLoader$executeMain$1 realImageLoader$executeMain$2 = realImageLoader$executeMain$1;
        Object obj = realImageLoader$executeMain$2.f12973f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = realImageLoader$executeMain$2.f12975h;
        if (i4 != 0) {
            try {
                if (i4 == 1) {
                    c cVar6 = realImageLoader$executeMain$2.f12971d;
                    k kVar8 = realImageLoader$executeMain$2.f12970c;
                    r rVar5 = realImageLoader$executeMain$2.b;
                    g gVar7 = realImageLoader$executeMain$2.f12969a;
                    kotlin.l.b(obj);
                    cVar = cVar6;
                    gVar2 = gVar7;
                    kVar6 = kVar8;
                    rVar4 = rVar5;
                    bVar2 = (coil.memory.b) gVar2.f13212g.getF87262a();
                    if (bVar2 != null) {
                        memoryCache$Key = kVar6.B;
                        if (memoryCache$Key == null) {
                            aVarY = null;
                        } else {
                            aVarY = bVar2.f13293a.y(memoryCache$Key);
                            if (aVarY == null) {
                                aVarY = bVar2.b.c(memoryCache$Key);
                            }
                        }
                        if (aVarY == null) {
                            bitmap2 = null;
                        } else {
                            bitmap2 = aVarY.f13292a;
                        }
                    } else {
                        bitmap2 = null;
                    }
                    if (bitmap2 == null) {
                        bitmapDrawable = null;
                    } else {
                        bitmapDrawable = new BitmapDrawable(kVar6.f13351a.getResources(), bitmap2);
                    }
                    if (bitmapDrawable == null) {
                        Integer num = kVar6.C;
                        kVar6.F.getClass();
                        bitmapDrawable = coil.util.e.b(kVar6, num);
                    }
                    bVar3 = kVar6.f13352c;
                    if (bVar3 != null) {
                        bVar3.f(bitmapDrawable);
                    }
                    cVar.getClass();
                    coil.size.g gVar8 = kVar6.y;
                    realImageLoader$executeMain$2.f12969a = gVar2;
                    realImageLoader$executeMain$2.b = rVar4;
                    realImageLoader$executeMain$2.f12970c = kVar6;
                    realImageLoader$executeMain$2.f12971d = cVar;
                    realImageLoader$executeMain$2.f12972e = bitmap2;
                    realImageLoader$executeMain$2.f12975h = 2;
                    objA = gVar8.a(realImageLoader$executeMain$2);
                    if (objA != coroutineSingletons) {
                        gVar3 = gVar2;
                        cVar2 = cVar;
                        kVar2 = kVar6;
                        bitmap = bitmap2;
                        obj = objA;
                        rVar = rVar4;
                        cVar2.getClass();
                        z zVar = kVar2.t;
                        RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$1 = new RealImageLoader$executeMain$result$1(kVar2, gVar3, (coil.size.f) obj, cVar2, bitmap, null);
                        cVar5 = cVar2;
                        realImageLoader$executeMain$2.f12969a = gVar3;
                        realImageLoader$executeMain$2.b = rVar;
                        realImageLoader$executeMain$2.f12970c = kVar2;
                        realImageLoader$executeMain$2.f12971d = cVar5;
                        realImageLoader$executeMain$2.f12972e = null;
                        realImageLoader$executeMain$2.f12975h = 3;
                        objD = n.D(zVar, realImageLoader$executeMain$result$1, realImageLoader$executeMain$2);
                        if (objD != coroutineSingletons) {
                            cVar4 = cVar5;
                            kVar4 = kVar2;
                            obj = objD;
                            rVar3 = rVar;
                            gVar4 = gVar3;
                        }
                    }
                    return coroutineSingletons;
                }
                if (i4 == 2) {
                    Bitmap bitmap3 = realImageLoader$executeMain$2.f12972e;
                    c cVar7 = realImageLoader$executeMain$2.f12971d;
                    k kVar9 = realImageLoader$executeMain$2.f12970c;
                    r rVar6 = realImageLoader$executeMain$2.b;
                    g gVar9 = realImageLoader$executeMain$2.f12969a;
                    try {
                        kotlin.l.b(obj);
                        bitmap = bitmap3;
                        cVar2 = cVar7;
                        kVar2 = kVar9;
                        rVar = rVar6;
                        gVar3 = gVar9;
                        try {
                            cVar2.getClass();
                            z zVar2 = kVar2.t;
                            RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$2 = new RealImageLoader$executeMain$result$1(kVar2, gVar3, (coil.size.f) obj, cVar2, bitmap, null);
                            cVar5 = cVar2;
                            try {
                                realImageLoader$executeMain$2.f12969a = gVar3;
                                realImageLoader$executeMain$2.b = rVar;
                                realImageLoader$executeMain$2.f12970c = kVar2;
                                realImageLoader$executeMain$2.f12971d = cVar5;
                                realImageLoader$executeMain$2.f12972e = null;
                                realImageLoader$executeMain$2.f12975h = 3;
                                objD = n.D(zVar2, realImageLoader$executeMain$result$2, realImageLoader$executeMain$2);
                                if (objD != coroutineSingletons) {
                                    cVar4 = cVar5;
                                    kVar4 = kVar2;
                                    obj = objD;
                                    rVar3 = rVar;
                                    gVar4 = gVar3;
                                }
                                return coroutineSingletons;
                            } catch (Throwable th) {
                                th = th;
                                kVar3 = kVar2;
                                cVar3 = cVar5;
                                rVar2 = rVar;
                                gVar5 = gVar3;
                                r1 = gVar5;
                                r2 = cVar3;
                                r3 = kVar3;
                                r4 = rVar2;
                                if (th instanceof CancellationException) {
                                    r1.getClass();
                                    r2.getClass();
                                    coil.request.j jVar2 = r3.f13353d;
                                    throw th;
                                }
                                r1.f13211f.getClass();
                                coil.request.e eVarK = io.ktor.client.plugins.api.c.K(r3, th);
                                d(eVarK, r3.f13352c, r2);
                                r4.b();
                                return eVarK;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cVar5 = cVar2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = cVar7;
                        r3 = kVar9;
                        r4 = rVar6;
                        r1 = gVar9;
                    }
                } else {
                    if (i4 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c cVar8 = realImageLoader$executeMain$2.f12971d;
                    k kVar10 = realImageLoader$executeMain$2.f12970c;
                    r rVar7 = realImageLoader$executeMain$2.b;
                    g gVar10 = realImageLoader$executeMain$2.f12969a;
                    kotlin.l.b(obj);
                    gVar4 = gVar10;
                    cVar4 = cVar8;
                    kVar4 = kVar10;
                    rVar3 = rVar7;
                }
                try {
                    lVar = (coil.request.l) obj;
                    if (lVar instanceof s) {
                        sVar = (s) lVar;
                        bVar = kVar4.f13352c;
                        gVar4.getClass();
                        kVar5 = sVar.b;
                        drawable = sVar.f13379a;
                        if (bVar instanceof coil.transition.g) {
                            fVarA = kVar5.f13359j.a((coil.transition.g) bVar, sVar);
                            if (fVarA instanceof coil.transition.d) {
                                bVar.a(drawable);
                            } else {
                                cVar4.getClass();
                                fVarA.a();
                            }
                        } else if (bVar != null) {
                            bVar.a(drawable);
                        }
                        cVar4.getClass();
                        jVar = kVar5.f13353d;
                        if (jVar != null) {
                            jVar.onSuccess();
                        }
                    } else if (lVar instanceof coil.request.e) {
                        coil.target.b bVar4 = kVar4.f13352c;
                        gVar4.getClass();
                        d((coil.request.e) lVar, bVar4, cVar4);
                    }
                    rVar3.b();
                    return lVar;
                } catch (Throwable th4) {
                    th = th4;
                    cVar3 = cVar4;
                    kVar3 = kVar4;
                    rVar2 = rVar3;
                    gVar5 = gVar4;
                    r1 = gVar5;
                    r2 = cVar3;
                    r3 = kVar3;
                    r4 = rVar2;
                    if (th instanceof CancellationException) {
                        r1.getClass();
                        r2.getClass();
                        coil.request.j jVar3 = r3.f13353d;
                        throw th;
                    }
                    r1.f13211f.getClass();
                    coil.request.e eVarK2 = io.ktor.client.plugins.api.c.K(r3, th);
                    d(eVarK2, r3.f13352c, r2);
                    r4.b();
                    return eVarK2;
                }
            } catch (Throwable th5) {
                th = th5;
                r2 = gVar6;
                r1 = -2147483648;
                r3 = i4;
                r4 = kVar7;
            }
        } else {
            kotlin.l.b(obj);
            io.ktor.client.plugins.api.c cVar9 = gVar6.f13211f;
            g1 g1VarR = n.r(realImageLoader$executeMain$2.getContext());
            cVar9.getClass();
            Lifecycle lifecycle = kVar7.x;
            coil.target.b bVar5 = kVar7.f13352c;
            r vVar = bVar5 instanceof coil.target.a ? new v((g) cVar9.b, kVar7, (coil.target.a) bVar5, lifecycle, g1VarR) : new coil.request.a(lifecycle, g1VarR);
            vVar.a();
            i iVarA = k.a(kVar);
            iVarA.b = gVar6.f13207a;
            iVarA.z = null;
            k kVarB = iVarA.b();
            c cVar10 = c.f12986a;
            try {
                if (kVarB.b.equals(coil.request.m.b)) {
                    throw new NullRequestDataException("The request's data is null.");
                }
                vVar.c();
                gVar2 = gVar6;
                cVar = cVar10;
                kVar6 = kVarB;
                rVar4 = vVar;
                if (i2 == 0) {
                    Lifecycle lifecycle2 = kVarB.x;
                    realImageLoader$executeMain$2.f12969a = gVar6;
                    realImageLoader$executeMain$2.b = vVar;
                    realImageLoader$executeMain$2.f12970c = kVarB;
                    realImageLoader$executeMain$2.f12971d = cVar10;
                    realImageLoader$executeMain$2.f12975h = 1;
                    gVar2 = gVar6;
                    cVar = cVar10;
                    kVar6 = kVarB;
                    rVar4 = vVar;
                    if (coil.util.c.a(lifecycle2, realImageLoader$executeMain$2) != coroutineSingletons) {
                        bVar2 = (coil.memory.b) gVar2.f13212g.getF87262a();
                        if (bVar2 != null) {
                            memoryCache$Key = kVar6.B;
                            if (memoryCache$Key == null) {
                                aVarY = null;
                            } else {
                                aVarY = bVar2.f13293a.y(memoryCache$Key);
                                if (aVarY == null) {
                                    aVarY = bVar2.b.c(memoryCache$Key);
                                }
                            }
                            if (aVarY == null) {
                                bitmap2 = null;
                            } else {
                                bitmap2 = aVarY.f13292a;
                            }
                        } else {
                            bitmap2 = null;
                        }
                        if (bitmap2 == null) {
                            bitmapDrawable = null;
                        } else {
                            bitmapDrawable = new BitmapDrawable(kVar6.f13351a.getResources(), bitmap2);
                        }
                        if (bitmapDrawable == null) {
                            Integer num2 = kVar6.C;
                            kVar6.F.getClass();
                            bitmapDrawable = coil.util.e.b(kVar6, num2);
                        }
                        bVar3 = kVar6.f13352c;
                        if (bVar3 != null) {
                            bVar3.f(bitmapDrawable);
                        }
                        cVar.getClass();
                        coil.size.g gVar11 = kVar6.y;
                        realImageLoader$executeMain$2.f12969a = gVar2;
                        realImageLoader$executeMain$2.b = rVar4;
                        realImageLoader$executeMain$2.f12970c = kVar6;
                        realImageLoader$executeMain$2.f12971d = cVar;
                        realImageLoader$executeMain$2.f12972e = bitmap2;
                        realImageLoader$executeMain$2.f12975h = 2;
                        objA = gVar11.a(realImageLoader$executeMain$2);
                        if (objA != coroutineSingletons) {
                            gVar3 = gVar2;
                            cVar2 = cVar;
                            kVar2 = kVar6;
                            bitmap = bitmap2;
                            obj = objA;
                            rVar = rVar4;
                            cVar2.getClass();
                            z zVar3 = kVar2.t;
                            RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$3 = new RealImageLoader$executeMain$result$1(kVar2, gVar3, (coil.size.f) obj, cVar2, bitmap, null);
                            cVar5 = cVar2;
                            realImageLoader$executeMain$2.f12969a = gVar3;
                            realImageLoader$executeMain$2.b = rVar;
                            realImageLoader$executeMain$2.f12970c = kVar2;
                            realImageLoader$executeMain$2.f12971d = cVar5;
                            realImageLoader$executeMain$2.f12972e = null;
                            realImageLoader$executeMain$2.f12975h = 3;
                            objD = n.D(zVar3, realImageLoader$executeMain$result$3, realImageLoader$executeMain$2);
                            if (objD != coroutineSingletons) {
                                cVar4 = cVar5;
                                kVar4 = kVar2;
                                obj = objD;
                                rVar3 = rVar;
                                gVar4 = gVar3;
                                lVar = (coil.request.l) obj;
                                if (lVar instanceof s) {
                                    sVar = (s) lVar;
                                    bVar = kVar4.f13352c;
                                    gVar4.getClass();
                                    kVar5 = sVar.b;
                                    drawable = sVar.f13379a;
                                    if (bVar instanceof coil.transition.g) {
                                        fVarA = kVar5.f13359j.a((coil.transition.g) bVar, sVar);
                                        if (fVarA instanceof coil.transition.d) {
                                            bVar.a(drawable);
                                        } else {
                                            cVar4.getClass();
                                            fVarA.a();
                                        }
                                    } else if (bVar != null) {
                                        bVar.a(drawable);
                                    }
                                    cVar4.getClass();
                                    jVar = kVar5.f13353d;
                                    if (jVar != null) {
                                        jVar.onSuccess();
                                    }
                                } else if (lVar instanceof coil.request.e) {
                                    coil.target.b bVar6 = kVar4.f13352c;
                                    gVar4.getClass();
                                    d((coil.request.e) lVar, bVar6, cVar4);
                                }
                                rVar3.b();
                                return lVar;
                            }
                        }
                    }
                } else {
                    bVar2 = (coil.memory.b) gVar2.f13212g.getF87262a();
                    if (bVar2 != null) {
                        memoryCache$Key = kVar6.B;
                        if (memoryCache$Key == null) {
                            aVarY = null;
                        } else {
                            aVarY = bVar2.f13293a.y(memoryCache$Key);
                            if (aVarY == null) {
                                aVarY = bVar2.b.c(memoryCache$Key);
                            }
                        }
                        if (aVarY == null) {
                            bitmap2 = null;
                        } else {
                            bitmap2 = aVarY.f13292a;
                        }
                    } else {
                        bitmap2 = null;
                    }
                    if (bitmap2 == null) {
                        bitmapDrawable = null;
                    } else {
                        bitmapDrawable = new BitmapDrawable(kVar6.f13351a.getResources(), bitmap2);
                    }
                    if (bitmapDrawable == null) {
                        Integer num3 = kVar6.C;
                        kVar6.F.getClass();
                        bitmapDrawable = coil.util.e.b(kVar6, num3);
                    }
                    bVar3 = kVar6.f13352c;
                    if (bVar3 != null) {
                        bVar3.f(bitmapDrawable);
                    }
                    cVar.getClass();
                    coil.size.g gVar12 = kVar6.y;
                    realImageLoader$executeMain$2.f12969a = gVar2;
                    realImageLoader$executeMain$2.b = rVar4;
                    realImageLoader$executeMain$2.f12970c = kVar6;
                    realImageLoader$executeMain$2.f12971d = cVar;
                    realImageLoader$executeMain$2.f12972e = bitmap2;
                    realImageLoader$executeMain$2.f12975h = 2;
                    objA = gVar12.a(realImageLoader$executeMain$2);
                    if (objA != coroutineSingletons) {
                        gVar3 = gVar2;
                        cVar2 = cVar;
                        kVar2 = kVar6;
                        bitmap = bitmap2;
                        obj = objA;
                        rVar = rVar4;
                        cVar2.getClass();
                        z zVar4 = kVar2.t;
                        RealImageLoader$executeMain$result$1 realImageLoader$executeMain$result$4 = new RealImageLoader$executeMain$result$1(kVar2, gVar3, (coil.size.f) obj, cVar2, bitmap, null);
                        cVar5 = cVar2;
                        realImageLoader$executeMain$2.f12969a = gVar3;
                        realImageLoader$executeMain$2.b = rVar;
                        realImageLoader$executeMain$2.f12970c = kVar2;
                        realImageLoader$executeMain$2.f12971d = cVar5;
                        realImageLoader$executeMain$2.f12972e = null;
                        realImageLoader$executeMain$2.f12975h = 3;
                        objD = n.D(zVar4, realImageLoader$executeMain$result$4, realImageLoader$executeMain$2);
                        if (objD != coroutineSingletons) {
                            cVar4 = cVar5;
                            kVar4 = kVar2;
                            obj = objD;
                            rVar3 = rVar;
                            gVar4 = gVar3;
                            lVar = (coil.request.l) obj;
                            if (lVar instanceof s) {
                                sVar = (s) lVar;
                                bVar = kVar4.f13352c;
                                gVar4.getClass();
                                kVar5 = sVar.b;
                                drawable = sVar.f13379a;
                                if (bVar instanceof coil.transition.g) {
                                    fVarA = kVar5.f13359j.a((coil.transition.g) bVar, sVar);
                                    if (fVarA instanceof coil.transition.d) {
                                        bVar.a(drawable);
                                    } else {
                                        cVar4.getClass();
                                        fVarA.a();
                                    }
                                } else if (bVar != null) {
                                    bVar.a(drawable);
                                }
                                cVar4.getClass();
                                jVar = kVar5.f13353d;
                                if (jVar != null) {
                                    jVar.onSuccess();
                                }
                            } else if (lVar instanceof coil.request.e) {
                                coil.target.b bVar7 = kVar4.f13352c;
                                gVar4.getClass();
                                d((coil.request.e) lVar, bVar7, cVar4);
                            }
                            rVar3.b();
                            return lVar;
                        }
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th6) {
                th = th6;
                r1 = gVar6;
                r2 = cVar10;
                r3 = kVarB;
                r4 = vVar;
            }
        }
        try {
            if (th instanceof CancellationException) {
                r1.getClass();
                r2.getClass();
                coil.request.j jVar4 = r3.f13353d;
                throw th;
            }
            r1.f13211f.getClass();
            coil.request.e eVarK3 = io.ktor.client.plugins.api.c.K(r3, th);
            d(eVarK3, r3.f13352c, r2);
            r4.b();
            return eVarK3;
        } catch (Throwable th7) {
            r4.b();
            throw th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static void d(coil.request.e eVar, coil.target.b bVar, c cVar) {
        k kVar = eVar.b;
        Drawable drawable = eVar.f13335a;
        if (bVar instanceof coil.transition.g) {
            coil.transition.f fVarA = kVar.f13359j.a((coil.transition.g) bVar, eVar);
            if (fVarA instanceof coil.transition.d) {
                bVar.q(drawable);
            } else {
                cVar.getClass();
                fVarA.a();
            }
        } else if (bVar != null) {
            bVar.q(drawable);
        }
        cVar.getClass();
        coil.request.j jVar = kVar.f13353d;
        if (jVar == null) {
            return;
        }
        jVar.onError();
    }

    public final coil.request.d b(k kVar) {
        n.e(this.f13210e, null, null, new RealImageLoader$enqueue$job$1(this, kVar, null), 3);
        coil.target.b bVar = kVar.f13352c;
        return bVar instanceof coil.target.a ? h.c(((coil.target.a) bVar).b).b() : new coil.request.m(1);
    }

    public final Object c(k kVar, ContinuationImpl continuationImpl) {
        return n.k(new RealImageLoader$execute$2(this, kVar, null), continuationImpl);
    }
}
