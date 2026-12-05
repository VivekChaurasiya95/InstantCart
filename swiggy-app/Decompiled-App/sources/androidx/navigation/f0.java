package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.foundation.o1;
import androidx.core.view.d2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal f10954c = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10955a;
    public final t0 b;

    public f0(Context context, t0 t0Var) {
        t0Var.getClass();
        this.f10955a = context;
        this.b = t0Var;
    }

    public static j c(TypedArray typedArray, Resources resources, int i2) throws XmlPullParserException {
        int iValueOf;
        i iVar = new i();
        iVar.g(typedArray.getBoolean(androidx.navigation.common.a.NavArgument_nullable, false));
        ThreadLocal threadLocal = f10954c;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(androidx.navigation.common.a.NavArgument_argType);
        Object objH = null;
        o0 o0VarG = string != null ? androidx.activity.a.g(string, resources.getResourcePackageName(i2)) : null;
        if (typedArray.getValue(androidx.navigation.common.a.NavArgument_android_defaultValue, typedValue)) {
            int i3 = typedValue.resourceId;
            d dVar = o0.f11066c;
            if (o0VarG == dVar) {
                if (i3 != 0) {
                    iValueOf = Integer.valueOf(i3);
                } else {
                    if (typedValue.type != 16 || typedValue.data != 0) {
                        StringBuilder sb = new StringBuilder("unsupported value '");
                        sb.append((Object) typedValue.string);
                        String strB = o0VarG.b();
                        sb.append("' for ");
                        sb.append(strB);
                        sb.append(". Must be a reference to a resource.");
                        throw new XmlPullParserException(sb.toString());
                    }
                    iValueOf = 0;
                }
                objH = iValueOf;
            } else if (i3 != 0) {
                if (o0VarG != null) {
                    StringBuilder sb2 = new StringBuilder("unsupported value '");
                    sb2.append((Object) typedValue.string);
                    String strB2 = o0VarG.b();
                    sb2.append("' for ");
                    sb2.append(strB2);
                    sb2.append(". You must use a \"reference\" type to reference other resources.");
                    throw new XmlPullParserException(sb2.toString());
                }
                objH = Integer.valueOf(i3);
                o0VarG = dVar;
            } else if (o0VarG == o0.o) {
                objH = typedArray.getString(androidx.navigation.common.a.NavArgument_android_defaultValue);
            } else {
                int i4 = typedValue.type;
                if (i4 != 3) {
                    d dVar2 = o0.f11072i;
                    if (i4 != 4) {
                        d dVar3 = o0.b;
                        if (i4 == 5) {
                            o0VarG = com.facebook.appevents.internal.e.f(typedValue, o0VarG, dVar3, string, "dimension");
                            objH = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                        } else if (i4 == 18) {
                            o0VarG = com.facebook.appevents.internal.e.f(typedValue, o0VarG, o0.f11075l, string, "boolean");
                            objH = Boolean.valueOf(typedValue.data != 0);
                        } else {
                            if (i4 < 16 || i4 > 31) {
                                throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                            }
                            if (o0VarG == dVar2) {
                                o0VarG = com.facebook.appevents.internal.e.f(typedValue, o0VarG, dVar2, string, "float");
                                objH = Float.valueOf(typedValue.data);
                            } else {
                                o0VarG = com.facebook.appevents.internal.e.f(typedValue, o0VarG, dVar3, string, "integer");
                                objH = Integer.valueOf(typedValue.data);
                            }
                        }
                    } else {
                        o0VarG = com.facebook.appevents.internal.e.f(typedValue, o0VarG, dVar2, string, "float");
                        objH = Float.valueOf(typedValue.getFloat());
                    }
                } else {
                    String string2 = typedValue.string.toString();
                    if (o0VarG == null) {
                        o0VarG = com.moengage.core.internal.utils.a.u(string2);
                    }
                    objH = o0VarG.h(string2);
                }
            }
        }
        if (objH != null) {
            iVar.f(objH);
        }
        if (o0VarG != null) {
            iVar.h(o0VarG);
        }
        return iVar.b();
    }

    public final a0 a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i2) throws XmlPullParserException, IOException {
        int depth;
        Context context;
        androidx.navigation.internal.j jVar;
        String name = xmlResourceParser.getName();
        name.getClass();
        a0 a0VarA = this.b.b(name).a();
        Context context2 = this.f10955a;
        a0VarA.h(context2, attributeSet);
        androidx.navigation.internal.j jVar2 = a0VarA.b;
        int i3 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == i3 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if ("argument".equals(name2)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, androidx.navigation.common.a.NavArgument);
                    typedArrayObtainAttributes.getClass();
                    String string = typedArrayObtainAttributes.getString(androidx.navigation.common.a.NavArgument_android_name);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    j jVarC = c(typedArrayObtainAttributes, resources, i2);
                    jVar2.getClass();
                    jVar2.f11040d.put(string, jVarC);
                    typedArrayObtainAttributes.recycle();
                } else if ("deepLink".equals(name2)) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, androidx.navigation.common.a.NavDeepLink);
                    typedArrayObtainAttributes2.getClass();
                    String string2 = typedArrayObtainAttributes2.getString(androidx.navigation.common.a.NavDeepLink_uri);
                    String string3 = typedArrayObtainAttributes2.getString(androidx.navigation.common.a.NavDeepLink_action);
                    String string4 = typedArrayObtainAttributes2.getString(androidx.navigation.common.a.NavDeepLink_mimeType);
                    if ((string2 == null || string2.length() == 0) && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
                        throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                    }
                    v vVar = new v();
                    int i4 = i3;
                    if (string2 != null) {
                        String packageName = context2.getPackageName();
                        packageName.getClass();
                        vVar.e(kotlin.text.x.t(string2, "${applicationId}", packageName, false));
                    }
                    if (string3 != null && string3.length() != 0) {
                        String packageName2 = context2.getPackageName();
                        packageName2.getClass();
                        vVar.c(kotlin.text.x.t(string3, "${applicationId}", packageName2, false));
                    }
                    if (string4 != null) {
                        String packageName3 = context2.getPackageName();
                        packageName3.getClass();
                        vVar.d(kotlin.text.x.t(string4, "${applicationId}", packageName3, false));
                    }
                    x xVarA = vVar.a();
                    jVar2.getClass();
                    ArrayList arrayListC = in.swiggy.android.menu.header.s.C(jVar2.f11040d, new o1(xVarA, 24));
                    if (!arrayListC.isEmpty()) {
                        d2.p("Deep link ", xVarA.k(), " can't be used to open destination ", jVar2.f11038a, ".\nFollowing required arguments are missing: ", arrayListC);
                        return null;
                    }
                    jVar2.f11039c.add(xVarA);
                    typedArrayObtainAttributes2.recycle();
                    i3 = i4;
                } else {
                    int i5 = i3;
                    if ("action".equals(name2)) {
                        int[] iArr = androidx.navigation.common.a.NavAction;
                        iArr.getClass();
                        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.a.NavAction_android_id, 0);
                        f fVar = new f(typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.a.NavAction_destination, 0));
                        fVar.b = new h0(typedArrayObtainStyledAttributes.getBoolean(androidx.navigation.common.a.NavAction_launchSingleTop, false), typedArrayObtainStyledAttributes.getBoolean(androidx.navigation.common.a.NavAction_restoreState, false), typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.a.NavAction_popUpTo, -1), typedArrayObtainStyledAttributes.getBoolean(androidx.navigation.common.a.NavAction_popUpToInclusive, false), typedArrayObtainStyledAttributes.getBoolean(androidx.navigation.common.a.NavAction_popUpToSaveState, false), typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.a.NavAction_enterAnim, -1), typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.a.NavAction_exitAnim, -1), typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.a.NavAction_popEnterAnim, -1), typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.common.a.NavAction_popExitAnim, -1));
                        kotlin.collections.p0.c();
                        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        int depth3 = xmlResourceParser.getDepth() + 1;
                        while (true) {
                            int next2 = xmlResourceParser.next();
                            context = context2;
                            if (next2 == i5) {
                                jVar = jVar2;
                                break;
                            }
                            int depth4 = xmlResourceParser.getDepth();
                            jVar = jVar2;
                            if (depth4 < depth3 && next2 == 3) {
                                break;
                            }
                            if (next2 == 2 && depth4 <= depth3 && "argument".equals(xmlResourceParser.getName())) {
                                TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSet, androidx.navigation.common.a.NavArgument);
                                typedArrayObtainAttributes3.getClass();
                                String string5 = typedArrayObtainAttributes3.getString(androidx.navigation.common.a.NavArgument_android_name);
                                if (string5 == null) {
                                    throw new XmlPullParserException("Arguments must have a name");
                                }
                                j jVarC2 = c(typedArrayObtainAttributes3, resources, i2);
                                if (jVarC2.b()) {
                                    jVarC2.c(bundleG, string5);
                                }
                                typedArrayObtainAttributes3.recycle();
                            }
                            context2 = context;
                            jVar2 = jVar;
                            i5 = 1;
                        }
                        if (!bundleG.isEmpty()) {
                            fVar.f10953c = bundleG;
                        }
                        if (a0VarA instanceof a) {
                            throw new UnsupportedOperationException("Cannot add action " + resourceId + " to " + a0VarA + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                        }
                        if (resourceId == 0) {
                            com.google.gson.internal.c.t("Cannot have an action with actionId 0");
                            return null;
                        }
                        a0VarA.f10946e.d(resourceId, fVar);
                        typedArrayObtainStyledAttributes.recycle();
                    } else {
                        context = context2;
                        jVar = jVar2;
                        if ("include".equals(name2) && (a0VarA instanceof c0)) {
                            TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, v0.NavInclude);
                            typedArrayObtainAttributes4.getClass();
                            ((c0) a0VarA).i(b(typedArrayObtainAttributes4.getResourceId(v0.NavInclude_graph, 0)));
                            typedArrayObtainAttributes4.recycle();
                        } else if (a0VarA instanceof c0) {
                            ((c0) a0VarA).i(a(resources, xmlResourceParser, attributeSet, i2));
                        }
                    }
                    context2 = context;
                    jVar2 = jVar;
                    i3 = 1;
                }
            }
        }
        return a0VarA;
    }

    public final c0 b(int i2) {
        int next;
        Resources resources = this.f10955a.getResources();
        XmlResourceParser xml = resources.getXml(i2);
        xml.getClass();
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e2) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i2) + " line " + xml.getLineNumber(), e2);
                }
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        attributeSetAsAttributeSet.getClass();
        a0 a0VarA = a(resources, xml, attributeSetAsAttributeSet, i2);
        if (a0VarA instanceof c0) {
            c0 c0Var = (c0) a0VarA;
            xml.close();
            return c0Var;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
