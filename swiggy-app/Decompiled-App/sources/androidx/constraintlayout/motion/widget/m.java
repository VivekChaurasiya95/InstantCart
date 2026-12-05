package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends b {
    public float w;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9352e = 0.1f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9353f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9354g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9355h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RectF f9356i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f9357j = new RectF();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashMap f9358k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f9359l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9360m = -1;
    public String n = null;
    public String o = null;
    public int p = -1;
    public int q = -1;
    public View r = null;
    public boolean s = true;
    public boolean t = true;
    public boolean u = true;
    public float v = Float.NaN;
    public boolean x = false;

    public m() {
        this.f9260d = new HashMap();
    }

    public static void i(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void a(HashMap map) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b clone() {
        m mVar = new m();
        super.c(this);
        mVar.f9359l = this.f9359l;
        mVar.f9360m = this.f9360m;
        mVar.n = this.n;
        mVar.o = this.o;
        mVar.p = this.p;
        mVar.q = this.q;
        mVar.r = this.r;
        mVar.f9352e = this.f9352e;
        mVar.s = this.s;
        mVar.t = this.t;
        mVar.u = this.u;
        mVar.v = this.v;
        mVar.w = this.w;
        mVar.x = this.x;
        mVar.f9356i = this.f9356i;
        mVar.f9357j = this.f9357j;
        mVar.f9358k = this.f9358k;
        return mVar;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void d(HashSet hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.u.KeyTrigger);
        SparseIntArray sparseIntArray = l.f9351a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = l.f9351a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.n = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 2:
                    this.o = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 3:
                default:
                    Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
                case 4:
                    this.f9359l = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 5:
                    this.f9352e = typedArrayObtainStyledAttributes.getFloat(index, this.f9352e);
                    break;
                case 6:
                    this.p = typedArrayObtainStyledAttributes.getResourceId(index, this.p);
                    break;
                case 7:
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
                case 8:
                    int integer = typedArrayObtainStyledAttributes.getInteger(index, this.f9258a);
                    this.f9258a = integer;
                    this.v = (integer + 0.5f) / 100.0f;
                    break;
                case 9:
                    this.q = typedArrayObtainStyledAttributes.getResourceId(index, this.q);
                    break;
                case 10:
                    this.x = typedArrayObtainStyledAttributes.getBoolean(index, this.x);
                    break;
                case 11:
                    this.f9360m = typedArrayObtainStyledAttributes.getResourceId(index, this.f9360m);
                    break;
                case 12:
                    this.f9355h = typedArrayObtainStyledAttributes.getResourceId(index, this.f9355h);
                    break;
                case 13:
                    this.f9353f = typedArrayObtainStyledAttributes.getResourceId(index, this.f9353f);
                    break;
                case 14:
                    this.f9354g = typedArrayObtainStyledAttributes.getResourceId(index, this.f9354g);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    public final void g(View view, float f2) {
        boolean z;
        boolean z2;
        float f3;
        boolean z3;
        boolean z4;
        float f4;
        float f5;
        float f6;
        MotionLayout motionLayout;
        x xVar;
        boolean z5;
        boolean z6;
        boolean z7 = true;
        boolean z8 = false;
        if (this.q != -1) {
            if (this.r == null) {
                this.r = ((ViewGroup) view.getParent()).findViewById(this.q);
            }
            i(this.f9356i, this.r, this.x);
            i(this.f9357j, view, this.x);
            boolean zIntersect = this.f9356i.intersect(this.f9357j);
            boolean z9 = this.s;
            if (zIntersect) {
                if (z9) {
                    this.s = false;
                    z = true;
                } else {
                    z = false;
                }
                if (this.u) {
                    this.u = false;
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.t = true;
            } else {
                if (z9) {
                    z = false;
                } else {
                    this.s = true;
                    z = true;
                }
                if (this.t) {
                    this.t = false;
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.u = true;
                boolean z10 = z5;
                z6 = false;
                z8 = z10;
            }
            z7 = z6;
        } else {
            boolean z11 = this.s;
            float f7 = this.v;
            if (z11) {
                if ((this.w - f7) * (f2 - f7) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    this.s = false;
                    z = true;
                }
                z2 = this.t;
                f3 = this.v;
                if (z2) {
                    f6 = f2 - f3;
                    if ((this.w - f3) * f6 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        this.t = false;
                        z3 = true;
                    }
                    z4 = this.u;
                    f4 = this.v;
                    if (z4) {
                        f5 = f2 - f4;
                        if ((this.w - f4) * f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f5 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            this.u = false;
                        }
                        z8 = z3;
                    } else if (Math.abs(f2 - f4) > this.f9352e) {
                        this.u = true;
                    }
                    z7 = false;
                    z8 = z3;
                } else if (Math.abs(f2 - f3) > this.f9352e) {
                    this.t = true;
                }
                z3 = false;
                z4 = this.u;
                f4 = this.v;
                if (z4) {
                    f5 = f2 - f4;
                    if ((this.w - f4) * f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    }
                    z8 = z3;
                } else if (Math.abs(f2 - f4) > this.f9352e) {
                    this.u = true;
                }
                z7 = false;
                z8 = z3;
            } else if (Math.abs(f2 - f7) > this.f9352e) {
                this.s = true;
            }
            z = false;
            z2 = this.t;
            f3 = this.v;
            if (z2) {
                f6 = f2 - f3;
                if ((this.w - f3) * f6 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                }
                z4 = this.u;
                f4 = this.v;
                if (z4) {
                    f5 = f2 - f4;
                    if ((this.w - f4) * f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    }
                    z8 = z3;
                } else if (Math.abs(f2 - f4) > this.f9352e) {
                    this.u = true;
                }
                z7 = false;
                z8 = z3;
            } else if (Math.abs(f2 - f3) > this.f9352e) {
                this.t = true;
            }
            z3 = false;
            z4 = this.u;
            f4 = this.v;
            if (z4) {
                f5 = f2 - f4;
                if ((this.w - f4) * f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                }
                z8 = z3;
            } else if (Math.abs(f2 - f4) > this.f9352e) {
                this.u = true;
            }
            z7 = false;
            z8 = z3;
        }
        this.w = f2;
        if ((z8 || z || z7) && (xVar = (motionLayout = (MotionLayout) view.getParent()).t) != null) {
            xVar.j(motionLayout);
        }
        View viewFindViewById = this.f9360m == -1 ? view : ((MotionLayout) view.getParent()).findViewById(this.f9360m);
        if (z8) {
            String str = this.n;
            if (str != null) {
                h(viewFindViewById, str);
            }
            if (this.f9353f != -1) {
                ((MotionLayout) view.getParent()).H(this.f9353f, viewFindViewById);
            }
        }
        if (z7) {
            String str2 = this.o;
            if (str2 != null) {
                h(viewFindViewById, str2);
            }
            if (this.f9354g != -1) {
                ((MotionLayout) view.getParent()).H(this.f9354g, viewFindViewById);
            }
        }
        if (z) {
            String str3 = this.f9359l;
            if (str3 != null) {
                h(viewFindViewById, str3);
            }
            if (this.f9355h != -1) {
                ((MotionLayout) view.getParent()).H(this.f9355h, viewFindViewById);
            }
        }
    }

    public final void h(View view, String str) {
        Method method;
        if (str == null) {
            return;
        }
        if (!str.startsWith(CLConstants.DOT_SALT_DELIMETER)) {
            if (this.f9358k.containsKey(str)) {
                method = (Method) this.f9358k.get(str);
                if (method == null) {
                    return;
                }
            } else {
                method = null;
            }
            if (method == null) {
                try {
                    method = view.getClass().getMethod(str, null);
                    this.f9358k.put(str, method);
                } catch (NoSuchMethodException unused) {
                    this.f9358k.put(str, null);
                    Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + in.swiggy.android.widgetlist.menufooter.di.a.y(view));
                    return;
                }
            }
            try {
                method.invoke(view, null);
                return;
            } catch (Exception unused2) {
                Log.e("KeyTrigger", "Exception in call \"" + this.f9359l + "\"on class " + view.getClass().getSimpleName() + " " + in.swiggy.android.widgetlist.menufooter.di.a.y(view));
                return;
            }
        }
        boolean z = str.length() == 1;
        if (!z) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f9260d.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f9260d.get(str2);
                if (aVar != null) {
                    Class<?> cls = view.getClass();
                    String str3 = aVar.b;
                    String strK = !aVar.f9431a ? defpackage.w.k("set", str3) : str3;
                    try {
                        int iOrdinal = aVar.f9432c.ordinal();
                        Class cls2 = Integer.TYPE;
                        Class cls3 = Float.TYPE;
                        switch (iOrdinal) {
                            case 0:
                            case 7:
                                cls.getMethod(strK, cls2).invoke(view, Integer.valueOf(aVar.f9433d));
                                break;
                            case 1:
                                cls.getMethod(strK, cls3).invoke(view, Float.valueOf(aVar.f9434e));
                                break;
                            case 2:
                                cls.getMethod(strK, cls2).invoke(view, Integer.valueOf(aVar.f9437h));
                                break;
                            case 3:
                                Method method2 = cls.getMethod(strK, Drawable.class);
                                ColorDrawable colorDrawable = new ColorDrawable();
                                colorDrawable.setColor(aVar.f9437h);
                                method2.invoke(view, colorDrawable);
                                break;
                            case 4:
                                cls.getMethod(strK, CharSequence.class).invoke(view, aVar.f9435f);
                                break;
                            case 5:
                                cls.getMethod(strK, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f9436g));
                                break;
                            case 6:
                                cls.getMethod(strK, cls3).invoke(view, Float.valueOf(aVar.f9434e));
                                break;
                        }
                    } catch (IllegalAccessException e2) {
                        StringBuilder sbV = defpackage.w.v(" Custom Attribute \"", str3, "\" not found on ");
                        sbV.append(cls.getName());
                        Log.e("TransitionLayout", sbV.toString(), e2);
                    } catch (NoSuchMethodException e3) {
                        Log.e("TransitionLayout", cls.getName() + " must have a method " + strK, e3);
                    } catch (InvocationTargetException e4) {
                        StringBuilder sbV2 = defpackage.w.v(" Custom Attribute \"", str3, "\" not found on ");
                        sbV2.append(cls.getName());
                        Log.e("TransitionLayout", sbV2.toString(), e4);
                    }
                }
            }
        }
    }
}
