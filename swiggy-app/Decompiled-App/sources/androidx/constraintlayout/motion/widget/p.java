package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public m[] A;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9375c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.widget.list.unserviceable.restaurant.di.b[] f9382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.b f9383k;
    public int[] o;
    public double[] p;
    public double[] q;
    public String[] r;
    public int[] s;
    public HashMap x;
    public HashMap y;
    public HashMap z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f9374a = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9376d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9377e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f9378f = new y();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f9379g = new y();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f9380h = new n();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f9381i = new n();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9384l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9385m = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public float n = 1.0f;
    public final float[] t = new float[4];
    public final ArrayList u = new ArrayList();
    public final float[] v = new float[1];
    public final ArrayList w = new ArrayList();
    public int B = -1;
    public int C = -1;
    public View D = null;
    public int E = -1;
    public float F = Float.NaN;
    public Interpolator G = null;
    public boolean H = false;

    public p(View view) {
        this.b = view;
        this.f9375c = view.getId();
        view.getLayoutParams();
    }

    public static void f(Rect rect, Rect rect2, int i2, int i3, int i4) {
        if (i2 == 1) {
            int i5 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i4 - ((rect.height() + i5) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i2 == 2) {
            int i6 = rect.left + rect.right;
            rect2.left = i3 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i6 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i2 == 3) {
            int i7 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i7 / 2);
            rect2.top = i4 - ((rect.height() + i7) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i2 != 4) {
            return;
        }
        int i8 = rect.left + rect.right;
        rect2.left = i3 - ((rect.width() + (rect.bottom + rect.top)) / 2);
        rect2.top = (i8 - rect.height()) / 2;
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    public final float a(float[] fArr, float f2) {
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f4 = this.n;
            if (f4 != 1.0d) {
                float f5 = this.f9385m;
                if (f2 < f5) {
                    f2 = 0.0f;
                }
                if (f2 > f5 && f2 < 1.0d) {
                    f2 = Math.min((f2 - f5) * f4, 1.0f);
                }
            }
        }
        androidx.constraintlayout.core.motion.utils.e eVar = this.f9378f.f9413a;
        float f6 = Float.NaN;
        for (y yVar : this.u) {
            androidx.constraintlayout.core.motion.utils.e eVar2 = yVar.f9413a;
            if (eVar2 != null) {
                float f7 = yVar.f9414c;
                if (f7 < f2) {
                    eVar = eVar2;
                    f3 = f7;
                } else if (Float.isNaN(f6)) {
                    f6 = yVar.f9414c;
                }
            }
        }
        if (eVar == null) {
            return f2;
        }
        float f8 = (Float.isNaN(f6) ? 1.0f : f6) - f3;
        double d2 = (f2 - f3) / f8;
        float fA = (((float) eVar.a(d2)) * f8) + f3;
        if (fArr != null) {
            fArr[0] = (float) eVar.b(d2);
        }
        return fA;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final void b(double r24, float[] r26, float[] r27) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.p.b(double, float[], float[]):void");
    }

    public final float c() {
        float[] fArr = new float[2];
        double d2 = 0.0d;
        double d3 = 0.0d;
        float fHypot = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        for (int i2 = 0; i2 < 100; i2++) {
            float f2 = i2 * 0.01010101f;
            double dA = f2;
            androidx.constraintlayout.core.motion.utils.e eVar = this.f9378f.f9413a;
            float f3 = Float.NaN;
            float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            for (y yVar : this.u) {
                androidx.constraintlayout.core.motion.utils.e eVar2 = yVar.f9413a;
                float f5 = f2;
                if (eVar2 != null) {
                    float f6 = yVar.f9414c;
                    if (f6 < f5) {
                        f4 = f6;
                        eVar = eVar2;
                    } else if (Float.isNaN(f3)) {
                        f3 = yVar.f9414c;
                    }
                }
                f2 = f5;
            }
            float f7 = f2;
            if (eVar != null) {
                if (Float.isNaN(f3)) {
                    f3 = 1.0f;
                }
                float f8 = f3 - f4;
                dA = (((float) eVar.a((f7 - f4) / f8)) * f8) + f4;
            }
            this.f9382j[0].r(dA, this.p);
            this.f9378f.c(dA, this.o, this.p, fArr, 0);
            if (i2 > 0) {
                fHypot += (float) Math.hypot(d3 - ((double) fArr[1]), d2 - ((double) fArr[0]));
            }
            d2 = fArr[0];
            d3 = fArr[1];
        }
        return fHypot;
    }

    public final boolean d(float f2, long j2, View view, androidx.constraintlayout.core.motion.utils.e eVar) {
        boolean zD;
        boolean z;
        float f3;
        boolean z2;
        double d2;
        float f4;
        float f5;
        float f6;
        float fSin;
        float f7;
        androidx.constraintlayout.motion.utils.o oVar = null;
        float fA = a(null, f2);
        int i2 = this.E;
        if (i2 != -1) {
            float f8 = 1.0f / i2;
            float fFloor = ((float) Math.floor(fA / f8)) * f8;
            float f9 = (fA % f8) / f8;
            if (!Float.isNaN(this.F)) {
                f9 = (f9 + this.F) % 1.0f;
            }
            Interpolator interpolator = this.G;
            fA = ((interpolator != null ? interpolator.getInterpolation(f9) : ((double) f9) > 0.5d ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * f8) + fFloor;
        }
        HashMap map = this.y;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((androidx.constraintlayout.motion.utils.l) it.next()).c(view, fA);
            }
        }
        HashMap map2 = this.x;
        if (map2 != null) {
            androidx.constraintlayout.motion.utils.o oVar2 = null;
            zD = false;
            for (androidx.constraintlayout.motion.utils.q qVar : map2.values()) {
                if (qVar instanceof androidx.constraintlayout.motion.utils.o) {
                    oVar2 = (androidx.constraintlayout.motion.utils.o) qVar;
                } else {
                    zD |= qVar.d(fA, j2, view, eVar);
                }
            }
            oVar = oVar2;
        } else {
            zD = false;
        }
        in.swiggy.android.widget.list.unserviceable.restaurant.di.b[] bVarArr = this.f9382j;
        y yVar = this.f9378f;
        if (bVarArr != null) {
            double d3 = fA;
            bVarArr[0].r(d3, this.p);
            this.f9382j[0].t(d3, this.q);
            androidx.constraintlayout.core.motion.utils.b bVar = this.f9383k;
            if (bVar != null) {
                double[] dArr = this.p;
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (dArr.length > 0) {
                    bVar.r(d3, dArr);
                    this.f9383k.t(d3, this.q);
                }
            } else {
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if (this.H) {
                z2 = zD;
                d2 = d3;
                f4 = 2.0f;
            } else {
                int[] iArr = this.o;
                double[] dArr2 = this.p;
                f4 = 2.0f;
                double[] dArr3 = this.q;
                boolean z3 = this.f9376d;
                float f10 = yVar.f9416e;
                float fCos = yVar.f9417f;
                float f11 = yVar.f9418g;
                int i3 = 1;
                float f12 = yVar.f9419h;
                if (iArr.length != 0) {
                    f5 = f11;
                    if (yVar.p.length <= iArr[iArr.length - 1]) {
                        int i4 = iArr[iArr.length - 1] + 1;
                        yVar.p = new double[i4];
                        yVar.q = new double[i4];
                    }
                } else {
                    f5 = f11;
                }
                Arrays.fill(yVar.p, Double.NaN);
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    double[] dArr4 = yVar.p;
                    int i6 = iArr[i5];
                    dArr4[i6] = dArr2[i5];
                    yVar.q[i6] = dArr3[i5];
                }
                float f13 = Float.NaN;
                float f14 = f3;
                float f15 = f14;
                float f16 = f15;
                float f17 = f16;
                int i7 = 0;
                while (true) {
                    double[] dArr5 = yVar.p;
                    f6 = f12;
                    if (i7 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i7])) {
                        f7 = f10;
                    } else {
                        boolean zIsNaN = Double.isNaN(yVar.p[i7]);
                        double d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        if (!zIsNaN) {
                            d4 = yVar.p[i7] + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        }
                        f7 = f10;
                        float f18 = (float) d4;
                        float f19 = (float) yVar.q[i7];
                        if (i7 == i3) {
                            f15 = f19;
                            f12 = f6;
                            f10 = f18;
                        } else if (i7 == 2) {
                            f14 = f19;
                            f10 = f7;
                            f12 = f6;
                            fCos = f18;
                        } else if (i7 == 3) {
                            f16 = f19;
                            f10 = f7;
                            f12 = f6;
                            f5 = f18;
                        } else if (i7 == 4) {
                            f17 = f19;
                            f10 = f7;
                            f12 = f18;
                        } else if (i7 == 5) {
                            f10 = f7;
                            f12 = f6;
                            f13 = f18;
                        }
                        i7++;
                        i3 = 1;
                    }
                    f10 = f7;
                    f12 = f6;
                    i7++;
                    i3 = 1;
                }
                float f20 = f10;
                p pVar = yVar.f9424m;
                if (pVar != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    pVar.b(d3, fArr, fArr2);
                    float f21 = fArr[0];
                    float f22 = fArr[1];
                    float f23 = fArr2[0];
                    float f24 = fArr2[1];
                    z2 = zD;
                    d2 = d3;
                    double d5 = f20;
                    double d6 = fCos;
                    fSin = (float) (((Math.sin(d6) * d5) + ((double) f21)) - ((double) (f5 / 2.0f)));
                    fCos = (float) ((((double) f22) - (Math.cos(d6) * d5)) - ((double) (f6 / 2.0f)));
                    double d7 = f15;
                    double d8 = f14;
                    float fCos2 = (float) ((Math.cos(d6) * d5 * d8) + (Math.sin(d6) * d7) + ((double) f23));
                    float fSin2 = (float) ((Math.sin(d6) * d5 * d8) + (((double) f24) - (Math.cos(d6) * d7)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = fCos2;
                        dArr3[1] = fSin2;
                    }
                    if (!Float.isNaN(f13)) {
                        view.setRotation((float) (Math.toDegrees(Math.atan2(fSin2, fCos2)) + ((double) f13)));
                    }
                } else {
                    fSin = f20;
                    z2 = zD;
                    d2 = d3;
                    if (!Float.isNaN(f13)) {
                        view.setRotation(f13 + ((float) Math.toDegrees(Math.atan2((f17 / 2.0f) + f14, (f16 / 2.0f) + f15))) + f3);
                    }
                }
                float f25 = fSin + 0.5f;
                int i8 = (int) f25;
                float f26 = fCos + 0.5f;
                int i9 = (int) f26;
                int i10 = (int) (f25 + f5);
                int i11 = (int) (f26 + f6);
                int i12 = i10 - i8;
                int i13 = i11 - i9;
                if (i12 != view.getMeasuredWidth() || i13 != view.getMeasuredHeight() || z3) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
                }
                view.layout(i8, i9, i10, i11);
                this.f9376d = false;
            }
            if (this.C != -1) {
                if (this.D == null) {
                    this.D = ((View) view.getParent()).findViewById(this.C);
                }
                View view2 = this.D;
                if (view2 != null) {
                    float bottom = (this.D.getBottom() + view2.getTop()) / f4;
                    float right = (this.D.getRight() + this.D.getLeft()) / f4;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        float left = right - view.getLeft();
                        float top = bottom - view.getTop();
                        view.setPivotX(left);
                        view.setPivotY(top);
                    }
                }
            }
            HashMap map3 = this.y;
            if (map3 != null) {
                for (androidx.constraintlayout.motion.utils.l lVar : map3.values()) {
                    if (lVar instanceof androidx.constraintlayout.motion.utils.j) {
                        double[] dArr6 = this.q;
                        if (dArr6.length > 1) {
                            view.setRotation(((androidx.constraintlayout.motion.utils.j) lVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (oVar != 0) {
                double[] dArr7 = this.q;
                double d9 = dArr7[0];
                double d10 = dArr7[1];
                androidx.constraintlayout.motion.utils.o oVar3 = oVar;
                view.setRotation(oVar3.b(fA, j2, view, eVar) + ((float) Math.toDegrees(Math.atan2(d10, d9))));
                z = z2 | oVar3.f9231h;
            } else {
                z = z2;
            }
            int i14 = 1;
            while (true) {
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b[] bVarArr2 = this.f9382j;
                if (i14 >= bVarArr2.length) {
                    break;
                }
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b bVar2 = bVarArr2[i14];
                float[] fArr3 = this.t;
                bVar2.s(d2, fArr3);
                com.facebook.appevents.ml.g.N((androidx.constraintlayout.widget.a) yVar.n.get(this.r[i14 - 1]), view, fArr3);
                i14++;
            }
            n nVar = this.f9380h;
            if (nVar.b == 0) {
                if (fA <= f3) {
                    view.setVisibility(nVar.f9362c);
                } else {
                    n nVar2 = this.f9381i;
                    if (fA >= 1065353216) {
                        view.setVisibility(nVar2.f9362c);
                    } else if (nVar2.f9362c != nVar.f9362c) {
                        view.setVisibility(0);
                    }
                }
            }
            if (this.A != null) {
                int i15 = 0;
                while (true) {
                    m[] mVarArr = this.A;
                    if (i15 >= mVarArr.length) {
                        break;
                    }
                    mVarArr[i15].g(view, fA);
                    i15++;
                }
            }
        } else {
            boolean z4 = zD;
            float f27 = yVar.f9416e;
            y yVar2 = this.f9379g;
            float fA2 = a1.a(yVar2.f9416e, f27, fA, f27);
            float f28 = yVar.f9417f;
            float fA3 = a1.a(yVar2.f9417f, f28, fA, f28);
            float f29 = yVar.f9418g;
            float f30 = yVar2.f9418g;
            float fA4 = a1.a(f30, f29, fA, f29);
            float f31 = yVar.f9419h;
            float f32 = yVar2.f9419h;
            float f33 = fA2 + 0.5f;
            int i16 = (int) f33;
            float f34 = fA3 + 0.5f;
            int i17 = (int) f34;
            int i18 = (int) (f33 + fA4);
            int iA = (int) (f34 + a1.a(f32, f31, fA, f31));
            int i19 = i18 - i16;
            int i20 = iA - i17;
            if (f30 != f29 || f32 != f31 || this.f9376d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i19, 1073741824), View.MeasureSpec.makeMeasureSpec(i20, 1073741824));
                this.f9376d = false;
            }
            view.layout(i16, i17, i18, iA);
            z = z4;
        }
        HashMap map4 = this.z;
        if (map4 != null) {
            for (androidx.constraintlayout.motion.utils.g gVar : map4.values()) {
                if (gVar instanceof androidx.constraintlayout.motion.utils.e) {
                    double[] dArr8 = this.q;
                    view.setRotation(((androidx.constraintlayout.motion.utils.e) gVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    gVar.d(view, fA);
                }
            }
        }
        return z;
    }

    public final void e(y yVar) {
        yVar.d((int) this.b.getX(), (int) this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:203:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:206:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:286:0x0844 A[PHI: r1 r11 r12
  0x0844: PHI (r1v67 java.lang.String) = (r1v64 java.lang.String), (r1v65 java.lang.String), (r1v66 java.lang.String), (r1v69 java.lang.String) binds: [B:285:0x0842, B:281:0x0815, B:276:0x07e3, B:272:0x07d0] A[DONT_GENERATE, DONT_INLINE]
  0x0844: PHI (r11v38 java.lang.String) = (r11v35 java.lang.String), (r11v36 java.lang.String), (r11v37 java.lang.String), (r11v40 java.lang.String) binds: [B:285:0x0842, B:281:0x0815, B:276:0x07e3, B:272:0x07d0] A[DONT_GENERATE, DONT_INLINE]
  0x0844: PHI (r12v25 java.lang.String) = (r12v22 java.lang.String), (r12v23 java.lang.String), (r12v24 java.lang.String), (r12v27 java.lang.String) binds: [B:285:0x0842, B:281:0x0815, B:276:0x07e3, B:272:0x07d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:391:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:460:0x0d28  */
    /* JADX WARN: Code duplicated, block: B:608:0x063a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:442:0x0cab. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:203:0x05d8, please report this as an issue */
    public final void g(int i2, int i3, long j2) {
        String str;
        ArrayList arrayList;
        HashSet hashSet;
        Object obj;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        HashSet hashSet2;
        HashSet<String> hashSet3;
        y yVar;
        Object obj2;
        String str7;
        ArrayList arrayList2;
        y yVar2;
        Object obj3;
        String str8;
        int i4;
        String str9;
        int i5;
        androidx.constraintlayout.widget.a aVar;
        HashSet hashSet4;
        String str10;
        HashMap map;
        Iterator it;
        String str11;
        Object obj4;
        Object obj5;
        byte b;
        byte b2;
        androidx.constraintlayout.motion.utils.q mVar;
        androidx.constraintlayout.motion.utils.n nVar;
        androidx.constraintlayout.motion.utils.q qVar;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        HashSet hashSet5;
        String str12;
        String str13;
        String str14;
        String str15;
        HashSet hashSet6;
        String str16;
        ArrayList arrayList3;
        Object obj6;
        Iterator it2;
        String str17;
        HashSet hashSet7;
        Object obj7;
        y yVar3;
        Object obj8;
        y yVar4;
        byte b3;
        byte b4;
        byte b5;
        androidx.constraintlayout.motion.utils.h hVar;
        androidx.constraintlayout.motion.utils.l hVar2;
        androidx.constraintlayout.widget.a aVar3;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        int iBinarySearch;
        int i6;
        float fMin;
        float fA;
        new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        HashSet hashSet10 = new HashSet();
        HashMap map2 = new HashMap();
        int i7 = this.B;
        y yVar5 = this.f9378f;
        if (i7 != -1) {
            yVar5.f9421j = i7;
        }
        n nVar2 = this.f9380h;
        float f2 = nVar2.f9364e;
        n nVar3 = this.f9381i;
        if (n.b(f2, nVar3.f9364e)) {
            hashSet9.add("alpha");
        }
        String str23 = "elevation";
        if (n.b(nVar2.f9365f, nVar3.f9365f)) {
            hashSet9.add("elevation");
        }
        int i8 = nVar2.f9362c;
        int i9 = nVar3.f9362c;
        if (i8 != i9 && nVar2.b == 0 && (i8 == 0 || i9 == 0)) {
            hashSet9.add("alpha");
        }
        String str24 = "rotation";
        if (n.b(nVar2.f9366g, nVar3.f9366g)) {
            hashSet9.add("rotation");
        }
        String str25 = "transitionPathRotate";
        if (!Float.isNaN(nVar2.p) || !Float.isNaN(nVar3.p)) {
            hashSet9.add("transitionPathRotate");
        }
        if (!Float.isNaN(nVar2.q) || !Float.isNaN(nVar3.q)) {
            hashSet9.add("progress");
        }
        if (n.b(nVar2.f9367h, nVar3.f9367h)) {
            hashSet9.add("rotationX");
        }
        if (n.b(nVar2.f9361a, nVar3.f9361a)) {
            hashSet9.add("rotationY");
        }
        Object obj9 = "rotationX";
        if (n.b(nVar2.f9370k, nVar3.f9370k)) {
            hashSet9.add("transformPivotX");
        }
        if (n.b(nVar2.f9371l, nVar3.f9371l)) {
            hashSet9.add("transformPivotY");
        }
        String str26 = "scaleX";
        if (n.b(nVar2.f9368i, nVar3.f9368i)) {
            hashSet9.add("scaleX");
        }
        Object obj10 = "rotationY";
        String str27 = "scaleY";
        if (n.b(nVar2.f9369j, nVar3.f9369j)) {
            hashSet9.add("scaleY");
        }
        Object obj11 = "progress";
        if (n.b(nVar2.f9372m, nVar3.f9372m)) {
            hashSet9.add("translationX");
        }
        Object obj12 = "translationX";
        String str28 = "translationY";
        if (n.b(nVar2.n, nVar3.n)) {
            hashSet9.add("translationY");
        }
        if (n.b(nVar2.o, nVar3.o)) {
            hashSet9.add("translationZ");
        }
        y yVar6 = this.f9379g;
        ArrayList arrayList4 = this.u;
        ArrayList<b> arrayList5 = this.w;
        if (arrayList5 != null) {
            ArrayList arrayList6 = null;
            for (b bVar : arrayList5) {
                String str29 = str28;
                if (bVar instanceof i) {
                    i iVar = (i) bVar;
                    y yVar7 = new y();
                    str22 = str26;
                    yVar7.b = 0;
                    yVar7.f9420i = Float.NaN;
                    yVar7.f9421j = -1;
                    yVar7.f9422k = -1;
                    yVar7.f9423l = Float.NaN;
                    yVar7.f9424m = null;
                    yVar7.n = new LinkedHashMap();
                    yVar7.o = 0;
                    str18 = str27;
                    yVar7.p = new double[18];
                    yVar7.q = new double[18];
                    if (yVar5.f9422k != -1) {
                        float f3 = iVar.f9258a / 100.0f;
                        yVar7.f9414c = f3;
                        yVar7.b = iVar.f9335h;
                        yVar7.o = iVar.f9340m;
                        float f4 = Float.isNaN(iVar.f9336i) ? f3 : iVar.f9336i;
                        str20 = str24;
                        float f5 = Float.isNaN(iVar.f9337j) ? f3 : iVar.f9337j;
                        str19 = str23;
                        float f6 = yVar6.f9418g;
                        float f7 = yVar5.f9418g;
                        float f8 = f6 - f7;
                        float f9 = yVar6.f9419h;
                        float f10 = yVar5.f9419h;
                        yVar7.f9415d = yVar7.f9414c;
                        yVar7.f9418g = (int) ((f8 * f4) + f7);
                        yVar7.f9419h = (int) (((f9 - f10) * f5) + f10);
                        int i10 = iVar.f9340m;
                        str21 = str25;
                        float f11 = iVar.f9338k;
                        if (i10 != 2) {
                            float f12 = Float.isNaN(f11) ? f3 : iVar.f9338k;
                            float f13 = yVar6.f9416e;
                            float f14 = yVar5.f9416e;
                            yVar7.f9416e = a1.a(f13, f14, f12, f14);
                            if (!Float.isNaN(iVar.f9339l)) {
                                f3 = iVar.f9339l;
                            }
                            float f15 = yVar6.f9417f;
                            float f16 = yVar5.f9417f;
                            yVar7.f9417f = a1.a(f15, f16, f3, f16);
                        } else {
                            if (Float.isNaN(f11)) {
                                float f17 = yVar6.f9416e;
                                float f18 = yVar5.f9416e;
                                fMin = a1.a(f17, f18, f3, f18);
                            } else {
                                fMin = iVar.f9338k * Math.min(f5, f4);
                            }
                            yVar7.f9416e = fMin;
                            if (Float.isNaN(iVar.f9339l)) {
                                float f19 = yVar6.f9417f;
                                float f20 = yVar5.f9417f;
                                fA = a1.a(f19, f20, f3, f20);
                            } else {
                                fA = iVar.f9339l;
                            }
                            yVar7.f9417f = fA;
                        }
                        yVar7.f9422k = yVar5.f9422k;
                        yVar7.f9413a = androidx.constraintlayout.core.motion.utils.e.d(iVar.f9333f);
                        yVar7.f9421j = iVar.f9334g;
                    } else {
                        str19 = str23;
                        str20 = str24;
                        str21 = str25;
                        int i11 = iVar.f9340m;
                        int i12 = iVar.f9258a;
                        if (i11 == 1) {
                            float f21 = i12 / 100.0f;
                            yVar7.f9414c = f21;
                            yVar7.b = iVar.f9335h;
                            float f22 = Float.isNaN(iVar.f9336i) ? f21 : iVar.f9336i;
                            float f23 = Float.isNaN(iVar.f9337j) ? f21 : iVar.f9337j;
                            float f24 = yVar6.f9418g - yVar5.f9418g;
                            float f25 = f21;
                            float f26 = yVar6.f9419h - yVar5.f9419h;
                            yVar7.f9415d = yVar7.f9414c;
                            if (!Float.isNaN(iVar.f9338k)) {
                                f25 = iVar.f9338k;
                            }
                            float f27 = yVar5.f9416e;
                            float f28 = yVar5.f9418g;
                            float f29 = (f28 / 2.0f) + f27;
                            float f30 = yVar5.f9417f;
                            float f31 = yVar5.f9419h;
                            float f32 = ((yVar6.f9418g / 2.0f) + yVar6.f9416e) - f29;
                            float f33 = ((yVar6.f9419h / 2.0f) + yVar6.f9417f) - ((f31 / 2.0f) + f30);
                            float f34 = f32 * f25;
                            float f35 = f24 * f22;
                            float f36 = f35 / 2.0f;
                            yVar7.f9416e = (int) ((f27 + f34) - f36);
                            float f37 = f25 * f33;
                            float f38 = f26 * f23;
                            float f39 = f38 / 2.0f;
                            yVar7.f9417f = (int) ((f30 + f37) - f39);
                            yVar7.f9418g = (int) (f28 + f35);
                            yVar7.f9419h = (int) (f31 + f38);
                            float f40 = Float.isNaN(iVar.f9339l) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : iVar.f9339l;
                            yVar7.o = 1;
                            float f41 = (int) ((yVar5.f9416e + f34) - f36);
                            float f42 = (int) ((yVar5.f9417f + f37) - f39);
                            yVar7.f9416e = f41 + ((-f33) * f40);
                            yVar7.f9417f = f42 + (f32 * f40);
                            yVar7.f9422k = yVar7.f9422k;
                            yVar7.f9413a = androidx.constraintlayout.core.motion.utils.e.d(iVar.f9333f);
                            yVar7.f9421j = iVar.f9334g;
                        } else if (i11 == 2) {
                            float f43 = i12 / 100.0f;
                            yVar7.f9414c = f43;
                            yVar7.b = iVar.f9335h;
                            float f44 = Float.isNaN(iVar.f9336i) ? f43 : iVar.f9336i;
                            float f45 = Float.isNaN(iVar.f9337j) ? f43 : iVar.f9337j;
                            float f46 = yVar6.f9418g;
                            float f47 = yVar5.f9418g;
                            float f48 = f46 - f47;
                            float f49 = yVar6.f9419h;
                            float f50 = yVar5.f9419h;
                            float f51 = f49 - f50;
                            yVar7.f9415d = yVar7.f9414c;
                            float f52 = yVar5.f9416e;
                            float f53 = (f47 / 2.0f) + f52;
                            float f54 = yVar5.f9417f;
                            float f55 = (f46 / 2.0f) + yVar6.f9416e;
                            float f56 = ((f49 / 2.0f) + yVar6.f9417f) - ((f50 / 2.0f) + f54);
                            float f57 = f48 * f44;
                            yVar7.f9416e = (int) ((((f55 - f53) * f43) + f52) - (f57 / 2.0f));
                            float f58 = f51 * f45;
                            yVar7.f9417f = (int) (((f56 * f43) + f54) - (f58 / 2.0f));
                            yVar7.f9418g = (int) (f47 + f57);
                            yVar7.f9419h = (int) (f50 + f58);
                            yVar7.o = 2;
                            if (!Float.isNaN(iVar.f9338k)) {
                                yVar7.f9416e = (int) (iVar.f9338k * (i2 - ((int) yVar7.f9418g)));
                            }
                            if (!Float.isNaN(iVar.f9339l)) {
                                yVar7.f9417f = (int) (iVar.f9339l * (i3 - ((int) yVar7.f9419h)));
                            }
                            yVar7.f9422k = yVar7.f9422k;
                            yVar7.f9413a = androidx.constraintlayout.core.motion.utils.e.d(iVar.f9333f);
                            yVar7.f9421j = iVar.f9334g;
                        } else if (i11 != 3) {
                            float f59 = i12 / 100.0f;
                            yVar7.f9414c = f59;
                            yVar7.b = iVar.f9335h;
                            float f60 = Float.isNaN(iVar.f9336i) ? f59 : iVar.f9336i;
                            float f61 = Float.isNaN(iVar.f9337j) ? f59 : iVar.f9337j;
                            float f62 = yVar6.f9418g;
                            float f63 = yVar5.f9418g;
                            float f64 = f62 - f63;
                            float f65 = yVar6.f9419h;
                            float f66 = yVar5.f9419h;
                            float f67 = f65 - f66;
                            yVar7.f9415d = yVar7.f9414c;
                            float f68 = yVar5.f9416e;
                            float f69 = (f63 / 2.0f) + f68;
                            float f70 = yVar5.f9417f;
                            float f71 = ((f62 / 2.0f) + yVar6.f9416e) - f69;
                            float f72 = ((f65 / 2.0f) + yVar6.f9417f) - ((f66 / 2.0f) + f70);
                            float f73 = f64 * f60;
                            float f74 = f73 / 2.0f;
                            yVar7.f9416e = (int) (((f71 * f59) + f68) - f74);
                            float f75 = f67 * f61;
                            float f76 = f75 / 2.0f;
                            yVar7.f9417f = (int) (((f72 * f59) + f70) - f76);
                            yVar7.f9418g = (int) (f63 + f73);
                            yVar7.f9419h = (int) (f66 + f75);
                            float f77 = Float.isNaN(iVar.f9338k) ? f59 : iVar.f9338k;
                            float f78 = Float.isNaN(Float.NaN) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : Float.NaN;
                            float f79 = f77;
                            float f80 = Float.isNaN(iVar.f9339l) ? f59 : iVar.f9339l;
                            float f81 = Float.isNaN(Float.NaN) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : Float.NaN;
                            float f82 = f80;
                            yVar7.o = 0;
                            yVar7.f9416e = (int) (((f81 * f72) + ((f79 * f71) + yVar5.f9416e)) - f74);
                            yVar7.f9417f = (int) (((f72 * f82) + ((f71 * f78) + yVar5.f9417f)) - f76);
                            yVar7.f9413a = androidx.constraintlayout.core.motion.utils.e.d(iVar.f9333f);
                            yVar7.f9421j = iVar.f9334g;
                        } else {
                            float f83 = i12 / 100.0f;
                            yVar7.f9414c = f83;
                            yVar7.b = iVar.f9335h;
                            float f84 = Float.isNaN(iVar.f9336i) ? f83 : iVar.f9336i;
                            float f85 = Float.isNaN(iVar.f9337j) ? f83 : iVar.f9337j;
                            float f86 = yVar6.f9418g;
                            float f87 = yVar5.f9418g;
                            float f88 = f86 - f87;
                            float f89 = yVar6.f9419h;
                            float f90 = yVar5.f9419h;
                            float f91 = f89 - f90;
                            yVar7.f9415d = yVar7.f9414c;
                            float f92 = yVar5.f9416e;
                            float f93 = (f87 / 2.0f) + f92;
                            float f94 = yVar5.f9417f;
                            float f95 = (f90 / 2.0f) + f94;
                            float f96 = (f86 / 2.0f) + yVar6.f9416e;
                            float f97 = (f89 / 2.0f) + yVar6.f9417f;
                            if (f93 > f96) {
                                f93 = f96;
                                f96 = f93;
                            }
                            if (f95 <= f97) {
                                f95 = f97;
                                f97 = f95;
                            }
                            float f98 = f96 - f93;
                            float f99 = f95 - f97;
                            float f100 = f88 * f84;
                            float f101 = f100 / 2.0f;
                            yVar7.f9416e = (int) (((f98 * f83) + f92) - f101);
                            float f102 = f91 * f85;
                            float f103 = f102 / 2.0f;
                            yVar7.f9417f = (int) (((f99 * f83) + f94) - f103);
                            yVar7.f9418g = (int) (f87 + f100);
                            yVar7.f9419h = (int) (f90 + f102);
                            float f104 = Float.isNaN(iVar.f9338k) ? f83 : iVar.f9338k;
                            float f105 = Float.isNaN(Float.NaN) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : Float.NaN;
                            float f106 = f104;
                            float f107 = Float.isNaN(iVar.f9339l) ? f83 : iVar.f9339l;
                            float f108 = Float.isNaN(Float.NaN) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : Float.NaN;
                            float f109 = f107;
                            yVar7.o = 0;
                            yVar7.f9416e = (int) (((f108 * f99) + ((f106 * f98) + yVar5.f9416e)) - f101);
                            yVar7.f9417f = (int) (((f99 * f109) + ((f98 * f105) + yVar5.f9417f)) - f103);
                            yVar7.f9413a = androidx.constraintlayout.core.motion.utils.e.d(iVar.f9333f);
                            yVar7.f9421j = iVar.f9334g;
                        }
                        iBinarySearch = Collections.binarySearch(arrayList4, yVar7);
                        if (iBinarySearch == 0) {
                            Log.e("MotionController", " KeyPath position \"" + yVar7.f9415d + "\" outside of range");
                        }
                        arrayList4.add((-iBinarySearch) - 1, yVar7);
                        i6 = iVar.f9332e;
                        if (i6 != -1) {
                            this.f9377e = i6;
                        }
                    }
                    iBinarySearch = Collections.binarySearch(arrayList4, yVar7);
                    if (iBinarySearch == 0) {
                        Log.e("MotionController", " KeyPath position \"" + yVar7.f9415d + "\" outside of range");
                    }
                    arrayList4.add((-iBinarySearch) - 1, yVar7);
                    i6 = iVar.f9332e;
                    if (i6 != -1) {
                        this.f9377e = i6;
                    }
                } else {
                    str18 = str27;
                    str19 = str23;
                    str20 = str24;
                    str21 = str25;
                    str22 = str26;
                    if (bVar instanceof f) {
                        bVar.d(hashSet10);
                    } else if (bVar instanceof k) {
                        bVar.d(hashSet8);
                    } else if (bVar instanceof m) {
                        ArrayList arrayList7 = arrayList6 == null ? new ArrayList() : arrayList6;
                        arrayList7.add((m) bVar);
                        arrayList6 = arrayList7;
                    } else {
                        bVar.f(map2);
                        bVar.d(hashSet9);
                    }
                }
                str28 = str29;
                str26 = str22;
                str27 = str18;
                str24 = str20;
                str23 = str19;
                str25 = str21;
            }
            str = str27;
            arrayList = arrayList6;
        } else {
            str = "scaleY";
            arrayList = null;
        }
        String str30 = str23;
        String str31 = str24;
        String str32 = str25;
        String str33 = str28;
        String str34 = str26;
        if (arrayList != null) {
            this.A = (m[]) arrayList.toArray(new m[0]);
        }
        String str35 = "CUSTOM,";
        if (hashSet9.isEmpty()) {
            hashSet = hashSet8;
            obj = obj10;
            str2 = str33;
            str3 = str;
            str4 = str31;
            str5 = str30;
            str6 = str32;
            hashSet2 = hashSet9;
            hashSet3 = hashSet10;
            yVar = yVar6;
            obj2 = obj12;
            str7 = str34;
            arrayList2 = arrayList4;
            yVar2 = yVar5;
            obj3 = obj11;
        } else {
            this.y = new HashMap();
            Iterator it3 = hashSet9.iterator();
            while (it3.hasNext()) {
                String str36 = (String) it3.next();
                if (!str36.startsWith("CUSTOM,")) {
                    hashSet5 = hashSet8;
                    switch (str36.hashCode()) {
                        case -1249320806:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj12;
                            yVar3 = yVar5;
                            obj8 = obj10;
                            yVar4 = yVar6;
                            obj9 = obj9;
                            b3 = str36.equals(obj9) ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj12;
                            yVar3 = yVar5;
                            obj8 = obj10;
                            if (str36.equals(obj8)) {
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 1;
                            } else {
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -1225497657:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj12;
                            if (str36.equals(obj7)) {
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 2;
                            } else {
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -1225497656:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            if (str36.equals(str17)) {
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 3;
                            } else {
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -1225497655:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            if (str36.equals("translationZ")) {
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 4;
                            } else {
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -1001078227:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            if (str36.equals(obj6)) {
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 5;
                            } else {
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -908189618:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            if (str36.equals(str16)) {
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 6;
                            } else {
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -908189617:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            if (str36.equals(str12)) {
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 7;
                            } else {
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -797520672:
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            if (str36.equals("waveVariesBy")) {
                                str12 = str;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 8;
                            } else {
                                str12 = str;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -760884510:
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            if (str36.equals("transformPivotX")) {
                                str12 = str;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 9;
                            } else {
                                str12 = str;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case -760884509:
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            if (str36.equals("transformPivotY")) {
                                b4 = 10;
                                String str37 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = b4;
                                str12 = str;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str37;
                            }
                            str12 = str;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj12;
                            yVar3 = yVar5;
                            obj8 = obj10;
                            yVar4 = yVar6;
                            obj9 = obj9;
                            break;
                        case -40300674:
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            if (str36.equals(str13)) {
                                b4 = 11;
                                String str38 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = b4;
                                str12 = str;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str38;
                            }
                            str12 = str;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj12;
                            yVar3 = yVar5;
                            obj8 = obj10;
                            yVar4 = yVar6;
                            obj9 = obj9;
                            break;
                        case -4379043:
                            str14 = str30;
                            str15 = str32;
                            if (str36.equals(str14)) {
                                str12 = str;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 12;
                                str13 = str31;
                            } else {
                                str12 = str;
                                str13 = str31;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case 37232917:
                            str15 = str32;
                            if (str36.equals(str15)) {
                                str12 = str;
                                str13 = str31;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = 13;
                                str14 = str30;
                            } else {
                                str12 = str;
                                str13 = str31;
                                str14 = str30;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                            }
                            break;
                        case 92909918:
                            if (str36.equals("alpha")) {
                                b5 = 14;
                                str12 = str;
                                str13 = str31;
                                str14 = str30;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = b5;
                                str15 = str32;
                            }
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj12;
                            yVar3 = yVar5;
                            obj8 = obj10;
                            yVar4 = yVar6;
                            obj9 = obj9;
                            break;
                        case 156108012:
                            if (str36.equals("waveOffset")) {
                                b5 = 15;
                                str12 = str;
                                str13 = str31;
                                str14 = str30;
                                hashSet6 = hashSet10;
                                str16 = str34;
                                arrayList3 = arrayList4;
                                obj6 = obj11;
                                it2 = it3;
                                str17 = str33;
                                hashSet7 = hashSet9;
                                obj7 = obj12;
                                yVar3 = yVar5;
                                obj8 = obj10;
                                yVar4 = yVar6;
                                obj9 = obj9;
                                b3 = b5;
                                str15 = str32;
                            }
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj12;
                            yVar3 = yVar5;
                            obj8 = obj10;
                            yVar4 = yVar6;
                            obj9 = obj9;
                            break;
                        default:
                            str12 = str;
                            str13 = str31;
                            str14 = str30;
                            str15 = str32;
                            hashSet6 = hashSet10;
                            str16 = str34;
                            arrayList3 = arrayList4;
                            obj6 = obj11;
                            it2 = it3;
                            str17 = str33;
                            hashSet7 = hashSet9;
                            obj7 = obj12;
                            yVar3 = yVar5;
                            obj8 = obj10;
                            yVar4 = yVar6;
                            obj9 = obj9;
                            break;
                    }
                    switch (b3) {
                        case 0:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(5);
                            break;
                        case 1:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(6);
                            break;
                        case 2:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(9);
                            break;
                        case 3:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(10);
                            break;
                        case 4:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(11);
                            break;
                        case 5:
                            obj8 = obj8;
                            obj9 = obj9;
                            androidx.constraintlayout.motion.utils.k kVar = new androidx.constraintlayout.motion.utils.k();
                            kVar.f9215f = false;
                            hVar2 = kVar;
                            break;
                        case 6:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(7);
                            break;
                        case 7:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(8);
                            break;
                        case 8:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(0);
                            break;
                        case 9:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(2);
                            break;
                        case 10:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(3);
                            break;
                        case 11:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(4);
                            break;
                        case 12:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.h(1);
                            break;
                        case 13:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = new androidx.constraintlayout.motion.utils.j();
                            break;
                        case 14:
                            hVar = new androidx.constraintlayout.motion.utils.h(0);
                            hVar2 = hVar;
                            break;
                        case 15:
                            hVar = new androidx.constraintlayout.motion.utils.h(0);
                            hVar2 = hVar;
                            break;
                        default:
                            obj8 = obj8;
                            obj9 = obj9;
                            hVar2 = null;
                            break;
                    }
                } else {
                    SparseArray sparseArray = new SparseArray();
                    String str39 = str36.split(",")[1];
                    for (b bVar2 : arrayList5) {
                        HashSet hashSet11 = hashSet8;
                        HashMap map3 = bVar2.f9260d;
                        if (map3 != null && (aVar3 = (androidx.constraintlayout.widget.a) map3.get(str39)) != null) {
                            sparseArray.append(bVar2.f9258a, aVar3);
                        }
                        hashSet8 = hashSet11;
                    }
                    hashSet5 = hashSet8;
                    androidx.constraintlayout.motion.utils.i iVar2 = new androidx.constraintlayout.motion.utils.i();
                    String str40 = str36.split(",")[1];
                    iVar2.f9213f = sparseArray;
                    obj8 = obj10;
                    str12 = str;
                    str13 = str31;
                    str14 = str30;
                    hashSet6 = hashSet10;
                    yVar4 = yVar6;
                    str16 = str34;
                    arrayList3 = arrayList4;
                    obj6 = obj11;
                    it2 = it3;
                    str17 = str33;
                    hashSet7 = hashSet9;
                    obj7 = obj12;
                    yVar3 = yVar5;
                    hVar2 = iVar2;
                    str15 = str32;
                }
                if (hVar2 != null) {
                    hVar2.f9219e = str36;
                    this.y.put(str36, hVar2);
                }
                str32 = str15;
                str30 = str14;
                str31 = str13;
                yVar6 = yVar4;
                yVar5 = yVar3;
                obj10 = obj8;
                hashSet8 = hashSet5;
                obj12 = obj7;
                hashSet9 = hashSet7;
                str33 = str17;
                it3 = it2;
                obj11 = obj6;
                arrayList4 = arrayList3;
                str34 = str16;
                hashSet10 = hashSet6;
                str = str12;
            }
            hashSet = hashSet8;
            obj = obj10;
            str2 = str33;
            str3 = str;
            str4 = str31;
            str5 = str30;
            str6 = str32;
            hashSet2 = hashSet9;
            hashSet3 = hashSet10;
            yVar = yVar6;
            obj2 = obj12;
            str7 = str34;
            arrayList2 = arrayList4;
            yVar2 = yVar5;
            obj3 = obj11;
            if (arrayList5 != null) {
                for (b bVar3 : arrayList5) {
                    if (bVar3 instanceof d) {
                        bVar3.a(this.y);
                    }
                }
            }
            nVar2.a(0, this.y);
            nVar3.a(100, this.y);
            Iterator it4 = this.y.keySet().iterator();
            while (it4.hasNext()) {
                String str41 = (String) it4.next();
                int iIntValue = (!map2.containsKey(str41) || (num = (Integer) map2.get(str41)) == null) ? 0 : num.intValue();
                Iterator it5 = it4;
                androidx.constraintlayout.motion.utils.l lVar = (androidx.constraintlayout.motion.utils.l) this.y.get(str41);
                if (lVar != null) {
                    lVar.d(iIntValue);
                }
                it4 = it5;
            }
        }
        if (hashSet.isEmpty()) {
            str8 = "CUSTOM,";
        } else {
            if (this.x == null) {
                this.x = new HashMap();
            }
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                String str42 = (String) it6.next();
                if (!this.x.containsKey(str42)) {
                    if (str42.startsWith(str35)) {
                        SparseArray sparseArray2 = new SparseArray();
                        it = it6;
                        String str43 = str42.split(",")[1];
                        for (b bVar4 : arrayList5) {
                            String str44 = str35;
                            HashMap map4 = map2;
                            HashMap map5 = bVar4.f9260d;
                            if (map5 != null && (aVar2 = (androidx.constraintlayout.widget.a) map5.get(str43)) != null) {
                                sparseArray2.append(bVar4.f9258a, aVar2);
                            }
                            map2 = map4;
                            str35 = str44;
                        }
                        map = map2;
                        str11 = str35;
                        androidx.constraintlayout.motion.utils.n nVar4 = new androidx.constraintlayout.motion.utils.n();
                        nVar4.f9223m = new SparseArray();
                        nVar4.f9221k = str42.split(",")[1];
                        nVar4.f9222l = sparseArray2;
                        nVar = nVar4;
                        obj4 = obj9;
                        obj5 = obj;
                    } else {
                        map = map2;
                        it = it6;
                        str11 = str35;
                        switch (str42.hashCode()) {
                            case -1249320806:
                                obj4 = obj9;
                                obj5 = obj;
                                b = str42.equals(obj4) ? (byte) 0 : (byte) -1;
                                break;
                            case -1249320805:
                                obj5 = obj;
                                if (str42.equals(obj5)) {
                                    obj4 = obj9;
                                    b = 1;
                                } else {
                                    obj4 = obj9;
                                }
                                break;
                            case -1225497657:
                                if (str42.equals(obj2)) {
                                    obj4 = obj9;
                                    obj5 = obj;
                                    b = 2;
                                } else {
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                break;
                            case -1225497656:
                                if (str42.equals(str2)) {
                                    obj4 = obj9;
                                    obj5 = obj;
                                    b = 3;
                                } else {
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                break;
                            case -1225497655:
                                if (str42.equals("translationZ")) {
                                    obj4 = obj9;
                                    obj5 = obj;
                                    b = 4;
                                } else {
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                break;
                            case -1001078227:
                                if (str42.equals(obj3)) {
                                    obj4 = obj9;
                                    obj5 = obj;
                                    b = 5;
                                } else {
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                break;
                            case -908189618:
                                if (str42.equals(str7)) {
                                    obj4 = obj9;
                                    obj5 = obj;
                                    b = 6;
                                } else {
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                break;
                            case -908189617:
                                if (str42.equals(str3)) {
                                    obj4 = obj9;
                                    obj5 = obj;
                                    b = 7;
                                } else {
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                break;
                            case -40300674:
                                if (str42.equals(str4)) {
                                    obj4 = obj9;
                                    obj5 = obj;
                                    b = 8;
                                } else {
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                break;
                            case -4379043:
                                if (str42.equals(str5)) {
                                    obj4 = obj9;
                                    obj5 = obj;
                                    b = 9;
                                } else {
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                break;
                            case 37232917:
                                if (str42.equals(str6)) {
                                    b2 = 10;
                                    b = b2;
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                obj4 = obj9;
                                obj5 = obj;
                                break;
                            case 92909918:
                                if (str42.equals("alpha")) {
                                    b2 = 11;
                                    b = b2;
                                    obj4 = obj9;
                                    obj5 = obj;
                                }
                                obj4 = obj9;
                                obj5 = obj;
                                break;
                            default:
                                obj4 = obj9;
                                obj5 = obj;
                                break;
                        }
                        switch (b) {
                            case 0:
                                mVar = new androidx.constraintlayout.motion.utils.m(3);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 1:
                                mVar = new androidx.constraintlayout.motion.utils.m(4);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 2:
                                mVar = new androidx.constraintlayout.motion.utils.m(7);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 3:
                                mVar = new androidx.constraintlayout.motion.utils.m(8);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 4:
                                mVar = new androidx.constraintlayout.motion.utils.m(9);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 5:
                                androidx.constraintlayout.motion.utils.p pVar = new androidx.constraintlayout.motion.utils.p();
                                pVar.f9224k = false;
                                mVar = pVar;
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 6:
                                mVar = new androidx.constraintlayout.motion.utils.m(5);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 7:
                                mVar = new androidx.constraintlayout.motion.utils.m(6);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 8:
                                mVar = new androidx.constraintlayout.motion.utils.m(2);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 9:
                                mVar = new androidx.constraintlayout.motion.utils.m(1);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 10:
                                mVar = new androidx.constraintlayout.motion.utils.o();
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            case 11:
                                mVar = new androidx.constraintlayout.motion.utils.m(0);
                                str6 = str6;
                                obj2 = obj2;
                                mVar.f9232i = j2;
                                qVar = mVar;
                                break;
                            default:
                                nVar = null;
                                break;
                        }
                        if (qVar != null) {
                            qVar.f9229f = str42;
                            this.x.put(str42, qVar);
                        }
                        obj9 = obj4;
                        obj = obj5;
                        obj2 = obj2;
                        it6 = it;
                        map2 = map;
                        str35 = str11;
                        str6 = str6;
                    }
                    qVar = nVar;
                    if (qVar != null) {
                        qVar.f9229f = str42;
                        this.x.put(str42, qVar);
                    }
                    obj9 = obj4;
                    obj = obj5;
                    obj2 = obj2;
                    it6 = it;
                    map2 = map;
                    str35 = str11;
                    str6 = str6;
                }
            }
            HashMap map6 = map2;
            str8 = str35;
            if (arrayList5 != null) {
                for (b bVar5 : arrayList5) {
                    if (bVar5 instanceof k) {
                        ((k) bVar5).g(this.x);
                    }
                }
            }
            for (String str45 : this.x.keySet()) {
                HashMap map7 = map6;
                ((androidx.constraintlayout.motion.utils.q) this.x.get(str45)).e(map7.containsKey(str45) ? ((Integer) map7.get(str45)).intValue() : 0);
                map6 = map7;
            }
        }
        int size = arrayList2.size();
        int i13 = size + 2;
        y[] yVarArr = new y[i13];
        yVarArr[0] = yVar2;
        yVarArr[size + 1] = yVar;
        if (arrayList2.size() > 0 && this.f9377e == -1) {
            this.f9377e = 0;
        }
        Iterator it7 = arrayList2.iterator();
        int i14 = 1;
        while (it7.hasNext()) {
            yVarArr[i14] = (y) it7.next();
            i14++;
        }
        HashSet hashSet12 = new HashSet();
        for (String str46 : yVar.n.keySet()) {
            y yVar8 = yVar2;
            if (yVar8.n.containsKey(str46)) {
                str10 = str8;
                hashSet4 = hashSet2;
                if (!hashSet4.contains(str10 + str46)) {
                    hashSet12.add(str46);
                }
            } else {
                hashSet4 = hashSet2;
                str10 = str8;
            }
            yVar2 = yVar8;
            str8 = str10;
            hashSet2 = hashSet4;
        }
        String[] strArr = (String[]) hashSet12.toArray(new String[0]);
        this.r = strArr;
        this.s = new int[strArr.length];
        int i15 = 0;
        while (true) {
            String[] strArr2 = this.r;
            if (i15 < strArr2.length) {
                String str47 = strArr2[i15];
                this.s[i15] = 0;
                for (int i16 = 0; i16 < i13; i16++) {
                    if (yVarArr[i16].n.containsKey(str47) && (aVar = (androidx.constraintlayout.widget.a) yVarArr[i16].n.get(str47)) != null) {
                        int[] iArr = this.s;
                        iArr[i15] = aVar.c() + iArr[i15];
                        break;
                    }
                }
                i15++;
            } else {
                boolean z = yVarArr[0].f9421j != -1;
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                for (int i17 = 1; i17 < i13; i17++) {
                    y yVar9 = yVarArr[i17];
                    y yVar10 = yVarArr[i17 - 1];
                    boolean zB = y.b(yVar9.f9416e, yVar10.f9416e);
                    boolean zB2 = y.b(yVar9.f9417f, yVar10.f9417f);
                    zArr[0] = zArr[0] | y.b(yVar9.f9415d, yVar10.f9415d);
                    boolean z2 = zB | zB2 | z;
                    zArr[1] = zArr[1] | z2;
                    zArr[2] = z2 | zArr[2];
                    zArr[3] = zArr[3] | y.b(yVar9.f9418g, yVar10.f9418g);
                    zArr[4] = y.b(yVar9.f9419h, yVar10.f9419h) | zArr[4];
                }
                int i18 = 0;
                for (int i19 = 1; i19 < length; i19++) {
                    if (zArr[i19]) {
                        i18++;
                    }
                }
                this.o = new int[i18];
                int iMax = Math.max(2, i18);
                this.p = new double[iMax];
                this.q = new double[iMax];
                int i20 = 0;
                for (int i21 = 1; i21 < length; i21++) {
                    if (zArr[i21]) {
                        this.o[i20] = i21;
                        i20++;
                    }
                }
                int[] iArr2 = {i13, this.o.length};
                Class cls = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
                double[] dArr2 = new double[i13];
                int i22 = 0;
                while (i22 < i13) {
                    y yVar11 = yVarArr[i22];
                    double[] dArr3 = dArr[i22];
                    int[] iArr3 = this.o;
                    y[] yVarArr2 = yVarArr;
                    int i23 = 6;
                    float[] fArr = {yVar11.f9415d, yVar11.f9416e, yVar11.f9417f, yVar11.f9418g, yVar11.f9419h, yVar11.f9420i};
                    int i24 = 0;
                    int i25 = 0;
                    while (i24 < iArr3.length) {
                        int i26 = iArr3[i24];
                        if (i26 < i23) {
                            dArr3[i25] = fArr[i26];
                            i25++;
                        }
                        i24++;
                        i23 = 6;
                    }
                    dArr2[i22] = yVarArr2[i22].f9414c;
                    i22++;
                    yVarArr = yVarArr2;
                }
                y[] yVarArr3 = yVarArr;
                int i27 = 0;
                while (true) {
                    int[] iArr4 = this.o;
                    if (i27 < iArr4.length) {
                        if (iArr4[i27] < 6) {
                            String strV = androidx.camera.camera2.internal.l.v(new StringBuilder(), y.r[this.o[i27]], " [");
                            for (int i28 = 0; i28 < i13; i28++) {
                                StringBuilder sbY = androidx.camera.camera2.internal.l.y(strV);
                                sbY.append(dArr[i28][i27]);
                                strV = sbY.toString();
                            }
                        }
                        i27++;
                    } else {
                        this.f9382j = new in.swiggy.android.widget.list.unserviceable.restaurant.di.b[this.r.length + 1];
                        int i29 = 0;
                        while (true) {
                            String[] strArr3 = this.r;
                            if (i29 >= strArr3.length) {
                                this.f9382j[0] = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.o(this.f9377e, dArr2, dArr);
                                if (yVarArr3[0].f9421j != -1) {
                                    int[] iArr5 = new int[i13];
                                    double[] dArr4 = new double[i13];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i13, 2);
                                    for (int i30 = 0; i30 < i13; i30++) {
                                        y yVar12 = yVarArr3[i30];
                                        iArr5[i30] = yVar12.f9421j;
                                        dArr4[i30] = yVar12.f9414c;
                                        double[] dArr6 = dArr5[i30];
                                        dArr6[0] = yVar12.f9416e;
                                        dArr6[1] = yVar12.f9417f;
                                    }
                                    this.f9383k = new androidx.constraintlayout.core.motion.utils.b(iArr5, dArr4, dArr5);
                                }
                                this.z = new HashMap();
                                if (arrayList5 != null) {
                                    float fC = Float.NaN;
                                    for (String str48 : hashSet3) {
                                        androidx.constraintlayout.motion.utils.g gVarB = androidx.constraintlayout.motion.utils.g.b(str48);
                                        if (gVarB != null) {
                                            if (gVarB.f9210e == 1 && Float.isNaN(fC)) {
                                                fC = c();
                                            }
                                            gVarB.b = str48;
                                            this.z.put(str48, gVarB);
                                        }
                                    }
                                    for (b bVar6 : arrayList5) {
                                        if (bVar6 instanceof f) {
                                            ((f) bVar6).g(this.z);
                                        }
                                    }
                                    Iterator it8 = this.z.values().iterator();
                                    while (it8.hasNext()) {
                                        ((androidx.constraintlayout.motion.utils.g) it8.next()).e();
                                    }
                                    return;
                                }
                                return;
                            }
                            String str49 = strArr3[i29];
                            int i31 = 0;
                            int i32 = 0;
                            double[] dArr7 = null;
                            double[][] dArr8 = null;
                            while (i31 < i13) {
                                if (yVarArr3[i31].n.containsKey(str49)) {
                                    if (dArr8 == null) {
                                        dArr7 = new double[i13];
                                        androidx.constraintlayout.widget.a aVar4 = (androidx.constraintlayout.widget.a) yVarArr3[i31].n.get(str49);
                                        dArr8 = (double[][]) Array.newInstance((Class<?>) cls, i13, aVar4 == null ? 0 : aVar4.c());
                                    }
                                    y yVar13 = yVarArr3[i31];
                                    dArr7[i32] = yVar13.f9414c;
                                    double[] dArr9 = dArr8[i32];
                                    androidx.constraintlayout.widget.a aVar5 = (androidx.constraintlayout.widget.a) yVar13.n.get(str49);
                                    if (aVar5 != null) {
                                        if (aVar5.c() == 1) {
                                            dArr9[0] = aVar5.a();
                                        } else {
                                            int iC = aVar5.c();
                                            float[] fArr2 = new float[iC];
                                            aVar5.b(fArr2);
                                            int i33 = 0;
                                            int i34 = 0;
                                            while (i33 < iC) {
                                                dArr9[i34] = fArr2[i33];
                                                i33++;
                                                str49 = str49;
                                                i34++;
                                                i29 = i29;
                                                i31 = i31;
                                            }
                                        }
                                    }
                                    i4 = i29;
                                    str9 = str49;
                                    i5 = i31;
                                    i32++;
                                } else {
                                    i4 = i29;
                                    str9 = str49;
                                    i5 = i31;
                                }
                                i31 = i5 + 1;
                                str49 = str9;
                                i29 = i4;
                            }
                            int i35 = i29;
                            double[] dArrCopyOf = Arrays.copyOf(dArr7, i32);
                            double[][] dArr10 = (double[][]) Arrays.copyOf(dArr8, i32);
                            int i36 = i35 + 1;
                            this.f9382j[i36] = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.o(this.f9377e, dArrCopyOf, dArr10);
                            i29 = i36;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        y yVar = this.f9378f;
        sb.append(yVar.f9416e);
        sb.append(" y: ");
        sb.append(yVar.f9417f);
        sb.append(" end: x: ");
        y yVar2 = this.f9379g;
        sb.append(yVar2.f9416e);
        sb.append(" y: ");
        sb.append(yVar2.f9417f);
        return sb.toString();
    }
}
