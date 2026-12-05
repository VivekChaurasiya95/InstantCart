package androidx.compose.ui.platform;

import android.content.res.Resources;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.compose.ui.state.ToggleableState;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class[] f8095a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean a(androidx.compose.ui.semantics.t tVar) {
        return !tVar.k().f8241a.c(androidx.compose.ui.semantics.w.f8263j);
    }

    public static final boolean b(androidx.compose.ui.semantics.t tVar, Resources resources) {
        List list = (List) androidx.compose.ui.semantics.o.e(tVar.f8248d, androidx.compose.ui.semantics.w.f8255a);
        return !androidx.compose.ui.semantics.o.f(tVar) && (tVar.f8248d.f8242c || (tVar.q() && ((list != null ? (String) CollectionsKt.firstOrNull(list) : null) != null || g(tVar) != null || f(tVar, resources) != null || e(tVar))));
    }

    public static final boolean c(Object obj) {
        if (obj instanceof androidx.compose.runtime.snapshots.o) {
            androidx.compose.runtime.snapshots.o oVar = (androidx.compose.runtime.snapshots.o) obj;
            if (oVar.e() == androidx.compose.runtime.w0.f6820c || oVar.e() == androidx.compose.runtime.w0.f6823f || oVar.e() == androidx.compose.runtime.w0.f6821d) {
                Object value = oVar.getValue();
                if (value == null) {
                    return true;
                }
                return c(value);
            }
        } else if (!(obj instanceof kotlin.f) || !(obj instanceof Serializable)) {
            for (int i2 = 0; i2 < 7; i2++) {
                if (f8095a[i2].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final androidx.compose.ui.node.f0 d(androidx.compose.ui.node.f0 f0Var, Function1 function1) {
        for (androidx.compose.ui.node.f0 f0VarV = f0Var.v(); f0VarV != null; f0VarV = f0VarV.v()) {
            if (((Boolean) function1.invoke(f0VarV)).booleanValue()) {
                return f0VarV;
            }
        }
        return null;
    }

    public static final boolean e(androidx.compose.ui.semantics.t tVar) {
        ToggleableState toggleableState = (ToggleableState) androidx.compose.ui.semantics.o.e(tVar.f8248d, androidx.compose.ui.semantics.w.K);
        androidx.compose.ui.semantics.n nVar = tVar.f8248d;
        androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.z);
        boolean z = toggleableState != null;
        if (((Boolean) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J)) == null || (kVar != null && kVar.f8227a == 4)) {
            return z;
        }
        return true;
    }

    public static final String f(androidx.compose.ui.semantics.t tVar, Resources resources) {
        Collection collection;
        CharSequence charSequence;
        int iD;
        Object objE = androidx.compose.ui.semantics.o.e(tVar.f8248d, androidx.compose.ui.semantics.w.b);
        androidx.compose.ui.semantics.n nVar = tVar.f8248d;
        ToggleableState toggleableState = (ToggleableState) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.K);
        androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.z);
        Object string = null;
        if (toggleableState != null) {
            int i2 = z.f8177a[toggleableState.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    if (objE == null) {
                        objE = resources.getString(androidx.compose.ui.t.indeterminate);
                    }
                } else if (kVar != null && kVar.f8227a == 2 && objE == null) {
                    objE = resources.getString(androidx.compose.ui.t.state_off);
                }
            } else if (kVar != null && kVar.f8227a == 2 && objE == null) {
                objE = resources.getString(androidx.compose.ui.t.state_on);
            }
        }
        Boolean bool = (Boolean) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((kVar == null || kVar.f8227a != 4) && objE == null) {
                objE = zBooleanValue ? resources.getString(androidx.compose.ui.t.selected) : resources.getString(androidx.compose.ui.t.not_selected);
            }
        }
        androidx.compose.ui.semantics.j jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
        if (jVar != null) {
            if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                if (objE == null) {
                    kotlin.ranges.f fVar = jVar.b;
                    float fFloatValue = ((Number) fVar.a()).floatValue() - ((Number) fVar.b()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : (jVar.f8226a - ((Number) fVar.b()).floatValue()) / (((Number) fVar.a()).floatValue() - ((Number) fVar.b()).floatValue());
                    if (fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fFloatValue = 0.0f;
                    }
                    if (fFloatValue > 1.0f) {
                        fFloatValue = 1.0f;
                    }
                    if (fFloatValue == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        iD = 0;
                    } else {
                        iD = fFloatValue == 1.0f ? 100 : kotlin.ranges.r.d(Math.round(fFloatValue * 100.0f), 1, 99);
                    }
                    objE = resources.getString(androidx.compose.ui.t.template_percent, Integer.valueOf(iD));
                }
            } else if (objE == null) {
                objE = resources.getString(androidx.compose.ui.t.in_progress);
            }
        }
        androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.G;
        if (nVar.f8241a.c(a0Var)) {
            androidx.compose.ui.semantics.n nVarK = new androidx.compose.ui.semantics.t(tVar.f8246a, true, tVar.f8247c, nVar).k();
            Collection collection2 = (Collection) androidx.compose.ui.semantics.o.e(nVarK, androidx.compose.ui.semantics.w.f8255a);
            if ((collection2 == null || collection2.isEmpty()) && (((collection = (Collection) androidx.compose.ui.semantics.o.e(nVarK, androidx.compose.ui.semantics.w.C)) == null || collection.isEmpty()) && ((charSequence = (CharSequence) androidx.compose.ui.semantics.o.e(nVarK, a0Var)) == null || charSequence.length() == 0))) {
                string = resources.getString(androidx.compose.ui.t.state_empty);
            }
            objE = string;
        }
        return (String) objE;
    }

    public static final androidx.compose.ui.text.h g(androidx.compose.ui.semantics.t tVar) {
        androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) androidx.compose.ui.semantics.o.e(tVar.f8248d, androidx.compose.ui.semantics.w.G);
        List list = (List) androidx.compose.ui.semantics.o.e(tVar.f8248d, androidx.compose.ui.semantics.w.C);
        return hVar == null ? list != null ? (androidx.compose.ui.text.h) CollectionsKt.firstOrNull(list) : null : hVar;
    }

    public static boolean h() {
        try {
            if (u.u2 == null) {
                u.u2 = Class.forName("android.os.SystemProperties");
            }
            if (u.v2 == null) {
                Class cls = u.u2;
                u.v2 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
            }
            Method method = u.v2;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return Intrinsics.e(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean i(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
        if (f30 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float f31 = 1.0f / f30;
            fArr2[0] = ((f9 * f27) + ((f7 * f29) - (f8 * f28))) * f31;
            fArr2[1] = (((f4 * f28) + ((-f3) * f29)) - (f5 * f27)) * f31;
            fArr2[2] = ((f17 * f21) + ((f15 * f23) - (f16 * f22))) * f31;
            fArr2[3] = (((f12 * f22) + ((-f11) * f23)) - (f13 * f21)) * f31;
            float f32 = -f6;
            fArr2[4] = (((f8 * f26) + (f32 * f29)) - (f9 * f25)) * f31;
            fArr2[5] = ((f5 * f25) + ((f29 * f2) - (f4 * f26))) * f31;
            float f33 = -f14;
            fArr2[6] = (((f16 * f20) + (f33 * f23)) - (f17 * f19)) * f31;
            fArr2[7] = ((f13 * f19) + ((f23 * f10) - (f12 * f20))) * f31;
            fArr2[8] = ((f9 * f24) + ((f6 * f28) - (f7 * f26))) * f31;
            fArr2[9] = (((f26 * f3) + ((-f2) * f28)) - (f5 * f24)) * f31;
            fArr2[10] = ((f17 * f18) + ((f14 * f22) - (f15 * f20))) * f31;
            fArr2[11] = (((f20 * f11) + ((-f10) * f22)) - (f13 * f18)) * f31;
            fArr2[12] = (((f7 * f25) + (f32 * f27)) - (f8 * f24)) * f31;
            fArr2[13] = ((f4 * f24) + ((f2 * f27) - (f3 * f25))) * f31;
            fArr2[14] = (((f15 * f19) + (f33 * f21)) - (f16 * f18)) * f31;
            fArr2[15] = ((f12 * f18) + ((f10 * f21) - (f11 * f19))) * f31;
        }
        return !(f30 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
