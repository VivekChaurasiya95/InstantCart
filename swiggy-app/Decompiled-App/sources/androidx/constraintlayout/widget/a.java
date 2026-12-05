package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9431a = false;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ConstraintAttribute$AttributeType f9432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9437h;

    public a(a aVar, Object obj) {
        this.b = aVar.b;
        this.f9432c = aVar.f9432c;
        f(obj);
    }

    public static void d(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), u.CustomAttribute);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        ConstraintAttribute$AttributeType constraintAttribute$AttributeType2 = null;
        boolean z = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == u.CustomAttribute_attributeName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == u.CustomAttribute_methodName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z = true;
            } else if (index == u.CustomAttribute_customBoolean) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                constraintAttribute$AttributeType2 = ConstraintAttribute$AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == u.CustomAttribute_customColorValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == u.CustomAttribute_customColorDrawableValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == u.CustomAttribute_customPixelDimension) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), context.getResources().getDisplayMetrics()));
                } else if (index == u.CustomAttribute_customDimension) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                } else if (index == u.CustomAttribute_customFloatValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == u.CustomAttribute_customIntegerValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == u.CustomAttribute_customStringValue) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == u.CustomAttribute_customReference) {
                    constraintAttribute$AttributeType = ConstraintAttribute$AttributeType.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                constraintAttribute$AttributeType2 = constraintAttribute$AttributeType;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            a aVar = new a();
            aVar.b = string;
            aVar.f9432c = constraintAttribute$AttributeType2;
            aVar.f9431a = z;
            aVar.f(objValueOf2);
            map.put(string, aVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void e(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            a aVar = (a) map.get(str);
            String strK = !aVar.f9431a ? defpackage.w.k("set", str) : str;
            try {
                int iOrdinal = aVar.f9432c.ordinal();
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (iOrdinal) {
                    case 0:
                        cls.getMethod(strK, cls3).invoke(view, Integer.valueOf(aVar.f9433d));
                        break;
                    case 1:
                        cls.getMethod(strK, cls2).invoke(view, Float.valueOf(aVar.f9434e));
                        break;
                    case 2:
                        cls.getMethod(strK, cls3).invoke(view, Integer.valueOf(aVar.f9437h));
                        break;
                    case 3:
                        Method method = cls.getMethod(strK, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f9437h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(strK, CharSequence.class).invoke(view, aVar.f9435f);
                        break;
                    case 5:
                        cls.getMethod(strK, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f9436g));
                        break;
                    case 6:
                        cls.getMethod(strK, cls2).invoke(view, Float.valueOf(aVar.f9434e));
                        break;
                    case 7:
                        cls.getMethod(strK, cls3).invoke(view, Integer.valueOf(aVar.f9433d));
                        break;
                }
            } catch (IllegalAccessException e2) {
                StringBuilder sbV = defpackage.w.v(" Custom Attribute \"", str, "\" not found on ");
                sbV.append(cls.getName());
                Log.e("TransitionLayout", sbV.toString(), e2);
            } catch (NoSuchMethodException e3) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + strK, e3);
            } catch (InvocationTargetException e4) {
                StringBuilder sbV2 = defpackage.w.v(" Custom Attribute \"", str, "\" not found on ");
                sbV2.append(cls.getName());
                Log.e("TransitionLayout", sbV2.toString(), e4);
            }
        }
    }

    public final float a() {
        switch (this.f9432c) {
            case INT_TYPE:
                return this.f9433d;
            case FLOAT_TYPE:
            case DIMENSION_TYPE:
                return this.f9434e;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                kotlinx.io.a.s("Color does not have a single color to interpolate");
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            case STRING_TYPE:
                kotlinx.io.a.s("Cannot interpolate String");
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            case BOOLEAN_TYPE:
                if (this.f9436g) {
                    return 1.0f;
                }
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            default:
                return Float.NaN;
        }
    }

    public final void b(float[] fArr) {
        switch (this.f9432c) {
            case INT_TYPE:
                fArr[0] = this.f9433d;
                break;
            case FLOAT_TYPE:
                fArr[0] = this.f9434e;
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int i2 = this.f9437h;
                int i3 = (i2 >> 24) & 255;
                float fPow = (float) Math.pow(((i2 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i2 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i2 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i3 / 255.0f;
                break;
            case STRING_TYPE:
                kotlinx.io.a.s("Color does not have a single color to interpolate");
                break;
            case BOOLEAN_TYPE:
                fArr[0] = this.f9436g ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                break;
            case DIMENSION_TYPE:
                fArr[0] = this.f9434e;
                break;
        }
    }

    public final int c() {
        int iOrdinal = this.f9432c.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }

    public final void f(Object obj) {
        switch (this.f9432c) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.f9433d = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
                this.f9434e = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.f9437h = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.f9435f = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.f9436g = ((Boolean) obj).booleanValue();
                break;
            case DIMENSION_TYPE:
                this.f9434e = ((Float) obj).floatValue();
                break;
        }
    }
}
