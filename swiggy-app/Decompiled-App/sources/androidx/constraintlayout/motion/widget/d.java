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
public final class d extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9275e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9276f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9277g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9278h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9279i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9280j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9281k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9282l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9283m = Float.NaN;
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;

    public d() {
        this.f9260d = new HashMap();
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void a(HashMap map) {
        for (String str : map.keySet()) {
            androidx.constraintlayout.motion.utils.l lVar = (androidx.constraintlayout.motion.utils.l) map.get(str);
            if (lVar != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f9279i)) {
                                break;
                            } else {
                                lVar.b(this.f9279i, this.f9258a);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f9280j)) {
                                break;
                            } else {
                                lVar.b(this.f9280j, this.f9258a);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.p)) {
                                break;
                            } else {
                                lVar.b(this.p, this.f9258a);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.q)) {
                                break;
                            } else {
                                lVar.b(this.q, this.f9258a);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.r)) {
                                break;
                            } else {
                                lVar.b(this.r, this.f9258a);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.s)) {
                                break;
                            } else {
                                lVar.b(this.s, this.f9258a);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.n)) {
                                break;
                            } else {
                                lVar.b(this.n, this.f9258a);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.o)) {
                                break;
                            } else {
                                lVar.b(this.o, this.f9258a);
                                break;
                            }
                            break;
                        case "transformPivotX":
                            if (Float.isNaN(this.f9279i)) {
                                break;
                            } else {
                                lVar.b(this.f9281k, this.f9258a);
                                break;
                            }
                            break;
                        case "transformPivotY":
                            if (Float.isNaN(this.f9280j)) {
                                break;
                            } else {
                                lVar.b(this.f9282l, this.f9258a);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f9278h)) {
                                break;
                            } else {
                                lVar.b(this.f9278h, this.f9258a);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f9277g)) {
                                break;
                            } else {
                                lVar.b(this.f9277g, this.f9258a);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f9283m)) {
                                break;
                            } else {
                                lVar.b(this.f9283m, this.f9258a);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f9276f)) {
                                break;
                            } else {
                                lVar.b(this.f9276f, this.f9258a);
                                break;
                            }
                            break;
                    }
                } else {
                    androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f9260d.get(str.substring(7));
                    if (aVar != null) {
                        ((androidx.constraintlayout.motion.utils.i) lVar).f9213f.append(this.f9258a, aVar);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.b
    /* JADX INFO: renamed from: b */
    public final b clone() {
        d dVar = new d();
        super.c(this);
        dVar.f9275e = this.f9275e;
        dVar.f9276f = this.f9276f;
        dVar.f9277g = this.f9277g;
        dVar.f9278h = this.f9278h;
        dVar.f9279i = this.f9279i;
        dVar.f9280j = this.f9280j;
        dVar.f9281k = this.f9281k;
        dVar.f9282l = this.f9282l;
        dVar.f9283m = this.f9283m;
        dVar.n = this.n;
        dVar.o = this.o;
        dVar.p = this.p;
        dVar.q = this.q;
        dVar.r = this.r;
        dVar.s = this.s;
        return dVar;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void d(HashSet hashSet) {
        if (!Float.isNaN(this.f9276f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f9277g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f9278h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f9279i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f9280j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f9281k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f9282l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f9283m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.s)) {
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.u.KeyAttribute);
        SparseIntArray sparseIntArray = c.f9273a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = c.f9273a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f9276f = typedArrayObtainStyledAttributes.getFloat(index, this.f9276f);
                    break;
                case 2:
                    this.f9277g = typedArrayObtainStyledAttributes.getDimension(index, this.f9277g);
                    break;
                case 3:
                case 11:
                default:
                    Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
                case 4:
                    this.f9278h = typedArrayObtainStyledAttributes.getFloat(index, this.f9278h);
                    break;
                case 5:
                    this.f9279i = typedArrayObtainStyledAttributes.getFloat(index, this.f9279i);
                    break;
                case 6:
                    this.f9280j = typedArrayObtainStyledAttributes.getFloat(index, this.f9280j);
                    break;
                case 7:
                    this.n = typedArrayObtainStyledAttributes.getFloat(index, this.n);
                    break;
                case 8:
                    this.f9283m = typedArrayObtainStyledAttributes.getFloat(index, this.f9283m);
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
                    this.f9275e = typedArrayObtainStyledAttributes.getInteger(index, this.f9275e);
                    break;
                case 14:
                    this.o = typedArrayObtainStyledAttributes.getFloat(index, this.o);
                    break;
                case 15:
                    this.p = typedArrayObtainStyledAttributes.getDimension(index, this.p);
                    break;
                case 16:
                    this.q = typedArrayObtainStyledAttributes.getDimension(index, this.q);
                    break;
                case 17:
                    this.r = typedArrayObtainStyledAttributes.getDimension(index, this.r);
                    break;
                case 18:
                    this.s = typedArrayObtainStyledAttributes.getFloat(index, this.s);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    this.f9281k = typedArrayObtainStyledAttributes.getDimension(index, this.f9281k);
                    break;
                case 20:
                    this.f9282l = typedArrayObtainStyledAttributes.getDimension(index, this.f9282l);
                    break;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void f(HashMap map) {
        if (this.f9275e == -1) {
            return;
        }
        if (!Float.isNaN(this.f9276f)) {
            map.put("alpha", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.f9277g)) {
            map.put("elevation", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.f9278h)) {
            map.put("rotation", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.f9279i)) {
            map.put("rotationX", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.f9280j)) {
            map.put("rotationY", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.f9281k)) {
            map.put("transformPivotX", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.f9282l)) {
            map.put("transformPivotY", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.p)) {
            map.put("translationX", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.q)) {
            map.put("translationY", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.r)) {
            map.put("translationZ", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.f9283m)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.n)) {
            map.put("scaleX", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.o)) {
            map.put("scaleY", Integer.valueOf(this.f9275e));
        }
        if (!Float.isNaN(this.s)) {
            map.put("progress", Integer.valueOf(this.f9275e));
        }
        if (this.f9260d.size() > 0) {
            Iterator it = this.f9260d.keySet().iterator();
            while (it.hasNext()) {
                map.put(defpackage.w.k("CUSTOM,", (String) it.next()), Integer.valueOf(this.f9275e));
            }
        }
    }
}
