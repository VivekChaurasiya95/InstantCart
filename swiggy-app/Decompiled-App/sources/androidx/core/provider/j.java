package androidx.core.provider;

import android.app.Dialog;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.OverScroller;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.snapshots.x;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.utils.l;
import androidx.work.r;
import com.android.volley.VolleyError;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.ads.zzbav;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.measurement.zzad;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzcv;
import com.google.android.gms.internal.measurement.zzdl;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.measurement.internal.a1;
import com.google.android.gms.measurement.internal.f1;
import com.google.android.gms.measurement.internal.g3;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.h1;
import com.google.android.gms.measurement.internal.n2;
import com.google.android.gms.measurement.internal.o2;
import com.google.android.gms.measurement.internal.s1;
import com.google.android.gms.measurement.internal.u0;
import com.google.android.gms.measurement.internal.u2;
import com.google.android.gms.measurement.internal.u3;
import com.google.android.gms.measurement.internal.v0;
import com.google.android.gms.measurement.internal.x3;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzjc$zza;
import com.google.android.gms.measurement.internal.zzok;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.food.pageviewmodels.t;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9834a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9836d;

    public j(n2 n2Var, String str, URL url, u0 u0Var) {
        this.f9834a = 9;
        this.f9836d = n2Var;
        c0.f(str);
        this.b = url;
        this.f9835c = u0Var;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0204 A[Catch: Exception -> 0x0202, TryCatch #19 {Exception -> 0x0202, blocks: (B:114:0x0209, B:111:0x0204, B:108:0x01fe, B:105:0x01f9), top: B:169:0x006e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0209 A[Catch: Exception -> 0x0202, TRY_LEAVE, TryCatch #19 {Exception -> 0x0202, blocks: (B:114:0x0209, B:111:0x0204, B:108:0x01fe, B:105:0x01f9), top: B:169:0x006e, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x021c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0222  */
    /* JADX WARN: Code duplicated, block: B:124:0x0226  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [androidx.core.provider.j] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v2, types: [int] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    private final void a() throws Throwable {
        ?? r21;
        Integer numValueOf;
        Throwable th;
        FileLock fileLockTryLock;
        byte b;
        int i2;
        int i3;
        com.google.android.play.core.splitcompat.c cVar;
        List list = (List) this.b;
        com.google.android.play.core.splitinstall.internal.d dVar = (com.google.android.play.core.splitinstall.internal.d) this.f9836d;
        Context context = dVar.f22798a;
        com.google.android.play.core.splitinstall.internal.e eVar = dVar.f22799c;
        com.google.android.play.core.splitinstall.i iVar = (com.google.android.play.core.splitinstall.i) this.f9835c;
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String stringExtra = ((Intent) it.next()).getStringExtra("split_id");
                com.google.android.play.core.splitcompat.c cVar2 = eVar.f22801a;
                cVar2.getClass();
                File file = new File(cVar2.g(), "verified-splits");
                com.google.android.play.core.splitcompat.c.e(file);
                if (!com.google.android.play.core.splitcompat.c.d(file, String.valueOf(stringExtra).concat(".apk")).exists()) {
                    com.google.android.play.core.splitcompat.c cVar3 = dVar.b;
                    try {
                        cVar3.getClass();
                        FileChannel channel = new RandomAccessFile(new File(cVar3.g(), "lock.tmp"), "rw").getChannel();
                        numValueOf = null;
                        try {
                            try {
                                fileLockTryLock = channel.tryLock();
                            } catch (Exception e2) {
                                e = e2;
                                r21 = this;
                                LogInstrumentation.e("SplitCompat", "Error locking files.", e);
                                numValueOf = Integer.valueOf((int) r21);
                                if (numValueOf == null) {
                                    return;
                                }
                                if (numValueOf.intValue() == 0) {
                                    iVar.zzc();
                                    return;
                                } else {
                                    iVar.zzb(numValueOf.intValue());
                                    return;
                                }
                            }
                        } catch (OverlappingFileLockException unused) {
                            fileLockTryLock = null;
                        } catch (Throwable th2) {
                            th = th2;
                            this = -13;
                            if (channel == null) {
                                throw th;
                            }
                            try {
                                channel.close();
                                throw th;
                            } catch (Throwable th3) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                                throw th;
                            }
                        }
                        if (fileLockTryLock != null) {
                            try {
                                LogInstrumentation.i("SplitCompat", "Copying splits.");
                                Iterator it2 = list.iterator();
                                while (true) {
                                    i2 = -13;
                                    i2 = -13;
                                    b = -13;
                                    i2 = -13;
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    try {
                                        try {
                                            Intent intent = (Intent) it2.next();
                                            String stringExtra2 = intent.getStringExtra("split_id");
                                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(intent.getData(), "r");
                                            try {
                                                File file2 = new File(cVar3.g(), "unverified-splits");
                                                com.google.android.play.core.splitcompat.c.e(file2);
                                                File fileD = com.google.android.play.core.splitcompat.c.d(file2, String.valueOf(stringExtra2).concat(".apk"));
                                                if ((!fileD.exists() || fileD.length() == assetFileDescriptorOpenAssetFileDescriptor.getLength()) && fileD.exists()) {
                                                    cVar = cVar3;
                                                } else {
                                                    File file3 = new File(cVar3.g(), "verified-splits");
                                                    com.google.android.play.core.splitcompat.c.e(file3);
                                                    if (com.google.android.play.core.splitcompat.c.d(file3, String.valueOf(stringExtra2).concat(".apk")).exists()) {
                                                        cVar = cVar3;
                                                    } else {
                                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(assetFileDescriptorOpenAssetFileDescriptor.createInputStream());
                                                        try {
                                                            FileOutputStream fileOutputStream = new FileOutputStream(fileD);
                                                            try {
                                                                byte[] bArr = new byte[4096];
                                                                while (true) {
                                                                    int i4 = bufferedInputStream.read(bArr);
                                                                    if (i4 <= 0) {
                                                                        break;
                                                                    }
                                                                    com.google.android.play.core.splitcompat.c cVar4 = cVar3;
                                                                    fileOutputStream.write(bArr, 0, i4);
                                                                    cVar3 = cVar4;
                                                                    try {
                                                                        bufferedInputStream.close();
                                                                        throw th;
                                                                    } catch (Throwable th4) {
                                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th4);
                                                                        throw th;
                                                                    }
                                                                }
                                                                cVar = cVar3;
                                                                fileOutputStream.close();
                                                                bufferedInputStream.close();
                                                            } catch (Throwable th5) {
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th5;
                                                                } catch (Throwable th6) {
                                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                                                                    throw th5;
                                                                }
                                                            }
                                                        } catch (Throwable th7) {
                                                            bufferedInputStream.close();
                                                            throw th7;
                                                        }
                                                    }
                                                }
                                                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                                }
                                                cVar3 = cVar;
                                            } catch (Throwable th8) {
                                                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                                                    throw th8;
                                                }
                                                try {
                                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                                    throw th8;
                                                } catch (Throwable th9) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th8, th9);
                                                    throw th8;
                                                }
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            LogInstrumentation.e("SplitCompat", "Error copying splits.", e);
                                            i3 = i2;
                                            numValueOf = Integer.valueOf(i3);
                                            fileLockTryLock.release();
                                            if (channel != null) {
                                                channel.close();
                                            }
                                            if (numValueOf == null) {
                                                return;
                                            }
                                            if (numValueOf.intValue() == 0) {
                                                iVar.zzc();
                                                return;
                                            } else {
                                                iVar.zzb(numValueOf.intValue());
                                                return;
                                            }
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        th = th;
                                        this = b;
                                        if (channel == null) {
                                            throw th;
                                        }
                                        channel.close();
                                        throw th;
                                    }
                                    th = th10;
                                    th = th;
                                    this = b;
                                    if (channel == null) {
                                        throw th;
                                    }
                                    channel.close();
                                    throw th;
                                }
                                com.google.android.play.core.splitcompat.c cVar5 = cVar3;
                                LogInstrumentation.i("SplitCompat", "Splits copied.");
                                try {
                                    File file4 = new File(cVar5.g(), "unverified-splits");
                                    com.google.android.play.core.splitcompat.c.e(file4);
                                    File[] fileArrListFiles = file4.listFiles();
                                    try {
                                        if (eVar.b(fileArrListFiles) && eVar.a(fileArrListFiles)) {
                                            try {
                                                File file5 = new File(cVar5.g(), "unverified-splits");
                                                com.google.android.play.core.splitcompat.c.e(file5);
                                                File[] fileArrListFiles2 = file5.listFiles();
                                                Arrays.sort(fileArrListFiles2);
                                                int length = fileArrListFiles2.length;
                                                while (true) {
                                                    length--;
                                                    if (length < 0) {
                                                        break;
                                                    }
                                                    File file6 = fileArrListFiles2[length];
                                                    file6.setWritable(false, true);
                                                    file6.setWritable(false, false);
                                                    File file7 = fileArrListFiles2[length];
                                                    File file8 = new File(cVar5.g(), "verified-splits");
                                                    com.google.android.play.core.splitcompat.c.e(file8);
                                                    file7.renameTo(com.google.android.play.core.splitcompat.c.d(file8, file7.getName()));
                                                }
                                                LogInstrumentation.i("SplitCompat", "Splits verified.");
                                                i3 = 0;
                                            } catch (IOException e4) {
                                                LogInstrumentation.e("SplitCompat", "Cannot write verified split.", e4);
                                                i3 = i2;
                                            }
                                        } else {
                                            LogInstrumentation.e("SplitCompat", "Split verification failed.");
                                            i3 = -11;
                                        }
                                    } catch (Exception e5) {
                                        LogInstrumentation.e("SplitCompat", "Error verifying splits.", e5);
                                    }
                                } catch (IOException e6) {
                                    LogInstrumentation.e("SplitCompat", "Cannot access directory for unverified splits.", e6);
                                }
                            } catch (Exception e7) {
                                e = e7;
                                i2 = -13;
                            } catch (Throwable th11) {
                                th = th11;
                                b = -13;
                            }
                            numValueOf = Integer.valueOf(i3);
                            fileLockTryLock.release();
                        }
                        if (channel != null) {
                            channel.close();
                        }
                    } catch (Exception e8) {
                        e = e8;
                        r21 = -13;
                    }
                    if (numValueOf == null) {
                        return;
                    }
                    if (numValueOf.intValue() == 0) {
                        iVar.zzc();
                        return;
                    } else {
                        iVar.zzb(numValueOf.intValue());
                        return;
                    }
                }
            }
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                if (com.google.android.play.core.splitcompat.a.c(context, true)) {
                    LogInstrumentation.i("SplitCompat", "Splits installed.");
                    iVar.mo0zza();
                } else {
                    LogInstrumentation.e("SplitCompat", "Emulating splits failed.");
                    iVar.zzb(-12);
                }
            } catch (Exception e9) {
                LogInstrumentation.e("SplitCompat", "Error emulating splits.", e9);
                iVar.zzb(-12);
            }
        } catch (Exception e10) {
            LogInstrumentation.e("SplitCompat", "Error checking verified files.", e10);
            iVar.zzb(-11);
        }
    }

    public void b(int i2, IOException iOException, byte[] bArr, Map map) {
        a1 a1VarZzl = ((n2) this.f9836d).zzl();
        o2 o2Var = new o2(0);
        o2Var.f21547c = this;
        o2Var.b = i2;
        o2Var.f21548d = iOException;
        o2Var.f21549e = bArr;
        a1VarZzl.E(o2Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzfx.zzd zzdVar;
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> headerFields;
        OverScroller overScroller;
        Dialog dialog;
        Window window;
        View decorView;
        int i2 = 3;
        int i3 = 1;
        int responseCode = 0;
        boolean zZza = false;
        responseCode = 0;
        responseCode = 0;
        responseCode = 0;
        Object objCall = null;
        View rootView = null;
        switch (this.f9834a) {
            case 0:
                try {
                    objCall = ((e) this.b).call();
                    break;
                } catch (Exception unused) {
                }
                ((Handler) this.f9836d).post(new com.google.common.util.concurrent.h(i2, (androidx.camera.core.processing.e) this.f9835c, objCall));
                return;
            case 1:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f9836d;
                Context context = (Context) this.f9835c;
                Intent intent = (Intent) this.b;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    r.e().a(ConstraintProxyUpdateReceiver.f12448a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    l.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    l.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    l.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    l.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 2:
                com.android.volley.l lVar = (com.android.volley.l) this.f9835c;
                com.android.volley.h hVar = (com.android.volley.h) this.b;
                if (hVar.isCanceled()) {
                    hVar.finish("canceled-at-delivery");
                    return;
                }
                VolleyError volleyError = lVar.f14914c;
                if (volleyError == null) {
                    hVar.deliverResponse(lVar.f14913a);
                } else {
                    hVar.deliverError(volleyError);
                }
                if (lVar.f14915d) {
                    hVar.addMarker("intermediate-response");
                } else {
                    hVar.finish("done");
                }
                Runnable runnable = (Runnable) this.f9836d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                Context context2 = (Context) this.b;
                try {
                    new zzbav(context2, (String) this.f9835c, ((com.google.android.gms.ads.f) this.f9836d).f20023a, null).zza();
                    return;
                } catch (IllegalStateException e2) {
                    zzbui.zza(context2).zzh(e2, "AppOpenAd.load");
                    return;
                }
            case 4:
                k kVar = (k) this.b;
                x xVar = (x) this.f9836d;
                if (xVar.f6788a > 0) {
                    Bundle bundle = (Bundle) xVar.f6789c;
                    kVar.d(bundle != null ? bundle.getBundle((String) this.f9835c) : null);
                }
                if (xVar.f6788a >= 2) {
                    kVar.g();
                }
                if (xVar.f6788a >= 3) {
                    kVar.e();
                }
                if (xVar.f6788a >= 4) {
                    kVar.h();
                    return;
                }
                return;
            case 5:
                zzp zzpVar = (zzp) this.f9835c;
                u3 u3Var = ((h1) this.f9836d).f21450a;
                u3Var.X();
                zzaf zzafVar = (zzaf) this.b;
                if (zzafVar.f21736c.a() == null) {
                    u3Var.l(zzafVar, zzpVar);
                    return;
                } else {
                    u3Var.D(zzafVar, zzpVar);
                    return;
                }
            case 6:
                u3 u3Var2 = ((h1) this.f9836d).f21450a;
                u3Var2.X();
                u3Var2.n((zzbh) this.b, (String) this.f9835c);
                return;
            case 7:
                h1 h1Var = (h1) this.f9836d;
                u3 u3Var3 = h1Var.f21450a;
                zzbh zzbhVar = (zzbh) this.b;
                String str = zzbhVar.f21747a;
                zzbc zzbcVar = zzbhVar.b;
                if (Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str) && zzbcVar != null) {
                    Bundle bundle2 = zzbcVar.f21746a;
                    if (bundle2.size() != 0) {
                        String string = bundle2.getString("_cis");
                        if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                            u3Var3.zzj().f21449m.c("Event has been filtered ", zzbhVar.toString());
                            zzbhVar = new zzbh("_cmpx", zzbhVar.b, zzbhVar.f21748c, zzbhVar.f21749d);
                        }
                    }
                }
                String str2 = zzbhVar.f21747a;
                zzp zzpVar2 = (zzp) this.f9835c;
                v0 v0Var = u3Var3.f21659a;
                x3 x3Var = u3Var3.f21664g;
                u3.p(v0Var);
                String str3 = zzpVar2.f21758a;
                if (TextUtils.isEmpty(str3) || (zzdVar = (zzfx.zzd) v0Var.f21676i.get(str3)) == null || zzdVar.zza() == 0) {
                    h1Var.u(zzbhVar, zzpVar2);
                    return;
                }
                u3Var3.zzj().o.c("EES config found for", str3);
                v0 v0Var2 = u3Var3.f21659a;
                u3.p(v0Var2);
                zzb zzbVar = TextUtils.isEmpty(str3) ? null : (zzb) v0Var2.f21678k.get(str3);
                if (zzbVar == null) {
                    u3Var3.zzj().o.c("EES not loaded for", str3);
                    h1Var.u(zzbhVar, zzpVar2);
                    return;
                }
                try {
                    u3.p(x3Var);
                    HashMap mapP = x3.P(zzbhVar.b.x1(), true);
                    String strC = s1.c(str2);
                    if (strC == null) {
                        strC = str2;
                    }
                    zZza = zzbVar.zza(new zzad(strC, zzbhVar.f21749d, mapP));
                    break;
                } catch (zzc unused2) {
                    u3Var3.zzj().f21443g.a(zzpVar2.b, "EES error. appId, eventName", str2);
                }
                if (!zZza) {
                    u3Var3.zzj().o.c("EES was not applied to event", str2);
                    h1Var.u(zzbhVar, zzpVar2);
                    return;
                }
                if (zzbVar.zzd()) {
                    u3Var3.zzj().o.c("EES edited event", str2);
                    u3.p(x3Var);
                    h1Var.u(x3.K(zzbVar.zza().zzb()), zzpVar2);
                } else {
                    h1Var.u(zzbhVar, zzpVar2);
                }
                if (zzbVar.zzc()) {
                    for (zzad zzadVar : zzbVar.zza().zzc()) {
                        u3Var3.zzj().o.c("EES logging created event", zzadVar.zzb());
                        u3.p(x3Var);
                        h1Var.u(x3.K(zzadVar), zzpVar2);
                    }
                    return;
                }
                return;
            case 8:
                zzp zzpVar3 = (zzp) this.f9835c;
                u3 u3Var4 = ((h1) this.f9836d).f21450a;
                u3Var4.X();
                zzok zzokVar = (zzok) this.b;
                if (zzokVar.a() == null) {
                    u3Var4.s(zzokVar.b, zzpVar3);
                    return;
                } else {
                    u3Var4.q(zzokVar, zzpVar3);
                    return;
                }
            case 9:
                a1 a1Var = ((f1) ((n2) this.f9836d).b).f21419j;
                f1.d(a1Var);
                a1Var.H();
                try {
                    URLConnection uRLConnectionZza = zzcv.zza().zza((URL) this.b, "client-measurement");
                    if (!(uRLConnectionZza instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionZza;
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(61000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoInput(true);
                    try {
                        responseCode = httpURLConnection.getResponseCode();
                        headerFields = httpURLConnection.getHeaderFields();
                        try {
                            byte[] bArrZ = n2.z(httpURLConnection);
                            httpURLConnection.disconnect();
                            b(responseCode, null, bArrZ, headerFields);
                            return;
                        } catch (IOException e3) {
                            e = e3;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            b(responseCode, e, null, headerFields);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            b(responseCode, null, null, headerFields);
                            throw th;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        headerFields = null;
                    } catch (Throwable th2) {
                        th = th2;
                        headerFields = null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    httpURLConnection = null;
                    headerFields = null;
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = null;
                    headerFields = null;
                }
                break;
            case 10:
                synchronized (((AtomicReference) this.b)) {
                    try {
                        try {
                            boolean zI = ((u2) this.f9836d).t().G().i(zzjc$zza.ANALYTICS_STORAGE);
                            u2 u2Var = (u2) this.f9836d;
                            if (!zI) {
                                u2Var.zzj().f21448l.b("Analytics storage consent denied; will not get app instance id");
                                ((u2) this.f9836d).w().a0(null);
                                ((u2) this.f9836d).t().f21569i.v(null);
                                ((AtomicReference) this.b).set(null);
                                ((AtomicReference) this.b).notify();
                                return;
                            }
                            com.google.android.gms.measurement.internal.c0 c0Var = u2Var.f21653e;
                            if (c0Var == null) {
                                u2Var.zzj().f21443g.b("Failed to get app instance id");
                                ((AtomicReference) this.b).notify();
                                return;
                            }
                            ((AtomicReference) this.b).set(c0Var.Z((zzp) this.f9835c));
                            String str4 = (String) ((AtomicReference) this.b).get();
                            if (str4 != null) {
                                ((u2) this.f9836d).w().a0(str4);
                                ((u2) this.f9836d).t().f21569i.v(str4);
                            }
                            ((u2) this.f9836d).N();
                            ((AtomicReference) this.b).notify();
                            return;
                        } catch (RemoteException e6) {
                            ((u2) this.f9836d).zzj().f21443g.c("Failed to get app instance id", e6);
                            ((AtomicReference) this.b).notify();
                        }
                    } catch (Throwable th4) {
                        ((AtomicReference) this.b).notify();
                        throw th4;
                    }
                }
                break;
            case 11:
                zzp zzpVar4 = (zzp) this.b;
                zzdl zzdlVar = (zzdl) this.f9835c;
                u2 u2Var2 = (u2) this.f9836d;
                try {
                    try {
                        if (!u2Var2.t().G().i(zzjc$zza.ANALYTICS_STORAGE)) {
                            u2Var2.zzj().f21448l.b("Analytics storage consent denied; will not get app instance id");
                            u2Var2.w().a0(null);
                            u2Var2.t().f21569i.v(null);
                            u2Var2.u().Y(null, zzdlVar);
                            return;
                        }
                        com.google.android.gms.measurement.internal.c0 c0Var2 = u2Var2.f21653e;
                        if (c0Var2 == null) {
                            u2Var2.zzj().f21443g.b("Failed to get app instance id");
                            u2Var2.u().Y(null, zzdlVar);
                            return;
                        }
                        String strZ = c0Var2.Z(zzpVar4);
                        if (strZ != null) {
                            u2Var2.w().a0(strZ);
                            u2Var2.t().f21569i.v(strZ);
                        }
                        u2Var2.N();
                        u2Var2.u().Y(strZ, zzdlVar);
                        return;
                    } catch (Throwable th5) {
                        u2Var2.u().Y(null, zzdlVar);
                        throw th5;
                    }
                } catch (RemoteException e7) {
                    u2Var2.zzj().f21443g.c("Failed to get app instance id", e7);
                    u2Var2.u().Y(null, zzdlVar);
                    return;
                }
            case 12:
                com.google.android.gms.measurement.internal.g gVar = (com.google.android.gms.measurement.internal.g) this.b;
                h0 h0Var = (h0) this.f9835c;
                JobParameters jobParameters = (JobParameters) this.f9836d;
                h0Var.o.b("AppMeasurementJobService processed last upload request.");
                ((g3) ((Service) gVar.b)).b(jobParameters);
                return;
            case 13:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.b;
                com.google.android.material.appbar.i iVar = (com.google.android.material.appbar.i) this.f9836d;
                View view = (View) this.f9835c;
                if (view == null || (overScroller = iVar.f21881d) == null) {
                    return;
                }
                if (overScroller.computeScrollOffset()) {
                    iVar.v(coordinatorLayout, view, iVar.f21881d.getCurrY(), Integer.MIN_VALUE, Integer.MAX_VALUE);
                    view.postOnAnimation(this);
                    return;
                }
                AppBarLayout appBarLayout = (AppBarLayout) view;
                ((AppBarLayout.BaseBehavior) iVar).z(coordinatorLayout, appBarLayout);
                if (appBarLayout.f21848k) {
                    appBarLayout.f(appBarLayout.g(AppBarLayout.BaseBehavior.x(coordinatorLayout)));
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                com.google.android.play.core.splitinstall.testing.a aVar = (com.google.android.play.core.splitinstall.testing.a) this.b;
                ArrayList<File> arrayList = (ArrayList) this.f9835c;
                ArrayList arrayList2 = (ArrayList) this.f9836d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (File file : arrayList) {
                    String strN = in.swiggy.android.widget.rxcards.viewmodels.rig.h.N(file);
                    Uri uriFromFile = Uri.fromFile(file);
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setDataAndType(uriFromFile, aVar.b.getContentResolver().getType(uriFromFile));
                    intent2.addFlags(1);
                    intent2.putExtra("module_name", strN.split("\\.config\\.", 2)[0]);
                    intent2.putExtra("split_id", strN);
                    arrayList3.add(intent2);
                    arrayList4.add(in.swiggy.android.widget.rxcards.viewmodels.rig.h.N(file).split("\\.config\\.", 2)[0]);
                }
                com.google.android.play.core.splitinstall.b bVar = (com.google.android.play.core.splitinstall.b) aVar.f22846k.get();
                if (bVar == null) {
                    return;
                }
                aVar.f22843h.execute(new com.google.android.play.core.splitinstall.testing.d(aVar, bVar.f22765e, arrayList3, arrayList4, arrayList2));
                return;
            case 16:
                ((in.swiggy.android.dls.imageloading.b) ((in.swiggy.android.commonsui.utils.dls.b) this.f9835c).f32578e).s((Drawable) this.f9836d);
                return;
            case 17:
                WeakHashMap weakHashMap = in.swiggy.android.food.utils.f.b;
                RecyclerView recyclerView = (RecyclerView) this.f9835c;
                Object obj = weakHashMap.get(recyclerView);
                in.swiggy.android.food.utils.l lVar2 = (in.swiggy.android.food.utils.l) this.f9836d;
                int i4 = lVar2.f51101a;
                t tVar = lVar2.f51103d;
                if (obj == lVar2) {
                    androidx.recyclerview.widget.v0 adapter = recyclerView.getAdapter();
                    if ((adapter != null ? adapter.e() : 0) == 0) {
                        weakHashMap.remove(recyclerView);
                        tVar.invoke(Integer.valueOf(recyclerView.computeVerticalScrollOffset()));
                        return;
                    }
                    if (i4 <= 0) {
                        weakHashMap.remove(recyclerView);
                        tVar.invoke(Integer.valueOf(recyclerView.computeVerticalScrollOffset()));
                        return;
                    }
                    int iIntValue = lVar2.f51102c.intValue() - recyclerView.computeVerticalScrollOffset();
                    if (iIntValue != 0) {
                        recyclerView.scrollBy(0, iIntValue);
                    }
                    int iComputeVerticalScrollOffset = i4 - recyclerView.computeVerticalScrollOffset();
                    if (iComputeVerticalScrollOffset == 0) {
                        weakHashMap.remove(recyclerView);
                        tVar.invoke(Integer.valueOf(recyclerView.computeVerticalScrollOffset()));
                        return;
                    } else {
                        recyclerView.scrollBy(0, iComputeVerticalScrollOffset);
                        weakHashMap.remove(recyclerView);
                        lVar2.f51104e.invoke(Integer.valueOf(recyclerView.computeVerticalScrollOffset()));
                        return;
                    }
                }
                return;
            case 18:
                in.swiggy.android.imshoppinglist.shoppingListV2.toast.a aVar2 = (in.swiggy.android.imshoppinglist.shoppingListV2.toast.a) this.b;
                AppCompatActivity appCompatActivity = aVar2.f53331a;
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar = aVar2.b;
                if (eVar != null) {
                    eVar.b();
                }
                in.swiggy.dls.componentkit.snackbar.datamodels.g gVar2 = new in.swiggy.dls.componentkit.snackbar.datamodels.g((String) this.f9836d, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b((Drawable) this.f9835c, new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(aVar2, i3)), UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, (in.swiggy.android.dls.a) null, 82);
                List<Fragment> fragments = appCompatActivity.getSupportFragmentManager().getFragments();
                fragments.getClass();
                for (Fragment fragment : fragments) {
                    if (fragment.isVisible() && (fragment instanceof DialogFragment) && (dialog = ((DialogFragment) fragment).getDialog()) != null && (window = dialog.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                        rootView = decorView;
                        if (rootView == null) {
                            rootView = appCompatActivity.getWindow().getDecorView().getRootView();
                        }
                        View view2 = rootView;
                        view2.getClass();
                        in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar2, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                        aVar2.b = eVarE;
                        eVarE.c();
                        return;
                    }
                }
                if (rootView == null) {
                    rootView = appCompatActivity.getWindow().getDecorView().getRootView();
                }
                View view3 = rootView;
                view3.getClass();
                in.swiggy.dls.componentkit.snackbar.helpers.e eVarE2 = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view3, gVar2, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                aVar2.b = eVarE2;
                eVarE2.c();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                View view4 = (View) this.f9835c;
                view4.postDelayed(new in.swiggy.android.mxn.feature.habitforming.k(view4, (in.swiggy.android.mxn.feature.habitforming.b) this.f9836d), 300L);
                return;
            default:
                DisposableHelper.replace((SequentialDisposable) this.b, ((io.reactivex.internal.schedulers.g) this.f9836d).a((Runnable) this.f9835c));
                return;
        }
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2, Object obj3) {
        this.f9834a = i2;
        this.b = obj;
        this.f9835c = obj2;
        this.f9836d = obj3;
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.f9834a = i2;
        this.b = obj2;
        this.f9835c = obj3;
        this.f9836d = obj;
    }

    public /* synthetic */ j(int i2) {
        this.f9834a = i2;
    }
}
