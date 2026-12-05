package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class a extends q1 implements y0, e1 {
    public final FragmentManager r;
    public boolean s;
    public int t;
    public boolean u;

    public a(a aVar) {
        aVar.r.getFragmentFactory();
        if (aVar.r.getHost() != null) {
            aVar.r.getHost().b.getClassLoader();
        }
        for (p1 p1Var : aVar.f10770a) {
            ArrayList arrayList = this.f10770a;
            p1 p1Var2 = new p1();
            p1Var2.f10760a = p1Var.f10760a;
            p1Var2.b = p1Var.b;
            p1Var2.f10761c = p1Var.f10761c;
            p1Var2.f10762d = p1Var.f10762d;
            p1Var2.f10763e = p1Var.f10763e;
            p1Var2.f10764f = p1Var.f10764f;
            p1Var2.f10765g = p1Var.f10765g;
            p1Var2.f10766h = p1Var.f10766h;
            p1Var2.f10767i = p1Var.f10767i;
            arrayList.add(p1Var2);
        }
        this.b = aVar.b;
        this.f10771c = aVar.f10771c;
        this.f10772d = aVar.f10772d;
        this.f10773e = aVar.f10773e;
        this.f10774f = aVar.f10774f;
        this.f10775g = aVar.f10775g;
        this.f10776h = aVar.f10776h;
        this.f10777i = aVar.f10777i;
        this.f10780l = aVar.f10780l;
        this.f10781m = aVar.f10781m;
        this.f10778j = aVar.f10778j;
        this.f10779k = aVar.f10779k;
        if (aVar.n != null) {
            ArrayList arrayList2 = new ArrayList();
            this.n = arrayList2;
            arrayList2.addAll(aVar.n);
        }
        if (aVar.o != null) {
            ArrayList arrayList3 = new ArrayList();
            this.o = arrayList3;
            arrayList3.addAll(aVar.o);
        }
        this.p = aVar.p;
        this.t = -1;
        this.u = false;
        this.r = aVar.r;
        this.s = aVar.s;
        this.t = aVar.t;
        this.u = aVar.u;
    }

    @Override // androidx.fragment.app.e1
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f10775g) {
            return true;
        }
        this.r.addBackStackState(this);
        return true;
    }

    @Override // androidx.fragment.app.q1
    public final void e() {
        if (this.f10775g) {
            defpackage.e.f("This transaction is already being added to the back stack");
        } else {
            this.f10776h = false;
            this.r.execSingleAction(this, false);
        }
    }

    @Override // androidx.fragment.app.q1
    public final void f() {
        if (this.f10775g) {
            defpackage.e.f("This transaction is already being added to the back stack");
        } else {
            this.f10776h = false;
            this.r.execSingleAction(this, true);
        }
    }

    @Override // androidx.fragment.app.q1
    public final void g(int i2, Fragment fragment, String str, int i3) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            androidx.fragment.app.strictmode.b.d(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(fragment);
                sb.append(": was ");
                defpackage.e.f(defpackage.w.p(sb, fragment.mTag, " now ", str));
                return;
            }
            fragment.mTag = str;
        }
        if (i2 != 0) {
            if (i2 == -1) {
                androidx.core.view.d2.j("Can't add fragment ", fragment, " with tag ", str, " to container view with no id");
                return;
            }
            int i4 = fragment.mFragmentId;
            if (i4 != 0 && i4 != i2) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(fragment);
                int i5 = fragment.mFragmentId;
                sb2.append(": was ");
                sb2.append(i5);
                sb2.append(" now ");
                sb2.append(i2);
                throw new IllegalStateException(sb2.toString());
            }
            fragment.mFragmentId = i2;
            fragment.mContainerId = i2;
        }
        b(new p1(fragment, i3));
        fragment.mFragmentManager = this.r;
    }

    @Override // androidx.fragment.app.q1
    public final a h(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.r) {
            b(new p1(fragment, 4));
            return this;
        }
        androidx.core.view.d2.d(fragment, "Cannot hide Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    @Override // androidx.fragment.app.q1
    public final a i(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.r) {
            b(new p1(fragment, 3));
            return this;
        }
        androidx.core.view.d2.d(fragment, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    @Override // androidx.fragment.app.q1
    public final a l(Fragment fragment, Lifecycle.State state) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        FragmentManager fragmentManager2 = this.r;
        if (fragmentManager != fragmentManager2) {
            com.facebook.appevents.h.g(fragmentManager2, "Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
            return null;
        }
        if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
            kotlinx.io.a.h(state, "Cannot set maximum Lifecycle to ", " after the Fragment has been created");
            return null;
        }
        if (state == Lifecycle.State.DESTROYED) {
            kotlinx.io.a.h(state, "Cannot set maximum Lifecycle to ", ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
            return null;
        }
        p1 p1Var = new p1();
        p1Var.f10760a = 10;
        p1Var.b = fragment;
        p1Var.f10761c = false;
        p1Var.f10766h = fragment.mMaxState;
        p1Var.f10767i = state;
        b(p1Var);
        return this;
    }

    @Override // androidx.fragment.app.q1
    public final a m(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.r) {
            b(new p1(fragment, 8));
            return this;
        }
        androidx.core.view.d2.d(fragment, "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    @Override // androidx.fragment.app.q1
    public final a n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.r) {
            b(new p1(fragment, 5));
            return this;
        }
        androidx.core.view.d2.d(fragment, "Cannot show Fragment attached to a different FragmentManager. Fragment ");
        return null;
    }

    public final void o(int i2) {
        if (this.f10775g) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "Bump nesting in " + this + " by " + i2);
            }
            ArrayList arrayList = this.f10770a;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                p1 p1Var = (p1) arrayList.get(i3);
                Fragment fragment = p1Var.b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i2;
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, "Bump nesting of " + p1Var.b + " to " + p1Var.b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final int p(boolean z) {
        if (this.s) {
            defpackage.e.f("commit already called");
            return 0;
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new a2());
            q("  ", printWriter, true);
            printWriter.close();
        }
        this.s = true;
        boolean z2 = this.f10775g;
        FragmentManager fragmentManager = this.r;
        if (z2) {
            this.t = fragmentManager.allocBackStackIndex();
        } else {
            this.t = -1;
        }
        fragmentManager.enqueueAction(this, z);
        return this.t;
    }

    public final void q(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f10777i);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f10774f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f10774f));
            }
            if (this.b != 0 || this.f10771c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f10771c));
            }
            if (this.f10772d != 0 || this.f10773e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f10772d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f10773e));
            }
            if (this.f10778j != 0 || this.f10779k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f10778j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f10779k);
            }
            if (this.f10780l != 0 || this.f10781m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f10780l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f10781m);
            }
        }
        ArrayList arrayList = this.f10770a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            p1 p1Var = (p1) arrayList.get(i2);
            switch (p1Var.f10760a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = CLConstants.ACTION_HIDE;
                    break;
                case 5:
                    str2 = CLConstants.ACTION_SHOW;
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + p1Var.f10760a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i2);
            printWriter.print(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(p1Var.b);
            if (z) {
                if (p1Var.f10762d != 0 || p1Var.f10763e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(p1Var.f10762d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(p1Var.f10763e));
                }
                if (p1Var.f10764f != 0 || p1Var.f10765g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(p1Var.f10764f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(p1Var.f10765g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.f10777i != null) {
            sb.append(" ");
            sb.append(this.f10777i);
        }
        sb.append("}");
        return sb.toString();
    }

    public a(FragmentManager fragmentManager) {
        fragmentManager.getFragmentFactory();
        if (fragmentManager.getHost() != null) {
            fragmentManager.getHost().b.getClassLoader();
        }
        this.t = -1;
        this.u = false;
        this.r = fragmentManager;
    }
}
