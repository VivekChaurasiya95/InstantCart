package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9342e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9343f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9344g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9345h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9346i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9347j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9348k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9349l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9350m = Float.NaN;
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public int r = 0;
    public float s = Float.NaN;
    public float t = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    public k() {
        this.f9260d = new HashMap();
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void a(HashMap map) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    /* JADX INFO: renamed from: b */
    public final b clone() {
        k kVar = new k();
        super.c(this);
        kVar.f9342e = this.f9342e;
        kVar.r = this.r;
        kVar.s = this.s;
        kVar.t = this.t;
        kVar.q = this.q;
        kVar.f9343f = this.f9343f;
        kVar.f9344g = this.f9344g;
        kVar.f9345h = this.f9345h;
        kVar.f9348k = this.f9348k;
        kVar.f9346i = this.f9346i;
        kVar.f9347j = this.f9347j;
        kVar.f9349l = this.f9349l;
        kVar.f9350m = this.f9350m;
        kVar.n = this.n;
        kVar.o = this.o;
        kVar.p = this.p;
        return kVar;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void d(HashSet hashSet) {
        if (!Float.isNaN(this.f9343f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f9344g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f9345h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f9346i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f9347j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f9348k)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f9349l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f9350m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("progress");
        }
        if (this.f9260d.size() > 0) {
            Iterator it = this.f9260d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.u.KeyTimeCycle);
        SparseIntArray sparseIntArray = j.f9341a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = j.f9341a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f9343f = typedArrayObtainStyledAttributes.getFloat(index, this.f9343f);
                    break;
                case 2:
                    this.f9344g = typedArrayObtainStyledAttributes.getDimension(index, this.f9344g);
                    break;
                case 3:
                case 11:
                default:
                    Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
                case 4:
                    this.f9345h = typedArrayObtainStyledAttributes.getFloat(index, this.f9345h);
                    break;
                case 5:
                    this.f9346i = typedArrayObtainStyledAttributes.getFloat(index, this.f9346i);
                    break;
                case 6:
                    this.f9347j = typedArrayObtainStyledAttributes.getFloat(index, this.f9347j);
                    break;
                case 7:
                    this.f9349l = typedArrayObtainStyledAttributes.getFloat(index, this.f9349l);
                    break;
                case 8:
                    this.f9348k = typedArrayObtainStyledAttributes.getFloat(index, this.f9348k);
                    break;
                case 9:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 10:
                    if (MotionLayout.C1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                        this.b = resourceId;
                        if (resourceId == -1) {
                            this.f9259c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f9259c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                    }
                    break;
                case 12:
                    this.f9258a = typedArrayObtainStyledAttributes.getInt(index, this.f9258a);
                    break;
                case 13:
                    this.f9342e = typedArrayObtainStyledAttributes.getInteger(index, this.f9342e);
                    break;
                case 14:
                    this.f9350m = typedArrayObtainStyledAttributes.getFloat(index, this.f9350m);
                    break;
                case 15:
                    this.n = typedArrayObtainStyledAttributes.getDimension(index, this.n);
                    break;
                case 16:
                    this.o = typedArrayObtainStyledAttributes.getDimension(index, this.o);
                    break;
                case 17:
                    this.p = typedArrayObtainStyledAttributes.getDimension(index, this.p);
                    break;
                case 18:
                    this.q = typedArrayObtainStyledAttributes.getFloat(index, this.q);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                        this.r = 7;
                    } else {
                        this.r = typedArrayObtainStyledAttributes.getInt(index, this.r);
                    }
                    break;
                case 20:
                    this.s = typedArrayObtainStyledAttributes.getFloat(index, this.s);
                    break;
                case 21:
                    int i3 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    float f2 = this.t;
                    if (i3 == 5) {
                        this.t = typedArrayObtainStyledAttributes.getDimension(index, f2);
                    } else {
                        this.t = typedArrayObtainStyledAttributes.getFloat(index, f2);
                    }
                    break;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void f(HashMap map) {
        if (this.f9342e == -1) {
            return;
        }
        if (!Float.isNaN(this.f9343f)) {
            map.put("alpha", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.f9344g)) {
            map.put("elevation", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.f9345h)) {
            map.put("rotation", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.f9346i)) {
            map.put("rotationX", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.f9347j)) {
            map.put("rotationY", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.n)) {
            map.put("translationX", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.o)) {
            map.put("translationY", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.p)) {
            map.put("translationZ", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.f9348k)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.f9349l)) {
            map.put("scaleX", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.f9349l)) {
            map.put("scaleY", Integer.valueOf(this.f9342e));
        }
        if (!Float.isNaN(this.q)) {
            map.put("progress", Integer.valueOf(this.f9342e));
        }
        if (this.f9260d.size() > 0) {
            Iterator it = this.f9260d.keySet().iterator();
            while (it.hasNext()) {
                map.put(defpackage.w.k("CUSTOM,", (String) it.next()), Integer.valueOf(this.f9342e));
            }
        }
    }

    public final void g(HashMap map) {
        for (String str : map.keySet()) {
            androidx.constraintlayout.motion.utils.q qVar = (androidx.constraintlayout.motion.utils.q) map.get(str);
            if (qVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f9346i)) {
                                break;
                            } else {
                                qVar.c(this.f9346i, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f9347j)) {
                                break;
                            } else {
                                qVar.c(this.f9347j, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.n)) {
                                break;
                            } else {
                                qVar.c(this.n, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.o)) {
                                break;
                            } else {
                                qVar.c(this.o, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.p)) {
                                break;
                            } else {
                                qVar.c(this.p, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.q)) {
                                break;
                            } else {
                                qVar.c(this.q, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f9349l)) {
                                break;
                            } else {
                                qVar.c(this.f9349l, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f9350m)) {
                                break;
                            } else {
                                qVar.c(this.f9350m, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f9345h)) {
                                break;
                            } else {
                                qVar.c(this.f9345h, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f9344g)) {
                                break;
                            } else {
                                qVar.c(this.f9344g, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f9348k)) {
                                break;
                            } else {
                                qVar.c(this.f9348k, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f9343f)) {
                                break;
                            } else {
                                qVar.c(this.f9343f, this.s, this.t, this.f9258a, this.r);
                                break;
                            }
                            break;
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f9260d.get(str.substring(7));
                    if (aVar != null) {
                        androidx.constraintlayout.motion.utils.n nVar = (androidx.constraintlayout.motion.utils.n) qVar;
                        int i2 = this.f9258a;
                        float f2 = this.s;
                        int i3 = this.r;
                        float f3 = this.t;
                        nVar.f9222l.append(i2, aVar);
                        nVar.f9223m.append(i2, new float[]{f2, f3});
                        nVar.b = Math.max(nVar.b, i3);
                    }
                }
            }
        }
    }
}
