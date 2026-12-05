package com.google.android.play.core.splitinstall.testing;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import androidx.constraintlayout.motion.widget.u;
import androidx.emoji2.text.l;
import com.facebook.appevents.j;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.q;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.internal.m;
import com.google.android.play.core.splitinstall.internal.zzbx;
import com.google.android.play.core.splitinstall.n;
import com.google.android.play.core.splitinstall.zzo;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.swiggy.android.feature.kycDownloader.k;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.play.core.splitinstall.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f22837a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f22838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f22839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f22840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.dynamic.d f22841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.dynamic.d f22842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThreadPoolExecutor f22843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zzo f22844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final File f22845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReference f22846k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Set f22847l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f22848m;
    public final AtomicBoolean n;

    public a(Context context, File file, n nVar, m mVar) {
        ThreadPoolExecutor threadPoolExecutorA0 = j.a0();
        l lVar = new l(context, false);
        this.f22837a = new Handler(Looper.getMainLooper());
        this.f22846k = new AtomicReference();
        this.f22847l = Collections.synchronizedSet(new HashSet());
        this.f22848m = Collections.synchronizedSet(new HashSet());
        this.n = new AtomicBoolean(false);
        this.b = context;
        this.f22845j = file;
        this.f22838c = nVar;
        this.f22839d = mVar;
        this.f22843h = threadPoolExecutorA0;
        this.f22840e = lVar;
        this.f22842g = new com.google.android.gms.dynamic.d((byte) 0, 4);
        this.f22841f = new com.google.android.gms.dynamic.d((byte) 0, 4);
        this.f22844i = zzo.INSTANCE;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final void a(k kVar) {
        com.google.android.gms.dynamic.d dVar = this.f22842g;
        synchronized (dVar) {
            ((HashSet) dVar.b).add(kVar);
        }
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final Task b(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar) {
        int iIndexOf;
        String strQ;
        Integer num;
        ArrayList<Locale> arrayList;
        int i2;
        File[] fileArr;
        ArrayList arrayList2 = (ArrayList) jVar.f69783c;
        int i3 = 2;
        try {
            com.google.android.play.core.splitinstall.b bVarG = g(new com.google.android.exoplayer2.text.pgs.c(jVar, 9));
            if (bVarG == null) {
                return e(-100);
            }
            int i4 = bVarG.f22762a;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = (ArrayList) jVar.b;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Locale) it.next()).getLanguage());
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            File[] fileArrListFiles = this.f22845j.listFiles(e.f22858a);
            if (fileArrListFiles == null) {
                LogInstrumentation.w("FakeSplitInstallManager", "Specified splits directory does not exist.");
                return e(-5);
            }
            int i5 = 0;
            long length = 0;
            while (i5 < fileArrListFiles.length) {
                File file = fileArrListFiles[i5];
                String strN = h.N(file);
                String str = strN.split("\\.config\\.", i3)[0];
                hashSet.add(strN);
                if (arrayList4.contains(str)) {
                    String str2 = strN.split("\\.config\\.", i3)[0];
                    LocaleList locales = this.f22840e.f10583a.getResources().getConfiguration().getLocales();
                    arrayList = arrayList2;
                    ArrayList arrayList6 = new ArrayList(locales.size());
                    i2 = i4;
                    int i6 = 0;
                    while (true) {
                        fileArr = fileArrListFiles;
                        if (i6 >= locales.size()) {
                            break;
                        }
                        Locale locale = locales.get(i6);
                        arrayList6.add(String.valueOf(locale.getLanguage()).concat(locale.getCountry().isEmpty() ? "" : "_".concat(String.valueOf(locale.getCountry()))));
                        i6++;
                        fileArrListFiles = fileArr;
                    }
                    HashSet<String> hashSet2 = new HashSet(arrayList6);
                    HashMap mapA = f().A(Arrays.asList(str2));
                    HashSet hashSet3 = new HashSet();
                    Iterator it2 = mapA.values().iterator();
                    while (it2.hasNext()) {
                        hashSet3.addAll((Set) it2.next());
                    }
                    HashSet hashSet4 = new HashSet();
                    for (String str3 : hashSet2) {
                        HashMap map = mapA;
                        if (str3.contains("_")) {
                            str3 = str3.split("_", -1)[0];
                        }
                        hashSet4.add(str3);
                        mapA = map;
                    }
                    HashMap map2 = mapA;
                    hashSet4.addAll(this.f22848m);
                    hashSet4.addAll(arrayList3);
                    HashSet hashSet5 = new HashSet();
                    for (Map.Entry entry : map2.entrySet()) {
                        if (hashSet4.contains(entry.getKey())) {
                            hashSet5.addAll((Collection) entry.getValue());
                        }
                    }
                    if (!hashSet3.contains(strN) || hashSet5.contains(strN)) {
                        length = file.length() + length;
                        arrayList5.add(file);
                        break;
                    }
                    i5++;
                    arrayList2 = arrayList;
                    i4 = i2;
                    fileArrListFiles = fileArr;
                    i3 = 2;
                } else {
                    arrayList = arrayList2;
                    i2 = i4;
                    fileArr = fileArrListFiles;
                }
                ArrayList arrayList7 = new ArrayList(this.f22847l);
                arrayList7.addAll(Arrays.asList("", "base"));
                HashMap mapA2 = f().A(arrayList7);
                for (Locale locale2 : arrayList) {
                    if (mapA2.containsKey(locale2.getLanguage()) && ((Set) mapA2.get(locale2.getLanguage())).contains(strN)) {
                        length = file.length() + length;
                        arrayList5.add(file);
                        break;
                        break;
                    }
                }
                i5++;
                arrayList2 = arrayList;
                i4 = i2;
                fileArrListFiles = fileArr;
                i3 = 2;
            }
            int i7 = i4;
            LogInstrumentation.i("FakeSplitInstallManager", "availableSplits " + hashSet.toString() + " want " + String.valueOf(arrayList4));
            int size = arrayList4.size();
            m mVar = this.f22839d;
            if (size != 1 || (num = (Integer) ((c) mVar.mo238zza()).b.get(arrayList4.get(0))) == null) {
                num = ((c) mVar.mo238zza()).f22852a;
            }
            if (num != null) {
                return e(num.intValue());
            }
            if (!hashSet.containsAll(new HashSet(arrayList4))) {
                return e(-2);
            }
            Long lValueOf = Long.valueOf(length);
            Integer numValueOf = Integer.valueOf(i7);
            h(1, 0, 0L, lValueOf, arrayList4, numValueOf, arrayList3);
            this.f22843h.execute(new androidx.core.provider.j(15, this, arrayList5, arrayList3));
            return com.bumptech.glide.d.J(numValueOf);
        } catch (zzbx e2) {
            Class[] clsArr = {SplitInstallException.class};
            for (int i8 = 0; i8 <= 0; i8++) {
                Class cls = clsArr[i8];
                if (RuntimeException.class.isAssignableFrom(cls)) {
                    Object[] objArr = new Object[2];
                    objArr[0] = "getCause";
                    objArr[1] = cls;
                    int i9 = 0;
                    for (int i10 = 2; i9 < i10; i10 = 2) {
                        Object obj = objArr[i9];
                        if (obj == null) {
                            strQ = "null";
                        } else {
                            try {
                                strQ = obj.toString();
                            } catch (Exception e3) {
                                String strM = w.m(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                                Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM), (Throwable) e3);
                                strQ = androidx.camera.camera2.internal.l.q("<", strM, " threw ", e3.getClass().getName(), ">");
                            }
                        }
                        objArr[i9] = strQ;
                        i9++;
                    }
                    StringBuilder sb = new StringBuilder(118);
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < 2 && (iIndexOf = "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s".indexOf("%s", i11)) != -1) {
                        sb.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i11, iIndexOf);
                        sb.append(objArr[i12]);
                        i12++;
                        i11 = iIndexOf + 2;
                    }
                    sb.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i11, 86);
                    if (i12 < 2) {
                        sb.append(" [");
                        sb.append(objArr[i12]);
                        for (int i13 = i12 + 1; i13 < 2; i13++) {
                            sb.append(", ");
                            sb.append(objArr[i13]);
                        }
                        sb.append(']');
                    }
                    throw new IllegalArgumentException(sb.toString());
                }
            }
            if (SplitInstallException.class.isInstance(e2.getCause())) {
                return e(((SplitInstallException) ((Exception) SplitInstallException.class.cast(e2.getCause()))).f20577a.f20591a);
            }
            Exception cause = e2.getCause();
            ClassCastException classCastException = new ClassCastException(androidx.camera.camera2.internal.l.l(SplitInstallException.class, "getCause(", ") doesn't match underlying exception"));
            classCastException.initCause(cause);
            throw classCastException;
        }
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final Set c() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f22838c.c());
        hashSet.addAll(this.f22847l);
        return hashSet;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final void d(k kVar) {
        com.google.android.gms.dynamic.d dVar = this.f22842g;
        synchronized (dVar) {
            ((HashSet) dVar.b).remove(kVar);
        }
    }

    public final q e(int i2) {
        g(new com.airbnb.lottie.parser.l(i2, 4));
        return com.bumptech.glide.d.I(new SplitInstallException(i2));
    }

    public final com.google.android.gms.dynamic.d f() {
        Context context = this.b;
        try {
            com.google.android.gms.dynamic.d dVarA = this.f22838c.a(context.getPackageManager().getPackageInfo(context.getPackageName(), 128).applicationInfo.metaData);
            if (dVarA != null) {
                return dVarA;
            }
            defpackage.e.f("Language information could not be found. Make sure you are using the target application context, not the tests context, and the app is built as a bundle.");
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            kotlinx.io.a.l("App is not found in PackageManager", e2);
            return null;
        }
    }

    public final synchronized com.google.android.play.core.splitinstall.b g(f fVar) {
        com.google.android.play.core.splitinstall.b bVar = (com.google.android.play.core.splitinstall.b) this.f22846k.get();
        com.google.android.play.core.splitinstall.b bVarJ = fVar.j(bVar);
        AtomicReference atomicReference = this.f22846k;
        while (!atomicReference.compareAndSet(bVar, bVarJ)) {
            if (atomicReference.get() != bVar && atomicReference.get() != bVar) {
                return null;
            }
        }
        return bVarJ;
    }

    public final boolean h(int i2, int i3, Long l2, Long l3, ArrayList arrayList, Integer num, ArrayList arrayList2) {
        com.google.android.play.core.splitinstall.b bVarG = g(new u(num, i2, i3, l2, l3, arrayList, arrayList2));
        if (bVarG == null) {
            return false;
        }
        this.f22837a.post(new com.google.common.util.concurrent.h(23, this, bVarG));
        return true;
    }
}
