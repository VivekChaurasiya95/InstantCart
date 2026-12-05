package androidx.constraintlayout.core.motion.utils;

import android.view.View;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.util.Constants;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f9026c = new e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f9027d = {Constants.SessionReplay.PAYLOAD_TYPE_STANDARD, "accelerate", "decelerate", "linear"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9028a;
    public Serializable b;

    public e(int i2) {
        this.f9028a = i2;
        switch (i2) {
            case 1:
                this.b = new HashMap();
                break;
            default:
                this.b = "identity";
                break;
        }
    }

    public static e d(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new d(str);
        }
        if (str.startsWith("spline")) {
            l lVar = new l(0);
            lVar.b = str;
            double[] dArr = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i2 = 0;
            while (iIndexOf2 != -1) {
                dArr[i2] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                iIndexOf = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, iIndexOf);
                i2++;
            }
            dArr[i2] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr, i2 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d2 = 1.0d / ((double) length2);
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
            double[] dArr3 = new double[length];
            for (int i3 = 0; i3 < dArrCopyOf.length; i3++) {
                double d3 = dArrCopyOf[i3];
                int i4 = i3 + length2;
                dArr2[i4][0] = d3;
                double d4 = ((double) i3) * d2;
                dArr3[i4] = d4;
                if (i3 > 0) {
                    int i5 = (length2 * 2) + i3;
                    dArr2[i5][0] = d3 + 1.0d;
                    dArr3[i5] = d4 + 1.0d;
                    int i6 = i3 - 1;
                    dArr2[i6][0] = (d3 - 1.0d) - d2;
                    dArr3[i6] = (d4 - 1.0d) - d2;
                }
            }
            i iVar = new i(dArr3, dArr2);
            System.out.println(" 0 " + iVar.q(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
            System.out.println(" 1 " + iVar.q(1.0d));
            lVar.f9058e = iVar;
            return lVar;
        }
        if (str.startsWith("Schlick")) {
            j jVar = new j(0);
            jVar.b = str;
            int iIndexOf3 = str.indexOf(40);
            int iIndexOf4 = str.indexOf(44, iIndexOf3);
            jVar.f9048e = Double.parseDouble(str.substring(iIndexOf3 + 1, iIndexOf4).trim());
            int i7 = iIndexOf4 + 1;
            jVar.f9049f = Double.parseDouble(str.substring(i7, str.indexOf(44, i7)).trim());
            return jVar;
        }
        switch (str) {
            case "accelerate":
                return new d("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new d("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new d("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new d("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new d("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new d("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f9027d));
                return f9026c;
        }
    }

    public double a(double d2) {
        return d2;
    }

    public double b(double d2) {
        return 1.0d;
    }

    public float c(View view, String str) {
        HashMap map;
        float[] fArr;
        HashMap map2 = (HashMap) this.b;
        if (map2.containsKey(view) && (map = (HashMap) map2.get(view)) != null && map.containsKey(str) && (fArr = (float[]) map.get(str)) != null && fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }

    public String toString() {
        switch (this.f9028a) {
            case 0:
                return (String) this.b;
            default:
                return super.toString();
        }
    }
}
