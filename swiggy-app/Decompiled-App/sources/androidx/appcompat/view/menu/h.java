package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.f2;
import androidx.appcompat.widget.g2;
import androidx.appcompat.widget.i2;
import androidx.appcompat.widget.r1;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends v implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int A = androidx.appcompat.g.abc_cascading_menu_item_layout;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f457f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f461j;
    public View n;
    public View o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public boolean v;
    public y w;
    public ViewTreeObserver x;
    public PopupWindow.OnDismissListener y;
    public boolean z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f458g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f459h = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f.b f462k = new f.b(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f463l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f464m = 0;
    public boolean u = false;

    public h(Context context, View view, int i2, boolean z) {
        int i3 = 0;
        this.f460i = new d(this, i3);
        this.f461j = new e(this, i3);
        this.b = context;
        this.n = view;
        this.f455d = i2;
        this.f456e = z;
        this.p = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f454c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(androidx.appcompat.d.abc_config_prefDialogWidth));
        this.f457f = new Handler();
    }

    @Override // androidx.appcompat.view.menu.d0
    public final boolean a() {
        ArrayList arrayList = this.f459h;
        return arrayList.size() > 0 && ((g) arrayList.get(0)).f452a.y.isShowing();
    }

    @Override // androidx.appcompat.view.menu.z
    public final void b(n nVar, boolean z) {
        ArrayList arrayList = this.f459h;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (nVar == ((g) arrayList.get(i2)).b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        int i3 = i2 + 1;
        if (i3 < arrayList.size()) {
            ((g) arrayList.get(i3)).b.d(false);
        }
        g gVar = (g) arrayList.remove(i2);
        n nVar2 = gVar.b;
        i2 i2Var = gVar.f452a;
        androidx.appcompat.widget.b0 b0Var = i2Var.y;
        nVar2.s(this);
        if (this.z) {
            f2.b(b0Var, null);
            b0Var.setAnimationStyle(0);
        }
        i2Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.p = ((g) arrayList.get(size2 - 1)).f453c;
        } else {
            this.p = this.n.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((g) arrayList.get(0)).b.d(false);
                return;
            }
            return;
        }
        dismiss();
        y yVar = this.w;
        if (yVar != null) {
            yVar.b(nVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.x;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeGlobalOnLayoutListener(this.f460i);
            }
            this.x = null;
        }
        this.o.removeOnAttachStateChangeListener(this.f461j);
        this.y.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.z
    public final void c(y yVar) {
        this.w = yVar;
    }

    @Override // androidx.appcompat.view.menu.d0
    public final void dismiss() {
        ArrayList arrayList = this.f459h;
        int size = arrayList.size();
        if (size > 0) {
            g[] gVarArr = (g[]) arrayList.toArray(new g[size]);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                g gVar = gVarArr[i2];
                if (gVar.f452a.y.isShowing()) {
                    gVar.f452a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final void e() {
        Iterator it = this.f459h.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((g) it.next()).f452a.f648c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((k) adapter).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean f(f0 f0Var) {
        for (g gVar : this.f459h) {
            if (f0Var == gVar.b) {
                gVar.f452a.f648c.requestFocus();
                return true;
            }
        }
        if (!f0Var.hasVisibleItems()) {
            return false;
        }
        j(f0Var);
        y yVar = this.w;
        if (yVar != null) {
            yVar.u(f0Var);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void j(n nVar) {
        nVar.c(this, this.b);
        if (a()) {
            u(nVar);
        } else {
            this.f458g.add(nVar);
        }
    }

    @Override // androidx.appcompat.view.menu.v
    public final void l(View view) {
        if (this.n != view) {
            this.n = view;
            this.f464m = Gravity.getAbsoluteGravity(this.f463l, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.d0
    public final void m() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.f458g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((n) it.next());
        }
        arrayList.clear();
        View view = this.n;
        this.o = view;
        if (view != null) {
            boolean z = this.x == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.x = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f460i);
            }
            this.o.addOnAttachStateChangeListener(this.f461j);
        }
    }

    @Override // androidx.appcompat.view.menu.v
    public final void n(boolean z) {
        this.u = z;
    }

    @Override // androidx.appcompat.view.menu.d0
    public final r1 o() {
        ArrayList arrayList = this.f459h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((g) androidx.camera.camera2.internal.l.g(1, arrayList)).f452a.f648c;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        g gVar;
        ArrayList arrayList = this.f459h;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                gVar = null;
                break;
            }
            gVar = (g) arrayList.get(i2);
            if (!gVar.f452a.y.isShowing()) {
                break;
            } else {
                i2++;
            }
        }
        if (gVar != null) {
            gVar.b.d(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void p(int i2) {
        if (this.f463l != i2) {
            this.f463l = i2;
            this.f464m = Gravity.getAbsoluteGravity(i2, this.n.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.v
    public final void q(int i2) {
        this.q = true;
        this.s = i2;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.y = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void s(boolean z) {
        this.v = z;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void t(int i2) {
        this.r = true;
        this.t = i2;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0162  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u(n nVar) {
        boolean z;
        char c2;
        View childAt;
        g gVar;
        int i2;
        int i3;
        int i4;
        int width;
        MenuItem item;
        k kVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        k kVar2 = new k(nVar, layoutInflaterFrom, this.f456e, A);
        if (!a() && this.u) {
            kVar2.f473c = true;
        } else if (a()) {
            int size = nVar.f481f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = nVar.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            kVar2.f473c = z;
        }
        int iK = v.k(kVar2, context, this.f454c);
        i2 i2Var = new i2(context, null, this.f455d, 0);
        i2Var.B = this.f462k;
        i2Var.p = this;
        androidx.appcompat.widget.b0 b0Var = i2Var.y;
        b0Var.setOnDismissListener(this);
        i2Var.o = this.n;
        i2Var.f657l = this.f464m;
        i2Var.x = true;
        b0Var.setFocusable(true);
        b0Var.setInputMethodMode(2);
        i2Var.l(kVar2);
        i2Var.r(iK);
        i2Var.f657l = this.f464m;
        ArrayList arrayList = this.f459h;
        if (arrayList.size() > 0) {
            gVar = (g) androidx.camera.camera2.internal.l.g(1, arrayList);
            n nVar2 = gVar.b;
            int size2 = nVar2.f481f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    item = null;
                    break;
                }
                item = nVar2.getItem(i6);
                if (item.hasSubMenu() && nVar == item.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (item == null) {
                c2 = 0;
                childAt = null;
            } else {
                r1 r1Var = gVar.f452a.f648c;
                ListAdapter adapter = r1Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    kVar = (k) headerViewListAdapter.getWrappedAdapter();
                } else {
                    kVar = (k) adapter;
                    headersCount = 0;
                }
                int count = kVar.getCount();
                int i7 = 0;
                c2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == kVar.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                childAt = (i7 != -1 && (firstVisiblePosition = (i7 + headersCount) - r1Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < r1Var.getChildCount()) ? r1Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            c2 = 0;
            childAt = null;
            gVar = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = i2.C;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[c2] = Boolean.FALSE;
                        method.invoke(b0Var, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                g2.a(b0Var, c2);
            }
            f2.a(b0Var, null);
            r1 r1Var2 = ((g) arrayList.get(arrayList.size() - 1)).f452a.f648c;
            int[] iArr = new int[2];
            r1Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.o.getWindowVisibleDisplayFrame(rect);
            if (this.p == 1) {
                if (r1Var2.getWidth() + iArr[0] + iK > rect.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iK < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            boolean z2 = i2 == 1;
            this.p = i2;
            if (Build.VERSION.SDK_INT >= 26) {
                i2Var.o = childAt;
                i3 = 0;
                i4 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.n.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.f464m & 7) == 5) {
                    iArr2[0] = this.n.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                }
                int i8 = iArr3[0] - iArr2[0];
                i3 = iArr3[1] - iArr2[1];
                i4 = i8;
            }
            if ((this.f464m & 5) != 5) {
                width = z2 ? i4 + childAt.getWidth() : i4 - iK;
            } else if (z2) {
                width = i4 + iK;
            } else {
                iK = childAt.getWidth();
            }
            i2Var.f651f = width;
            i2Var.f656k = true;
            i2Var.f655j = true;
            i2Var.h(i3);
        } else {
            if (this.q) {
                i2Var.f651f = this.s;
            }
            if (this.r) {
                i2Var.h(this.t);
            }
            Rect rect2 = this.f509a;
            i2Var.w = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new g(i2Var, nVar, this.p));
        i2Var.m();
        r1 r1Var3 = i2Var.f648c;
        r1Var3.setOnKeyListener(this);
        if (gVar == null && this.v && nVar.f488m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(androidx.appcompat.g.abc_popup_menu_header_item_layout, (ViewGroup) r1Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(nVar.f488m);
            r1Var3.addHeaderView(frameLayout, null, false);
            i2Var.m();
        }
    }
}
