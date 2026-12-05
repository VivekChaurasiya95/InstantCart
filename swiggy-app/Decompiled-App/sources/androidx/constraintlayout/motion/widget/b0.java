package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.camera.camera2.internal.f2;
import androidx.compose.foundation.gestures.k0;
import androidx.constraintlayout.widget.Barrier;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MotionLayout f9261a;
    public final k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a0 f9262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f9263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f9264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f9265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f9266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f9267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseIntArray f9268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MotionEvent f9271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9272m;
    public boolean n;
    public v o;
    public boolean p;
    public final f2 q;
    public float r;
    public float s;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public b0(Context context, MotionLayout motionLayout, int i2) {
        this.b = null;
        this.f9262c = null;
        ArrayList arrayList = new ArrayList();
        this.f9263d = arrayList;
        this.f9264e = null;
        this.f9265f = new ArrayList();
        this.f9266g = new SparseArray();
        this.f9267h = new HashMap();
        this.f9268i = new SparseIntArray();
        this.f9269j = in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST;
        this.f9270k = 0;
        this.f9272m = false;
        this.n = false;
        this.f9261a = motionLayout;
        f2 f2Var = new f2();
        f2Var.b = new ArrayList();
        f2Var.f1069d = "ViewTransitionController";
        f2Var.f1071f = new ArrayList();
        f2Var.f1067a = motionLayout;
        this.q = f2Var;
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            a0 a0Var = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                h(context, xml);
                            }
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                g gVar = new g(context, xml);
                                if (a0Var != null) {
                                    a0Var.f9255k.add(gVar);
                                }
                            }
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                j(context, xml);
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                f0 f0Var = new f0(context, xml);
                                f2 f2Var2 = this.q;
                                ((ArrayList) f2Var2.b).add(f0Var);
                                f2Var2.f1068c = null;
                                int i3 = f0Var.b;
                                if (i3 == 4) {
                                    f2.X(f0Var);
                                } else if (i3 == 5) {
                                    f2.X(f0Var);
                                }
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                a0Var = new a0(this, context, xml);
                                boolean z = a0Var.b;
                                arrayList.add(a0Var);
                                if (this.f9262c == null && !z) {
                                    this.f9262c = a0Var;
                                    d0 d0Var = a0Var.f9256l;
                                    if (d0Var != null) {
                                        d0Var.c(this.p);
                                    }
                                }
                                if (z) {
                                    if (a0Var.f9247c == -1) {
                                        this.f9264e = a0Var;
                                    } else {
                                        this.f9265f.add(a0Var);
                                    }
                                    arrayList.remove(a0Var);
                                }
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick") && a0Var != null && !motionLayout.isInEditMode()) {
                                a0Var.f9257m.add(new z(context, a0Var, xml));
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (a0Var == null) {
                                    Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i2) + ".xml:" + xml.getLineNumber() + ")");
                                }
                                if (a0Var != null) {
                                    a0Var.f9256l = new d0(context, motionLayout, xml);
                                }
                            }
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                k(context, xml);
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.b = new k0(context, xml);
                            }
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                j(context, xml);
                            }
                            break;
                    }
                }
            }
        } catch (IOException e2) {
            Log.e("MotionScene", "Error parsing resource: " + i2, e2);
        } catch (XmlPullParserException e3) {
            Log.e("MotionScene", "Error parsing resource: " + i2, e3);
        }
        this.f9266g.put(androidx.constraintlayout.widget.t.motion_base, new androidx.constraintlayout.widget.q());
        this.f9267h.put("motion_base", Integer.valueOf(androidx.constraintlayout.widget.t.motion_base));
    }

    public static int c(Context context, String str) {
        int identifier;
        if (str.contains(RemoteSettings.FORWARD_SLASH_STRING)) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    public final boolean a(int i2, MotionLayout motionLayout) {
        a0 a0Var;
        if (this.o != null) {
            return false;
        }
        for (a0 a0Var2 : this.f9263d) {
            int i3 = a0Var2.n;
            if (i3 != 0 && ((a0Var = this.f9262c) != a0Var2 || (a0Var.r & 2) == 0)) {
                if (i2 == a0Var2.f9248d && (i3 == 4 || i3 == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(a0Var2);
                    if (a0Var2.n == 4) {
                        motionLayout.E();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        return true;
                    }
                    motionLayout.setProgress(1.0f);
                    motionLayout.s(true);
                    motionLayout.setState(MotionLayout.TransitionState.SETUP);
                    motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    motionLayout.setState(transitionState);
                    motionLayout.z();
                    return true;
                }
                if (i2 == a0Var2.f9247c && (i3 == 3 || i3 == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(a0Var2);
                    if (a0Var2.n == 3) {
                        motionLayout.q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        return true;
                    }
                    motionLayout.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    motionLayout.s(true);
                    motionLayout.setState(MotionLayout.TransitionState.SETUP);
                    motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    motionLayout.setState(transitionState2);
                    motionLayout.z();
                    return true;
                }
            }
        }
        return false;
    }

    public final androidx.constraintlayout.widget.q b(int i2) {
        int iM;
        k0 k0Var = this.b;
        if (k0Var != null && (iM = k0Var.m(i2)) != -1) {
            i2 = iM;
        }
        SparseArray sparseArray = this.f9266g;
        if (sparseArray.get(i2) != null) {
            return (androidx.constraintlayout.widget.q) sparseArray.get(i2);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + in.swiggy.android.widgetlist.menufooter.di.a.x(this.f9261a.getContext(), i2) + " In MotionScene");
        return (androidx.constraintlayout.widget.q) sparseArray.get(sparseArray.keyAt(0));
    }

    public final Interpolator d() {
        a0 a0Var = this.f9262c;
        int i2 = a0Var.f9249e;
        if (i2 == -2) {
            return AnimationUtils.loadInterpolator(this.f9261a.getContext(), this.f9262c.f9251g);
        }
        if (i2 == -1) {
            return new o(androidx.constraintlayout.core.motion.utils.e.d(a0Var.f9250f), 1);
        }
        if (i2 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i2 == 1) {
            return new AccelerateInterpolator();
        }
        if (i2 == 2) {
            return new DecelerateInterpolator();
        }
        if (i2 == 4) {
            return new BounceInterpolator();
        }
        if (i2 == 5) {
            return new OvershootInterpolator();
        }
        if (i2 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public final void e(p pVar) {
        a0 a0Var = this.f9262c;
        if (a0Var != null) {
            Iterator it = a0Var.f9255k.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(pVar);
            }
        } else {
            a0 a0Var2 = this.f9264e;
            if (a0Var2 != null) {
                Iterator it2 = a0Var2.f9255k.iterator();
                while (it2.hasNext()) {
                    ((g) it2.next()).a(pVar);
                }
            }
        }
    }

    public final float f() {
        d0 d0Var;
        a0 a0Var = this.f9262c;
        return (a0Var == null || (d0Var = a0Var.f9256l) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : d0Var.t;
    }

    public final int g() {
        a0 a0Var = this.f9262c;
        if (a0Var == null) {
            return -1;
        }
        return a0Var.f9248d;
    }

    public final int h(Context context, XmlResourceParser xmlResourceParser) {
        androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
        qVar.f9542f = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iC = -1;
        int iC2 = -1;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlResourceParser.getAttributeName(i2);
            String attributeValue = xmlResourceParser.getAttributeValue(i2);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iC2 = c(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        qVar.f9540d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                qVar.f9540d = 4;
                                break;
                            case "left":
                                qVar.f9540d = 2;
                                break;
                            case "none":
                                qVar.f9540d = 0;
                                break;
                            case "right":
                                qVar.f9540d = 1;
                                break;
                            case "x_right":
                                qVar.f9540d = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iC = c(context, attributeValue);
                    int iIndexOf = attributeValue.indexOf(47);
                    if (iIndexOf >= 0) {
                        attributeValue = attributeValue.substring(iIndexOf + 1);
                    }
                    this.f9267h.put(attributeValue, Integer.valueOf(iC));
                    qVar.f9538a = in.swiggy.android.widgetlist.menufooter.di.a.x(context, iC);
                    break;
                case "stateLabels":
                    qVar.f9539c = attributeValue.split(",");
                    int i3 = 0;
                    while (true) {
                        String[] strArr = qVar.f9539c;
                        if (i3 < strArr.length) {
                            strArr[i3] = strArr[i3].trim();
                            i3++;
                        }
                    }
                    break;
            }
        }
        if (iC != -1) {
            int i4 = this.f9261a.u;
            qVar.q(context, xmlResourceParser);
            if (iC2 != -1) {
                this.f9268i.put(iC, iC2);
            }
            this.f9266g.put(iC, qVar);
        }
        return iC;
    }

    public final int i(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return h(context, xml);
                }
            }
            return -1;
        } catch (IOException e2) {
            Log.e("MotionScene", "Error parsing resource: " + i2, e2);
            return -1;
        } catch (XmlPullParserException e3) {
            Log.e("MotionScene", "Error parsing resource: " + i2, e3);
            return -1;
        }
    }

    public final void j(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.u.include);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == androidx.constraintlayout.widget.u.include_constraintSet) {
                i(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.u.MotionScene);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == androidx.constraintlayout.widget.u.MotionScene_defaultDuration) {
                int i3 = typedArrayObtainStyledAttributes.getInt(index, this.f9269j);
                this.f9269j = i3;
                if (i3 < 8) {
                    this.f9269j = 8;
                }
            } else if (index == androidx.constraintlayout.widget.u.MotionScene_layoutDuringTransition) {
                this.f9270k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l(int i2, MotionLayout motionLayout) {
        SparseArray sparseArray = this.f9266g;
        androidx.constraintlayout.widget.q qVar = (androidx.constraintlayout.widget.q) sparseArray.get(i2);
        String str = qVar.f9538a;
        HashMap map = qVar.f9543g;
        qVar.b = str;
        int i3 = this.f9268i.get(i2);
        if (i3 > 0) {
            l(i3, motionLayout);
            androidx.constraintlayout.widget.q qVar2 = (androidx.constraintlayout.widget.q) sparseArray.get(i3);
            if (qVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + in.swiggy.android.widgetlist.menufooter.di.a.x(this.f9261a.getContext(), i3));
                return;
            }
            HashMap map2 = qVar2.f9543g;
            qVar.b += RemoteSettings.FORWARD_SLASH_STRING + qVar2.b;
            for (Integer num : map2.keySet()) {
                num.getClass();
                androidx.constraintlayout.widget.l lVar = (androidx.constraintlayout.widget.l) map2.get(num);
                if (!map.containsKey(num)) {
                    map.put(num, new androidx.constraintlayout.widget.l());
                }
                androidx.constraintlayout.widget.l lVar2 = (androidx.constraintlayout.widget.l) map.get(num);
                if (lVar2 != null) {
                    androidx.constraintlayout.widget.m mVar = lVar2.f9491e;
                    if (!mVar.b) {
                        mVar.a(lVar.f9491e);
                    }
                    androidx.constraintlayout.widget.o oVar = lVar2.f9489c;
                    if (!oVar.f9519a) {
                        androidx.constraintlayout.widget.o oVar2 = lVar.f9489c;
                        oVar.f9519a = oVar2.f9519a;
                        oVar.b = oVar2.b;
                        oVar.f9521d = oVar2.f9521d;
                        oVar.f9522e = oVar2.f9522e;
                        oVar.f9520c = oVar2.f9520c;
                    }
                    androidx.constraintlayout.widget.p pVar = lVar2.f9492f;
                    if (!pVar.f9523a) {
                        pVar.a(lVar.f9492f);
                    }
                    androidx.constraintlayout.widget.n nVar = lVar2.f9490d;
                    if (!nVar.f9507a) {
                        nVar.a(lVar.f9490d);
                    }
                    for (String str2 : lVar.f9493g.keySet()) {
                        if (!lVar2.f9493g.containsKey(str2)) {
                            lVar2.f9493g.put(str2, (androidx.constraintlayout.widget.a) lVar.f9493g.get(str2));
                        }
                    }
                }
            }
        } else {
            qVar.b = androidx.camera.camera2.internal.l.v(new StringBuilder(), qVar.b, "  layout");
            int childCount = motionLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = motionLayout.getChildAt(i4);
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) childAt.getLayoutParams();
                int id = childAt.getId();
                if (qVar.f9542f && id == -1) {
                    kotlinx.io.a.s("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (!map.containsKey(Integer.valueOf(id))) {
                    map.put(Integer.valueOf(id), new androidx.constraintlayout.widget.l());
                }
                androidx.constraintlayout.widget.l lVar3 = (androidx.constraintlayout.widget.l) map.get(Integer.valueOf(id));
                if (lVar3 != null) {
                    androidx.constraintlayout.widget.o oVar3 = lVar3.f9489c;
                    androidx.constraintlayout.widget.m mVar2 = lVar3.f9491e;
                    androidx.constraintlayout.widget.p pVar2 = lVar3.f9492f;
                    if (!mVar2.b) {
                        androidx.constraintlayout.widget.l.a(lVar3, id, eVar);
                        if (childAt instanceof androidx.constraintlayout.widget.b) {
                            mVar2.j0 = ((androidx.constraintlayout.widget.b) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                mVar2.o0 = barrier.getAllowsGoneWidget();
                                mVar2.g0 = barrier.getType();
                                mVar2.h0 = barrier.getMargin();
                            }
                        }
                        mVar2.b = true;
                    }
                    if (!oVar3.f9519a) {
                        oVar3.b = childAt.getVisibility();
                        oVar3.f9521d = childAt.getAlpha();
                        oVar3.f9519a = true;
                    }
                    if (!pVar2.f9523a) {
                        pVar2.f9523a = true;
                        pVar2.b = childAt.getRotation();
                        pVar2.f9524c = childAt.getRotationX();
                        pVar2.f9525d = childAt.getRotationY();
                        pVar2.f9526e = childAt.getScaleX();
                        pVar2.f9527f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || pivotY != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            pVar2.f9528g = pivotX;
                            pVar2.f9529h = pivotY;
                        }
                        pVar2.f9531j = childAt.getTranslationX();
                        pVar2.f9532k = childAt.getTranslationY();
                        pVar2.f9533l = childAt.getTranslationZ();
                        if (pVar2.f9534m) {
                            pVar2.n = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (androidx.constraintlayout.widget.l lVar4 : map.values()) {
            if (lVar4.f9494h != null) {
                if (lVar4.b == null) {
                    lVar4.f9494h.e(qVar.o(lVar4.f9488a));
                } else {
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        androidx.constraintlayout.widget.l lVarO = qVar.o(((Integer) it.next()).intValue());
                        String str3 = lVarO.f9491e.l0;
                        if (str3 != null && lVar4.b.matches(str3)) {
                            lVar4.f9494h.e(lVarO);
                            lVarO.f9493g.putAll((HashMap) lVar4.f9493g.clone());
                        }
                    }
                }
            }
        }
    }

    public final void m(MotionLayout motionLayout) {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f9266g;
            if (i2 >= sparseArray.size()) {
                return;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            SparseIntArray sparseIntArray = this.f9268i;
            int i3 = sparseIntArray.get(iKeyAt);
            int size = sparseIntArray.size();
            while (i3 > 0) {
                if (i3 != iKeyAt) {
                    int i4 = size - 1;
                    if (size >= 0) {
                        i3 = sparseIntArray.get(i3);
                        size = i4;
                    }
                }
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            l(iKeyAt, motionLayout);
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0031  */
    /* JADX WARN: Code duplicated, block: B:32:0x004b  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public final void n(int i2, int i3) {
        int iM;
        int iM2;
        a0 a0Var;
        ArrayList arrayList;
        Iterator it;
        a0 a0Var2;
        a0 a0Var3;
        a0 a0Var4;
        int i4;
        d0 d0Var;
        k0 k0Var = this.b;
        if (k0Var != null) {
            iM = k0Var.m(i2);
            if (iM == -1) {
                iM = i2;
            }
            iM2 = k0Var.m(i3);
            if (iM2 == -1) {
            }
            a0Var = this.f9262c;
            if (a0Var == null && a0Var.f9247c == i3 && a0Var.f9248d == i2) {
                return;
            }
            arrayList = this.f9263d;
            it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    a0Var2 = this.f9264e;
                    for (a0 a0Var5 : this.f9265f) {
                        if (a0Var5.f9247c == i3) {
                            a0Var2 = a0Var5;
                        }
                    }
                    a0Var3 = new a0(this, a0Var2);
                    a0Var3.f9248d = iM;
                    a0Var3.f9247c = iM2;
                    if (iM != -1) {
                        arrayList.add(a0Var3);
                    }
                    this.f9262c = a0Var3;
                    return;
                }
                a0Var4 = (a0) it.next();
                i4 = a0Var4.f9247c;
                if ((i4 != iM2 && a0Var4.f9248d == iM) || (i4 == i3 && a0Var4.f9248d == i2)) {
                    break;
                }
            }
            this.f9262c = a0Var4;
            d0Var = a0Var4.f9256l;
            if (d0Var != null) {
                d0Var.c(this.p);
            }
        }
        iM = i2;
        iM2 = i3;
        a0Var = this.f9262c;
        if (a0Var == null) {
        }
        arrayList = this.f9263d;
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                a0Var2 = this.f9264e;
                while (r9.hasNext()) {
                    if (a0Var5.f9247c == i3) {
                        a0Var2 = a0Var5;
                    }
                }
                a0Var3 = new a0(this, a0Var2);
                a0Var3.f9248d = iM;
                a0Var3.f9247c = iM2;
                if (iM != -1) {
                    arrayList.add(a0Var3);
                }
                this.f9262c = a0Var3;
                return;
            }
            a0Var4 = (a0) it.next();
            i4 = a0Var4.f9247c;
            if (i4 != iM2) {
            }
        }
        this.f9262c = a0Var4;
        d0Var = a0Var4.f9256l;
        if (d0Var != null) {
            d0Var.c(this.p);
        }
    }

    public final boolean o() {
        Iterator it = this.f9263d.iterator();
        while (it.hasNext()) {
            if (((a0) it.next()).f9256l != null) {
                return true;
            }
        }
        a0 a0Var = this.f9262c;
        return (a0Var == null || a0Var.f9256l == null) ? false : true;
    }
}
