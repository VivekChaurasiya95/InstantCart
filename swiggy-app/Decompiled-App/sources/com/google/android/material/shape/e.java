package com.google.android.material.shape;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetFileDescriptor;
import android.database.sqlite.SQLiteDatabase;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.view.View;
import androidx.compose.runtime.t0;
import androidx.databinding.d0;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.moengage.core.MoEngage;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class e implements androidx.compose.foundation.shape.a, androidx.compose.ui.text.font.y, androidx.databinding.e, a0, com.bumptech.glide.util.pool.a, com.google.android.datatransport.runtime.time.a, com.google.android.gms.dynamite.d, com.google.android.play.integrity.internal.x, com.google.android.play.core.splitinstall.internal.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22299a;

    public /* synthetic */ e(int i2) {
        this.f22299a = i2;
    }

    public static void l(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static in.swiggy.android.mndutils.m n(Context context, String str, String[] strArr) {
        String[] strArrY = y(context);
        int length = strArrY.length;
        int i2 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i2 >= length) {
                return null;
            }
            String str2 = strArrY[i2];
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i3 = i4;
                }
            }
            if (zipFile != null) {
                int i5 = 0;
                while (true) {
                    int i6 = i5 + 1;
                    if (i5 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c2 = File.separatorChar;
                            sb.append(c2);
                            sb.append(str3);
                            sb.append(c2);
                            sb.append(str);
                            String string = sb.toString();
                            t0.c("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new in.swiggy.android.mndutils.m(6, zipFile, entry);
                            }
                        }
                        i5 = i6;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i2++;
        }
    }

    public static Bundle t(com.facebook.appevents.codeless.internal.a aVar, View view, View view2) {
        Bundle bundle = new Bundle();
        if (aVar != null) {
            for (com.facebook.appevents.codeless.internal.b bVar : aVar.b()) {
                if (bVar.d() != null && bVar.d().length() > 0) {
                    bundle.putString(bVar.a(), bVar.d());
                } else if (bVar.b().size() > 0) {
                    for (com.facebook.appevents.codeless.e eVar : Intrinsics.e(bVar.c(), "relative") ? in.swiggy.android.network.interceptors.v.n(view2, bVar.b(), 0, -1, view2.getClass().getSimpleName()) : in.swiggy.android.network.interceptors.v.n(view, bVar.b(), 0, -1, view.getClass().getSimpleName())) {
                        if (eVar.a() != null) {
                            String strJ = com.facebook.appevents.codeless.internal.e.j(eVar.a());
                            if (strJ.length() > 0) {
                                bundle.putString(bVar.a(), strJ);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static String[] u(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c2 = File.separatorChar;
        sb.append(c2);
        sb.append("([^\\");
        sb.append(c2);
        sb.append("]*)");
        sb.append(c2);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : y(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static long v() {
        return androidx.compose.ui.graphics.a0.f7014j;
    }

    public static long w() {
        return androidx.compose.ui.graphics.a0.f7009e;
    }

    public static String x(Application application) {
        com.moengage.core.internal.model.t tVarA;
        com.moengage.core.internal.initialisation.d dVar;
        com.moengage.core.internal.initialisation.i iVar = MoEngage.f23920a;
        final com.moengage.core.internal.initialisation.i iVar2 = MoEngage.f23920a;
        iVar2.getClass();
        com.amazon.android.apay.commonlibrary.browsinglib.browsing.c cVar = new com.amazon.android.apay.commonlibrary.browsinglib.browsing.c(application);
        final int i2 = 0;
        if (cVar.h()) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            final int i3 = 1;
            com.moengage.firebase.a.q(0, null, null, new Function0() { // from class: com.moengage.core.internal.initialisation.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    i iVar3 = iVar2;
                    switch (i4) {
                        case 0:
                            iVar3.getClass();
                            return "Core_InitialisationHandler initialiseSdk(): file based initialisation is disabled";
                        default:
                            iVar3.getClass();
                            return "Core_InitialisationHandler initialiseSdk(): initialising with file configuration";
                    }
                }
            }, 7);
            tVarA = iVar2.a(cVar.c(), application);
        } else {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new Function0() { // from class: com.moengage.core.internal.initialisation.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i2;
                    i iVar3 = iVar2;
                    switch (i4) {
                        case 0:
                            iVar3.getClass();
                            return "Core_InitialisationHandler initialiseSdk(): file based initialisation is disabled";
                        default:
                            iVar3.getClass();
                            return "Core_InitialisationHandler initialiseSdk(): initialising with file configuration";
                    }
                }
            }, 7);
            tVarA = null;
        }
        if (tVarA == null || (dVar = tVarA.b) == null) {
            return null;
        }
        return dVar.f24133a;
    }

    public static String[] y(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // androidx.compose.foundation.shape.a
    public float a(long j2, androidx.compose.ui.unit.d dVar) {
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.bumptech.glide.util.pool.a
    public Object b() {
        return new ArrayList();
    }

    @Override // com.google.android.play.core.splitinstall.internal.f
    public boolean c(ClassLoader classLoader, File file, File file2, boolean z) {
        return com.google.android.play.core.splitinstall.internal.o.m(classLoader, file, file2, z, new com.google.android.gms.measurement.internal.v(18), "path", new com.google.android.gms.measurement.internal.x(20));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.a0
    public void d(MediaExtractor mediaExtractor, Object obj) throws IOException {
        switch (this.f22299a) {
            case 13:
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                break;
            default:
                mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                break;
        }
    }

    @Override // com.google.android.datatransport.runtime.time.a
    public long e() {
        return System.currentTimeMillis();
    }

    public com.bumptech.glide.o f(com.bumptech.glide.c cVar, com.bumptech.glide.manager.g gVar, com.bumptech.glide.manager.m mVar, Context context) {
        switch (this.f22299a) {
            case 10:
                return new in.swiggy.android.commonsui.glide.e(cVar, gVar, mVar, context);
            default:
                return new com.bumptech.glide.o(cVar, gVar, mVar, context);
        }
    }

    @Override // com.google.android.play.integrity.internal.x
    public Object g(IBinder iBinder) {
        int i2 = com.google.android.play.integrity.internal.r.f22892a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
        return iInterfaceQueryLocalInterface instanceof com.google.android.play.integrity.internal.s ? (com.google.android.play.integrity.internal.s) iInterfaceQueryLocalInterface : new com.google.android.play.integrity.internal.q(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    @Override // com.google.android.play.core.splitinstall.internal.f
    public void h(ClassLoader classLoader, HashSet hashSet) {
        com.google.android.gms.measurement.internal.v.o(classLoader, hashSet);
    }

    @Override // com.google.android.gms.dynamite.d
    public com.bumptech.glide.load.engine.cache.h i(Context context, String str, com.google.android.gms.dynamite.c cVar) {
        int iC;
        int i2 = -1;
        switch (this.f22299a) {
            case 23:
                com.bumptech.glide.load.engine.cache.h hVar = new com.bumptech.glide.load.engine.cache.h();
                int iC2 = cVar.c(context, str, true);
                hVar.b = iC2;
                if (iC2 != 0) {
                    hVar.f15195c = 1;
                } else {
                    int iK = cVar.k(context, str);
                    hVar.f15194a = iK;
                    if (iK != 0) {
                        hVar.f15195c = -1;
                    }
                }
                return hVar;
            default:
                com.bumptech.glide.load.engine.cache.h hVar2 = new com.bumptech.glide.load.engine.cache.h();
                int iK2 = cVar.k(context, str);
                hVar2.f15194a = iK2;
                int i3 = 0;
                if (iK2 != 0) {
                    iC = cVar.c(context, str, false);
                    hVar2.b = iC;
                } else {
                    iC = cVar.c(context, str, true);
                    hVar2.b = iC;
                }
                int i4 = hVar2.f15194a;
                if (i4 == 0) {
                    if (iC == 0) {
                        i2 = 0;
                    }
                    hVar2.f15195c = i2;
                    return hVar2;
                }
                i3 = i4;
                if (i3 < iC) {
                    i2 = 1;
                }
                hVar2.f15195c = i2;
                return hVar2;
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.a0
    public void j(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        switch (this.f22299a) {
            case 13:
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                break;
            default:
                mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                break;
        }
    }

    public void k(Context context, com.moengage.core.internal.model.t tVar) {
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 14), 7);
        com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
        cVarF.b.C();
        cVarF.b.A();
        cVarF.b.E();
        cVarF.b.D();
        cVarF.x();
        cVarF.F(0L);
        com.moengage.core.internal.model.database.a aVar = (com.moengage.core.internal.model.database.a) cVarF.b.f7781e;
        String[] strArr = {"remote_configuration"};
        androidx.appcompat.app.v vVar = ((com.moengage.core.internal.storage.database.g) aVar.f24297c.b).f24592a;
        vVar.getClass();
        try {
            SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
            if (writableDatabase == null) {
                writableDatabase.delete("KEY_VALUE_STORE", "key = ?", strArr);
            } else {
                SQLiteInstrumentation.delete(writableDatabase, "KEY_VALUE_STORE", "key = ?", strArr);
            }
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
        }
        aVar.f24296a.e("remote_configuration");
        cVarF.G(false);
        cVarF.s();
        cVarF.E(0L);
        cVarF.f();
    }

    @Override // androidx.databinding.e
    public d0 m(androidx.databinding.z zVar, int i2, ReferenceQueue referenceQueue) {
        return (d0) new in.swiggy.android.composer.common.n(zVar, i2, referenceQueue).b;
    }

    public boolean o() {
        return this instanceof f;
    }

    public void p(float f2, float f3, float f4, y yVar) {
        yVar.d(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public com.facebook.g q() {
        com.facebook.g gVar;
        com.facebook.g gVar2 = com.facebook.g.f16255g;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (this) {
            gVar = com.facebook.g.f16255g;
            if (gVar == null) {
                androidx.localbroadcastmanager.content.c cVarA = androidx.localbroadcastmanager.content.c.a(com.facebook.k.a());
                cVarA.getClass();
                com.facebook.g gVar3 = new com.facebook.g(cVarA, new com.facebook.b());
                com.facebook.g.f16255g = gVar3;
                gVar = gVar3;
            }
        }
        return gVar;
    }

    public synchronized com.facebook.t r() {
        com.facebook.t tVar;
        try {
            if (com.facebook.t.f16401e == null) {
                androidx.localbroadcastmanager.content.c cVarA = androidx.localbroadcastmanager.content.c.a(com.facebook.k.a());
                cVarA.getClass();
                com.facebook.t.f16401e = new com.facebook.t(cVarA, new androidx.appcompat.app.v(21));
            }
            tVar = com.facebook.t.f16401e;
            if (tVar == null) {
                Intrinsics.l("instance");
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return tVar;
    }

    public synchronized com.facebook.appevents.codeless.g s() {
        com.facebook.appevents.codeless.g gVar;
        com.facebook.appevents.codeless.g gVar2;
        try {
            gVar = null;
            if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.g.class)) {
                gVar2 = null;
            } else {
                try {
                    gVar2 = com.facebook.appevents.codeless.g.f15987g;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.codeless.g.class);
                    gVar2 = null;
                }
            }
            if (gVar2 == null) {
                com.facebook.appevents.codeless.g gVar3 = new com.facebook.appevents.codeless.g();
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.g.class)) {
                    try {
                        com.facebook.appevents.codeless.g.f15987g = gVar3;
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.codeless.g.class);
                    }
                }
            }
            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.g.class)) {
                try {
                    gVar = com.facebook.appevents.codeless.g.f15987g;
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.codeless.g.class);
                }
            }
            gVar.getClass();
        } catch (Throwable th4) {
            throw th4;
        }
        return gVar;
    }

    public String toString() {
        switch (this.f22299a) {
            case 1:
                return "ZeroCornerSize";
            default:
                return super.toString();
        }
    }
}
