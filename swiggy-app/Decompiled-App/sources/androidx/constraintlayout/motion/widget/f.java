package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute$AttributeType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9309e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9310f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f9311g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9312h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9313i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9314j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9315k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9316l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9317m = Float.NaN;
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;
    public float u = Float.NaN;
    public float v = Float.NaN;
    public float w = Float.NaN;

    public f() {
        this.f9260d = new HashMap();
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void a(HashMap map) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    /* JADX INFO: renamed from: b */
    public final b clone() {
        f fVar = new f();
        super.c(this);
        fVar.f9309e = this.f9309e;
        fVar.f9310f = this.f9310f;
        fVar.f9311g = this.f9311g;
        fVar.f9312h = this.f9312h;
        fVar.f9313i = this.f9313i;
        fVar.f9314j = this.f9314j;
        fVar.f9315k = this.f9315k;
        fVar.f9316l = this.f9316l;
        fVar.f9317m = this.f9317m;
        fVar.n = this.n;
        fVar.o = this.o;
        fVar.p = this.p;
        fVar.q = this.q;
        fVar.r = this.r;
        fVar.s = this.s;
        fVar.t = this.t;
        fVar.u = this.u;
        fVar.v = this.v;
        fVar.w = this.w;
        return fVar;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void d(HashSet hashSet) {
        if (!Float.isNaN(this.f9317m)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.n)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.o)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.u)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.v)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.w)) {
            hashSet.add("translationZ");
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.u.KeyCycle);
        SparseIntArray sparseIntArray = e.f9296a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = e.f9296a;
            switch (sparseIntArray2.get(index)) {
                case 1:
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
                case 2:
                    this.f9258a = typedArrayObtainStyledAttributes.getInt(index, this.f9258a);
                    break;
                case 3:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f9309e = typedArrayObtainStyledAttributes.getInteger(index, this.f9309e);
                    break;
                case 5:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f9311g = typedArrayObtainStyledAttributes.getString(index);
                        this.f9310f = 7;
                    } else {
                        this.f9310f = typedArrayObtainStyledAttributes.getInt(index, this.f9310f);
                    }
                    break;
                case 6:
                    this.f9312h = typedArrayObtainStyledAttributes.getFloat(index, this.f9312h);
                    break;
                case 7:
                    int i3 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    float f2 = this.f9313i;
                    if (i3 == 5) {
                        this.f9313i = typedArrayObtainStyledAttributes.getDimension(index, f2);
                    } else {
                        this.f9313i = typedArrayObtainStyledAttributes.getFloat(index, f2);
                    }
                    break;
                case 8:
                    this.f9316l = typedArrayObtainStyledAttributes.getInt(index, this.f9316l);
                    break;
                case 9:
                    this.f9317m = typedArrayObtainStyledAttributes.getFloat(index, this.f9317m);
                    break;
                case 10:
                    this.n = typedArrayObtainStyledAttributes.getDimension(index, this.n);
                    break;
                case 11:
                    this.o = typedArrayObtainStyledAttributes.getFloat(index, this.o);
                    break;
                case 12:
                    this.q = typedArrayObtainStyledAttributes.getFloat(index, this.q);
                    break;
                case 13:
                    this.r = typedArrayObtainStyledAttributes.getFloat(index, this.r);
                    break;
                case 14:
                    this.p = typedArrayObtainStyledAttributes.getFloat(index, this.p);
                    break;
                case 15:
                    this.s = typedArrayObtainStyledAttributes.getFloat(index, this.s);
                    break;
                case 16:
                    this.t = typedArrayObtainStyledAttributes.getFloat(index, this.t);
                    break;
                case 17:
                    this.u = typedArrayObtainStyledAttributes.getDimension(index, this.u);
                    break;
                case 18:
                    this.v = typedArrayObtainStyledAttributes.getDimension(index, this.v);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    this.w = typedArrayObtainStyledAttributes.getDimension(index, this.w);
                    break;
                case 20:
                    this.f9315k = typedArrayObtainStyledAttributes.getFloat(index, this.f9315k);
                    break;
                case 21:
                    this.f9314j = typedArrayObtainStyledAttributes.getFloat(index, this.f9314j) / 360.0f;
                    break;
                default:
                    Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
            }
        }
    }

    public final void g(HashMap map) {
        androidx.constraintlayout.motion.utils.g gVar;
        float f2;
        androidx.constraintlayout.motion.utils.g gVar2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f9260d.get(str.substring(7));
                if (aVar != null && aVar.f9432c == ConstraintAttribute$AttributeType.FLOAT_TYPE && (gVar = (androidx.constraintlayout.motion.utils.g) map.get(str)) != null) {
                    int i2 = this.f9258a;
                    int i3 = this.f9310f;
                    String str2 = this.f9311g;
                    int i4 = this.f9316l;
                    gVar.f9211f.add(new androidx.constraintlayout.core.motion.utils.g(this.f9312h, this.f9313i, this.f9314j, aVar.a(), i2));
                    if (i4 != -1) {
                        gVar.f9210e = i4;
                    }
                    gVar.f9208c = i3;
                    gVar.c(aVar);
                    gVar.f9209d = str2;
                }
            } else {
                switch (str) {
                    case "rotationX":
                        f2 = this.q;
                        break;
                    case "rotationY":
                        f2 = this.r;
                        break;
                    case "translationX":
                        f2 = this.u;
                        break;
                    case "translationY":
                        f2 = this.v;
                        break;
                    case "translationZ":
                        f2 = this.w;
                        break;
                    case "progress":
                        f2 = this.f9315k;
                        break;
                    case "scaleX":
                        f2 = this.s;
                        break;
                    case "scaleY":
                        f2 = this.t;
                        break;
                    case "rotation":
                        f2 = this.o;
                        break;
                    case "elevation":
                        f2 = this.n;
                        break;
                    case "transitionPathRotate":
                        f2 = this.p;
                        break;
                    case "alpha":
                        f2 = this.f9317m;
                        break;
                    case "waveOffset":
                        f2 = this.f9313i;
                        break;
                    case "wavePhase":
                        f2 = this.f9314j;
                        break;
                    default:
                        if (!str.startsWith("CUSTOM")) {
                            Log.v("WARNING! KeyCycle", "  UNKNOWN  ".concat(str));
                        }
                        f2 = Float.NaN;
                        break;
                }
                float f3 = f2;
                if (!Float.isNaN(f3) && (gVar2 = (androidx.constraintlayout.motion.utils.g) map.get(str)) != null) {
                    int i5 = this.f9258a;
                    int i6 = this.f9310f;
                    String str3 = this.f9311g;
                    int i7 = this.f9316l;
                    gVar2.f9211f.add(new androidx.constraintlayout.core.motion.utils.g(this.f9312h, this.f9313i, this.f9314j, f3, i5));
                    if (i7 != -1) {
                        gVar2.f9210e = i7;
                    }
                    gVar2.f9208c = i6;
                    gVar2.f9209d = str3;
                }
            }
        }
    }
}
