package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.io.FilenameUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f9567a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f9576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f9577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9578m;
    public boolean n;
    public boolean o;
    public final Rect p;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = false;
        this.f9568c = 0;
        this.f9569d = 0;
        this.f9570e = -1;
        this.f9571f = -1;
        this.f9572g = 0;
        this.f9573h = 0;
        this.p = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.coordinatorlayout.c.CoordinatorLayout_Layout);
        this.f9568c = typedArrayObtainStyledAttributes.getInteger(androidx.coordinatorlayout.c.CoordinatorLayout_Layout_android_layout_gravity, 0);
        this.f9571f = typedArrayObtainStyledAttributes.getResourceId(androidx.coordinatorlayout.c.CoordinatorLayout_Layout_layout_anchor, -1);
        this.f9569d = typedArrayObtainStyledAttributes.getInteger(androidx.coordinatorlayout.c.CoordinatorLayout_Layout_layout_anchorGravity, 0);
        this.f9570e = typedArrayObtainStyledAttributes.getInteger(androidx.coordinatorlayout.c.CoordinatorLayout_Layout_layout_keyline, -1);
        this.f9572g = typedArrayObtainStyledAttributes.getInt(androidx.coordinatorlayout.c.CoordinatorLayout_Layout_layout_insetEdge, 0);
        this.f9573h = typedArrayObtainStyledAttributes.getInt(androidx.coordinatorlayout.c.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(androidx.coordinatorlayout.c.CoordinatorLayout_Layout_layout_behavior);
        this.b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(androidx.coordinatorlayout.c.CoordinatorLayout_Layout_layout_behavior);
            String str = CoordinatorLayout.t;
            b bVar = null;
            if (!TextUtils.isEmpty(string)) {
                if (string.startsWith(CLConstants.DOT_SALT_DELIMETER)) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.t;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + FilenameUtils.EXTENSION_SEPARATOR + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.v;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.u);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(context, attributeSet);
                } catch (Exception e2) {
                    retrofit2.b.c("Could not inflate Behavior subclass ".concat(string), e2);
                    throw null;
                }
            }
            this.f9567a = bVar;
        }
        typedArrayObtainStyledAttributes.recycle();
        b bVar2 = this.f9567a;
        if (bVar2 != null) {
            bVar2.c(this);
        }
    }

    public final boolean a(int i2) {
        if (i2 == 0) {
            return this.f9578m;
        }
        if (i2 != 1) {
            return false;
        }
        return this.n;
    }

    public final void b(b bVar) {
        b bVar2 = this.f9567a;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.f();
            }
            this.f9567a = bVar;
            this.b = true;
            if (bVar != null) {
                bVar.c(this);
            }
        }
    }

    public e() {
        super(-2, -2);
        this.b = false;
        this.f9568c = 0;
        this.f9569d = 0;
        this.f9570e = -1;
        this.f9571f = -1;
        this.f9572g = 0;
        this.f9573h = 0;
        this.p = new Rect();
    }

    public e(e eVar) {
        super((ViewGroup.MarginLayoutParams) eVar);
        this.b = false;
        this.f9568c = 0;
        this.f9569d = 0;
        this.f9570e = -1;
        this.f9571f = -1;
        this.f9572g = 0;
        this.f9573h = 0;
        this.p = new Rect();
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = false;
        this.f9568c = 0;
        this.f9569d = 0;
        this.f9570e = -1;
        this.f9571f = -1;
        this.f9572g = 0;
        this.f9573h = 0;
        this.p = new Rect();
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = false;
        this.f9568c = 0;
        this.f9569d = 0;
        this.f9570e = -1;
        this.f9571f = -1;
        this.f9572g = 0;
        this.f9573h = 0;
        this.p = new Rect();
    }
}
