package androidx.camera.core;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.camera.core.impl.CameraValidator$CameraIdListIncorrectException;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1853a = 0;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Executor f1854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f1855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f1857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.j f1858g;

    public /* synthetic */ r(s sVar, Context context, Executor executor, int i2, androidx.concurrent.futures.j jVar, long j2) {
        this.b = sVar;
        this.f1857f = context;
        this.f1854c = executor;
        this.f1856e = i2;
        this.f1858g = jVar;
        this.f1855d = j2;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0111 A[Catch: all -> 0x01bb, TryCatch #5 {all -> 0x01bb, blocks: (B:7:0x003d, B:9:0x0045, B:11:0x0065, B:13:0x006f, B:15:0x0088, B:17:0x0093, B:24:0x00a2, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c4, B:37:0x00ce, B:38:0x00cf, B:39:0x00db, B:40:0x00dc, B:41:0x00e8, B:50:0x0100, B:52:0x0111, B:53:0x0118, B:57:0x0121, B:59:0x014f, B:60:0x0154, B:61:0x015f, B:62:0x0161, B:65:0x0167, B:67:0x016b, B:68:0x016d, B:71:0x0173, B:75:0x017a, B:76:0x017b, B:78:0x017f, B:79:0x01a4, B:81:0x01a8, B:82:0x01ad, B:87:0x01ba, B:48:0x00f1, B:49:0x00ff, B:69:0x016e, B:70:0x0172, B:63:0x0162, B:64:0x0166), top: B:95:0x003d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f A[Catch: all -> 0x01bb, TryCatch #5 {all -> 0x01bb, blocks: (B:7:0x003d, B:9:0x0045, B:11:0x0065, B:13:0x006f, B:15:0x0088, B:17:0x0093, B:24:0x00a2, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c4, B:37:0x00ce, B:38:0x00cf, B:39:0x00db, B:40:0x00dc, B:41:0x00e8, B:50:0x0100, B:52:0x0111, B:53:0x0118, B:57:0x0121, B:59:0x014f, B:60:0x0154, B:61:0x015f, B:62:0x0161, B:65:0x0167, B:67:0x016b, B:68:0x016d, B:71:0x0173, B:75:0x017a, B:76:0x017b, B:78:0x017f, B:79:0x01a4, B:81:0x01a8, B:82:0x01ad, B:87:0x01ba, B:48:0x00f1, B:49:0x00ff, B:69:0x016e, B:70:0x0172, B:63:0x0162, B:64:0x0166), top: B:95:0x003d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x016b A[Catch: all -> 0x01bb, TryCatch #5 {all -> 0x01bb, blocks: (B:7:0x003d, B:9:0x0045, B:11:0x0065, B:13:0x006f, B:15:0x0088, B:17:0x0093, B:24:0x00a2, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c4, B:37:0x00ce, B:38:0x00cf, B:39:0x00db, B:40:0x00dc, B:41:0x00e8, B:50:0x0100, B:52:0x0111, B:53:0x0118, B:57:0x0121, B:59:0x014f, B:60:0x0154, B:61:0x015f, B:62:0x0161, B:65:0x0167, B:67:0x016b, B:68:0x016d, B:71:0x0173, B:75:0x017a, B:76:0x017b, B:78:0x017f, B:79:0x01a4, B:81:0x01a8, B:82:0x01ad, B:87:0x01ba, B:48:0x00f1, B:49:0x00ff, B:69:0x016e, B:70:0x0172, B:63:0x0162, B:64:0x0166), top: B:95:0x003d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x017b A[Catch: all -> 0x01bb, TryCatch #5 {all -> 0x01bb, blocks: (B:7:0x003d, B:9:0x0045, B:11:0x0065, B:13:0x006f, B:15:0x0088, B:17:0x0093, B:24:0x00a2, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c4, B:37:0x00ce, B:38:0x00cf, B:39:0x00db, B:40:0x00dc, B:41:0x00e8, B:50:0x0100, B:52:0x0111, B:53:0x0118, B:57:0x0121, B:59:0x014f, B:60:0x0154, B:61:0x015f, B:62:0x0161, B:65:0x0167, B:67:0x016b, B:68:0x016d, B:71:0x0173, B:75:0x017a, B:76:0x017b, B:78:0x017f, B:79:0x01a4, B:81:0x01a8, B:82:0x01ad, B:87:0x01ba, B:48:0x00f1, B:49:0x00ff, B:69:0x016e, B:70:0x0172, B:63:0x0162, B:64:0x0166), top: B:95:0x003d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x017f A[Catch: all -> 0x01bb, TryCatch #5 {all -> 0x01bb, blocks: (B:7:0x003d, B:9:0x0045, B:11:0x0065, B:13:0x006f, B:15:0x0088, B:17:0x0093, B:24:0x00a2, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c4, B:37:0x00ce, B:38:0x00cf, B:39:0x00db, B:40:0x00dc, B:41:0x00e8, B:50:0x0100, B:52:0x0111, B:53:0x0118, B:57:0x0121, B:59:0x014f, B:60:0x0154, B:61:0x015f, B:62:0x0161, B:65:0x0167, B:67:0x016b, B:68:0x016d, B:71:0x0173, B:75:0x017a, B:76:0x017b, B:78:0x017f, B:79:0x01a4, B:81:0x01a8, B:82:0x01ad, B:87:0x01ba, B:48:0x00f1, B:49:0x00ff, B:69:0x016e, B:70:0x0172, B:63:0x0162, B:64:0x0166), top: B:95:0x003d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4 A[Catch: all -> 0x01bb, TryCatch #5 {all -> 0x01bb, blocks: (B:7:0x003d, B:9:0x0045, B:11:0x0065, B:13:0x006f, B:15:0x0088, B:17:0x0093, B:24:0x00a2, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c4, B:37:0x00ce, B:38:0x00cf, B:39:0x00db, B:40:0x00dc, B:41:0x00e8, B:50:0x0100, B:52:0x0111, B:53:0x0118, B:57:0x0121, B:59:0x014f, B:60:0x0154, B:61:0x015f, B:62:0x0161, B:65:0x0167, B:67:0x016b, B:68:0x016d, B:71:0x0173, B:75:0x017a, B:76:0x017b, B:78:0x017f, B:79:0x01a4, B:81:0x01a8, B:82:0x01ad, B:87:0x01ba, B:48:0x00f1, B:49:0x00ff, B:69:0x016e, B:70:0x0172, B:63:0x0162, B:64:0x0166), top: B:95:0x003d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a8 A[Catch: all -> 0x01bb, TryCatch #5 {all -> 0x01bb, blocks: (B:7:0x003d, B:9:0x0045, B:11:0x0065, B:13:0x006f, B:15:0x0088, B:17:0x0093, B:24:0x00a2, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c4, B:37:0x00ce, B:38:0x00cf, B:39:0x00db, B:40:0x00dc, B:41:0x00e8, B:50:0x0100, B:52:0x0111, B:53:0x0118, B:57:0x0121, B:59:0x014f, B:60:0x0154, B:61:0x015f, B:62:0x0161, B:65:0x0167, B:67:0x016b, B:68:0x016d, B:71:0x0173, B:75:0x017a, B:76:0x017b, B:78:0x017f, B:79:0x01a4, B:81:0x01a8, B:82:0x01ad, B:87:0x01ba, B:48:0x00f1, B:49:0x00ff, B:69:0x016e, B:70:0x0172, B:63:0x0162, B:64:0x0166), top: B:95:0x003d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad A[Catch: all -> 0x01bb, TRY_LEAVE, TryCatch #5 {all -> 0x01bb, blocks: (B:7:0x003d, B:9:0x0045, B:11:0x0065, B:13:0x006f, B:15:0x0088, B:17:0x0093, B:24:0x00a2, B:26:0x00b0, B:28:0x00b6, B:29:0x00bc, B:30:0x00be, B:33:0x00c4, B:37:0x00ce, B:38:0x00cf, B:39:0x00db, B:40:0x00dc, B:41:0x00e8, B:50:0x0100, B:52:0x0111, B:53:0x0118, B:57:0x0121, B:59:0x014f, B:60:0x0154, B:61:0x015f, B:62:0x0161, B:65:0x0167, B:67:0x016b, B:68:0x016d, B:71:0x0173, B:75:0x017a, B:76:0x017b, B:78:0x017f, B:79:0x01a4, B:81:0x01a8, B:82:0x01ad, B:87:0x01ba, B:48:0x00f1, B:49:0x00ff, B:69:0x016e, B:70:0x0172, B:63:0x0162, B:64:0x0166), top: B:95:0x003d, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x017f, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.camera.core.impl.w wVar;
        h1 h1VarB;
        switch (this.f1853a) {
            case 0:
                s sVar = this.b;
                Context context = this.f1857f;
                Executor executor = this.f1854c;
                int i2 = this.f1856e;
                androidx.concurrent.futures.j jVar = this.f1858g;
                long j2 = this.f1855d;
                Trace.beginSection(com.bumptech.glide.d.E0("CX:initAndRetryRecursively"));
                Context contextO = in.swiggy.android.notificationkit.processors.b.o(context);
                try {
                    try {
                        try {
                            if (sVar.f1880c.j() == null) {
                                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                            }
                            androidx.camera.core.impl.b bVar = new androidx.camera.core.impl.b(sVar.f1881d, sVar.f1882e);
                            q qVarB = sVar.f1880c.b();
                            sVar.f1883f = new androidx.camera.camera2.internal.r(contextO, bVar, qVarB, sVar.f1880c.m());
                            if (sVar.f1880c.p() == null) {
                                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                            }
                            androidx.camera.camera2.internal.r rVar = sVar.f1883f;
                            sVar.f1884g = androidx.camera.camera2.b.a(contextO, rVar.f1186e, new LinkedHashSet(rVar.f1187f));
                            if (sVar.f1880c.r() == null) {
                                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                            }
                            sVar.f1885h = new androidx.camera.camera2.internal.f1(contextO);
                            if (executor instanceof o) {
                                ((o) executor).a(sVar.f1883f);
                            }
                            sVar.f1879a.J(sVar.f1883f);
                            androidx.camera.core.impl.b0.a(contextO, sVar.f1879a, qVarB);
                            if (i2 > 1 && com.bumptech.glide.d.b0()) {
                                com.bumptech.glide.d.u0(-1, "CX:CameraProvider-RetryStatus");
                            }
                            synchronized (sVar.b) {
                                sVar.f1888k = CameraX$InternalInitState.INITIALIZED;
                                break;
                            }
                            jVar.b(null);
                            Trace.endSection();
                            return;
                        } catch (InitializationException e2) {
                            e = e2;
                            wVar = new androidx.camera.core.impl.w(j2, e);
                            h1VarB = sVar.f1886i.b(wVar);
                            if (com.bumptech.glide.d.b0()) {
                                com.bumptech.glide.d.u0(wVar.f1635a, "CX:CameraProvider-RetryStatus");
                            }
                            if (h1VarB.b) {
                                synchronized (sVar.b) {
                                    sVar.f1888k = CameraX$InternalInitState.INITIALIZING_ERROR;
                                    if (h1VarB.f1335c) {
                                        synchronized (sVar.b) {
                                            sVar.f1888k = CameraX$InternalInitState.INITIALIZED;
                                            jVar.b(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).f1407a;
                                        in.swiggy.android.instamart_widgets.di.b.v("CameraX", str, e);
                                        jVar.d(new InitializationException(new CameraUnavailableException(str)));
                                    } else if (e instanceof InitializationException) {
                                        jVar.d(e);
                                    } else {
                                        jVar.d(new InitializationException(e));
                                    }
                                }
                            } else {
                                synchronized (sVar.b) {
                                    sVar.f1888k = CameraX$InternalInitState.INITIALIZING_ERROR;
                                    if (h1VarB.f1335c) {
                                        synchronized (sVar.b) {
                                            sVar.f1888k = CameraX$InternalInitState.INITIALIZED;
                                            jVar.b(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).f1407a;
                                        in.swiggy.android.instamart_widgets.di.b.v("CameraX", str2, e);
                                        jVar.d(new InitializationException(new CameraUnavailableException(str2)));
                                    } else if (e instanceof InitializationException) {
                                        jVar.d(e);
                                    } else {
                                        jVar.d(new InitializationException(e));
                                    }
                                }
                            }
                        } catch (CameraValidator$CameraIdListIncorrectException e3) {
                            e = e3;
                            wVar = new androidx.camera.core.impl.w(j2, e);
                            h1VarB = sVar.f1886i.b(wVar);
                            if (com.bumptech.glide.d.b0()) {
                                com.bumptech.glide.d.u0(wVar.f1635a, "CX:CameraProvider-RetryStatus");
                            }
                            if (h1VarB.b) {
                                synchronized (sVar.b) {
                                    sVar.f1888k = CameraX$InternalInitState.INITIALIZING_ERROR;
                                    if (h1VarB.f1335c) {
                                        synchronized (sVar.b) {
                                            sVar.f1888k = CameraX$InternalInitState.INITIALIZED;
                                            jVar.b(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).f1407a;
                                        in.swiggy.android.instamart_widgets.di.b.v("CameraX", str3, e);
                                        jVar.d(new InitializationException(new CameraUnavailableException(str3)));
                                    } else if (e instanceof InitializationException) {
                                        jVar.d(e);
                                    } else {
                                        jVar.d(new InitializationException(e));
                                    }
                                }
                            } else {
                                synchronized (sVar.b) {
                                    sVar.f1888k = CameraX$InternalInitState.INITIALIZING_ERROR;
                                    if (h1VarB.f1335c) {
                                        synchronized (sVar.b) {
                                            sVar.f1888k = CameraX$InternalInitState.INITIALIZED;
                                            jVar.b(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str4 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).f1407a;
                                        in.swiggy.android.instamart_widgets.di.b.v("CameraX", str4, e);
                                        jVar.d(new InitializationException(new CameraUnavailableException(str4)));
                                    } else if (e instanceof InitializationException) {
                                        jVar.d(e);
                                    } else {
                                        jVar.d(new InitializationException(e));
                                    }
                                }
                            }
                        } catch (RuntimeException e4) {
                            e = e4;
                            wVar = new androidx.camera.core.impl.w(j2, e);
                            h1VarB = sVar.f1886i.b(wVar);
                            if (com.bumptech.glide.d.b0()) {
                                com.bumptech.glide.d.u0(wVar.f1635a, "CX:CameraProvider-RetryStatus");
                            }
                            if (h1VarB.b) {
                                synchronized (sVar.b) {
                                    sVar.f1888k = CameraX$InternalInitState.INITIALIZING_ERROR;
                                    if (h1VarB.f1335c) {
                                        synchronized (sVar.b) {
                                            sVar.f1888k = CameraX$InternalInitState.INITIALIZED;
                                            jVar.b(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str5 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).f1407a;
                                        in.swiggy.android.instamart_widgets.di.b.v("CameraX", str5, e);
                                        jVar.d(new InitializationException(new CameraUnavailableException(str5)));
                                    } else if (e instanceof InitializationException) {
                                        jVar.d(e);
                                    } else {
                                        jVar.d(new InitializationException(e));
                                    }
                                }
                            } else {
                                synchronized (sVar.b) {
                                    sVar.f1888k = CameraX$InternalInitState.INITIALIZING_ERROR;
                                    if (h1VarB.f1335c) {
                                        synchronized (sVar.b) {
                                            sVar.f1888k = CameraX$InternalInitState.INITIALIZED;
                                            jVar.b(null);
                                        }
                                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                        String str6 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).f1407a;
                                        in.swiggy.android.instamart_widgets.di.b.v("CameraX", str6, e);
                                        jVar.d(new InitializationException(new CameraUnavailableException(str6)));
                                    } else if (e instanceof InitializationException) {
                                        jVar.d(e);
                                    } else {
                                        jVar.d(new InitializationException(e));
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (InitializationException e5) {
                    e = e5;
                } catch (CameraValidator$CameraIdListIncorrectException e6) {
                    e = e6;
                } catch (RuntimeException e7) {
                    e = e7;
                }
                wVar = new androidx.camera.core.impl.w(j2, e);
                h1VarB = sVar.f1886i.b(wVar);
                if (com.bumptech.glide.d.b0()) {
                    com.bumptech.glide.d.u0(wVar.f1635a, "CX:CameraProvider-RetryStatus");
                }
                if (h1VarB.b || i2 >= Integer.MAX_VALUE) {
                    synchronized (sVar.b) {
                        sVar.f1888k = CameraX$InternalInitState.INITIALIZING_ERROR;
                        break;
                    }
                    if (h1VarB.f1335c) {
                        synchronized (sVar.b) {
                            sVar.f1888k = CameraX$InternalInitState.INITIALIZED;
                            break;
                        }
                        jVar.b(null);
                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                        String str7 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).f1407a;
                        in.swiggy.android.instamart_widgets.di.b.v("CameraX", str7, e);
                        jVar.d(new InitializationException(new CameraUnavailableException(str7)));
                    } else if (e instanceof InitializationException) {
                        jVar.d(e);
                    } else {
                        jVar.d(new InitializationException(e));
                    }
                } else {
                    in.swiggy.android.instamart_widgets.di.b.i0("CameraX", "Retry init. Start time " + j2 + " current time " + SystemClock.elapsedRealtime(), e);
                    Handler handler = sVar.f1882e;
                    r rVar2 = new r(sVar, executor, j2, i2, contextO, jVar);
                    long j3 = h1VarB.f1334a;
                    if (Build.VERSION.SDK_INT >= 28) {
                        in.swiggy.android.utils.c0.l(handler, rVar2, j3);
                    } else {
                        Message messageObtain = Message.obtain(handler, rVar2);
                        messageObtain.obj = "retry_token";
                        handler.sendMessageDelayed(messageObtain, j3);
                    }
                }
                Trace.endSection();
                return;
            default:
                s sVar2 = this.b;
                Executor executor2 = this.f1854c;
                executor2.execute(new r(sVar2, this.f1857f, executor2, this.f1856e + 1, this.f1858g, this.f1855d));
                return;
        }
    }

    public /* synthetic */ r(s sVar, Executor executor, long j2, int i2, Context context, androidx.concurrent.futures.j jVar) {
        this.b = sVar;
        this.f1854c = executor;
        this.f1855d = j2;
        this.f1856e = i2;
        this.f1857f = context;
        this.f1858g = jVar;
    }
}
