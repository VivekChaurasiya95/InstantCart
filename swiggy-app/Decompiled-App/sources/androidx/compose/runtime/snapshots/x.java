package androidx.compose.runtime.snapshots;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.core.app.c1;
import com.google.android.gms.internal.common.zzg;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import org.apache.commons.io.FileUtils;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6788a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6789c;

    public x() {
        this.b = Collections.synchronizedMap(new androidx.collection.g(0));
        this.f6788a = 0;
    }

    public static x a(int i2, Resources.Theme theme, Resources resources) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i2);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return new x(androidx.core.content.res.k.a(theme, resources, xml, attributeSetAsAttributeSet), null, 0);
        }
        if (name.equals("selector")) {
            ColorStateList colorStateListB = androidx.core.content.res.c.b(resources, xml, attributeSetAsAttributeSet, theme);
            return new x(null, colorStateListB, colorStateListB.getDefaultColor());
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    public void b(int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3, int i8) {
        long[] jArr = (long[]) this.b;
        int i9 = this.f6788a;
        int i10 = i9 + 3;
        this.f6788a = i10;
        int length = jArr.length;
        if (length <= i10) {
            int iMax = Math.max(length * 2, i10);
            this.b = Arrays.copyOf(jArr, iMax);
            this.f6789c = Arrays.copyOf((long[]) this.f6789c, iMax);
        }
        long[] jArr2 = (long[]) this.b;
        jArr2[i9] = (((long) i3) << 32) | (((long) i4) & 4294967295L);
        jArr2[i9 + 1] = (((long) i5) << 32) | (((long) i6) & 4294967295L);
        int i11 = i7 & 33554431;
        jArr2[i9 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | FileUtils.ONE_EB | (((long) Math.min(0, 1023)) << 50) | (((long) i11) << 25) | ((long) (i2 & 33554431));
        if (i7 < 0) {
            return;
        }
        for (int i12 = i8 != -1 ? i8 : i9 - 3; i12 >= 0; i12 -= 3) {
            int i13 = i12 + 2;
            long j2 = jArr2[i13];
            if ((((int) j2) & 33554431) == i11) {
                jArr2[i13] = (((long) Math.min((i9 - i12) / 3, 1023)) << 50) | (j2 & androidx.compose.ui.spatial.a.f8270a);
                return;
            }
        }
    }

    public boolean d() {
        ColorStateList colorStateList;
        return ((Shader) this.b) == null && (colorStateList = (ColorStateList) this.f6789c) != null && colorStateList.isStateful();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(Activity activity) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        activity.getClass();
        try {
            if (com.bumptech.glide.e.z(tVar)) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 9), 7);
                Context applicationContext = activity.getApplicationContext();
                applicationContext.getClass();
                com.moengage.core.internal.lifecycle.a aVar = new com.moengage.core.internal.lifecycle.a(applicationContext, tVar);
                this.f6789c = aVar;
                Intent intent = activity.getIntent();
                intent.getClass();
                aVar.a(intent);
                if (activity instanceof c1) {
                    ((c1) activity).addOnNewIntentListener(aVar);
                }
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 27), 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(Activity activity) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        activity.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 7), 7);
            com.moengage.core.internal.lifecycle.a aVar = (com.moengage.core.internal.lifecycle.a) this.f6789c;
            if (aVar != null && (activity instanceof c1)) {
                ((c1) activity).removeOnNewIntentListener(aVar);
            }
            this.f6789c = null;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 25), 4);
        }
    }

    public void g(Activity activity) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        activity.getClass();
        try {
            if (com.bumptech.glide.e.z(tVar)) {
                this.f6788a++;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 10), 7);
                String name = activity.getClass().getName();
                Intent intent = activity.getIntent();
                Uri data = intent != null ? intent.getData() : null;
                Intent intent2 = activity.getIntent();
                tVar.c().e(new com.moengage.core.internal.executor.e("START_ACTIVITY", false, new androidx.work.impl.d(9, this, activity.getApplicationContext(), new com.moengage.core.internal.model.a(data, name, intent2 != null ? intent2.getExtras() : null))));
                com.moengage.core.internal.logger.g gVarA = tVar.a();
                Intent intent3 = activity.getIntent();
                com.moengage.core.internal.utils.d.u(gVarA, "Core_ActivityLifecycleHandler", intent3 != null ? intent3.getExtras() : null);
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 22), 4);
        }
    }

    public void h(Activity activity) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        activity.getClass();
        try {
            if (com.bumptech.glide.e.z(tVar)) {
                this.f6788a--;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.lifecycle.c(this, 2), 7);
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 8), 7);
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 26), 4);
        }
    }

    public void i(int i2, boolean z) {
        int i3 = i2 & 33554431;
        long[] jArr = (long[]) this.b;
        int i4 = this.f6788a;
        for (int i5 = 0; i5 < jArr.length - 2 && i5 < i4; i5 += 3) {
            int i6 = i5 + 2;
            long j2 = jArr[i6];
            if ((((int) j2) & 33554431) == i3) {
                long j3 = 8070450532247928831L & j2;
                long j4 = z ? 1L : 0L;
                jArr[i6] = j3 | (FileUtils.ONE_EB * j4) | (j4 * Long.MIN_VALUE);
                return;
            }
        }
    }

    public void j(int i2, int i3, long j2) {
        int i4;
        char c2;
        char c3;
        long[] jArr = (long[]) this.b;
        long[] jArr2 = (long[]) this.f6789c;
        jArr2[0] = j2;
        int i5 = 1;
        while (i5 > 0) {
            i5--;
            long j3 = jArr2[i5];
            int i6 = 33554431;
            int i7 = ((int) j3) & 33554431;
            char c4 = 25;
            int i8 = ((int) (j3 >> 25)) & 33554431;
            char c5 = '2';
            int i9 = ((int) (j3 >> 50)) & 1023;
            int i10 = i9 == 1023 ? this.f6788a : (i9 * 3) + i8;
            if (i8 < 0) {
                return;
            }
            while (i8 < jArr.length - 2 && i8 < i10) {
                int i11 = i8 + 2;
                long j4 = jArr[i11];
                if ((((int) (j4 >> c4)) & i6) == i7) {
                    long j5 = jArr[i8];
                    int i12 = i8 + 1;
                    i4 = i6;
                    c2 = c4;
                    long j6 = jArr[i12];
                    c3 = c5;
                    jArr[i8] = (((long) (((int) j5) + i3)) & 4294967295L) | (((long) (((int) (j5 >> 32)) + i2)) << 32);
                    jArr[i12] = (((long) (((int) j6) + i3)) & 4294967295L) | (((long) (((int) (j6 >> 32)) + i2)) << 32);
                    jArr[i11] = (((j4 >> 63) & 1) << 60) | j4;
                    if ((((int) (j4 >> c3)) & 1023) > 0) {
                        jArr2[i5] = (androidx.compose.ui.spatial.a.b & j4) | (((long) ((i8 + 3) & i4)) << c2);
                        i5++;
                    }
                } else {
                    i4 = i6;
                    c2 = c4;
                    c3 = c5;
                }
                i8 += 3;
                i6 = i4;
                c4 = c2;
                c5 = c3;
            }
        }
    }

    public void k(int i2, kotlin.jvm.functions.d dVar) {
        int i3 = i2 & 33554431;
        long[] jArr = (long[]) this.b;
        int i4 = this.f6788a;
        for (int i5 = 0; i5 < jArr.length - 2 && i5 < i4; i5 += 3) {
            if ((((int) jArr[i5 + 2]) & 33554431) == i3) {
                long j2 = jArr[i5];
                long j3 = jArr[i5 + 1];
                dVar.invoke(Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2), Integer.valueOf((int) (j3 >> 32)), Integer.valueOf((int) j3));
                return;
            }
        }
    }

    public void l(String str, com.google.android.gms.common.api.internal.k kVar) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            com.google.gson.internal.c.t(defpackage.w.p(new StringBuilder(str.length() + 59), "LifecycleCallback with tag ", str, " already added to this fragment."));
            return;
        }
        map.put(str, kVar);
        if (this.f6788a > 0) {
            new zzg(Looper.getMainLooper()).post(new androidx.core.provider.j(this, kVar, str, false, 4));
        }
    }

    public void m(Bundle bundle) {
        this.f6788a = 1;
        this.f6789c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((com.google.android.gms.common.api.internal.k) entry.getValue()).d(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public void n(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            Bundle bundle2 = new Bundle();
            ((com.google.android.gms.common.api.internal.k) entry.getValue()).f(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    public x(Shader shader, ColorStateList colorStateList, int i2) {
        this.b = shader;
        this.f6789c = colorStateList;
        this.f6788a = i2;
    }
}
