package com.airbnb.lottie;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14304a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f14306d;

    public /* synthetic */ k(int i2, Context context, String str, String str2) {
        this.f14304a = i2;
        this.b = context;
        this.f14305c = str;
        this.f14306d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        j jVar;
        c0 c0Var;
        c0 c0Var2;
        j jVar2;
        com.airbnb.lottie.network.d dVar;
        Pair pair;
        c0 c0VarL;
        switch (this.f14304a) {
            case 0:
                Context context = this.b;
                String str = this.f14305c;
                String str2 = this.f14306d;
                com.airbnb.lottie.network.f fVar = d.f14274c;
                if (fVar == null) {
                    synchronized (com.airbnb.lottie.network.f.class) {
                        try {
                            fVar = d.f14274c;
                            if (fVar == null) {
                                com.airbnb.lottie.network.d dVarA = d.a(context);
                                Object aVar = d.b;
                                if (aVar == null) {
                                    aVar = new com.airbnb.lottie.network.a();
                                }
                                fVar = new com.airbnb.lottie.network.f(0, dVarA, aVar);
                                d.f14274c = fVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                com.airbnb.lottie.network.f fVar2 = fVar;
                com.airbnb.lottie.network.b bVarA = null;
                if (str2 != null && (dVar = (com.airbnb.lottie.network.d) fVar2.b) != null) {
                    try {
                        File fileR = dVar.r(str);
                        if (fileR == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(fileR);
                            FileExtension fileExtension = fileR.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : fileR.getAbsolutePath().endsWith(".gz") ? FileExtension.GZIP : FileExtension.JSON;
                            fileR.getAbsolutePath();
                            com.airbnb.lottie.utils.d.a();
                            pair = new Pair(fileExtension, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        jVar = null;
                    } else {
                        FileExtension fileExtension2 = (FileExtension) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        int i2 = com.airbnb.lottie.network.e.f14455a[fileExtension2.ordinal()];
                        if (i2 == 1) {
                            c0VarL = n.l(context, new ZipInputStream(inputStream), str2);
                        } else if (i2 != 2) {
                            c0VarL = n.g(com.facebook.internal.x.G0(inputStream), str2);
                        } else {
                            try {
                                c0VarL = n.g(com.facebook.internal.x.G0(new GZIPInputStream(inputStream)), str2);
                            } catch (IOException e2) {
                                c0VarL = new c0(e2);
                            }
                        }
                        jVar = c0VarL.f14140a;
                        if (jVar == null) {
                            jVar = null;
                        }
                    }
                    break;
                } else {
                    jVar = null;
                }
                if (jVar == null) {
                    com.airbnb.lottie.utils.d.a();
                    com.airbnb.lottie.utils.d.a();
                    try {
                        try {
                            bVarA = ((com.airbnb.lottie.network.c) fVar2.f14457c).a(str);
                            if (bVarA.isSuccessful()) {
                                c0Var = fVar2.u(context, str, bVarA.R(), bVarA.K(), str2);
                                j jVar3 = c0Var.f14140a;
                                com.airbnb.lottie.utils.d.a();
                            } else {
                                c0Var = new c0(new IllegalArgumentException(bVarA.J0()));
                            }
                            break;
                        } catch (Throwable th2) {
                            if (bVarA == null) {
                                throw th2;
                            }
                            try {
                                bVarA.close();
                                throw th2;
                            } catch (IOException e3) {
                                com.airbnb.lottie.utils.d.c("LottieFetchResult close failed ", e3);
                                throw th2;
                            }
                        }
                    } catch (Exception e4) {
                        c0Var = new c0(e4);
                        if (bVarA != null) {
                        }
                        c0Var2 = c0Var;
                        if (str2 != null) {
                            com.airbnb.lottie.model.g.b.f14420a.put(str2, jVar2);
                        }
                        return c0Var2;
                    }
                    try {
                        bVarA.close();
                    } catch (IOException e5) {
                        com.airbnb.lottie.utils.d.c("LottieFetchResult close failed ", e5);
                    }
                    c0Var2 = c0Var;
                    break;
                } else {
                    c0Var2 = new c0(jVar);
                }
                if (str2 != null && (jVar2 = c0Var2.f14140a) != null) {
                    com.airbnb.lottie.model.g.b.f14420a.put(str2, jVar2);
                }
                return c0Var2;
            default:
                return n.d(this.b, this.f14305c, this.f14306d);
        }
    }
}
