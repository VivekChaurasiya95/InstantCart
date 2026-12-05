package androidx.compose.animation.graphics.vector.compat;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.s;
import androidx.compose.animation.core.w;
import androidx.compose.animation.graphics.vector.Ordering;
import androidx.compose.animation.graphics.vector.g;
import androidx.compose.animation.graphics.vector.k;
import androidx.compose.animation.graphics.vector.l;
import androidx.compose.animation.graphics.vector.q;
import androidx.compose.animation.graphics.vector.t;
import androidx.compose.animation.graphics.vector.u;
import androidx.compose.animation.graphics.vector.v;
import androidx.compose.ui.graphics.i0;
import androidx.transition.o;
import androidx.work.impl.model.p;
import com.google.mlkit.common.MlKitException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ValueType f2755a = ValueType.Float;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final w a(TypedArray typedArray, Resources resources, Resources.Theme theme, int i2, w wVar) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes;
        w sVar;
        TypedArray typedArrayObtainAttributes2;
        TypedArray typedArrayObtainAttributes3;
        TypedArray typedArrayObtainAttributes4;
        TypedArray typedArrayObtainAttributes5;
        TypedArray typedArrayObtainAttributes6;
        TypedArray typedArrayObtainAttributes7;
        final int i3 = 0;
        int resourceId = typedArray.getResourceId(i2, 0);
        if (resourceId == 0) {
            return wVar;
        }
        w wVar2 = (w) androidx.compose.animation.graphics.res.d.f2727e.get(Integer.valueOf(resourceId));
        if (wVar2 != null) {
            return wVar2;
        }
        XmlResourceParser xml = resources.getXml(resourceId);
        in.swiggy.android.widget.grid.meals.view.di.a.G(xml);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        String name = xml.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            final int i4 = 4;
            final int i5 = 1;
            final int i6 = 2;
            final int i7 = 3;
            int[] iArr = a.f2744h;
            switch (iHashCode) {
                case -2140409460:
                    if (name.equals("pathInterpolator")) {
                        int[] iArr2 = a.f2749m;
                        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0)) == null) {
                            typedArrayObtainAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                        }
                        try {
                            String string = typedArrayObtainAttributes.getString(4);
                            if (string != null) {
                                sVar = new androidx.compose.animation.graphics.res.b(new PathInterpolator(o.q(string)));
                            } else {
                                sVar = (typedArrayObtainAttributes.hasValue(2) && typedArrayObtainAttributes.hasValue(3)) ? new s(typedArrayObtainAttributes.getFloat(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), typedArrayObtainAttributes.getFloat(1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), typedArrayObtainAttributes.getFloat(2, 1.0f), typedArrayObtainAttributes.getFloat(3, 1.0f)) : new androidx.compose.animation.graphics.res.b(new PathInterpolator(typedArrayObtainAttributes.getFloat(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), typedArrayObtainAttributes.getFloat(1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                            }
                            return sVar;
                        } finally {
                            typedArrayObtainAttributes.recycle();
                        }
                    }
                    break;
                case -2120889007:
                    if (name.equals("anticipateInterpolator")) {
                        if (theme == null || (typedArrayObtainAttributes2 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0)) == null) {
                            typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr);
                        }
                        try {
                            final float f2 = typedArrayObtainAttributes2.getFloat(0, 2.0f);
                            return new w() { // from class: androidx.compose.animation.graphics.res.c
                                @Override // androidx.compose.animation.core.w
                                public final float a(float f3) {
                                    double dPow;
                                    switch (i3) {
                                        case 0:
                                            float f4 = f2;
                                            return (((1.0f + f4) * f3) - f4) * f3 * f3;
                                        case 1:
                                            dPow = Math.pow(f3, f2 * 2.0f);
                                            break;
                                        case 2:
                                            float f5 = f3 - 1.0f;
                                            float f6 = f2;
                                            return ((((f6 + 1.0f) * f5) + f6) * f5 * f5) + 1.0f;
                                        case 3:
                                            dPow = Math.sin(((double) (2.0f * f2)) * 3.141592653589793d * ((double) f3));
                                            break;
                                        default:
                                            return 1.0f - ((float) Math.pow(1.0f - f3, 2.0f * f2));
                                    }
                                    return (float) dPow;
                                }
                            };
                        } finally {
                            typedArrayObtainAttributes2.recycle();
                        }
                    }
                    break;
                case -1248486260:
                    if (name.equals("linearInterpolator")) {
                        return a0.f2464d;
                    }
                    break;
                case -935873468:
                    if (name.equals("accelerateInterpolator")) {
                        int[] iArr3 = a.f2745i;
                        if (theme == null || (typedArrayObtainAttributes3 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, 0, 0)) == null) {
                            typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr3);
                        }
                        try {
                            final float f3 = typedArrayObtainAttributes3.getFloat(0, 1.0f);
                            return f3 == 1.0f ? androidx.compose.animation.graphics.res.d.b : new w() { // from class: androidx.compose.animation.graphics.res.c
                                @Override // androidx.compose.animation.core.w
                                public final float a(float f4) {
                                    double dPow;
                                    switch (i5) {
                                        case 0:
                                            float f5 = f3;
                                            return (((1.0f + f5) * f4) - f5) * f4 * f4;
                                        case 1:
                                            dPow = Math.pow(f4, f3 * 2.0f);
                                            break;
                                        case 2:
                                            float f6 = f4 - 1.0f;
                                            float f7 = f3;
                                            return ((((f7 + 1.0f) * f6) + f7) * f6 * f6) + 1.0f;
                                        case 3:
                                            dPow = Math.sin(((double) (2.0f * f3)) * 3.141592653589793d * ((double) f4));
                                            break;
                                        default:
                                            return 1.0f - ((float) Math.pow(1.0f - f4, 2.0f * f3));
                                    }
                                    return (float) dPow;
                                }
                            };
                        } finally {
                            typedArrayObtainAttributes3.recycle();
                        }
                    }
                    break;
                case -425326737:
                    if (name.equals("bounceInterpolator")) {
                        return androidx.compose.animation.graphics.res.d.f2725c;
                    }
                    break;
                case 1192587314:
                    if (name.equals("overshootInterpolator")) {
                        int[] iArr4 = a.f2748l;
                        if (theme == null || (typedArrayObtainAttributes4 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr4, 0, 0)) == null) {
                            typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr4);
                        }
                        try {
                            final float f4 = typedArrayObtainAttributes4.getFloat(0, 2.0f);
                            return new w() { // from class: androidx.compose.animation.graphics.res.c
                                @Override // androidx.compose.animation.core.w
                                public final float a(float f5) {
                                    double dPow;
                                    switch (i6) {
                                        case 0:
                                            float f6 = f4;
                                            return (((1.0f + f6) * f5) - f6) * f5 * f5;
                                        case 1:
                                            dPow = Math.pow(f5, f4 * 2.0f);
                                            break;
                                        case 2:
                                            float f7 = f5 - 1.0f;
                                            float f8 = f4;
                                            return ((((f8 + 1.0f) * f7) + f8) * f7 * f7) + 1.0f;
                                        case 3:
                                            dPow = Math.sin(((double) (2.0f * f4)) * 3.141592653589793d * ((double) f5));
                                            break;
                                        default:
                                            return 1.0f - ((float) Math.pow(1.0f - f5, 2.0f * f4));
                                    }
                                    return (float) dPow;
                                }
                            };
                        } finally {
                            typedArrayObtainAttributes4.recycle();
                        }
                    }
                    break;
                case 1472030440:
                    if (name.equals("anticipateOvershootInterpolator")) {
                        if (theme == null || (typedArrayObtainAttributes5 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0)) == null) {
                            typedArrayObtainAttributes5 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr);
                        }
                        try {
                            return new androidx.compose.animation.graphics.res.b(new AnticipateOvershootInterpolator(typedArrayObtainAttributes5.getFloat(0, 2.0f), typedArrayObtainAttributes5.getFloat(1, 1.5f)));
                        } finally {
                            typedArrayObtainAttributes5.recycle();
                        }
                    }
                    break;
                case 1962594083:
                    if (name.equals("decelerateInterpolator")) {
                        int[] iArr5 = a.f2746j;
                        if (theme == null || (typedArrayObtainAttributes6 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr5, 0, 0)) == null) {
                            typedArrayObtainAttributes6 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr5);
                        }
                        try {
                            final float f5 = typedArrayObtainAttributes6.getFloat(0, 1.0f);
                            return f5 == 1.0f ? androidx.compose.animation.graphics.res.d.f2726d : new w() { // from class: androidx.compose.animation.graphics.res.c
                                @Override // androidx.compose.animation.core.w
                                public final float a(float f6) {
                                    double dPow;
                                    switch (i4) {
                                        case 0:
                                            float f7 = f5;
                                            return (((1.0f + f7) * f6) - f7) * f6 * f6;
                                        case 1:
                                            dPow = Math.pow(f6, f5 * 2.0f);
                                            break;
                                        case 2:
                                            float f8 = f6 - 1.0f;
                                            float f9 = f5;
                                            return ((((f9 + 1.0f) * f8) + f9) * f8 * f8) + 1.0f;
                                        case 3:
                                            dPow = Math.sin(((double) (2.0f * f5)) * 3.141592653589793d * ((double) f6));
                                            break;
                                        default:
                                            return 1.0f - ((float) Math.pow(1.0f - f6, 2.0f * f5));
                                    }
                                    return (float) dPow;
                                }
                            };
                        } finally {
                            typedArrayObtainAttributes6.recycle();
                        }
                    }
                    break;
                case 2019672672:
                    if (name.equals("accelerateDecelerateInterpolator")) {
                        return androidx.compose.animation.graphics.res.d.f2724a;
                    }
                    break;
                case 2038238413:
                    if (name.equals("cycleInterpolator")) {
                        int[] iArr6 = a.f2747k;
                        if (theme == null || (typedArrayObtainAttributes7 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr6, 0, 0)) == null) {
                            typedArrayObtainAttributes7 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr6);
                        }
                        try {
                            final float f6 = typedArrayObtainAttributes7.getFloat(0, 1.0f);
                            return new w() { // from class: androidx.compose.animation.graphics.res.c
                                @Override // androidx.compose.animation.core.w
                                public final float a(float f7) {
                                    double dPow;
                                    switch (i7) {
                                        case 0:
                                            float f8 = f6;
                                            return (((1.0f + f8) * f7) - f8) * f7 * f7;
                                        case 1:
                                            dPow = Math.pow(f7, f6 * 2.0f);
                                            break;
                                        case 2:
                                            float f9 = f7 - 1.0f;
                                            float f10 = f6;
                                            return ((((f10 + 1.0f) * f9) + f10) * f9 * f9) + 1.0f;
                                        case 3:
                                            dPow = Math.sin(((double) (2.0f * f6)) * 3.141592653589793d * ((double) f7));
                                            break;
                                        default:
                                            return 1.0f - ((float) Math.pow(1.0f - f7, 2.0f * f6));
                                    }
                                    return (float) dPow;
                                }
                            };
                        } finally {
                            typedArrayObtainAttributes7.recycle();
                        }
                    }
                    break;
            }
        }
        throw new RuntimeException("Unknown interpolator: " + xml.getName());
    }

    public static final k b(TypedArray typedArray, float f2, w wVar, ValueType valueType, int i2) {
        int i3 = d.f2754a[valueType.ordinal()];
        if (i3 == 1) {
            return new k(f2, Float.valueOf(typedArray.getFloat(i2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), wVar);
        }
        if (i3 == 2) {
            return new k(f2, Integer.valueOf(typedArray.getInt(i2, 0)), wVar);
        }
        if (i3 == 3) {
            return new k(f2, new androidx.compose.ui.graphics.a0(i0.b(typedArray.getColor(i2, 0))), wVar);
        }
        if (i3 == 4) {
            return new k(f2, androidx.compose.ui.graphics.vector.i0.a(typedArray.getString(i2)), wVar);
        }
        p.j();
        return null;
    }

    public static final androidx.compose.animation.graphics.vector.p c(TypedArray typedArray, String str, int i2, int i3, int i4, w wVar, Function2 function2) {
        int i5 = typedArray.getInt(i2, 4);
        TypedValue typedValuePeekValue = typedArray.peekValue(i3);
        boolean z = typedValuePeekValue != null;
        int i6 = typedValuePeekValue != null ? typedValuePeekValue.type : 4;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i4);
        boolean z2 = typedValuePeekValue2 != null;
        ValueType valueTypeD = d(i5, i6, typedValuePeekValue2 != null ? typedValuePeekValue2.type : 4);
        ArrayList arrayList = new ArrayList();
        if (valueTypeD == null && (z || z2)) {
            valueTypeD = ValueType.Float;
        }
        if (z) {
            valueTypeD.getClass();
            arrayList.add(b(typedArray, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar, valueTypeD, i3));
        }
        if (z2) {
            valueTypeD.getClass();
            arrayList.add(b(typedArray, 1.0f, wVar, valueTypeD, i4));
        }
        ValueType valueType = (ValueType) function2.invoke(valueTypeD, arrayList);
        if (arrayList.size() > 1) {
            e0.t(arrayList, new androidx.compose.animation.graphics.vector.d(1));
        }
        int i7 = d.f2754a[valueType.ordinal()];
        if (i7 == 1) {
            return new t(str, arrayList);
        }
        if (i7 == 2) {
            return new u(str);
        }
        if (i7 == 3) {
            return new androidx.compose.animation.graphics.vector.s(str, arrayList);
        }
        if (i7 == 4) {
            return new v(str, arrayList);
        }
        p.j();
        return null;
    }

    public static final ValueType d(int i2, int... iArr) {
        if (i2 == 0) {
            return ValueType.Float;
        }
        if (i2 == 1) {
            return ValueType.Int;
        }
        if (i2 == 2) {
            return ValueType.Path;
        }
        if (i2 == 3) {
            return ValueType.Color;
        }
        for (int i3 : iArr) {
            if (28 > i3 || i3 >= 32) {
                return null;
            }
        }
        return ValueType.Color;
    }

    public static final g e(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes;
        int[] iArr = a.f2740d;
        if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSet, iArr, 0, 0)) == null) {
            typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
        }
        try {
            int i2 = typedArrayObtainAttributes.getInt(0, 0);
            ArrayList arrayList = new ArrayList();
            xmlResourceParser.next();
            while (!in.swiggy.android.widget.grid.meals.view.di.a.q(xmlResourceParser) && (xmlResourceParser.getEventType() != 3 || !Intrinsics.e(xmlResourceParser.getName(), "set"))) {
                if (xmlResourceParser.getEventType() == 2) {
                    String name = xmlResourceParser.getName();
                    if (Intrinsics.e(name, "set")) {
                        arrayList.add(e(theme, resources, xmlResourceParser, attributeSet));
                    } else if (Intrinsics.e(name, "objectAnimator")) {
                        arrayList.add(f(theme, resources, xmlResourceParser, attributeSet));
                    }
                }
                xmlResourceParser.next();
            }
            return new g(arrayList, i2 != 0 ? Ordering.Sequentially : Ordering.Together);
        } finally {
            typedArrayObtainAttributes.recycle();
        }
    }

    public static final l f(Resources.Theme theme, Resources resources, final XmlResourceParser xmlResourceParser, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes;
        TypedArray typedArrayObtainAttributes2;
        int i2;
        int i3;
        int i4;
        w wVar;
        ArrayList arrayList;
        TypedArray typedArrayObtainAttributes3;
        TypedArray typedArray;
        final Resources.Theme theme2 = theme;
        final Resources resources2 = resources;
        final AttributeSet attributeSet2 = attributeSet;
        int[] iArr = a.f2739c;
        if (theme2 == null || (typedArrayObtainAttributes = theme2.obtainStyledAttributes(attributeSet2, iArr, 0, 0)) == null) {
            typedArrayObtainAttributes = resources2.obtainAttributes(attributeSet2, iArr);
        }
        TypedArray typedArray2 = typedArrayObtainAttributes;
        try {
            int[] iArr2 = a.f2743g;
            if (theme2 == null || (typedArrayObtainAttributes2 = theme2.obtainStyledAttributes(attributeSet2, iArr2, 0, 0)) == null) {
                typedArrayObtainAttributes2 = resources2.obtainAttributes(attributeSet2, iArr2);
            }
            TypedArray typedArray3 = typedArrayObtainAttributes2;
            try {
                w wVarA = a(typedArray2, resources2, theme2, 0, androidx.compose.animation.graphics.res.d.f2724a);
                ArrayList arrayList2 = new ArrayList();
                int i5 = 1;
                String string = typedArray3.getString(1);
                int i6 = 3;
                if (string != null) {
                    String string2 = typedArray3.getString(2);
                    string2.getClass();
                    String string3 = typedArray3.getString(3);
                    string3.getClass();
                    arrayList2.add(new q(string2, string3, androidx.compose.ui.graphics.vector.i0.a(string), wVarA));
                    i2 = 1;
                    i4 = 3;
                    i3 = 2;
                } else {
                    int i7 = 2;
                    String string4 = typedArray3.getString(0);
                    if (string4 != null) {
                        arrayList2.add(c(typedArray2, string4, 7, 5, 6, wVarA, new c()));
                    }
                    xmlResourceParser.next();
                    while (!in.swiggy.android.widget.grid.meals.view.di.a.q(xmlResourceParser) && (xmlResourceParser.getEventType() != i6 || !Intrinsics.e(xmlResourceParser.getName(), "objectAnimator"))) {
                        if (xmlResourceParser.getEventType() == i7 && Intrinsics.e(xmlResourceParser.getName(), "propertyValuesHolder")) {
                            int[] iArr3 = a.f2741e;
                            if (theme2 == null || (typedArrayObtainAttributes3 = theme2.obtainStyledAttributes(attributeSet2, iArr3, 0, 0)) == null) {
                                typedArrayObtainAttributes3 = resources2.obtainAttributes(attributeSet2, iArr3);
                            }
                            try {
                                String string5 = typedArrayObtainAttributes3.getString(i6);
                                string5.getClass();
                                final w wVar2 = wVarA;
                                Function2 function2 = new Function2() { // from class: androidx.compose.animation.graphics.vector.compat.b
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
                                        TypedArray typedArrayObtainAttributes4;
                                        ValueType valueTypeD;
                                        w wVar3 = wVar2;
                                        ValueType valueType = (ValueType) obj;
                                        List list = (List) obj2;
                                        ValueType valueType2 = e.f2755a;
                                        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
                                        xmlResourceParser2.next();
                                        ValueType valueType3 = null;
                                        while (!in.swiggy.android.widget.grid.meals.view.di.a.q(xmlResourceParser2) && (xmlResourceParser2.getEventType() != 3 || !Intrinsics.e(xmlResourceParser2.getName(), "propertyValuesHolder"))) {
                                            if (xmlResourceParser2.getEventType() == 2 && Intrinsics.e(xmlResourceParser2.getName(), "keyframe")) {
                                                Resources resources3 = resources2;
                                                Resources.Theme theme3 = theme2;
                                                AttributeSet attributeSet3 = attributeSet2;
                                                int[] iArr4 = a.f2742f;
                                                if (theme3 == null || (typedArrayObtainAttributes4 = theme3.obtainStyledAttributes(attributeSet3, iArr4, 0, 0)) == null) {
                                                    typedArrayObtainAttributes4 = resources3.obtainAttributes(attributeSet3, iArr4);
                                                }
                                                if (valueType == null) {
                                                    try {
                                                        valueTypeD = e.d(typedArrayObtainAttributes4.getInt(2, 4), typedArrayObtainAttributes4.peekValue(0).type);
                                                        if (valueTypeD == null) {
                                                            valueTypeD = valueType2;
                                                        }
                                                    } catch (Throwable th) {
                                                        typedArrayObtainAttributes4.recycle();
                                                        throw th;
                                                    }
                                                } else {
                                                    valueTypeD = valueType;
                                                }
                                                k kVarB = e.b(typedArrayObtainAttributes4, typedArrayObtainAttributes4.getFloat(3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), e.a(typedArrayObtainAttributes4, resources3, theme3, 1, wVar3), valueTypeD, 0);
                                                typedArrayObtainAttributes4.recycle();
                                                if (valueType3 == null) {
                                                    valueType3 = valueTypeD;
                                                }
                                                list.add(kVarB);
                                            }
                                            xmlResourceParser2.next();
                                        }
                                        if (valueType3 == null) {
                                            return valueType == null ? valueType2 : valueType;
                                        }
                                        return valueType3;
                                    }
                                };
                                wVar = wVar2;
                                arrayList = arrayList2;
                                typedArray = typedArrayObtainAttributes3;
                                try {
                                    androidx.compose.animation.graphics.vector.p pVarC = c(typedArray, string5, 2, 0, 1, wVar, function2);
                                    typedArray.recycle();
                                    arrayList.add(pVarC);
                                } catch (Throwable th) {
                                    th = th;
                                    typedArray.recycle();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                typedArray = typedArrayObtainAttributes3;
                            }
                        } else {
                            wVar = wVarA;
                            arrayList = arrayList2;
                        }
                        xmlResourceParser.next();
                        theme2 = theme;
                        resources2 = resources;
                        attributeSet2 = attributeSet;
                        arrayList2 = arrayList;
                        i5 = i5;
                        i6 = i6;
                        i7 = i7;
                        wVarA = wVar;
                    }
                    i2 = i5;
                    i3 = i7;
                    i4 = i6;
                }
                l lVar = new l(typedArray2.getInt(i2, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE), typedArray2.getInt(i3, 0), typedArray2.getInt(i4, 0), typedArray2.getInt(4, 0) == i3 ? RepeatMode.Reverse : RepeatMode.Restart, arrayList2);
                typedArray3.recycle();
                typedArray2.recycle();
                return lVar;
            } catch (Throwable th3) {
                typedArray3.recycle();
                throw th3;
            }
        } catch (Throwable th4) {
            typedArray2.recycle();
            throw th4;
        }
    }
}
