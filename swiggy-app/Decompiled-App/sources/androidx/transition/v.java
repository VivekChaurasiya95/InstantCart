package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.core.view.e1;
import androidx.core.view.o0;
import androidx.core.view.x0;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v implements Cloneable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f12142k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f12143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t[] f12144m;
    public n v;
    public h w;
    public static final Animator[] y = new Animator[0];
    public static final int[] z = {2, 1, 3, 4};
    public static final n A = new n();
    public static final ThreadLocal B = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12133a = getClass().getName();
    public long b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f12134c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f12135d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f12136e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f12137f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.appcompat.view.f f12138g = new androidx.appcompat.view.f(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.appcompat.view.f f12139h = new androidx.appcompat.view.f(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b0 f12140i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f12141j = z;
    public final ArrayList n = new ArrayList();
    public Animator[] o = y;
    public int p = 0;
    public boolean q = false;
    public boolean r = false;
    public v s = null;
    public ArrayList t = null;
    public ArrayList u = new ArrayList();
    public n x = A;

    public static void c(androidx.appcompat.view.f fVar, View view, d0 d0Var) {
        androidx.collection.g gVar = (androidx.collection.g) fVar.b;
        androidx.collection.g gVar2 = (androidx.collection.g) fVar.f371e;
        SparseArray sparseArray = (SparseArray) fVar.f369c;
        androidx.collection.u uVar = (androidx.collection.u) fVar.f370d;
        gVar.put(view, d0Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = x0.f10008a;
        String strF = o0.f(view);
        if (strF != null) {
            if (gVar2.containsKey(strF)) {
                gVar2.put(strF, null);
            } else {
                gVar2.put(strF, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (uVar.c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    uVar.f(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) uVar.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    uVar.f(itemIdAtPosition, null);
                }
            }
        }
    }

    public static androidx.collection.g p() {
        ThreadLocal threadLocal = B;
        androidx.collection.g gVar = (androidx.collection.g) threadLocal.get();
        if (gVar != null) {
            return gVar;
        }
        androidx.collection.g gVar2 = new androidx.collection.g(0);
        threadLocal.set(gVar2);
        return gVar2;
    }

    public static boolean u(d0 d0Var, d0 d0Var2, String str) {
        Object obj = d0Var.f12085a.get(str);
        Object obj2 = d0Var2.f12085a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A() {
        H();
        androidx.collection.g gVarP = p();
        for (Animator animator : this.u) {
            if (gVarP.containsKey(animator)) {
                H();
                if (animator != null) {
                    animator.addListener(new e1(this, gVarP, false, 2));
                    long j2 = this.f12134c;
                    if (j2 >= 0) {
                        animator.setDuration(j2);
                    }
                    long j3 = this.b;
                    if (j3 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j3);
                    }
                    TimeInterpolator timeInterpolator = this.f12135d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new androidx.appcompat.widget.c(this, 1));
                    animator.start();
                }
            }
        }
        this.u.clear();
        m();
    }

    public void B(long j2) {
        this.f12134c = j2;
    }

    public void C(h hVar) {
        this.w = hVar;
    }

    public void D(TimeInterpolator timeInterpolator) {
        this.f12135d = timeInterpolator;
    }

    public void E(n nVar) {
        if (nVar == null) {
            this.x = A;
        } else {
            this.x = nVar;
        }
    }

    public void F(n nVar) {
        this.v = nVar;
    }

    public void G(long j2) {
        this.b = j2;
    }

    public final void H() {
        if (this.p == 0) {
            v(this, u.Q0);
            this.r = false;
        }
        this.p++;
    }

    public String I(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        if (this.f12134c != -1) {
            sb.append("dur(");
            sb.append(this.f12134c);
            sb.append(") ");
        }
        if (this.b != -1) {
            sb.append("dly(");
            sb.append(this.b);
            sb.append(") ");
        }
        if (this.f12135d != null) {
            sb.append("interp(");
            sb.append(this.f12135d);
            sb.append(") ");
        }
        ArrayList arrayList = this.f12136e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f12137f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i2));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i3));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(t tVar) {
        if (this.t == null) {
            this.t = new ArrayList();
        }
        this.t.add(tVar);
    }

    public void b(View view) {
        this.f12137f.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
        this.o = y;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.cancel();
        }
        this.o = animatorArr;
        v(this, u.S0);
    }

    public abstract void d(d0 d0Var);

    public final void e(View view, boolean z2) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            d0 d0Var = new d0(view);
            if (z2) {
                g(d0Var);
            } else {
                d(d0Var);
            }
            d0Var.f12086c.add(this);
            f(d0Var);
            if (z2) {
                c(this.f12138g, view, d0Var);
            } else {
                c(this.f12139h, view, d0Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), z2);
            }
        }
    }

    public void f(d0 d0Var) {
        if (this.v != null) {
            HashMap map = d0Var.f12085a;
            if (map.isEmpty()) {
                return;
            }
            this.v.getClass();
            for (int i2 = 0; i2 < 2; i2++) {
                if (!map.containsKey(n.f12123a[i2])) {
                    this.v.getClass();
                    View view = d0Var.b;
                    Integer numValueOf = (Integer) map.get("android:visibility:visibility");
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(view.getVisibility());
                    }
                    map.put("android:visibilityPropagation:visibility", numValueOf);
                    int[] iArr = {iRound, 0};
                    view.getLocationOnScreen(iArr);
                    int iRound = Math.round(view.getTranslationX()) + iArr[0];
                    iArr[0] = (view.getWidth() / 2) + iRound;
                    int iRound2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = iRound2;
                    iArr[1] = (view.getHeight() / 2) + iRound2;
                    map.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public abstract void g(d0 d0Var);

    public final void h(ViewGroup viewGroup, boolean z2) {
        i(z2);
        ArrayList arrayList = this.f12136e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f12137f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z2);
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i2)).intValue());
            if (viewFindViewById != null) {
                d0 d0Var = new d0(viewFindViewById);
                if (z2) {
                    g(d0Var);
                } else {
                    d(d0Var);
                }
                d0Var.f12086c.add(this);
                f(d0Var);
                if (z2) {
                    c(this.f12138g, viewFindViewById, d0Var);
                } else {
                    c(this.f12139h, viewFindViewById, d0Var);
                }
            }
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            View view = (View) arrayList2.get(i3);
            d0 d0Var2 = new d0(view);
            if (z2) {
                g(d0Var2);
            } else {
                d(d0Var2);
            }
            d0Var2.f12086c.add(this);
            f(d0Var2);
            if (z2) {
                c(this.f12138g, view, d0Var2);
            } else {
                c(this.f12139h, view, d0Var2);
            }
        }
    }

    public final void i(boolean z2) {
        if (z2) {
            ((androidx.collection.g) this.f12138g.b).clear();
            ((SparseArray) this.f12138g.f369c).clear();
            ((androidx.collection.u) this.f12138g.f370d).a();
        } else {
            ((androidx.collection.g) this.f12139h.b).clear();
            ((SparseArray) this.f12139h.f369c).clear();
            ((androidx.collection.u) this.f12139h.f370d).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public v clone() {
        try {
            v vVar = (v) super.clone();
            vVar.u = new ArrayList();
            vVar.f12138g = new androidx.appcompat.view.f(7);
            vVar.f12139h = new androidx.appcompat.view.f(7);
            vVar.f12142k = null;
            vVar.f12143l = null;
            vVar.s = this;
            vVar.t = null;
            return vVar;
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, d0 d0Var, d0 d0Var2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102 A[PHI: r11
  0x0102: PHI (r11v3 android.graphics.Rect) = (r11v2 android.graphics.Rect), (r11v4 android.graphics.Rect) binds: [B:64:0x0104, B:61:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0104  */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0135  */
    /* JADX WARN: Code duplicated, block: B:84:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0146  */
    /* JADX WARN: Code duplicated, block: B:94:0x017c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0184  */
    /* JADX WARN: Code duplicated, block: B:98:0x019d  */
    /* JADX WARN: Failed to find 'out' block for switch in B:59:0x00f6. Please report as an issue. */
    public void l(ViewGroup viewGroup, androidx.appcompat.view.f fVar, androidx.appcompat.view.f fVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorK;
        int i2;
        char c2;
        View view;
        d0 d0Var;
        h hVar;
        Rect rect;
        Rect rect2;
        int i3;
        long j2;
        int i4;
        int i5;
        int iRound;
        int width;
        int iCenterX;
        long j3;
        long jRound;
        int[] iArr;
        int[] iArr2;
        int iIntValue;
        Integer num;
        androidx.collection.g gVarP = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        o().getClass();
        long jMin = Long.MAX_VALUE;
        int i6 = 0;
        while (i6 < size) {
            d0 d0Var2 = (d0) arrayList.get(i6);
            d0 d0Var3 = (d0) arrayList2.get(i6);
            if (d0Var2 != null && !d0Var2.f12086c.contains(this)) {
                d0Var2 = null;
            }
            if (d0Var3 != null && !d0Var3.f12086c.contains(this)) {
                d0Var3 = null;
            }
            if (!(d0Var2 == null && d0Var3 == null) && ((d0Var2 == null || d0Var3 == null || s(d0Var2, d0Var3)) && (animatorK = k(viewGroup, d0Var2, d0Var3)) != null)) {
                String str = this.f12133a;
                if (d0Var3 != null) {
                    c2 = 0;
                    view = d0Var3.b;
                    String[] strArrQ = q();
                    i2 = size;
                    if (strArrQ != null && strArrQ.length > 0) {
                        d0Var = new d0(view);
                        i6 = i6;
                        d0 d0Var4 = (d0) ((androidx.collection.g) fVar2.b).get(view);
                        if (d0Var4 != null) {
                            int i7 = 0;
                            while (i7 < strArrQ.length) {
                                String str2 = strArrQ[i7];
                                d0Var.f12085a.put(str2, d0Var4.f12085a.get(str2));
                                i7++;
                                d0Var4 = d0Var4;
                            }
                        }
                        int i8 = gVarP.f2218c;
                        for (int i9 = 0; i9 < i8; i9++) {
                            s sVar = (s) gVarP.get((Animator) gVarP.f(i9));
                            if (sVar.f12129c != null && sVar.f12128a == view && sVar.b.equals(str) && sVar.f12129c.equals(d0Var)) {
                                animatorK = null;
                            }
                        }
                    }
                    if (animatorK == null) {
                        if (this.v != null) {
                            if (d0Var2 == null || d0Var3 != null) {
                                hVar = this.w;
                                if (hVar != null) {
                                    switch (hVar.f12102a) {
                                        case 0:
                                            rect = hVar.b;
                                            rect2 = rect;
                                            break;
                                        default:
                                            rect = hVar.b;
                                            if (rect.isEmpty()) {
                                                rect2 = null;
                                            } else {
                                                rect2 = rect;
                                            }
                                            break;
                                    }
                                } else {
                                    rect2 = null;
                                }
                                i3 = -1;
                                if (d0Var3 != null) {
                                    iIntValue = 8;
                                    if (d0Var2 == null) {
                                        j2 = 0;
                                    } else {
                                        j2 = 0;
                                        num = (Integer) d0Var2.f12085a.get("android:visibilityPropagation:visibility");
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        }
                                    }
                                    if (iIntValue != 0) {
                                        d0Var2 = d0Var3;
                                        i4 = 1;
                                    }
                                    if (d0Var2 == null && (iArr2 = (int[]) d0Var2.f12085a.get("android:visibilityPropagation:center")) != null) {
                                        i5 = iArr2[c2];
                                    } else {
                                        i5 = -1;
                                    }
                                    if (d0Var2 != null && (iArr = (int[]) d0Var2.f12085a.get("android:visibilityPropagation:center")) != null) {
                                        i3 = iArr[1];
                                    }
                                    int[] iArr3 = new int[2];
                                    viewGroup.getLocationOnScreen(iArr3);
                                    iRound = Math.round(viewGroup.getTranslationX()) + iArr3[c2];
                                    int iRound2 = Math.round(viewGroup.getTranslationY()) + iArr3[1];
                                    width = viewGroup.getWidth() + iRound;
                                    viewGroup.getHeight();
                                    if (rect2 != null) {
                                        iCenterX = rect2.centerX();
                                        rect2.centerY();
                                    } else {
                                        iCenterX = (iRound + width) / 2;
                                    }
                                    float fAbs = (Math.abs(iCenterX - i5) + (i3 - iRound2)) / viewGroup.getHeight();
                                    j3 = this.f12134c;
                                    if (j3 < j2) {
                                        j3 = 300;
                                    }
                                    jRound = Math.round(((j3 * ((long) i4)) / 3.0f) * fAbs);
                                } else {
                                    j2 = 0;
                                }
                                i4 = -1;
                                if (d0Var2 == null) {
                                    i5 = -1;
                                } else {
                                    i5 = iArr2[c2];
                                }
                                if (d0Var2 != null) {
                                    i3 = iArr[1];
                                }
                                int[] iArr4 = new int[2];
                                viewGroup.getLocationOnScreen(iArr4);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr4[c2];
                                int iRound3 = Math.round(viewGroup.getTranslationY()) + iArr4[1];
                                width = viewGroup.getWidth() + iRound;
                                viewGroup.getHeight();
                                if (rect2 != null) {
                                    iCenterX = rect2.centerX();
                                    rect2.centerY();
                                } else {
                                    iCenterX = (iRound + width) / 2;
                                }
                                float fAbs2 = (Math.abs(iCenterX - i5) + (i3 - iRound3)) / viewGroup.getHeight();
                                j3 = this.f12134c;
                                if (j3 < j2) {
                                    j3 = 300;
                                }
                                jRound = Math.round(((j3 * ((long) i4)) / 3.0f) * fAbs2);
                            } else {
                                jRound = 0;
                            }
                            sparseIntArray.put(this.u.size(), (int) jRound);
                            jMin = Math.min(jRound, jMin);
                        }
                        WindowId windowId = viewGroup.getWindowId();
                        s sVar2 = new s();
                        sVar2.f12128a = view;
                        sVar2.b = str;
                        sVar2.f12129c = d0Var;
                        sVar2.f12130d = windowId;
                        sVar2.f12131e = this;
                        sVar2.f12132f = animatorK;
                        gVarP.put(animatorK, sVar2);
                        this.u.add(animatorK);
                    }
                } else {
                    i2 = size;
                    c2 = 0;
                    view = d0Var2.b;
                }
                d0Var = null;
                if (animatorK == null) {
                    if (this.v != null) {
                        if (d0Var2 == null) {
                            hVar = this.w;
                            if (hVar != null) {
                                switch (hVar.f12102a) {
                                    case 0:
                                        rect = hVar.b;
                                        rect2 = rect;
                                        break;
                                    default:
                                        rect = hVar.b;
                                        if (rect.isEmpty()) {
                                            rect2 = null;
                                        } else {
                                            rect2 = rect;
                                        }
                                        break;
                                }
                            } else {
                                rect2 = null;
                            }
                            i3 = -1;
                            if (d0Var3 != null) {
                                iIntValue = 8;
                                if (d0Var2 == null) {
                                    j2 = 0;
                                } else {
                                    j2 = 0;
                                    num = (Integer) d0Var2.f12085a.get("android:visibilityPropagation:visibility");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                                if (iIntValue != 0) {
                                    d0Var2 = d0Var3;
                                    i4 = 1;
                                }
                                if (d0Var2 == null) {
                                    i5 = -1;
                                } else {
                                    i5 = iArr2[c2];
                                }
                                if (d0Var2 != null) {
                                    i3 = iArr[1];
                                }
                                int[] iArr5 = new int[2];
                                viewGroup.getLocationOnScreen(iArr5);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr5[c2];
                                int iRound4 = Math.round(viewGroup.getTranslationY()) + iArr5[1];
                                width = viewGroup.getWidth() + iRound;
                                viewGroup.getHeight();
                                if (rect2 != null) {
                                    iCenterX = rect2.centerX();
                                    rect2.centerY();
                                } else {
                                    iCenterX = (iRound + width) / 2;
                                }
                                float fAbs3 = (Math.abs(iCenterX - i5) + (i3 - iRound4)) / viewGroup.getHeight();
                                j3 = this.f12134c;
                                if (j3 < j2) {
                                    j3 = 300;
                                }
                                jRound = Math.round(((j3 * ((long) i4)) / 3.0f) * fAbs3);
                            } else {
                                j2 = 0;
                            }
                            i4 = -1;
                            if (d0Var2 == null) {
                                i5 = -1;
                            } else {
                                i5 = iArr2[c2];
                            }
                            if (d0Var2 != null) {
                                i3 = iArr[1];
                            }
                            int[] iArr6 = new int[2];
                            viewGroup.getLocationOnScreen(iArr6);
                            iRound = Math.round(viewGroup.getTranslationX()) + iArr6[c2];
                            int iRound5 = Math.round(viewGroup.getTranslationY()) + iArr6[1];
                            width = viewGroup.getWidth() + iRound;
                            viewGroup.getHeight();
                            if (rect2 != null) {
                                iCenterX = rect2.centerX();
                                rect2.centerY();
                            } else {
                                iCenterX = (iRound + width) / 2;
                            }
                            float fAbs4 = (Math.abs(iCenterX - i5) + (i3 - iRound5)) / viewGroup.getHeight();
                            j3 = this.f12134c;
                            if (j3 < j2) {
                                j3 = 300;
                            }
                            jRound = Math.round(((j3 * ((long) i4)) / 3.0f) * fAbs4);
                        } else {
                            hVar = this.w;
                            if (hVar != null) {
                                switch (hVar.f12102a) {
                                    case 0:
                                        rect = hVar.b;
                                        rect2 = rect;
                                        break;
                                    default:
                                        rect = hVar.b;
                                        if (rect.isEmpty()) {
                                            rect2 = null;
                                        } else {
                                            rect2 = rect;
                                        }
                                        break;
                                }
                            } else {
                                rect2 = null;
                            }
                            i3 = -1;
                            if (d0Var3 != null) {
                                iIntValue = 8;
                                if (d0Var2 == null) {
                                    j2 = 0;
                                } else {
                                    j2 = 0;
                                    num = (Integer) d0Var2.f12085a.get("android:visibilityPropagation:visibility");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                                if (iIntValue != 0) {
                                    d0Var2 = d0Var3;
                                    i4 = 1;
                                }
                                if (d0Var2 == null) {
                                    i5 = -1;
                                } else {
                                    i5 = iArr2[c2];
                                }
                                if (d0Var2 != null) {
                                    i3 = iArr[1];
                                }
                                int[] iArr7 = new int[2];
                                viewGroup.getLocationOnScreen(iArr7);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr7[c2];
                                int iRound6 = Math.round(viewGroup.getTranslationY()) + iArr7[1];
                                width = viewGroup.getWidth() + iRound;
                                viewGroup.getHeight();
                                if (rect2 != null) {
                                    iCenterX = rect2.centerX();
                                    rect2.centerY();
                                } else {
                                    iCenterX = (iRound + width) / 2;
                                }
                                float fAbs5 = (Math.abs(iCenterX - i5) + (i3 - iRound6)) / viewGroup.getHeight();
                                j3 = this.f12134c;
                                if (j3 < j2) {
                                    j3 = 300;
                                }
                                jRound = Math.round(((j3 * ((long) i4)) / 3.0f) * fAbs5);
                            } else {
                                j2 = 0;
                            }
                            i4 = -1;
                            if (d0Var2 == null) {
                                i5 = -1;
                            } else {
                                i5 = iArr2[c2];
                            }
                            if (d0Var2 != null) {
                                i3 = iArr[1];
                            }
                            int[] iArr8 = new int[2];
                            viewGroup.getLocationOnScreen(iArr8);
                            iRound = Math.round(viewGroup.getTranslationX()) + iArr8[c2];
                            int iRound7 = Math.round(viewGroup.getTranslationY()) + iArr8[1];
                            width = viewGroup.getWidth() + iRound;
                            viewGroup.getHeight();
                            if (rect2 != null) {
                                iCenterX = rect2.centerX();
                                rect2.centerY();
                            } else {
                                iCenterX = (iRound + width) / 2;
                            }
                            float fAbs6 = (Math.abs(iCenterX - i5) + (i3 - iRound7)) / viewGroup.getHeight();
                            j3 = this.f12134c;
                            if (j3 < j2) {
                                j3 = 300;
                            }
                            jRound = Math.round(((j3 * ((long) i4)) / 3.0f) * fAbs6);
                        }
                        sparseIntArray.put(this.u.size(), (int) jRound);
                        jMin = Math.min(jRound, jMin);
                    }
                    WindowId windowId2 = viewGroup.getWindowId();
                    s sVar3 = new s();
                    sVar3.f12128a = view;
                    sVar3.b = str;
                    sVar3.f12129c = d0Var;
                    sVar3.f12130d = windowId2;
                    sVar3.f12131e = this;
                    sVar3.f12132f = animatorK;
                    gVarP.put(animatorK, sVar3);
                    this.u.add(animatorK);
                }
            } else {
                i2 = size;
                i6 = i6;
            }
            i6++;
            size = i2;
        }
        if (sparseIntArray.size() != 0) {
            for (int i10 = 0; i10 < sparseIntArray.size(); i10++) {
                s sVar4 = (s) gVarP.get((Animator) this.u.get(sparseIntArray.keyAt(i10)));
                sVar4.f12132f.setStartDelay(sVar4.f12132f.getStartDelay() + (((long) sparseIntArray.valueAt(i10)) - jMin));
            }
        }
    }

    public final void m() {
        int i2 = this.p - 1;
        this.p = i2;
        if (i2 == 0) {
            v(this, u.R0);
            for (int i3 = 0; i3 < ((androidx.collection.u) this.f12138g.f370d).h(); i3++) {
                View view = (View) ((androidx.collection.u) this.f12138g.f370d).i(i3);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < ((androidx.collection.u) this.f12139h.f370d).h(); i4++) {
                View view2 = (View) ((androidx.collection.u) this.f12139h.f370d).i(i4);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.r = true;
        }
    }

    public final d0 n(View view, boolean z2) {
        b0 b0Var = this.f12140i;
        if (b0Var != null) {
            return b0Var.n(view, z2);
        }
        ArrayList arrayList = z2 ? this.f12142k : this.f12143l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            d0 d0Var = (d0) arrayList.get(i2);
            if (d0Var == null) {
                return null;
            }
            if (d0Var.b == view) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return (d0) (z2 ? this.f12143l : this.f12142k).get(i2);
        }
        return null;
    }

    public final v o() {
        b0 b0Var = this.f12140i;
        return b0Var != null ? b0Var.o() : this;
    }

    public String[] q() {
        return null;
    }

    public final d0 r(View view, boolean z2) {
        b0 b0Var = this.f12140i;
        if (b0Var != null) {
            return b0Var.r(view, z2);
        }
        return (d0) ((androidx.collection.g) (z2 ? this.f12138g : this.f12139h).b).get(view);
    }

    public boolean s(d0 d0Var, d0 d0Var2) {
        if (d0Var != null && d0Var2 != null) {
            String[] strArrQ = q();
            if (strArrQ != null) {
                for (String str : strArrQ) {
                    if (u(d0Var, d0Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = d0Var.f12085a.keySet().iterator();
                while (it.hasNext()) {
                    if (u(d0Var, d0Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean t(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f12136e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f12137f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return I("");
    }

    public final void v(v vVar, u uVar) {
        v vVar2 = this.s;
        if (vVar2 != null) {
            vVar2.v(vVar, uVar);
        }
        ArrayList arrayList = this.t;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.t.size();
        t[] tVarArr = this.f12144m;
        if (tVarArr == null) {
            tVarArr = new t[size];
        }
        this.f12144m = null;
        t[] tVarArr2 = (t[]) this.t.toArray(tVarArr);
        for (int i2 = 0; i2 < size; i2++) {
            uVar.a(tVarArr2[i2], vVar);
            tVarArr2[i2] = null;
        }
        this.f12144m = tVarArr2;
    }

    public void w(View view) {
        if (this.r) {
            return;
        }
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
        this.o = y;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.pause();
        }
        this.o = animatorArr;
        v(this, u.T0);
        this.q = true;
    }

    public v x(t tVar) {
        v vVar;
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            if (!arrayList.remove(tVar) && (vVar = this.s) != null) {
                vVar.x(tVar);
            }
            if (this.t.size() == 0) {
                this.t = null;
            }
        }
        return this;
    }

    public void y(View view) {
        this.f12137f.remove(view);
    }

    public void z(View view) {
        if (this.q) {
            if (!this.r) {
                ArrayList arrayList = this.n;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
                this.o = y;
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    Animator animator = animatorArr[i2];
                    animatorArr[i2] = null;
                    animator.resume();
                }
                this.o = animatorArr;
                v(this, u.U0);
            }
            this.q = false;
        }
    }
}
