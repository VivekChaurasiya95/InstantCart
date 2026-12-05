package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.a0;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.p1;
import androidx.camera.core.r0;
import androidx.camera.core.x0;
import com.google.android.exoplayer2.analytics.v;
import com.google.android.exoplayer2.analytics.x;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.g1;
import com.google.android.exoplayer2.l0;
import com.google.android.exoplayer2.s1;
import com.google.android.exoplayer2.source.b0;
import com.google.android.exoplayer2.source.e0;
import com.google.android.exoplayer2.source.h1;
import com.google.android.exoplayer2.source.i0;
import com.google.android.exoplayer2.source.j1;
import com.google.android.exoplayer2.source.m0;
import com.google.android.exoplayer2.source.y;
import com.newrelic.agent.android.payload.AbstractFileStore;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1372a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f1379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f1380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f1381k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f1382l;

    public n(l0 l0Var, v vVar, Handler handler, x xVar) {
        this.b = xVar;
        this.f1376f = l0Var;
        this.f1381k = new h1();
        this.f1374d = new IdentityHashMap();
        this.f1375e = new HashMap();
        this.f1373c = new ArrayList();
        com.android.volley.toolbox.d dVar = new com.android.volley.toolbox.d();
        this.f1377g = dVar;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j(3);
        this.f1378h = jVar;
        this.f1379i = new HashMap();
        this.f1380j = new HashSet();
        vVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) dVar.f14935d;
        m0 m0Var = new m0();
        m0Var.f18637a = handler;
        m0Var.b = vVar;
        copyOnWriteArrayList.add(m0Var);
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) jVar.f4174c;
        com.google.android.exoplayer2.drm.c cVar = new com.google.android.exoplayer2.drm.c();
        cVar.f17174a = vVar;
        copyOnWriteArrayList2.add(cVar);
    }

    public c2 a(int i2, ArrayList arrayList, j1 j1Var) {
        ArrayList arrayList2 = (ArrayList) this.f1373c;
        if (!arrayList.isEmpty()) {
            this.f1381k = j1Var;
            for (int i3 = i2; i3 < arrayList.size() + i2; i3++) {
                g1 g1Var = (g1) arrayList.get(i3 - i2);
                if (i3 > 0) {
                    g1 g1Var2 = (g1) arrayList2.get(i3 - 1);
                    g1Var.f17821d = g1Var2.f17819a.o.b.o() + g1Var2.f17821d;
                    g1Var.f17822e = false;
                    g1Var.f17820c.clear();
                } else {
                    g1Var.f17821d = 0;
                    g1Var.f17822e = false;
                    g1Var.f17820c.clear();
                }
                int iO = g1Var.f17819a.o.b.o();
                for (int i4 = i3; i4 < arrayList2.size(); i4++) {
                    ((g1) arrayList2.get(i4)).f17821d += iO;
                }
                arrayList2.add(i3, g1Var);
                ((HashMap) this.f1375e).put(g1Var.b, g1Var);
                if (this.f1372a) {
                    e(g1Var);
                    if (((IdentityHashMap) this.f1374d).isEmpty()) {
                        ((HashSet) this.f1380j).add(g1Var);
                    } else {
                        f1 f1Var = (f1) ((HashMap) this.f1379i).get(g1Var);
                        if (f1Var != null) {
                            ((com.google.android.exoplayer2.source.a) f1Var.f17814a).h(f1Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public c2 b() {
        ArrayList arrayList = (ArrayList) this.f1373c;
        if (arrayList.isEmpty()) {
            return c2.f17121a;
        }
        int iO = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            g1 g1Var = (g1) arrayList.get(i2);
            g1Var.f17821d = iO;
            iO += g1Var.f17819a.o.b.o();
        }
        return new s1(arrayList, (j1) this.f1381k);
    }

    public void c() {
        Iterator it = ((HashSet) this.f1380j).iterator();
        while (it.hasNext()) {
            g1 g1Var = (g1) it.next();
            if (g1Var.f17820c.isEmpty()) {
                f1 f1Var = (f1) ((HashMap) this.f1379i).get(g1Var);
                if (f1Var != null) {
                    ((com.google.android.exoplayer2.source.a) f1Var.f17814a).h(f1Var.b);
                }
                it.remove();
            }
        }
    }

    public void d(g1 g1Var) {
        if (g1Var.f17822e && g1Var.f17820c.isEmpty()) {
            f1 f1Var = (f1) ((HashMap) this.f1379i).remove(g1Var);
            f1Var.getClass();
            androidx.appcompat.view.f fVar = f1Var.f17815c;
            com.google.android.exoplayer2.source.a aVar = (com.google.android.exoplayer2.source.a) f1Var.f17814a;
            aVar.q(f1Var.b);
            aVar.u(fVar);
            aVar.s(fVar);
            ((HashSet) this.f1380j).remove(g1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.exoplayer2.e1, com.google.android.exoplayer2.source.i0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void e(g1 g1Var) {
        b0 b0Var = g1Var.f17819a;
        ?? r1 = new i0() { // from class: com.google.android.exoplayer2.e1
            @Override // com.google.android.exoplayer2.source.i0
            public final void a(com.google.android.exoplayer2.source.a aVar, c2 c2Var) {
                ((l0) this.f17201a.f1376f).f17889h.c(22);
            }
        };
        androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(this, g1Var);
        ((HashMap) this.f1379i).put(g1Var, new f1(b0Var, r1, fVar));
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        b0Var.getClass();
        com.android.volley.toolbox.d dVar = b0Var.f18147c;
        dVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) dVar.f14935d;
        m0 m0Var = new m0();
        m0Var.f18637a = handler;
        m0Var.b = fVar;
        copyOnWriteArrayList.add(m0Var);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = b0Var.f18148d;
        jVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) jVar.f4174c;
        com.google.android.exoplayer2.drm.c cVar = new com.google.android.exoplayer2.drm.c();
        cVar.f17174a = fVar;
        copyOnWriteArrayList2.add(cVar);
        b0Var.n(r1, (com.google.android.exoplayer2.upstream.q) this.f1382l, (x) this.b);
    }

    public x0 f(d dVar) {
        o oVar = dVar.f1350a;
        androidx.camera.core.processing.b bVar = (androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) this.f1374d).mo2apply(dVar);
        if ((bVar.f1739c == 35 || this.f1372a) && ((c) this.f1373c).f1349d == 256) {
            androidx.camera.core.processing.b bVar2 = (androidx.camera.core.processing.b) ((f.b) this.f1375e).i(new b(bVar, oVar.f1386e));
            Size size = bVar2.f1740d;
            ((in.swiggy.android.discovery.sheets.a) this.f1380j).getClass();
            defpackage.b bVar3 = new defpackage.b(androidx.transition.h.x(size.getWidth(), size.getHeight(), 256, 2));
            x0 x0VarB = ImageProcessingUtil.b(bVar3, (byte[]) bVar2.f1738a);
            bVar3.c();
            Objects.requireNonNull(x0VarB);
            androidx.camera.core.impl.utils.f fVar = bVar2.b;
            Objects.requireNonNull(fVar);
            Rect rect = bVar2.f1741e;
            int i2 = bVar2.f1742f;
            Matrix matrix = bVar2.f1743g;
            androidx.camera.core.impl.m mVar = bVar2.f1744h;
            a0 a0Var = (a0) x0VarB;
            Size size2 = new Size(a0Var.getWidth(), a0Var.getHeight());
            a0Var.getFormat();
            bVar = new androidx.camera.core.processing.b(x0VarB, fVar, a0Var.getFormat(), size2, rect, i2, matrix, mVar);
        }
        ((com.moengage.core.internal.utils.a) this.f1379i).getClass();
        x0 x0Var = (x0) bVar.f1738a;
        androidx.camera.core.j1 j1Var = new androidx.camera.core.j1(x0Var, bVar.f1740d, new androidx.camera.core.f(x0Var.T0().b(), x0Var.T0().getTimestamp(), bVar.f1742f, bVar.f1743g));
        j1Var.d(bVar.f1741e);
        return j1Var;
    }

    public r0 g(d dVar) throws Throwable {
        File fileCreateTempFile;
        int i2 = ((c) this.f1373c).f1349d;
        in.swiggy.android.feature.logout.a.j(androidx.camera.core.internal.utils.a.c(i2), "On-disk capture only support JPEG and JPEG/R output formats. Output format: " + i2);
        o oVar = dVar.f1350a;
        androidx.camera.core.processing.b bVar = (androidx.camera.core.processing.b) ((f.b) this.f1375e).i(new b((androidx.camera.core.processing.b) ((in.swiggy.android.commonsui.ui.fragment.e) this.f1374d).mo2apply(dVar), oVar.f1386e));
        Uri uriE = null;
        if (androidx.camera.core.impl.utils.q.b(bVar.f1741e, bVar.f1740d)) {
            int i3 = oVar.f1386e;
            in.swiggy.android.feature.logout.a.o(androidx.camera.core.internal.utils.a.c(bVar.f1739c), null);
            ((com.moengage.core.internal.utils.a) this.f1378h).getClass();
            Rect rect = bVar.f1741e;
            byte[] bArr = (byte[]) bVar.f1738a;
            try {
                Bitmap bitmapDecodeRegion = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
                androidx.camera.core.impl.utils.f fVar = bVar.b;
                Objects.requireNonNull(fVar);
                Rect rect2 = new Rect(0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
                int i4 = bVar.f1742f;
                Matrix matrix = bVar.f1743g;
                RectF rectF = androidx.camera.core.impl.utils.q.f1633a;
                Matrix matrix2 = new Matrix(matrix);
                matrix2.postTranslate(-rect.left, -rect.top);
                androidx.camera.core.impl.m mVar = bVar.f1744h;
                Size size = new Size(bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
                if (mVar != null) {
                    ((in.swiggy.android.commonsui.ui.fragment.e) this.f1376f).getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapDecodeRegion.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
                    bVar = new androidx.camera.core.processing.b(byteArrayOutputStream.toByteArray(), fVar, (Build.VERSION.SDK_INT < 34 || !g.e(bitmapDecodeRegion)) ? 256 : 4101, size, rect2, i4, matrix2, mVar);
                } else {
                    com.google.gson.internal.c.s("Null cameraCaptureResult");
                    bVar = null;
                }
            } catch (IOException e2) {
                throw new ImageCaptureException("Failed to decode JPEG.", e2);
            }
        }
        in.swiggy.android.commonsui.ui.fragment.e eVar = (in.swiggy.android.commonsui.ui.fragment.e) this.f1377g;
        p1 p1Var = oVar.b;
        Objects.requireNonNull(p1Var);
        File file = (File) p1Var.b;
        eVar.getClass();
        try {
            if (file != null) {
                String parent = file.getParent();
                StringBuilder sb = new StringBuilder("CameraX");
                sb.append(UUID.randomUUID().toString());
                String name = file.getName();
                int iLastIndexOf = name.lastIndexOf(46);
                sb.append(iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : "");
                fileCreateTempFile = new File(parent, sb.toString());
            } else {
                fileCreateTempFile = File.createTempFile("CameraX", AbstractFileStore.TMP_SUFFIX);
            }
            byte[] bArr2 = (byte[]) bVar.f1738a;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream.write(bArr2, 0, new com.google.android.gms.auth.api.signin.internal.h(10).Q(bArr2));
                    fileOutputStream.close();
                    androidx.camera.core.impl.utils.f fVar2 = bVar.b;
                    Objects.requireNonNull(fVar2);
                    int i5 = bVar.f1742f;
                    try {
                        androidx.camera.core.impl.utils.e eVar2 = androidx.camera.core.impl.utils.f.b;
                        androidx.camera.core.impl.utils.f fVar3 = new androidx.camera.core.impl.utils.f(new androidx.exifinterface.media.g(fileCreateTempFile.toString()));
                        fVar2.a(fVar3);
                        if (fVar3.b() == 0 && i5 != 0) {
                            fVar3.c(i5);
                        }
                        try {
                            fVar3.d();
                            try {
                                OutputStream outputStream = (OutputStream) p1Var.f1734c;
                                if (outputStream != null) {
                                    in.swiggy.android.commonsui.ui.fragment.e.F(fileCreateTempFile, outputStream);
                                } else if (file != null) {
                                    uriE = in.swiggy.android.commonsui.ui.fragment.e.E(fileCreateTempFile, file);
                                }
                                fileCreateTempFile.delete();
                                return new r0(uriE);
                            } catch (IOException unused) {
                                throw new ImageCaptureException("Failed to write to OutputStream.", null);
                            }
                        } catch (Throwable th) {
                            fileCreateTempFile.delete();
                            throw th;
                        }
                    } catch (IOException e3) {
                        throw new ImageCaptureException("Failed to update Exif data", e3);
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException e4) {
                throw new ImageCaptureException("Failed to write to temp file", e4);
            }
        } catch (IOException e5) {
            throw new ImageCaptureException("Failed to create temp file.", e5);
        }
    }

    public void h(e0 e0Var) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.f1374d;
        g1 g1Var = (g1) identityHashMap.remove(e0Var);
        g1Var.getClass();
        g1Var.f17819a.b(e0Var);
        g1Var.f17820c.remove(((y) e0Var).f18955a);
        if (!identityHashMap.isEmpty()) {
            c();
        }
        d(g1Var);
    }

    public void i(int i2, int i3) {
        ArrayList arrayList = (ArrayList) this.f1373c;
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            g1 g1Var = (g1) arrayList.remove(i4);
            ((HashMap) this.f1375e).remove(g1Var.b);
            int i5 = -g1Var.f17819a.o.b.o();
            for (int i6 = i4; i6 < arrayList.size(); i6++) {
                ((g1) arrayList.get(i6)).f17821d += i5;
            }
            g1Var.f17822e = true;
            if (this.f1372a) {
                d(g1Var);
            }
        }
    }

    public n(Executor executor) {
        androidx.camera.core.impl.f1 f1Var = androidx.camera.core.internal.compat.quirk.a.f1656a;
        if (androidx.camera.core.internal.compat.quirk.a.f1656a.b(LowMemoryQuirk.class) != null) {
            this.b = new androidx.camera.core.impl.utils.executor.k(executor);
        } else {
            this.b = executor;
        }
        this.f1382l = f1Var;
        this.f1372a = f1Var.a(IncorrectJpegMetadataQuirk.class);
    }
}
