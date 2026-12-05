package com.facebook.network.connectionclass;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f16363a;
    public volatile boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AtomicReference f16364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AtomicReference f16365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f16366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16367f;

    /* JADX WARN: Code duplicated, block: B:43:0x00b6 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:8:0x0018, B:10:0x0022, B:12:0x0034, B:15:0x003c, B:17:0x0045, B:20:0x004b, B:41:0x009f, B:43:0x00b6, B:34:0x0087, B:36:0x008d, B:39:0x0095, B:47:0x00cc, B:49:0x00d8), top: B:56:0x0018 }] */
    public final synchronized void a(long j2, long j3) {
        f fVar;
        double d2;
        ArrayList arrayList;
        int size;
        double d3;
        if (j3 != 0) {
            double d4 = ((j2 * 1.0d) / j3) * 8.0d;
            if (d4 >= 10.0d) {
                try {
                    this.f16363a.a(d4);
                    if (!this.b) {
                        if (this.f16364c.get() != b()) {
                            this.b = true;
                            this.f16365d = new AtomicReference(b());
                        }
                        return;
                    }
                    this.f16367f++;
                    if (b() != this.f16365d.get()) {
                        this.b = false;
                        this.f16367f = 1;
                    }
                    if (this.f16367f >= 5.0d && (fVar = this.f16363a) != null) {
                        int i2 = a.f16361a[((ConnectionQuality) this.f16364c.get()).ordinal()];
                        double d5 = 150.0d;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    d5 = 2000.0d;
                                    d2 = 550.0d;
                                } else if (i2 == 4) {
                                    d3 = 3.4028234663852886E38d;
                                    d2 = 2000.0d;
                                }
                                this.b = false;
                                this.f16367f = 1;
                                this.f16364c.set(this.f16365d.get());
                                arrayList = this.f16366e;
                                size = arrayList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    in.swiggy.android.mndutils.a aVar = (in.swiggy.android.mndutils.a) arrayList.get(i3);
                                    aVar.a();
                                }
                            } else {
                                d3 = 550.0d;
                                d2 = 150.0d;
                            }
                            d5 = d3;
                        } else {
                            d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        }
                        double d6 = fVar.b;
                        if (d6 > d5) {
                            if (d6 > d5 * 1.25d) {
                                this.b = false;
                                this.f16367f = 1;
                                this.f16364c.set(this.f16365d.get());
                                arrayList = this.f16366e;
                                size = arrayList.size();
                                while (i3 < size) {
                                    in.swiggy.android.mndutils.a aVar2 = (in.swiggy.android.mndutils.a) arrayList.get(i3);
                                    aVar2.a();
                                }
                            }
                        } else if (d6 < d2 * 0.8d) {
                            this.b = false;
                            this.f16367f = 1;
                            this.f16364c.set(this.f16365d.get());
                            arrayList = this.f16366e;
                            size = arrayList.size();
                            while (i3 < size) {
                                in.swiggy.android.mndutils.a aVar3 = (in.swiggy.android.mndutils.a) arrayList.get(i3);
                                aVar3.a();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized ConnectionQuality b() {
        ConnectionQuality connectionQuality;
        f fVar = this.f16363a;
        if (fVar == null) {
            return ConnectionQuality.UNKNOWN;
        }
        double d2 = fVar.b;
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            connectionQuality = ConnectionQuality.UNKNOWN;
        } else if (d2 < 150.0d) {
            connectionQuality = ConnectionQuality.POOR;
        } else if (d2 < 550.0d) {
            connectionQuality = ConnectionQuality.MODERATE;
        } else {
            connectionQuality = d2 < 2000.0d ? ConnectionQuality.GOOD : ConnectionQuality.EXCELLENT;
        }
        return connectionQuality;
    }
}
