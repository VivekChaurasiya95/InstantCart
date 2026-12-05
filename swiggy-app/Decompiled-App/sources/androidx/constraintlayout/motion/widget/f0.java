package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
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
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9318a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f9322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.constraintlayout.widget.l f9323g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9327k;
    public final Context o;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9319c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9320d = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9324h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9325i = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9328l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f9329m = null;
    public int n = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;

    /* JADX WARN: Code duplicated, block: B:36:0x0097 A[Catch: IOException -> 0x0043, XmlPullParserException -> 0x0046, TryCatch #2 {IOException -> 0x0043, XmlPullParserException -> 0x0046, blocks: (B:3:0x0028, B:37:0x00ca, B:11:0x0037, B:18:0x0049, B:19:0x0051, B:36:0x0097, B:21:0x0055, B:26:0x0066, B:24:0x005e, B:27:0x006e, B:29:0x0074, B:30:0x0078, B:32:0x0080, B:33:0x0088, B:35:0x0090), top: B:42:0x0028 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0097, please report this as an issue */
    public f0(Context context, XmlResourceParser xmlResourceParser) {
        this.o = context;
        try {
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                Log.e("ViewTransition", in.swiggy.android.widgetlist.menufooter.di.a.v() + " unknown tag " + name);
                                StringBuilder sb = new StringBuilder();
                                sb.append(".xml:");
                                sb.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb.toString());
                            } else {
                                this.f9323g = androidx.constraintlayout.widget.q.d(context, xmlResourceParser);
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                Log.e("ViewTransition", in.swiggy.android.widgetlist.menufooter.di.a.v() + " unknown tag " + name);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(".xml:");
                                sb2.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb2.toString());
                            } else {
                                this.f9322f = new g(context, xmlResourceParser);
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                Log.e("ViewTransition", in.swiggy.android.widgetlist.menufooter.di.a.v() + " unknown tag " + name);
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(".xml:");
                                sb3.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb3.toString());
                            } else {
                                d(context, xmlResourceParser);
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                Log.e("ViewTransition", in.swiggy.android.widgetlist.menufooter.di.a.v() + " unknown tag " + name);
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(".xml:");
                                sb4.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb4.toString());
                            } else {
                                androidx.constraintlayout.widget.a.d(context, xmlResourceParser, this.f9323g.f9493g);
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                Log.e("ViewTransition", in.swiggy.android.widgetlist.menufooter.di.a.v() + " unknown tag " + name);
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(".xml:");
                                sb5.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb5.toString());
                            } else {
                                androidx.constraintlayout.widget.a.d(context, xmlResourceParser, this.f9323g.f9493g);
                            }
                            break;
                        default:
                            Log.e("ViewTransition", in.swiggy.android.widgetlist.menufooter.di.a.v() + " unknown tag " + name);
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(".xml:");
                            sb6.append(xmlResourceParser.getLineNumber());
                            Log.e("ViewTransition", sb6.toString());
                            break;
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e2) {
            Log.e("ViewTransition", "Error parsing XML resource", e2);
        } catch (XmlPullParserException e3) {
            Log.e("ViewTransition", "Error parsing XML resource", e3);
        }
    }

    public final void a(f2 f2Var, MotionLayout motionLayout, int i2, androidx.constraintlayout.widget.q qVar, View... viewArr) {
        Interpolator interpolatorLoadInterpolator;
        Interpolator oVar;
        if (this.f9319c) {
            return;
        }
        int i3 = this.f9321e;
        g gVar = this.f9322f;
        int i4 = 0;
        if (i3 != 2) {
            androidx.constraintlayout.widget.l lVar = this.f9323g;
            if (i3 == 1) {
                int[] constraintSetIds = motionLayout.getConstraintSetIds();
                int i5 = 0;
                while (i5 < constraintSetIds.length) {
                    int i6 = constraintSetIds[i5];
                    if (i6 != i2) {
                        androidx.constraintlayout.widget.q qVarW = motionLayout.w(i6);
                        int length = viewArr.length;
                        for (int i7 = i4; i7 < length; i7++) {
                            androidx.constraintlayout.widget.l lVarO = qVarW.o(viewArr[i7].getId());
                            if (lVar != null) {
                                androidx.constraintlayout.widget.k kVar = lVar.f9494h;
                                if (kVar != null) {
                                    kVar.e(lVarO);
                                }
                                lVarO.f9493g.putAll(lVar.f9493g);
                            }
                        }
                    }
                    i5++;
                    i4 = 0;
                }
            }
            androidx.constraintlayout.widget.q qVar2 = new androidx.constraintlayout.widget.q();
            HashMap map = qVar2.f9543g;
            map.clear();
            for (Integer num : qVar.f9543g.keySet()) {
                androidx.constraintlayout.widget.l lVar2 = (androidx.constraintlayout.widget.l) qVar.f9543g.get(num);
                if (lVar2 != null) {
                    map.put(num, lVar2.clone());
                }
            }
            for (View view : viewArr) {
                androidx.constraintlayout.widget.l lVarO2 = qVar2.o(view.getId());
                if (lVar != null) {
                    androidx.constraintlayout.widget.k kVar2 = lVar.f9494h;
                    if (kVar2 != null) {
                        kVar2.e(lVarO2);
                    }
                    lVarO2.f9493g.putAll(lVar.f9493g);
                }
            }
            motionLayout.G(i2, qVar2);
            motionLayout.G(androidx.constraintlayout.widget.t.view_transition, qVar);
            motionLayout.setState(androidx.constraintlayout.widget.t.view_transition, -1, -1);
            a0 a0Var = new a0(motionLayout.f9234a, androidx.constraintlayout.widget.t.view_transition, i2);
            for (View view2 : viewArr) {
                int i8 = this.f9324h;
                if (i8 != -1) {
                    a0Var.f9252h = Math.max(i8, 8);
                }
                a0Var.p = this.f9320d;
                int i9 = this.f9328l;
                String str = this.f9329m;
                int i10 = this.n;
                a0Var.f9249e = i9;
                a0Var.f9250f = str;
                a0Var.f9251g = i10;
                int id = view2.getId();
                if (gVar != null) {
                    ArrayList arrayList = (ArrayList) gVar.f9330a.get(-1);
                    g gVar2 = new g();
                    gVar2.f9330a = new HashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        b bVarB = ((b) it.next()).clone();
                        bVarB.b = id;
                        gVar2.b(bVarB);
                    }
                    a0Var.f9255k.add(gVar2);
                }
            }
            motionLayout.setTransition(a0Var);
            androidx.appcompat.app.q qVar3 = new androidx.appcompat.app.q(26, this, viewArr);
            motionLayout.q(1.0f);
            motionLayout.p0 = qVar3;
            return;
        }
        View view3 = viewArr[0];
        p pVar = new p(view3);
        y yVar = pVar.f9378f;
        float alpha = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        yVar.f9414c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        yVar.f9415d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        pVar.H = true;
        yVar.d(view3.getX(), view3.getY(), view3.getWidth(), view3.getHeight());
        pVar.f9379g.d(view3.getX(), view3.getY(), view3.getWidth(), view3.getHeight());
        n nVar = pVar.f9380h;
        nVar.getClass();
        view3.getX();
        view3.getY();
        view3.getWidth();
        view3.getHeight();
        nVar.f9362c = view3.getVisibility();
        nVar.f9364e = view3.getVisibility() != 0 ? 0.0f : view3.getAlpha();
        nVar.f9365f = view3.getElevation();
        nVar.f9366g = view3.getRotation();
        nVar.f9367h = view3.getRotationX();
        nVar.f9361a = view3.getRotationY();
        nVar.f9368i = view3.getScaleX();
        nVar.f9369j = view3.getScaleY();
        nVar.f9370k = view3.getPivotX();
        nVar.f9371l = view3.getPivotY();
        nVar.f9372m = view3.getTranslationX();
        nVar.n = view3.getTranslationY();
        nVar.o = view3.getTranslationZ();
        n nVar2 = pVar.f9381i;
        nVar2.getClass();
        view3.getX();
        view3.getY();
        view3.getWidth();
        view3.getHeight();
        nVar2.f9362c = view3.getVisibility();
        if (view3.getVisibility() == 0) {
            alpha = view3.getAlpha();
        }
        nVar2.f9364e = alpha;
        nVar2.f9365f = view3.getElevation();
        nVar2.f9366g = view3.getRotation();
        nVar2.f9367h = view3.getRotationX();
        nVar2.f9361a = view3.getRotationY();
        nVar2.f9368i = view3.getScaleX();
        nVar2.f9369j = view3.getScaleY();
        nVar2.f9370k = view3.getPivotX();
        nVar2.f9371l = view3.getPivotY();
        nVar2.f9372m = view3.getTranslationX();
        nVar2.n = view3.getTranslationY();
        nVar2.o = view3.getTranslationZ();
        ArrayList arrayList2 = (ArrayList) gVar.f9330a.get(-1);
        if (arrayList2 != null) {
            pVar.w.addAll(arrayList2);
        }
        pVar.g(motionLayout.getWidth(), motionLayout.getHeight(), System.nanoTime());
        int i11 = this.f9324h;
        int i12 = this.f9325i;
        int i13 = this.b;
        Context context = motionLayout.getContext();
        int i14 = this.f9328l;
        if (i14 != -2) {
            if (i14 == -1) {
                oVar = new o(androidx.constraintlayout.core.motion.utils.e.d(this.f9329m), 2);
            } else if (i14 == 0) {
                interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
            } else if (i14 == 1) {
                interpolatorLoadInterpolator = new AccelerateInterpolator();
            } else if (i14 == 2) {
                interpolatorLoadInterpolator = new DecelerateInterpolator();
            } else if (i14 == 4) {
                interpolatorLoadInterpolator = new BounceInterpolator();
            } else if (i14 != 5) {
                interpolatorLoadInterpolator = i14 != 6 ? null : new AnticipateInterpolator();
            } else {
                interpolatorLoadInterpolator = new OvershootInterpolator();
            }
            new e0(f2Var, pVar, i11, i12, i13, oVar, this.p, this.q);
        }
        interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, this.n);
        oVar = interpolatorLoadInterpolator;
        new e0(f2Var, pVar, i11, i12, i13, oVar, this.p, this.q);
    }

    public final boolean b(View view) {
        int i2 = this.r;
        boolean z = i2 == -1 || view.getTag(i2) != null;
        int i3 = this.s;
        return z && (i3 == -1 || view.getTag(i3) == null);
    }

    public final boolean c(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f9326j == -1 && this.f9327k == null) || !b(view)) {
            return false;
        }
        if (view.getId() == this.f9326j) {
            return true;
        }
        return this.f9327k != null && (view.getLayoutParams() instanceof androidx.constraintlayout.widget.e) && (str = ((androidx.constraintlayout.widget.e) view.getLayoutParams()).Y) != null && str.matches(this.f9327k);
    }

    public final void d(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.u.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == androidx.constraintlayout.widget.u.ViewTransition_android_id) {
                this.f9318a = typedArrayObtainStyledAttributes.getResourceId(index, this.f9318a);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_motionTarget) {
                if (MotionLayout.C1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f9326j);
                    this.f9326j = resourceId;
                    if (resourceId == -1) {
                        this.f9327k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f9327k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f9326j = typedArrayObtainStyledAttributes.getResourceId(index, this.f9326j);
                }
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_onStateTransition) {
                this.b = typedArrayObtainStyledAttributes.getInt(index, this.b);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_transitionDisable) {
                this.f9319c = typedArrayObtainStyledAttributes.getBoolean(index, this.f9319c);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_pathMotionArc) {
                this.f9320d = typedArrayObtainStyledAttributes.getInt(index, this.f9320d);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_duration) {
                this.f9324h = typedArrayObtainStyledAttributes.getInt(index, this.f9324h);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_upDuration) {
                this.f9325i = typedArrayObtainStyledAttributes.getInt(index, this.f9325i);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_viewTransitionMode) {
                this.f9321e = typedArrayObtainStyledAttributes.getInt(index, this.f9321e);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_motionInterpolator) {
                int i3 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i3 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f9328l = -2;
                    }
                } else if (i3 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f9329m = string;
                    if (string == null || string.indexOf(RemoteSettings.FORWARD_SLASH_STRING) <= 0) {
                        this.f9328l = -1;
                    } else {
                        this.n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f9328l = -2;
                    }
                } else {
                    this.f9328l = typedArrayObtainStyledAttributes.getInteger(index, this.f9328l);
                }
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_setsTag) {
                this.p = typedArrayObtainStyledAttributes.getResourceId(index, this.p);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_clearsTag) {
                this.q = typedArrayObtainStyledAttributes.getResourceId(index, this.q);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_ifTagSet) {
                this.r = typedArrayObtainStyledAttributes.getResourceId(index, this.r);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_ifTagNotSet) {
                this.s = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_SharedValueId) {
                this.u = typedArrayObtainStyledAttributes.getResourceId(index, this.u);
            } else if (index == androidx.constraintlayout.widget.u.ViewTransition_SharedValue) {
                this.t = typedArrayObtainStyledAttributes.getInteger(index, this.t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String toString() {
        return "ViewTransition(" + in.swiggy.android.widgetlist.menufooter.di.a.x(this.o, this.f9318a) + ")";
    }
}
