package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.activity.q;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.screen.host.s5;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.concurrent.Executor;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11309a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f11312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f11313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f11314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f11315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f11316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f11317j;

    public a(AssetManager assetManager, Executor executor, c cVar, String str, File file) {
        byte[] bArr;
        this.f11309a = 0;
        this.f11310c = false;
        this.f11311d = assetManager;
        this.f11312e = executor;
        this.f11313f = cVar;
        this.b = str;
        this.f11316i = file;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 31) {
            switch (i2) {
                case 24:
                case 25:
                    bArr = g.f11334g;
                    break;
                case 26:
                    bArr = g.f11333f;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    bArr = g.f11332e;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = g.f11331d;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = g.f11330c;
        }
        this.f11314g = bArr;
    }

    public boolean a() {
        File file = (File) this.f11316i;
        if (((byte[]) this.f11314g) == null) {
            d(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    d(4, null);
                    return false;
                }
            } catch (IOException unused) {
                d(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            d(4, null);
            return false;
        }
        this.f11310c = true;
        return true;
    }

    public FileInputStream b(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((c) this.f11313f).f();
            return null;
        }
    }

    public a c() {
        FileInputStream fileInputStreamB;
        b[] bVarArrI;
        int i2;
        AssetManager assetManager = (AssetManager) this.f11311d;
        c cVar = (c) this.f11313f;
        a aVar = null;
        if (!this.f11310c) {
            defpackage.e.f("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            return null;
        }
        byte[] bArr = (byte[]) this.f11314g;
        if (bArr != null) {
            try {
                fileInputStreamB = b(assetManager, "dexopt/baseline.prof");
            } catch (FileNotFoundException e2) {
                cVar.g(6, e2);
                fileInputStreamB = null;
            } catch (IOException e3) {
                cVar.g(7, e3);
                fileInputStreamB = null;
            }
            try {
                if (fileInputStreamB != null) {
                    try {
                        if (!Arrays.equals(g.f11329a, o.M(fileInputStreamB, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        bVarArrI = g.i(fileInputStreamB, o.M(fileInputStreamB, 4), this.b);
                        try {
                            fileInputStreamB.close();
                        } catch (IOException e4) {
                            cVar.g(7, e4);
                        }
                        this.f11317j = bVarArrI;
                    } catch (IOException e5) {
                        cVar.g(7, e5);
                        try {
                            fileInputStreamB.close();
                        } catch (IOException e6) {
                            cVar.g(7, e6);
                        }
                        bVarArrI = null;
                    } catch (IllegalStateException e7) {
                        cVar.g(8, e7);
                        fileInputStreamB.close();
                        bVarArrI = null;
                    }
                }
                b[] bVarArr = (b[]) this.f11317j;
                if (bVarArr != null && ((i2 = Build.VERSION.SDK_INT) >= 31 || i2 == 24 || i2 == 25)) {
                    try {
                        FileInputStream fileInputStreamB2 = b(assetManager, "dexopt/baseline.profm");
                        if (fileInputStreamB2 != null) {
                            try {
                                if (!Arrays.equals(g.b, o.M(fileInputStreamB2, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                this.f11317j = g.f(fileInputStreamB2, o.M(fileInputStreamB2, 4), bArr, bVarArr);
                                fileInputStreamB2.close();
                                aVar = this;
                            } catch (Throwable th) {
                                try {
                                    fileInputStreamB2.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } else if (fileInputStreamB2 != null) {
                            fileInputStreamB2.close();
                        }
                    } catch (FileNotFoundException e8) {
                        cVar.g(9, e8);
                    } catch (IOException e9) {
                        cVar.g(7, e9);
                    } catch (IllegalStateException e10) {
                        this.f11317j = null;
                        cVar.g(8, e10);
                    }
                    if (aVar != null) {
                        return aVar;
                    }
                }
            } catch (Throwable th3) {
                try {
                    fileInputStreamB.close();
                } catch (IOException e11) {
                    cVar.g(7, e11);
                }
                throw th3;
            }
        }
        return this;
    }

    public void d(int i2, Serializable serializable) {
        ((Executor) this.f11312e).execute(new q(this, i2, serializable, 6));
    }

    public void e() {
        c cVar = (c) this.f11313f;
        b[] bVarArr = (b[]) this.f11317j;
        byte[] bArr = (byte[]) this.f11314g;
        if (bVarArr == null || bArr == null) {
            return;
        }
        if (!this.f11310c) {
            defpackage.e.f("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(g.f11329a);
                byteArrayOutputStream.write(bArr);
                if (g.k(byteArrayOutputStream, bArr, bVarArr)) {
                    this.f11315h = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f11317j = null;
                } else {
                    cVar.g(5, null);
                    this.f11317j = null;
                    byteArrayOutputStream.close();
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            cVar.g(7, e2);
        } catch (IllegalStateException e3) {
            cVar.g(8, e3);
        }
    }

    public boolean f() {
        byte[] bArr = (byte[]) this.f11315h;
        if (bArr != null) {
            if (!this.f11310c) {
                defpackage.e.f("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                return false;
            }
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream((File) this.f11316i);
                        try {
                            FileChannel channel = fileOutputStream.getChannel();
                            try {
                                FileLock fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    try {
                                        if (fileLockTryLock.isValid()) {
                                            byte[] bArr2 = new byte[512];
                                            while (true) {
                                                int i2 = byteArrayInputStream.read(bArr2);
                                                if (i2 <= 0) {
                                                    d(1, null);
                                                    fileLockTryLock.close();
                                                    channel.close();
                                                    fileOutputStream.close();
                                                    byteArrayInputStream.close();
                                                    this.f11315h = null;
                                                    this.f11317j = null;
                                                    return true;
                                                }
                                                fileOutputStream.write(bArr2, 0, i2);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        if (fileLockTryLock != null) {
                                            try {
                                                fileLockTryLock.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            } catch (Throwable th3) {
                                if (channel != null) {
                                    try {
                                        channel.close();
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                    }
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    } catch (Throwable th7) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                        }
                        throw th7;
                    }
                } catch (FileNotFoundException e2) {
                    d(6, e2);
                    this.f11315h = null;
                    this.f11317j = null;
                    return false;
                } catch (IOException e3) {
                    d(7, e3);
                    this.f11315h = null;
                    this.f11317j = null;
                    return false;
                }
            } catch (Throwable th9) {
                this.f11315h = null;
                this.f11317j = null;
                throw th9;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f11309a) {
            case 1:
                StringBuilder sb = new StringBuilder("Template(templateName='");
                sb.append(this.b);
                sb.append("', defaultText=");
                sb.append((com.moengage.pushbase.model.e) this.f11311d);
                sb.append(", defaultAction=");
                String string = Arrays.toString((com.moengage.pushbase.model.action.a[]) this.f11312e);
                string.getClass();
                sb.append(string);
                sb.append(", collapsedTemplate=");
                sb.append((io.ktor.client.plugins.api.c) this.f11313f);
                sb.append(", expandedTemplate=");
                sb.append((androidx.browser.customtabs.d) this.f11314g);
                sb.append(", assetColor='");
                sb.append((String) this.f11315h);
                sb.append("', shouldShowLargeIcon=");
                sb.append(this.f11310c);
                sb.append(", headerStyle=");
                sb.append((com.moengage.richnotification.internal.models.g) this.f11316i);
                sb.append(", dismissCta=");
                sb.append((androidx.camera.camera2.internal.compat.workaround.b) this.f11317j);
                sb.append(')');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public a(d0 d0Var, in.swiggy.android.contextualtriggerkit.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, String str) {
        this.f11309a = 2;
        d0Var.getClass();
        aVar.getClass();
        aVar2.getClass();
        str.getClass();
        this.f11311d = d0Var;
        this.f11312e = aVar;
        this.f11313f = aVar2;
        this.b = str;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new s5());
        this.f11314g = q0VarA;
        this.f11315h = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public a(String str, com.moengage.pushbase.model.e eVar, com.moengage.pushbase.model.action.a[] aVarArr, io.ktor.client.plugins.api.c cVar, androidx.browser.customtabs.d dVar, String str2, boolean z, com.moengage.richnotification.internal.models.g gVar, androidx.camera.camera2.internal.compat.workaround.b bVar) {
        this.f11309a = 1;
        str.getClass();
        aVarArr.getClass();
        str2.getClass();
        this.b = str;
        this.f11311d = eVar;
        this.f11312e = aVarArr;
        this.f11313f = cVar;
        this.f11314g = dVar;
        this.f11315h = str2;
        this.f11310c = z;
        this.f11316i = gVar;
        this.f11317j = bVar;
    }
}
