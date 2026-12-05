package com.google.android.exoplayer2.util;

import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Trace;
import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f19702a = {0, 0, 0, 1};
    public static final String[] b = {"", "A", "B", "C"};

    public static void a(int i2, int i3, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i3);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            StringBuilder sb = new StringBuilder(str.length() + com.appsflyer.internal.k.b(10, strGlGetShaderInfoLog));
            sb.append(strGlGetShaderInfoLog);
            sb.append(", source: ");
            sb.append(str);
            LogInstrumentation.e("GlUtil", sb.toString());
        }
        GLES20.glAttachShader(i2, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        g();
    }

    public static void b(String str) {
        if (x.f19759a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static String c(int i2, int i3, int i4) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static String d(int i2, boolean z, int i3, int i4, int[] iArr, int i5) {
        Object[] objArr = {b[i2], Integer.valueOf(i3), Integer.valueOf(i4), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i5)};
        int i6 = x.f19759a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i7 = 0; i7 < length; i7++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i7])));
        }
        return sb.toString();
    }

    public static void e(boolean z) {
        if (z) {
            return;
        }
        kotlinx.io.a.w();
    }

    public static void f(boolean z, String str) {
        if (z) {
            return;
        }
        com.google.gson.internal.c.t(str);
    }

    public static void g() {
        int i2 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            String strValueOf = String.valueOf(GLU.gluErrorString(iGlGetError));
            LogInstrumentation.e("GlUtil", strValueOf.length() != 0 ? "glError: ".concat(strValueOf) : new String("glError: "));
            i2 = iGlGetError;
        }
        if (i2 != 0) {
            String strValueOf2 = String.valueOf(GLU.gluErrorString(i2));
            LogInstrumentation.e("GlUtil", strValueOf2.length() != 0 ? "glError: ".concat(strValueOf2) : new String("glError: "));
        }
    }

    public static void h(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void i(boolean z) {
        if (z) {
            return;
        }
        kotlinx.io.a.z();
    }

    public static void j(Object obj) {
        if (obj != null) {
            return;
        }
        kotlinx.io.a.z();
    }

    public static void k(Object obj, String str) {
        if (obj != null) {
            return;
        }
        defpackage.e.f(str);
    }

    public static FloatBuffer l(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    public static void m() {
        if (x.f19759a >= 18) {
            Trace.endSection();
        }
    }

    public static String n(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            if (xmlPullParser.getAttributeName(i2).equals(str)) {
                return xmlPullParser.getAttributeValue(i2);
            }
        }
        return null;
    }

    public static int o(int i2, int i3) {
        for (int i4 = 1; i4 <= 2; i4++) {
            int i5 = (i2 + i4) % 3;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2 || (i3 & 2) == 0) {
                    }
                } else if ((i3 & 1) == 0) {
                }
            }
            return i5;
        }
        return i2;
    }

    public static boolean p(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean q(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void r(MediaFormat mediaFormat, String str, int i2) {
        if (i2 != -1) {
            mediaFormat.setInteger(str, i2);
        }
    }

    public static void s(MediaFormat mediaFormat, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mediaFormat.setByteBuffer(a1.i(15, i2, "csd-"), ByteBuffer.wrap((byte[]) list.get(i2)));
        }
    }
}
