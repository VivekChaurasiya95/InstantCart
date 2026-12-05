package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager {
    private static boolean DEBUG = false;
    private static final String EXTRA_CREATED_FILLIN_INTENT = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
    private static final String FRAGMENT_KEY_PREFIX = "fragment_";
    private static final String FRAGMENT_MANAGER_STATE_KEY = "state";
    public static final int POP_BACK_STACK_INCLUSIVE = 1;
    private static final String RESULT_KEY_PREFIX = "result_";
    private static final String SAVED_STATE_KEY = "android:support:fragments";
    public static final String TAG = "FragmentManager";
    ArrayList<a> mBackStack;
    private ArrayList<d1> mBackStackChangeListeners;
    private g0 mContainer;
    private ArrayList<Fragment> mCreatedMenus;
    private boolean mDestroyed;
    private boolean mExecutingActions;
    private boolean mHavePendingDeferredStart;
    private j0 mHost;
    private boolean mNeedMenuInvalidate;
    private j1 mNonConfig;
    private final androidx.activity.d0 mOnBackPressedCallback;
    private androidx.activity.i0 mOnBackPressedDispatcher;
    private final androidx.core.util.a mOnConfigurationChangedListener;
    private final androidx.core.util.a mOnMultiWindowModeChangedListener;
    private final androidx.core.util.a mOnPictureInPictureModeChangedListener;
    private final androidx.core.util.a mOnTrimMemoryListener;
    private Fragment mParent;
    Fragment mPrimaryNav;
    private androidx.activity.result.b mRequestPermissions;
    private androidx.activity.result.b mStartActivityForResult;
    private androidx.activity.result.b mStartIntentSenderForResult;
    private boolean mStateSaved;
    private boolean mStopped;
    private androidx.fragment.app.strictmode.a mStrictModePolicy;
    private ArrayList<Fragment> mTmpAddedFragments;
    private ArrayList<Boolean> mTmpIsPop;
    private ArrayList<a> mTmpRecords;
    private final ArrayList<e1> mPendingActions = new ArrayList<>();
    private final o1 mFragmentStore = new o1();
    private final m0 mLayoutInflaterFactory = new m0(this);
    private final AtomicInteger mBackStackIndex = new AtomicInteger();
    private final Map<String, BackStackState> mBackStackStates = Collections.synchronizedMap(new HashMap());
    private final Map<String, Bundle> mResults = Collections.synchronizedMap(new HashMap());
    private final Map<String, c1> mResultListeners = Collections.synchronizedMap(new HashMap());
    private final o0 mLifecycleCallbacksDispatcher = new o0(this);
    private final CopyOnWriteArrayList<k1> mOnAttachListeners = new CopyOnWriteArrayList<>();
    private final androidx.core.view.s mMenuProvider = new s0(this);
    int mCurState = -1;
    private i0 mFragmentFactory = null;
    private i0 mHostFragmentFactory = new t0(this);
    private i2 mSpecialEffectsControllerFactory = null;
    private i2 mDefaultSpecialEffectsControllerFactory = new com.moengage.pushbase.a(5);
    ArrayDeque<LaunchedFragmentInfo> mLaunchedFragments = new ArrayDeque<>();
    private Runnable mExecCommit = new r(this, 1);

    /* JADX INFO: loaded from: classes3.dex */
    @SuppressLint({"BanParcelableUsage"})
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new b1();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10662a;
        public int b;

        public LaunchedFragmentInfo(String str, int i2) {
            this.f10662a = str;
            this.b = i2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.f10662a);
            parcel.writeInt(this.b);
        }
    }

    public FragmentManager() {
        final int i2 = 0;
        this.mOnBackPressedCallback = new r0(this, i2);
        this.mOnConfigurationChangedListener = new androidx.core.util.a(this) { // from class: androidx.fragment.app.p0
            public final /* synthetic */ FragmentManager b;

            {
                this.b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                int i3 = i2;
                FragmentManager fragmentManager = this.b;
                switch (i3) {
                    case 0:
                        fragmentManager.lambda$new$0((Configuration) obj);
                        break;
                    case 1:
                        fragmentManager.lambda$new$1((Integer) obj);
                        break;
                    case 2:
                        fragmentManager.lambda$new$2((androidx.core.app.s) obj);
                        break;
                    default:
                        fragmentManager.lambda$new$3((androidx.core.app.f1) obj);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.mOnTrimMemoryListener = new androidx.core.util.a(this) { // from class: androidx.fragment.app.p0
            public final /* synthetic */ FragmentManager b;

            {
                this.b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                int i4 = i3;
                FragmentManager fragmentManager = this.b;
                switch (i4) {
                    case 0:
                        fragmentManager.lambda$new$0((Configuration) obj);
                        break;
                    case 1:
                        fragmentManager.lambda$new$1((Integer) obj);
                        break;
                    case 2:
                        fragmentManager.lambda$new$2((androidx.core.app.s) obj);
                        break;
                    default:
                        fragmentManager.lambda$new$3((androidx.core.app.f1) obj);
                        break;
                }
            }
        };
        final int i4 = 2;
        this.mOnMultiWindowModeChangedListener = new androidx.core.util.a(this) { // from class: androidx.fragment.app.p0
            public final /* synthetic */ FragmentManager b;

            {
                this.b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                int i5 = i4;
                FragmentManager fragmentManager = this.b;
                switch (i5) {
                    case 0:
                        fragmentManager.lambda$new$0((Configuration) obj);
                        break;
                    case 1:
                        fragmentManager.lambda$new$1((Integer) obj);
                        break;
                    case 2:
                        fragmentManager.lambda$new$2((androidx.core.app.s) obj);
                        break;
                    default:
                        fragmentManager.lambda$new$3((androidx.core.app.f1) obj);
                        break;
                }
            }
        };
        final int i5 = 3;
        this.mOnPictureInPictureModeChangedListener = new androidx.core.util.a(this) { // from class: androidx.fragment.app.p0
            public final /* synthetic */ FragmentManager b;

            {
                this.b = this;
            }

            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                int i6 = i5;
                FragmentManager fragmentManager = this.b;
                switch (i6) {
                    case 0:
                        fragmentManager.lambda$new$0((Configuration) obj);
                        break;
                    case 1:
                        fragmentManager.lambda$new$1((Integer) obj);
                        break;
                    case 2:
                        fragmentManager.lambda$new$2((androidx.core.app.s) obj);
                        break;
                    default:
                        fragmentManager.lambda$new$3((androidx.core.app.f1) obj);
                        break;
                }
            }
        };
    }

    private void checkStateLoss() {
        if (isStateSaved()) {
            defpackage.e.f("Can not perform this action after onSaveInstanceState");
        }
    }

    private void cleanupExec() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    private void clearBackStackStateViewModels() {
        boolean z;
        j0 j0Var = this.mHost;
        if (j0Var instanceof ViewModelStoreOwner) {
            z = this.mFragmentStore.f10757d.f10737e;
        } else {
            FragmentActivity fragmentActivity = j0Var.b;
            z = fragmentActivity != null ? !fragmentActivity.isChangingConfigurations() : true;
        }
        if (z) {
            Iterator<BackStackState> it = this.mBackStackStates.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = it.next().f10657a.iterator();
                while (it2.hasNext()) {
                    this.mFragmentStore.f10757d.L3((String) it2.next(), false);
                }
            }
        }
    }

    private Set<k> collectAllSpecialEffectsController() {
        k kVar;
        HashSet hashSet = new HashSet();
        Iterator it = this.mFragmentStore.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((FragmentStateManager) it.next()).getFragment().mContainer;
            if (viewGroup != null) {
                getSpecialEffectsControllerFactory().getClass();
                Object tag = viewGroup.getTag(androidx.fragment.b.special_effects_controller_view_tag);
                if (tag instanceof k) {
                    kVar = (k) tag;
                } else {
                    kVar = new k(viewGroup);
                    viewGroup.setTag(androidx.fragment.b.special_effects_controller_view_tag, kVar);
                }
                hashSet.add(kVar);
            }
        }
        return hashSet;
    }

    private Set<k> collectChangedControllers(@NonNull ArrayList<a> arrayList, int i2, int i3) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i2 < i3) {
            Iterator it = arrayList.get(i2).f10770a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((p1) it.next()).b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(k.h(viewGroup, this));
                }
            }
            i2++;
        }
        return hashSet;
    }

    private void dispatchParentPrimaryNavigationFragmentChanged(Fragment fragment) {
        if (fragment == null || !fragment.equals(findActiveFragment(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private void dispatchStateChange(int i2) {
        try {
            this.mExecutingActions = true;
            for (FragmentStateManager fragmentStateManager : this.mFragmentStore.b.values()) {
                if (fragmentStateManager != null) {
                    fragmentStateManager.setFragmentManagerState(i2);
                }
            }
            moveToState(i2, false);
            Iterator<k> it = collectAllSpecialEffectsController().iterator();
            while (it.hasNext()) {
                it.next().g();
            }
            this.mExecutingActions = false;
            execPendingActions(true);
        } catch (Throwable th) {
            this.mExecutingActions = false;
            throw th;
        }
    }

    private void doPendingDeferredStart() {
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            startPendingDeferredFragments();
        }
    }

    @Deprecated
    public static void enableDebugLogging(boolean z) {
        DEBUG = z;
    }

    private void endAnimatingAwayFragments() {
        Iterator<k> it = collectAllSpecialEffectsController().iterator();
        while (it.hasNext()) {
            it.next().g();
        }
    }

    private void ensureExecReady(boolean z) {
        if (this.mExecutingActions) {
            defpackage.e.f("FragmentManager is already executing transactions");
            return;
        }
        if (this.mHost == null) {
            if (this.mDestroyed) {
                defpackage.e.f("FragmentManager has been destroyed");
                return;
            } else {
                defpackage.e.f("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.mHost.f10731c.getLooper()) {
            defpackage.e.f("Must be called from main thread of fragment host");
            return;
        }
        if (!z) {
            checkStateLoss();
        }
        if (this.mTmpRecords == null) {
            this.mTmpRecords = new ArrayList<>();
            this.mTmpIsPop = new ArrayList<>();
        }
    }

    private static void executeOps(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i2, int i3) {
        for (int i4 = i2; i4 < i3; i4++) {
            a aVar = arrayList.get(i4);
            Fragment fragment = null;
            if (arrayList2.get(i4).booleanValue()) {
                aVar.o(-1);
                FragmentManager fragmentManager = aVar.r;
                ArrayList arrayList3 = aVar.f10770a;
                for (int size = arrayList3.size() - 1; size >= 0; size--) {
                    p1 p1Var = (p1) arrayList3.get(size);
                    Fragment fragment2 = p1Var.b;
                    if (fragment2 != null) {
                        fragment2.mBeingSaved = aVar.u;
                        fragment2.setPopDirection(true);
                        fragment2.setNextTransition(reverseTransit(aVar.f10774f));
                        fragment2.setSharedElementNames(aVar.o, aVar.n);
                    }
                    switch (p1Var.f10760a) {
                        case 1:
                            fragment2.setAnimations(p1Var.f10762d, p1Var.f10763e, p1Var.f10764f, p1Var.f10765g);
                            fragmentManager.setExitAnimationOrder(fragment2, true);
                            fragmentManager.removeFragment(fragment2);
                            break;
                        case 2:
                        default:
                            com.google.gson.internal.c.h(p1Var.f10760a, "Unknown cmd: ");
                            return;
                        case 3:
                            fragment2.setAnimations(p1Var.f10762d, p1Var.f10763e, p1Var.f10764f, p1Var.f10765g);
                            fragmentManager.addFragment(fragment2);
                            break;
                        case 4:
                            fragment2.setAnimations(p1Var.f10762d, p1Var.f10763e, p1Var.f10764f, p1Var.f10765g);
                            fragmentManager.showFragment(fragment2);
                            break;
                        case 5:
                            fragment2.setAnimations(p1Var.f10762d, p1Var.f10763e, p1Var.f10764f, p1Var.f10765g);
                            fragmentManager.setExitAnimationOrder(fragment2, true);
                            fragmentManager.hideFragment(fragment2);
                            break;
                        case 6:
                            fragment2.setAnimations(p1Var.f10762d, p1Var.f10763e, p1Var.f10764f, p1Var.f10765g);
                            fragmentManager.attachFragment(fragment2);
                            break;
                        case 7:
                            fragment2.setAnimations(p1Var.f10762d, p1Var.f10763e, p1Var.f10764f, p1Var.f10765g);
                            fragmentManager.setExitAnimationOrder(fragment2, true);
                            fragmentManager.detachFragment(fragment2);
                            break;
                        case 8:
                            fragmentManager.setPrimaryNavigationFragment(null);
                            break;
                        case 9:
                            fragmentManager.setPrimaryNavigationFragment(fragment2);
                            break;
                        case 10:
                            fragmentManager.setMaxLifecycle(fragment2, p1Var.f10766h);
                            break;
                    }
                }
            } else {
                aVar.o(1);
                FragmentManager fragmentManager2 = aVar.r;
                ArrayList arrayList4 = aVar.f10770a;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    p1 p1Var2 = (p1) arrayList4.get(i5);
                    Fragment fragment3 = p1Var2.b;
                    if (fragment3 != null) {
                        fragment3.mBeingSaved = aVar.u;
                        fragment3.setPopDirection(false);
                        fragment3.setNextTransition(aVar.f10774f);
                        fragment3.setSharedElementNames(aVar.n, aVar.o);
                    }
                    switch (p1Var2.f10760a) {
                        case 1:
                            fragment3.setAnimations(p1Var2.f10762d, p1Var2.f10763e, p1Var2.f10764f, p1Var2.f10765g);
                            fragmentManager2.setExitAnimationOrder(fragment3, false);
                            fragmentManager2.addFragment(fragment3);
                            break;
                        case 2:
                        default:
                            com.google.gson.internal.c.h(p1Var2.f10760a, "Unknown cmd: ");
                            return;
                        case 3:
                            fragment3.setAnimations(p1Var2.f10762d, p1Var2.f10763e, p1Var2.f10764f, p1Var2.f10765g);
                            fragmentManager2.removeFragment(fragment3);
                            break;
                        case 4:
                            fragment3.setAnimations(p1Var2.f10762d, p1Var2.f10763e, p1Var2.f10764f, p1Var2.f10765g);
                            fragmentManager2.hideFragment(fragment3);
                            break;
                        case 5:
                            fragment3.setAnimations(p1Var2.f10762d, p1Var2.f10763e, p1Var2.f10764f, p1Var2.f10765g);
                            fragmentManager2.setExitAnimationOrder(fragment3, false);
                            fragmentManager2.showFragment(fragment3);
                            break;
                        case 6:
                            fragment3.setAnimations(p1Var2.f10762d, p1Var2.f10763e, p1Var2.f10764f, p1Var2.f10765g);
                            fragmentManager2.detachFragment(fragment3);
                            break;
                        case 7:
                            fragment3.setAnimations(p1Var2.f10762d, p1Var2.f10763e, p1Var2.f10764f, p1Var2.f10765g);
                            fragmentManager2.setExitAnimationOrder(fragment3, false);
                            fragmentManager2.attachFragment(fragment3);
                            break;
                        case 8:
                            fragmentManager2.setPrimaryNavigationFragment(fragment3);
                            break;
                        case 9:
                            fragmentManager2.setPrimaryNavigationFragment(fragment);
                            break;
                        case 10:
                            fragmentManager2.setMaxLifecycle(fragment3, p1Var2.f10767i);
                            break;
                    }
                    i5++;
                    fragment = null;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x017a  */
    private void executeOpsTogether(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<d1> arrayList3;
        boolean z;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int i7 = i2;
        boolean z5 = arrayList.get(i7).p;
        ArrayList<Fragment> arrayList4 = this.mTmpAddedFragments;
        if (arrayList4 == null) {
            this.mTmpAddedFragments = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.mTmpAddedFragments.addAll(this.mFragmentStore.f());
        Fragment primaryNavigationFragment = getPrimaryNavigationFragment();
        int i8 = i7;
        boolean z6 = false;
        while (true) {
            int i9 = 1;
            if (i8 >= i3) {
                boolean z7 = z5;
                boolean z8 = z6;
                this.mTmpAddedFragments.clear();
                if (!z7 && this.mCurState >= 1) {
                    for (int i10 = i7; i10 < i3; i10++) {
                        Iterator it = arrayList.get(i10).f10770a.iterator();
                        while (it.hasNext()) {
                            Fragment fragment = ((p1) it.next()).b;
                            if (fragment != null && fragment.mFragmentManager != null) {
                                this.mFragmentStore.g(createOrGetFragmentStateManager(fragment));
                            }
                        }
                    }
                }
                executeOps(arrayList, arrayList2, i2, i3);
                boolean zBooleanValue = arrayList2.get(i3 - 1).booleanValue();
                if (z8 && (arrayList3 = this.mBackStackChangeListeners) != null && !arrayList3.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator<a> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(fragmentsFromRecord(it2.next()));
                    }
                    for (d1 d1Var : this.mBackStackChangeListeners) {
                        Iterator it3 = linkedHashSet.iterator();
                        while (it3.hasNext()) {
                            d1Var.Y((Fragment) it3.next(), zBooleanValue);
                        }
                    }
                    for (d1 d1Var2 : this.mBackStackChangeListeners) {
                        Iterator it4 = linkedHashSet.iterator();
                        while (it4.hasNext()) {
                            d1Var2.O((Fragment) it4.next(), zBooleanValue);
                        }
                    }
                }
                for (int i11 = i7; i11 < i3; i11++) {
                    a aVar = arrayList.get(i11);
                    if (zBooleanValue) {
                        for (int size = aVar.f10770a.size() - 1; size >= 0; size--) {
                            Fragment fragment2 = ((p1) aVar.f10770a.get(size)).b;
                            if (fragment2 != null) {
                                createOrGetFragmentStateManager(fragment2).moveToExpectedState();
                            }
                        }
                    } else {
                        Iterator it5 = aVar.f10770a.iterator();
                        while (it5.hasNext()) {
                            Fragment fragment3 = ((p1) it5.next()).b;
                            if (fragment3 != null) {
                                createOrGetFragmentStateManager(fragment3).moveToExpectedState();
                            }
                        }
                    }
                }
                moveToState(this.mCurState, true);
                for (k kVar : collectChangedControllers(arrayList, i7, i3)) {
                    kVar.f10742d = zBooleanValue;
                    kVar.i();
                    kVar.d();
                }
                while (i7 < i3) {
                    a aVar2 = arrayList.get(i7);
                    if (arrayList2.get(i7).booleanValue() && aVar2.t >= 0) {
                        aVar2.t = -1;
                    }
                    if (aVar2.q != null) {
                        for (int i12 = 0; i12 < aVar2.q.size(); i12++) {
                            ((Runnable) aVar2.q.get(i12)).run();
                        }
                        aVar2.q = null;
                    }
                    i7++;
                }
                if (z8) {
                    reportBackStackChanged();
                    return;
                }
                return;
            }
            a aVar3 = arrayList.get(i8);
            boolean zBooleanValue2 = arrayList2.get(i8).booleanValue();
            ArrayList<Fragment> arrayList5 = this.mTmpAddedFragments;
            if (zBooleanValue2) {
                z = z5;
                i4 = i8;
                z2 = z6;
                int i13 = 1;
                z3 = false;
                ArrayList arrayList6 = aVar3.f10770a;
                int size2 = arrayList6.size() - 1;
                while (size2 >= 0) {
                    p1 p1Var = (p1) arrayList6.get(size2);
                    int i14 = p1Var.f10760a;
                    if (i14 != i13) {
                        if (i14 != 3) {
                            switch (i14) {
                                case 6:
                                    arrayList5.add(p1Var.b);
                                    break;
                                case 8:
                                    primaryNavigationFragment = null;
                                    break;
                                case 9:
                                    primaryNavigationFragment = p1Var.b;
                                    break;
                                case 10:
                                    p1Var.f10767i = p1Var.f10766h;
                                    break;
                            }
                        } else {
                            arrayList5.add(p1Var.b);
                        }
                        size2--;
                        i13 = 1;
                    }
                    arrayList5.remove(p1Var.b);
                    size2--;
                    i13 = 1;
                }
            } else {
                ArrayList arrayList7 = aVar3.f10770a;
                int i15 = 0;
                while (i15 < arrayList7.size()) {
                    p1 p1Var2 = (p1) arrayList7.get(i15);
                    int i16 = p1Var2.f10760a;
                    if (i16 != i9) {
                        z4 = z5;
                        if (i16 != 2) {
                            if (i16 == 3 || i16 == 6) {
                                arrayList5.remove(p1Var2.b);
                                Fragment fragment4 = p1Var2.b;
                                if (fragment4 == primaryNavigationFragment) {
                                    arrayList7.add(i15, new p1(fragment4, 9));
                                    i15++;
                                    i5 = 1;
                                    primaryNavigationFragment = null;
                                }
                            } else if (i16 == 7) {
                                i5 = 1;
                            } else if (i16 == 8) {
                                arrayList7.add(i15, new p1(9, primaryNavigationFragment, 0));
                                p1Var2.f10761c = true;
                                i15++;
                                primaryNavigationFragment = p1Var2.b;
                            }
                            i5 = 1;
                        } else {
                            Fragment fragment5 = p1Var2.b;
                            int i17 = fragment5.mContainerId;
                            int size3 = arrayList5.size() - 1;
                            boolean z9 = false;
                            while (size3 >= 0) {
                                int i18 = size3;
                                Fragment fragment6 = arrayList5.get(size3);
                                int i19 = i8;
                                if (fragment6.mContainerId != i17) {
                                    z6 = z6;
                                } else if (fragment6 == fragment5) {
                                    z6 = z6;
                                    z9 = true;
                                } else {
                                    if (fragment6 == primaryNavigationFragment) {
                                        i6 = 0;
                                        arrayList7.add(i15, new p1(9, fragment6, 0));
                                        i15++;
                                        primaryNavigationFragment = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    p1 p1Var3 = new p1(3, fragment6, i6);
                                    p1Var3.f10762d = p1Var2.f10762d;
                                    p1Var3.f10764f = p1Var2.f10764f;
                                    p1Var3.f10763e = p1Var2.f10763e;
                                    p1Var3.f10765g = p1Var2.f10765g;
                                    arrayList7.add(i15, p1Var3);
                                    arrayList5.remove(fragment6);
                                    i15++;
                                    primaryNavigationFragment = primaryNavigationFragment;
                                }
                                size3 = i18 - 1;
                                z6 = z6;
                                i8 = i19;
                            }
                            i8 = i8;
                            z6 = z6;
                            i5 = 1;
                            if (z9) {
                                arrayList7.remove(i15);
                                i15--;
                            } else {
                                p1Var2.f10760a = 1;
                                p1Var2.f10761c = true;
                                arrayList5.add(fragment5);
                            }
                        }
                        i15 += i5;
                        i9 = i5;
                        z6 = z6;
                        z5 = z4;
                        i8 = i8;
                    } else {
                        z4 = z5;
                        i5 = i9;
                    }
                    i8 = i8;
                    z6 = z6;
                    arrayList5.add(p1Var2.b);
                    i15 += i5;
                    i9 = i5;
                    z6 = z6;
                    z5 = z4;
                    i8 = i8;
                }
                z = z5;
                i4 = i8;
                z2 = z6;
                z3 = false;
            }
            z6 = (z2 || aVar3.f10775g) ? true : z3;
            i8 = i4 + 1;
            z5 = z;
        }
    }

    private int findBackStackIndex(String str, int i2, boolean z) {
        ArrayList<a> arrayList = this.mBackStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i2 < 0) {
            if (z) {
                return 0;
            }
            return this.mBackStack.size() - 1;
        }
        int size = this.mBackStack.size() - 1;
        while (size >= 0) {
            a aVar = this.mBackStack.get(size);
            if ((str != null && str.equals(aVar.f10777i)) || (i2 >= 0 && i2 == aVar.t)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.mBackStack.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            a aVar2 = this.mBackStack.get(size - 1);
            if ((str == null || !str.equals(aVar2.f10777i)) && (i2 < 0 || i2 != aVar2.t)) {
                break;
            }
            size--;
        }
        return size;
    }

    @NonNull
    public static <F extends Fragment> F findFragment(@NonNull View view) {
        F f2 = (F) findViewFragment(view);
        if (f2 != null) {
            return f2;
        }
        androidx.core.view.d2.o(view, "View ", " does not have a Fragment set");
        return null;
    }

    @NonNull
    public static FragmentManager findFragmentManager(@NonNull View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentFindViewFragment = findViewFragment(view);
        if (fragmentFindViewFragment != null) {
            if (fragmentFindViewFragment.isAdded()) {
                return fragmentFindViewFragment.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentFindViewFragment + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        androidx.core.view.d2.o(view, "View ", " is not within a subclass of FragmentActivity.");
        return null;
    }

    public static Fragment findViewFragment(@NonNull View view) {
        while (view != null) {
            Fragment viewFragment = getViewFragment(view);
            if (viewFragment != null) {
                return viewFragment;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void forcePostponedTransactions() {
        for (k kVar : collectAllSpecialEffectsController()) {
            if (kVar.f10743e) {
                if (isLoggingEnabled(2)) {
                    Log.v(TAG, "SpecialEffectsController: Forcing postponed operations");
                }
                kVar.f10743e = false;
                kVar.d();
            }
        }
    }

    private Set<Fragment> fragmentsFromRecord(@NonNull a aVar) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < aVar.f10770a.size(); i2++) {
            Fragment fragment = ((p1) aVar.f10770a.get(i2)).b;
            if (fragment != null && aVar.f10775g) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    private boolean generateOpsForPendingActions(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        synchronized (this.mPendingActions) {
            int i2 = 0;
            if (this.mPendingActions.isEmpty()) {
                return false;
            }
            try {
                int size = this.mPendingActions.size();
                boolean zA = false;
                while (true) {
                    ArrayList<e1> arrayList3 = this.mPendingActions;
                    if (i2 >= size) {
                        arrayList3.clear();
                        this.mHost.f10731c.removeCallbacks(this.mExecCommit);
                        return zA;
                    }
                    zA |= arrayList3.get(i2).a(arrayList, arrayList2);
                    i2++;
                }
            } catch (Throwable th) {
                this.mPendingActions.clear();
                this.mHost.f10731c.removeCallbacks(this.mExecCommit);
                throw th;
            }
        }
    }

    @NonNull
    private j1 getChildNonConfig(@NonNull Fragment fragment) {
        j1 j1Var = this.mNonConfig;
        HashMap map = j1Var.b;
        j1 j1Var2 = (j1) map.get(fragment.mWho);
        if (j1Var2 != null) {
            return j1Var2;
        }
        j1 j1Var3 = new j1(j1Var.f10736d);
        map.put(fragment.mWho, j1Var3);
        return j1Var3;
    }

    private ViewGroup getFragmentContainer(@NonNull Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.mContainer.c()) {
            return null;
        }
        View viewB = this.mContainer.b(fragment.mContainerId);
        if (viewB instanceof ViewGroup) {
            return (ViewGroup) viewB;
        }
        return null;
    }

    public static Fragment getViewFragment(@NonNull View view) {
        Object tag = view.getTag(androidx.fragment.b.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean isLoggingEnabled(int i2) {
        return DEBUG || Log.isLoggable(TAG, i2);
    }

    private boolean isMenuAvailable(@NonNull Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.checkForMenus();
    }

    private boolean isParentAdded() {
        Fragment fragment = this.mParent;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.mParent.getParentFragmentManager().isParentAdded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Configuration configuration) {
        if (isParentAdded()) {
            dispatchConfigurationChanged(configuration, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Integer num) {
        if (isParentAdded() && num.intValue() == 80) {
            dispatchLowMemory(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(androidx.core.app.s sVar) {
        if (isParentAdded()) {
            dispatchMultiWindowModeChanged(sVar.a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(androidx.core.app.f1 f1Var) {
        if (isParentAdded()) {
            dispatchPictureInPictureModeChanged(f1Var.a(), false);
        }
    }

    private boolean popBackStackImmediate(String str, int i2, int i3) {
        execPendingActions(false);
        ensureExecReady(true);
        Fragment fragment = this.mPrimaryNav;
        if (fragment != null && i2 < 0 && str == null && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return true;
        }
        boolean zPopBackStackState = popBackStackState(this.mTmpRecords, this.mTmpIsPop, str, i2, i3);
        if (zPopBackStackState) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
                cleanupExec();
            } catch (Throwable th) {
                cleanupExec();
                throw th;
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.b.values().removeAll(Collections.singleton(null));
        return zPopBackStackState;
    }

    private void removeRedundantOperationsAndExecute(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            defpackage.e.f("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!arrayList.get(i2).p) {
                if (i3 != i2) {
                    executeOpsTogether(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (arrayList2.get(i2).booleanValue()) {
                    while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).p) {
                        i3++;
                    }
                }
                executeOpsTogether(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            executeOpsTogether(arrayList, arrayList2, i3, size);
        }
    }

    private void reportBackStackChanged() {
        if (this.mBackStackChangeListeners != null) {
            for (int i2 = 0; i2 < this.mBackStackChangeListeners.size(); i2++) {
                this.mBackStackChangeListeners.get(i2).onBackStackChanged();
            }
        }
    }

    public static int reverseTransit(int i2) {
        if (i2 == 4097) {
            return 8194;
        }
        if (i2 == 8194) {
            return 4097;
        }
        if (i2 == 8197) {
            return 4100;
        }
        if (i2 != 4099) {
            return i2 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    private void setVisibleRemovingFragment(@NonNull Fragment fragment) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (fragmentContainer.getTag(androidx.fragment.b.visible_removing_fragment_view_tag) == null) {
                    fragmentContainer.setTag(androidx.fragment.b.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) fragmentContainer.getTag(androidx.fragment.b.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    private void startPendingDeferredFragments() {
        Iterator it = this.mFragmentStore.d().iterator();
        while (it.hasNext()) {
            performPendingDeferredStart((FragmentStateManager) it.next());
        }
    }

    private void throwException(RuntimeException runtimeException) {
        Log.e(TAG, runtimeException.getMessage());
        Log.e(TAG, "Activity state:");
        PrintWriter printWriter = new PrintWriter(new a2());
        j0 j0Var = this.mHost;
        if (j0Var == null) {
            try {
                dump("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e(TAG, "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            ((d0) j0Var).f10695e.dump("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e(TAG, "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    private void updateOnBackPressedCallbackEnabled() {
        synchronized (this.mPendingActions) {
            try {
                if (this.mPendingActions.isEmpty()) {
                    this.mOnBackPressedCallback.setEnabled(getBackStackEntryCount() > 0 && isPrimaryNavigation(this.mParent));
                } else {
                    this.mOnBackPressedCallback.setEnabled(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addBackStackState(a aVar) {
        if (this.mBackStack == null) {
            this.mBackStack = new ArrayList<>();
        }
        this.mBackStack.add(aVar);
    }

    public FragmentStateManager addFragment(@NonNull Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            androidx.fragment.app.strictmode.b.d(fragment, str);
        }
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "add: " + fragment);
        }
        FragmentStateManager fragmentStateManagerCreateOrGetFragmentStateManager = createOrGetFragmentStateManager(fragment);
        fragment.mFragmentManager = this;
        this.mFragmentStore.g(fragmentStateManagerCreateOrGetFragmentStateManager);
        if (!fragment.mDetached) {
            this.mFragmentStore.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
        return fragmentStateManagerCreateOrGetFragmentStateManager;
    }

    public void addFragmentOnAttachListener(@NonNull k1 k1Var) {
        this.mOnAttachListeners.add(k1Var);
    }

    public void addOnBackStackChangedListener(@NonNull d1 d1Var) {
        if (this.mBackStackChangeListeners == null) {
            this.mBackStackChangeListeners = new ArrayList<>();
        }
        this.mBackStackChangeListeners.add(d1Var);
    }

    public void addRetainedFragment(@NonNull Fragment fragment) {
        this.mNonConfig.J3(fragment);
    }

    public int allocBackStackIndex() {
        return this.mBackStackIndex.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    public void attachController(@NonNull j0 j0Var, @NonNull g0 g0Var, Fragment fragment) {
        if (this.mHost != null) {
            defpackage.e.f("Already attached");
            return;
        }
        this.mHost = j0Var;
        this.mContainer = g0Var;
        this.mParent = fragment;
        if (fragment != null) {
            addFragmentOnAttachListener(new v0(fragment));
        } else if (j0Var instanceof k1) {
            addFragmentOnAttachListener((k1) j0Var);
        }
        if (this.mParent != null) {
            updateOnBackPressedCallbackEnabled();
        }
        if (j0Var instanceof androidx.activity.k0) {
            androidx.activity.k0 k0Var = (androidx.activity.k0) j0Var;
            androidx.activity.i0 onBackPressedDispatcher = k0Var.getOnBackPressedDispatcher();
            this.mOnBackPressedDispatcher = onBackPressedDispatcher;
            LifecycleOwner lifecycleOwner = k0Var;
            if (fragment != null) {
                lifecycleOwner = fragment;
            }
            onBackPressedDispatcher.b(this.mOnBackPressedCallback, lifecycleOwner);
        }
        int i2 = 0;
        if (fragment != null) {
            this.mNonConfig = fragment.mFragmentManager.getChildNonConfig(fragment);
        } else if (j0Var instanceof ViewModelStoreOwner) {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) j0Var).get$viewModelStore();
            i1 i1Var = j1.f10733h;
            this.mNonConfig = (j1) new ViewModelProvider(viewModelStore, j1.f10733h).get(j1.class);
        } else {
            this.mNonConfig = new j1(false);
        }
        this.mNonConfig.f10739g = isStateSaved();
        this.mFragmentStore.f10757d = this.mNonConfig;
        Object obj = this.mHost;
        if ((obj instanceof androidx.savedstate.h) && fragment == null) {
            androidx.savedstate.f savedStateRegistry = ((androidx.savedstate.h) obj).getSavedStateRegistry();
            savedStateRegistry.c(SAVED_STATE_KEY, new a0(this, 1));
            Bundle bundleA = savedStateRegistry.a(SAVED_STATE_KEY);
            if (bundleA != null) {
                restoreSaveStateInternal(bundleA);
            }
        }
        Object obj2 = this.mHost;
        if (obj2 instanceof androidx.activity.result.h) {
            androidx.activity.result.g activityResultRegistry = ((androidx.activity.result.h) obj2).getActivityResultRegistry();
            String strConcat = "FragmentManager:".concat(fragment != null ? androidx.camera.camera2.internal.l.v(new StringBuilder(), fragment.mWho, ":") : "");
            this.mStartActivityForResult = activityResultRegistry.c(strConcat.concat("StartActivityForResult"), new androidx.activity.result.contract.k(2), new w0(this));
            this.mStartIntentSenderForResult = activityResultRegistry.c(strConcat.concat("StartIntentSenderForResult"), new androidx.activity.result.contract.k(4), new x0(this));
            this.mRequestPermissions = activityResultRegistry.c(strConcat.concat("RequestPermissions"), new androidx.activity.result.contract.k(i2), new q0(this));
        }
        Object obj3 = this.mHost;
        if (obj3 instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj3).addOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
        }
        Object obj4 = this.mHost;
        if (obj4 instanceof androidx.core.content.d) {
            ((androidx.core.content.d) obj4).addOnTrimMemoryListener(this.mOnTrimMemoryListener);
        }
        Object obj5 = this.mHost;
        if (obj5 instanceof androidx.core.app.b1) {
            ((androidx.core.app.b1) obj5).addOnMultiWindowModeChangedListener(this.mOnMultiWindowModeChangedListener);
        }
        Object obj6 = this.mHost;
        if (obj6 instanceof androidx.core.app.d1) {
            ((androidx.core.app.d1) obj6).addOnPictureInPictureModeChangedListener(this.mOnPictureInPictureModeChangedListener);
        }
        Object obj7 = this.mHost;
        if ((obj7 instanceof androidx.core.view.m) && fragment == null) {
            ((androidx.core.view.m) obj7).addMenuProvider(this.mMenuProvider);
        }
    }

    public void attachFragment(@NonNull Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.mFragmentStore.a(fragment);
            if (isLoggingEnabled(2)) {
                Log.v(TAG, "add from attach: " + fragment);
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
    }

    @NonNull
    public q1 beginTransaction() {
        return new a(this);
    }

    public boolean checkForMenus() {
        boolean zIsMenuAvailable = false;
        for (Fragment fragment : this.mFragmentStore.e()) {
            if (fragment != null) {
                zIsMenuAvailable = isMenuAvailable(fragment);
            }
            if (zIsMenuAvailable) {
                return true;
            }
        }
        return false;
    }

    public void clearBackStack(@NonNull String str) {
        enqueueAction(new z0(this, str, 0), false);
    }

    public boolean clearBackStackState(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        if (restoreBackStackState(arrayList, arrayList2, str)) {
            return popBackStackState(arrayList, arrayList2, str, -1, 1);
        }
        return false;
    }

    public final void clearFragmentResult(@NonNull String str) {
        this.mResults.remove(str);
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "Clearing fragment result with key " + str);
        }
    }

    public final void clearFragmentResultListener(@NonNull String str) {
        c1 c1VarRemove = this.mResultListeners.remove(str);
        if (c1VarRemove != null) {
            c1VarRemove.b();
        }
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "Clearing FragmentResultListener for key " + str);
        }
    }

    @NonNull
    public FragmentStateManager createOrGetFragmentStateManager(@NonNull Fragment fragment) {
        o1 o1Var = this.mFragmentStore;
        FragmentStateManager fragmentStateManager = (FragmentStateManager) o1Var.b.get(fragment.mWho);
        if (fragmentStateManager != null) {
            return fragmentStateManager;
        }
        FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment);
        fragmentStateManager2.restoreState(this.mHost.b.getClassLoader());
        fragmentStateManager2.setFragmentManagerState(this.mCurState);
        return fragmentStateManager2;
    }

    public void detachFragment(@NonNull Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (isLoggingEnabled(2)) {
                Log.v(TAG, "remove from detach: " + fragment);
            }
            o1 o1Var = this.mFragmentStore;
            synchronized (o1Var.f10755a) {
                o1Var.f10755a.remove(fragment);
            }
            fragment.mAdded = false;
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
            setVisibleRemovingFragment(fragment);
        }
    }

    public void dispatchActivityCreated() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f10739g = false;
        dispatchStateChange(4);
    }

    public void dispatchAttach() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f10739g = false;
        dispatchStateChange(0);
    }

    public void dispatchConfigurationChanged(@NonNull Configuration configuration, boolean z) {
        if (z && (this.mHost instanceof androidx.core.content.c)) {
            throwException(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z) {
                    fragment.mChildFragmentManager.dispatchConfigurationChanged(configuration, true);
                }
            }
        }
    }

    public boolean dispatchContextItemSelected(@NonNull MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchCreate() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f10739g = false;
        dispatchStateChange(1);
    }

    public boolean dispatchCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.mCurState < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null && isParentMenuVisible(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.mCreatedMenus != null) {
            for (int i2 = 0; i2 < this.mCreatedMenus.size(); i2++) {
                Fragment fragment2 = this.mCreatedMenus.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.mCreatedMenus = arrayList;
        return z;
    }

    public void dispatchDestroy() {
        this.mDestroyed = true;
        execPendingActions(true);
        endAnimatingAwayFragments();
        clearBackStackStateViewModels();
        dispatchStateChange(-1);
        Object obj = this.mHost;
        if (obj instanceof androidx.core.content.d) {
            ((androidx.core.content.d) obj).removeOnTrimMemoryListener(this.mOnTrimMemoryListener);
        }
        Object obj2 = this.mHost;
        if (obj2 instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj2).removeOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
        }
        Object obj3 = this.mHost;
        if (obj3 instanceof androidx.core.app.b1) {
            ((androidx.core.app.b1) obj3).removeOnMultiWindowModeChangedListener(this.mOnMultiWindowModeChangedListener);
        }
        Object obj4 = this.mHost;
        if (obj4 instanceof androidx.core.app.d1) {
            ((androidx.core.app.d1) obj4).removeOnPictureInPictureModeChangedListener(this.mOnPictureInPictureModeChangedListener);
        }
        Object obj5 = this.mHost;
        if ((obj5 instanceof androidx.core.view.m) && this.mParent == null) {
            ((androidx.core.view.m) obj5).removeMenuProvider(this.mMenuProvider);
        }
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher != null) {
            this.mOnBackPressedCallback.remove();
            this.mOnBackPressedDispatcher = null;
        }
        androidx.activity.result.b bVar = this.mStartActivityForResult;
        if (bVar != null) {
            bVar.b();
            this.mStartIntentSenderForResult.b();
            this.mRequestPermissions.b();
        }
    }

    public void dispatchDestroyView() {
        dispatchStateChange(1);
    }

    public void dispatchLowMemory(boolean z) {
        if (z && (this.mHost instanceof androidx.core.content.d)) {
            throwException(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z) {
                    fragment.mChildFragmentManager.dispatchLowMemory(true);
                }
            }
        }
    }

    public void dispatchMultiWindowModeChanged(boolean z, boolean z2) {
        if (z2 && (this.mHost instanceof androidx.core.app.b1)) {
            throwException(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.dispatchMultiWindowModeChanged(z, true);
                }
            }
        }
    }

    public void dispatchOnAttachFragment(@NonNull Fragment fragment) {
        Iterator<k1> it = this.mOnAttachListeners.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    public void dispatchOnHiddenChanged() {
        for (Fragment fragment : this.mFragmentStore.e()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.dispatchOnHiddenChanged();
            }
        }
    }

    public boolean dispatchOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void dispatchOptionsMenuClosed(@NonNull Menu menu) {
        if (this.mCurState < 1) {
            return;
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public void dispatchPause() {
        dispatchStateChange(5);
    }

    public void dispatchPictureInPictureModeChanged(boolean z, boolean z2) {
        if (z2 && (this.mHost instanceof androidx.core.app.d1)) {
            throwException(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.dispatchPictureInPictureModeChanged(z, true);
                }
            }
        }
    }

    public boolean dispatchPrepareOptionsMenu(@NonNull Menu menu) {
        boolean z = false;
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null && isParentMenuVisible(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public void dispatchPrimaryNavigationFragmentChanged() {
        updateOnBackPressedCallbackEnabled();
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    public void dispatchResume() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f10739g = false;
        dispatchStateChange(7);
    }

    public void dispatchStart() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f10739g = false;
        dispatchStateChange(5);
    }

    public void dispatchStop() {
        this.mStopped = true;
        this.mNonConfig.f10739g = true;
        dispatchStateChange(4);
    }

    public void dispatchViewCreated() {
        dispatchStateChange(2);
    }

    public void dump(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strO = androidx.camera.camera2.internal.l.o(str, "    ");
        o1 o1Var = this.mFragmentStore;
        ArrayList arrayList = o1Var.f10755a;
        String strO2 = androidx.camera.camera2.internal.l.o(str, "    ");
        HashMap map = o1Var.b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : map.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment fragment = fragmentStateManager.getFragment();
                    printWriter.println(fragment);
                    fragment.dump(strO2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size3; i2++) {
                Fragment fragment2 = (Fragment) arrayList.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList2 = this.mCreatedMenus;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size2; i3++) {
                Fragment fragment3 = this.mCreatedMenus.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<a> arrayList3 = this.mBackStack;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = this.mBackStack.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                printWriter.println(aVar.toString());
                aVar.q(strO, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.mBackStackIndex.get());
        synchronized (this.mPendingActions) {
            try {
                int size4 = this.mPendingActions.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i5 = 0; i5 < size4; i5++) {
                        Object obj = (e1) this.mPendingActions.get(i5);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i5);
                        printWriter.print(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.mHost);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.mContainer);
        if (this.mParent != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mParent);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.mCurState);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.mStateSaved);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.mNeedMenuInvalidate);
        }
    }

    public void enqueueAction(@NonNull e1 e1Var, boolean z) {
        if (!z) {
            if (this.mHost == null) {
                if (this.mDestroyed) {
                    defpackage.e.f("FragmentManager has been destroyed");
                    return;
                } else {
                    defpackage.e.f("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            checkStateLoss();
        }
        synchronized (this.mPendingActions) {
            try {
                if (this.mHost == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.mPendingActions.add(e1Var);
                    scheduleCommit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean execPendingActions(boolean z) {
        ensureExecReady(z);
        boolean z2 = false;
        while (generateOpsForPendingActions(this.mTmpRecords, this.mTmpIsPop)) {
            z2 = true;
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
                cleanupExec();
            } catch (Throwable th) {
                cleanupExec();
                throw th;
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.b.values().removeAll(Collections.singleton(null));
        return z2;
    }

    public void execSingleAction(@NonNull e1 e1Var, boolean z) {
        if (z && (this.mHost == null || this.mDestroyed)) {
            return;
        }
        ensureExecReady(z);
        if (e1Var.a(this.mTmpRecords, this.mTmpIsPop)) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
                cleanupExec();
            } catch (Throwable th) {
                cleanupExec();
                throw th;
            }
        }
        updateOnBackPressedCallbackEnabled();
        doPendingDeferredStart();
        this.mFragmentStore.b.values().removeAll(Collections.singleton(null));
    }

    public boolean executePendingTransactions() {
        boolean zExecPendingActions = execPendingActions(true);
        forcePostponedTransactions();
        return zExecPendingActions;
    }

    public Fragment findActiveFragment(@NonNull String str) {
        return this.mFragmentStore.b(str);
    }

    public Fragment findFragmentById(int i2) {
        o1 o1Var = this.mFragmentStore;
        ArrayList arrayList = o1Var.f10755a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i2) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : o1Var.b.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.getFragment();
                if (fragment2.mFragmentId == i2) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public Fragment findFragmentByTag(String str) {
        o1 o1Var = this.mFragmentStore;
        ArrayList arrayList = o1Var.f10755a;
        if (str != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) arrayList.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (FragmentStateManager fragmentStateManager : o1Var.b.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.getFragment();
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public Fragment findFragmentByWho(@NonNull String str) {
        return this.mFragmentStore.c(str);
    }

    public int getActiveFragmentCount() {
        return this.mFragmentStore.b.size();
    }

    @NonNull
    public List<Fragment> getActiveFragments() {
        return this.mFragmentStore.e();
    }

    @NonNull
    public y0 getBackStackEntryAt(int i2) {
        return this.mBackStack.get(i2);
    }

    public int getBackStackEntryCount() {
        ArrayList<a> arrayList = this.mBackStack;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @NonNull
    public g0 getContainer() {
        return this.mContainer;
    }

    public Fragment getFragment(@NonNull Bundle bundle, @NonNull String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentFindActiveFragment = findActiveFragment(string);
        if (fragmentFindActiveFragment == null) {
            throwException(new IllegalStateException(defpackage.w.n("Fragment no longer exists for key ", str, ": unique id ", string)));
        }
        return fragmentFindActiveFragment;
    }

    @NonNull
    public i0 getFragmentFactory() {
        i0 i0Var = this.mFragmentFactory;
        if (i0Var != null) {
            return i0Var;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getFragmentFactory() : this.mHostFragmentFactory;
    }

    @NonNull
    public o1 getFragmentStore() {
        return this.mFragmentStore;
    }

    @NonNull
    public List<Fragment> getFragments() {
        return this.mFragmentStore.f();
    }

    @NonNull
    public j0 getHost() {
        return this.mHost;
    }

    @NonNull
    public LayoutInflater.Factory2 getLayoutInflaterFactory() {
        return this.mLayoutInflaterFactory;
    }

    @NonNull
    public o0 getLifecycleCallbacksDispatcher() {
        return this.mLifecycleCallbacksDispatcher;
    }

    public Fragment getParent() {
        return this.mParent;
    }

    public Fragment getPrimaryNavigationFragment() {
        return this.mPrimaryNav;
    }

    @NonNull
    public i2 getSpecialEffectsControllerFactory() {
        i2 i2Var = this.mSpecialEffectsControllerFactory;
        if (i2Var != null) {
            return i2Var;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getSpecialEffectsControllerFactory() : this.mDefaultSpecialEffectsControllerFactory;
    }

    public androidx.fragment.app.strictmode.a getStrictModePolicy() {
        return this.mStrictModePolicy;
    }

    @NonNull
    public ViewModelStore getViewModelStore(@NonNull Fragment fragment) {
        HashMap map = this.mNonConfig.f10735c;
        ViewModelStore viewModelStore = (ViewModelStore) map.get(fragment.mWho);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        map.put(fragment.mWho, viewModelStore2);
        return viewModelStore2;
    }

    public void handleOnBackPressed() {
        execPendingActions(true);
        if (this.mOnBackPressedCallback.isEnabled()) {
            popBackStackImmediate();
        } else {
            this.mOnBackPressedDispatcher.c();
        }
    }

    public void hideFragment(@NonNull Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        setVisibleRemovingFragment(fragment);
    }

    public void invalidateMenuForFragment(@NonNull Fragment fragment) {
        if (fragment.mAdded && isMenuAvailable(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    public boolean isParentHidden(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    public boolean isParentMenuVisible(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    public boolean isPrimaryNavigation(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.getPrimaryNavigationFragment()) && isPrimaryNavigation(fragmentManager.mParent);
    }

    public boolean isStateAtLeast(int i2) {
        return this.mCurState >= i2;
    }

    public boolean isStateSaved() {
        return this.mStateSaved || this.mStopped;
    }

    public void launchRequestPermissions(@NonNull Fragment fragment, @NonNull String[] strArr, int i2) {
        if (this.mRequestPermissions == null) {
            this.mHost.getClass();
            return;
        }
        this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
        this.mRequestPermissions.a(strArr);
    }

    public void launchStartActivityForResult(@NonNull Fragment fragment, @NonNull Intent intent, int i2, Bundle bundle) {
        if (this.mStartActivityForResult != null) {
            this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.mStartActivityForResult.a(intent);
            return;
        }
        j0 j0Var = this.mHost;
        if (i2 == -1) {
            j0Var.b.startActivity(intent, bundle);
        } else {
            j0Var.getClass();
            defpackage.e.f("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public void launchStartIntentSenderForResult(@NonNull Fragment fragment, @NonNull IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mStartIntentSenderForResult == null) {
            j0 j0Var = this.mHost;
            if (i2 == -1) {
                androidx.core.app.d.A(j0Var.f10730a, intentSender, i2, intent, i3, i4, i5, bundle);
                return;
            } else {
                j0Var.getClass();
                defpackage.e.f("Starting intent sender with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra(EXTRA_CREATED_FILLIN_INTENT, true);
            }
            if (isLoggingEnabled(2)) {
                Log.v(TAG, "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        androidx.activity.result.i iVar = new androidx.activity.result.i(intentSender);
        iVar.x(intent);
        iVar.y(i4, i3);
        IntentSenderRequest intentSenderRequestD = iVar.d();
        this.mLaunchedFragments.addLast(new LaunchedFragmentInfo(fragment.mWho, i2));
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.mStartIntentSenderForResult.a(intentSenderRequestD);
    }

    public void moveToState(int i2, boolean z) {
        j0 j0Var;
        if (this.mHost == null && i2 != -1) {
            defpackage.e.f("No activity");
            return;
        }
        if (z || i2 != this.mCurState) {
            this.mCurState = i2;
            o1 o1Var = this.mFragmentStore;
            HashMap map = o1Var.b;
            Iterator it = o1Var.f10755a.iterator();
            while (it.hasNext()) {
                FragmentStateManager fragmentStateManager = (FragmentStateManager) map.get(((Fragment) it.next()).mWho);
                if (fragmentStateManager != null) {
                    fragmentStateManager.moveToExpectedState();
                }
            }
            for (FragmentStateManager fragmentStateManager2 : map.values()) {
                if (fragmentStateManager2 != null) {
                    fragmentStateManager2.moveToExpectedState();
                    Fragment fragment = fragmentStateManager2.getFragment();
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !o1Var.f10756c.containsKey(fragment.mWho)) {
                            o1Var.i(fragmentStateManager2.saveState(), fragment.mWho);
                        }
                        o1Var.h(fragmentStateManager2);
                    }
                }
            }
            startPendingDeferredFragments();
            if (this.mNeedMenuInvalidate && (j0Var = this.mHost) != null && this.mCurState == 7) {
                ((d0) j0Var).f10695e.invalidateMenu();
                this.mNeedMenuInvalidate = false;
            }
        }
    }

    public void noteStateNotSaved() {
        if (this.mHost == null) {
            return;
        }
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.f10739g = false;
        for (Fragment fragment : this.mFragmentStore.f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public void onContainerAvailable(@NonNull FragmentContainerView fragmentContainerView) {
        View view;
        for (FragmentStateManager fragmentStateManager : this.mFragmentStore.d()) {
            Fragment fragment = fragmentStateManager.getFragment();
            if (fragment.mContainerId == fragmentContainerView.getId() && (view = fragment.mView) != null && view.getParent() == null) {
                fragment.mContainer = fragmentContainerView;
                fragmentStateManager.addViewToContainer();
            }
        }
    }

    @NonNull
    @Deprecated
    public q1 openTransaction() {
        return beginTransaction();
    }

    public void performPendingDeferredStart(@NonNull FragmentStateManager fragmentStateManager) {
        Fragment fragment = fragmentStateManager.getFragment();
        if (fragment.mDeferStart) {
            if (this.mExecutingActions) {
                this.mHavePendingDeferredStart = true;
            } else {
                fragment.mDeferStart = false;
                fragmentStateManager.moveToExpectedState();
            }
        }
    }

    public void popBackStack(int i2, int i3, boolean z) {
        if (i2 >= 0) {
            enqueueAction(new f1(this, null, i2, i3), z);
        } else {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Bad id: "));
        }
    }

    public boolean popBackStackState(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        int iFindBackStackIndex = findBackStackIndex(str, i2, (i3 & 1) != 0);
        if (iFindBackStackIndex < 0) {
            return false;
        }
        for (int size = this.mBackStack.size() - 1; size >= iFindBackStackIndex; size--) {
            arrayList.add(this.mBackStack.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public void putFragment(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            throwException(new IllegalStateException(androidx.compose.ui.unit.a.l(fragment, "Fragment ", " is not currently in the FragmentManager")));
        }
        bundle.putString(str, fragment.mWho);
    }

    public void registerFragmentLifecycleCallbacks(@NonNull a1 a1Var, boolean z) {
        this.mLifecycleCallbacksDispatcher.f10754a.add(new n0(a1Var, z));
    }

    public void removeFragment(@NonNull Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        o1 o1Var = this.mFragmentStore;
        synchronized (o1Var.f10755a) {
            o1Var.f10755a.remove(fragment);
        }
        fragment.mAdded = false;
        if (isMenuAvailable(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
        fragment.mRemoving = true;
        setVisibleRemovingFragment(fragment);
    }

    public void removeFragmentOnAttachListener(@NonNull k1 k1Var) {
        this.mOnAttachListeners.remove(k1Var);
    }

    public void removeOnBackStackChangedListener(@NonNull d1 d1Var) {
        ArrayList<d1> arrayList = this.mBackStackChangeListeners;
        if (arrayList != null) {
            arrayList.remove(d1Var);
        }
    }

    public void removeRetainedFragment(@NonNull Fragment fragment) {
        this.mNonConfig.O3(fragment);
    }

    public void restoreAllState(Parcelable parcelable, h1 h1Var) {
        if (this.mHost instanceof ViewModelStoreOwner) {
            throwException(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        }
        this.mNonConfig.P3(h1Var);
        restoreSaveStateInternal(parcelable);
    }

    public void restoreBackStack(@NonNull String str) {
        enqueueAction(new z0(this, str, 1), false);
    }

    public boolean restoreBackStackState(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        BackStackState backStackStateRemove = this.mBackStackStates.remove(str);
        boolean z = false;
        if (backStackStateRemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        for (a aVar : arrayList) {
            if (aVar.u) {
                Iterator it = aVar.f10770a.iterator();
                while (it.hasNext()) {
                    Fragment fragment = ((p1) it.next()).b;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator it2 = backStackStateRemove.a(this, map).iterator();
        while (it2.hasNext()) {
            ((a) it2.next()).a(arrayList, arrayList2);
            z = true;
        }
        return z;
    }

    public void restoreSaveState(Parcelable parcelable) {
        if (this.mHost instanceof androidx.savedstate.h) {
            throwException(new IllegalStateException("You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner."));
        }
        restoreSaveStateInternal(parcelable);
    }

    public void restoreSaveStateInternal(Parcelable parcelable) {
        FragmentStateManager fragmentStateManager;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith(RESULT_KEY_PREFIX) && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.mHost.b.getClassLoader());
                this.mResults.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith(FRAGMENT_KEY_PREFIX) && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.mHost.b.getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        HashMap map2 = this.mFragmentStore.f10756c;
        map2.clear();
        map2.putAll(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.mFragmentStore.b.clear();
        Iterator<String> it = fragmentManagerState.mActive.iterator();
        while (it.hasNext()) {
            Bundle bundleI = this.mFragmentStore.i(null, it.next());
            if (bundleI != null) {
                Fragment fragment = (Fragment) this.mNonConfig.f10734a.get(((FragmentState) bundleI.getParcelable("state")).b);
                if (fragment != null) {
                    if (isLoggingEnabled(2)) {
                        Log.v(TAG, "restoreSaveState: re-attaching retained " + fragment);
                    }
                    fragmentStateManager = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment, bundleI);
                } else {
                    fragmentStateManager = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, this.mHost.b.getClassLoader(), getFragmentFactory(), bundleI);
                }
                Fragment fragment2 = fragmentStateManager.getFragment();
                fragment2.mSavedFragmentState = bundleI;
                fragment2.mFragmentManager = this;
                if (isLoggingEnabled(2)) {
                    Log.v(TAG, "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                }
                fragmentStateManager.restoreState(this.mHost.b.getClassLoader());
                this.mFragmentStore.g(fragmentStateManager);
                fragmentStateManager.setFragmentManagerState(this.mCurState);
            }
        }
        j1 j1Var = this.mNonConfig;
        j1Var.getClass();
        for (Fragment fragment3 : new ArrayList(j1Var.f10734a.values())) {
            if (this.mFragmentStore.b.get(fragment3.mWho) == null) {
                if (isLoggingEnabled(2)) {
                    Log.v(TAG, "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + fragmentManagerState.mActive);
                }
                this.mNonConfig.O3(fragment3);
                fragment3.mFragmentManager = this;
                FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment3);
                fragmentStateManager2.setFragmentManagerState(1);
                fragmentStateManager2.moveToExpectedState();
                fragment3.mRemoving = true;
                fragmentStateManager2.moveToExpectedState();
            }
        }
        o1 o1Var = this.mFragmentStore;
        ArrayList<String> arrayList = fragmentManagerState.mAdded;
        o1Var.f10755a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                Fragment fragmentB = o1Var.b(str3);
                if (fragmentB == null) {
                    defpackage.e.f(defpackage.w.D("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (isLoggingEnabled(2)) {
                    Log.v(TAG, "restoreSaveState: added (" + str3 + "): " + fragmentB);
                }
                o1Var.a(fragmentB);
            }
        }
        if (fragmentManagerState.mBackStack != null) {
            this.mBackStack = new ArrayList<>(fragmentManagerState.mBackStack.length);
            int i2 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.mBackStack;
                if (i2 >= backStackRecordStateArr.length) {
                    break;
                }
                a aVarB = backStackRecordStateArr[i2].b(this);
                if (isLoggingEnabled(2)) {
                    StringBuilder sbR = defpackage.w.r(i2, "restoreAllState: back stack #", " (index ");
                    sbR.append(aVarB.t);
                    sbR.append("): ");
                    sbR.append(aVarB);
                    Log.v(TAG, sbR.toString());
                    PrintWriter printWriter = new PrintWriter(new a2());
                    aVarB.q("  ", printWriter, false);
                    printWriter.close();
                }
                this.mBackStack.add(aVarB);
                i2++;
            }
        } else {
            this.mBackStack = null;
        }
        this.mBackStackIndex.set(fragmentManagerState.mBackStackIndex);
        String str4 = fragmentManagerState.mPrimaryNavActiveWho;
        if (str4 != null) {
            Fragment fragmentFindActiveFragment = findActiveFragment(str4);
            this.mPrimaryNav = fragmentFindActiveFragment;
            dispatchParentPrimaryNavigationFragmentChanged(fragmentFindActiveFragment);
        }
        ArrayList<String> arrayList2 = fragmentManagerState.mBackStackStateKeys;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                this.mBackStackStates.put(arrayList2.get(i3), fragmentManagerState.mBackStackStates.get(i3));
            }
        }
        this.mLaunchedFragments = new ArrayDeque<>(fragmentManagerState.mLaunchedFragments);
    }

    @Deprecated
    public h1 retainNonConfig() {
        if (this.mHost instanceof ViewModelStoreOwner) {
            throwException(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        }
        return this.mNonConfig.N3();
    }

    public Parcelable saveAllState() {
        if (this.mHost instanceof androidx.savedstate.h) {
            throwException(new IllegalStateException("You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner."));
        }
        Bundle bundleLambda$attachController$4 = lambda$attachController$4();
        if (bundleLambda$attachController$4.isEmpty()) {
            return null;
        }
        return bundleLambda$attachController$4;
    }

    @NonNull
    /* JADX INFO: renamed from: saveAllStateInternal, reason: merged with bridge method [inline-methods] */
    public Bundle lambda$attachController$4() {
        BackStackRecordState[] backStackRecordStateArr;
        ArrayList<String> arrayList;
        int size;
        Bundle bundle = new Bundle();
        forcePostponedTransactions();
        endAnimatingAwayFragments();
        execPendingActions(true);
        this.mStateSaved = true;
        this.mNonConfig.f10739g = true;
        o1 o1Var = this.mFragmentStore;
        o1Var.getClass();
        HashMap map = o1Var.b;
        ArrayList<String> arrayList2 = new ArrayList<>(map.size());
        for (FragmentStateManager fragmentStateManager : map.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment = fragmentStateManager.getFragment();
                o1Var.i(fragmentStateManager.saveState(), fragment.mWho);
                arrayList2.add(fragment.mWho);
                if (isLoggingEnabled(2)) {
                    Log.v(TAG, "Saved state of " + fragment + ComposeSessionReplayConstants.Formats.COLON_SPACE + fragment.mSavedFragmentState);
                }
            }
        }
        HashMap map2 = this.mFragmentStore.f10756c;
        if (!map2.isEmpty()) {
            o1 o1Var2 = this.mFragmentStore;
            synchronized (o1Var2.f10755a) {
                try {
                    backStackRecordStateArr = null;
                    if (o1Var2.f10755a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList<>(o1Var2.f10755a.size());
                        for (Fragment fragment2 : o1Var2.f10755a) {
                            arrayList.add(fragment2.mWho);
                            if (isLoggingEnabled(2)) {
                                Log.v(TAG, "saveAllState: adding fragment (" + fragment2.mWho + "): " + fragment2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList<a> arrayList3 = this.mBackStack;
            if (arrayList3 != null && (size = arrayList3.size()) > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i2 = 0; i2 < size; i2++) {
                    backStackRecordStateArr[i2] = new BackStackRecordState(this.mBackStack.get(i2));
                    if (isLoggingEnabled(2)) {
                        StringBuilder sbR = defpackage.w.r(i2, "saveAllState: adding back stack #", ComposeSessionReplayConstants.Formats.COLON_SPACE);
                        sbR.append(this.mBackStack.get(i2));
                        Log.v(TAG, sbR.toString());
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.mActive = arrayList2;
            fragmentManagerState.mAdded = arrayList;
            fragmentManagerState.mBackStack = backStackRecordStateArr;
            fragmentManagerState.mBackStackIndex = this.mBackStackIndex.get();
            Fragment fragment3 = this.mPrimaryNav;
            if (fragment3 != null) {
                fragmentManagerState.mPrimaryNavActiveWho = fragment3.mWho;
            }
            fragmentManagerState.mBackStackStateKeys.addAll(this.mBackStackStates.keySet());
            fragmentManagerState.mBackStackStates.addAll(this.mBackStackStates.values());
            fragmentManagerState.mLaunchedFragments = new ArrayList<>(this.mLaunchedFragments);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.mResults.keySet()) {
                bundle.putBundle(defpackage.w.k(RESULT_KEY_PREFIX, str), this.mResults.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(defpackage.w.k(FRAGMENT_KEY_PREFIX, str2), (Bundle) map2.get(str2));
            }
        } else if (isLoggingEnabled(2)) {
            Log.v(TAG, "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public void saveBackStack(@NonNull String str) {
        enqueueAction(new z0(this, str, 2), false);
    }

    public boolean saveBackStackState(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        int i2;
        int i3;
        int i4;
        byte b = -1;
        int iFindBackStackIndex = findBackStackIndex(str, -1, true);
        if (iFindBackStackIndex < 0) {
            return false;
        }
        for (int i5 = iFindBackStackIndex; i5 < this.mBackStack.size(); i5++) {
            a aVar = this.mBackStack.get(i5);
            if (!aVar.p) {
                throwException(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + aVar + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        int i6 = iFindBackStackIndex;
        while (true) {
            i2 = 8;
            i3 = 2;
            if (i6 >= this.mBackStack.size()) {
                break;
            }
            a aVar2 = this.mBackStack.get(i6);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (p1 p1Var : aVar2.f10770a) {
                b = b;
                Fragment fragment = p1Var.b;
                if (fragment != null) {
                    if (!p1Var.f10761c || (i4 = p1Var.f10760a) == 1 || i4 == 2 || i4 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i7 = p1Var.f10760a;
                    if (i7 == 1 || i7 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            byte b2 = b;
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sbV = defpackage.w.v("saveBackStack(\"", str, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sbV.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sbV.append(" in ");
                sbV.append(aVar2);
                sbV.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                throwException(new IllegalArgumentException(sbV.toString()));
            }
            i6++;
            b = b2;
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sbV2 = defpackage.w.v("saveBackStack(\"", str, "\") must not contain retained fragments. Found ");
                sbV2.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sbV2.append("fragment ");
                sbV2.append(fragment2);
                throwException(new IllegalArgumentException(sbV2.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.getActiveFragments()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Fragment) it.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.mBackStack.size() - iFindBackStackIndex);
        for (int i8 = iFindBackStackIndex; i8 < this.mBackStack.size(); i8++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        int size = this.mBackStack.size() - 1;
        while (size >= iFindBackStackIndex) {
            a aVarRemove = this.mBackStack.remove(size);
            a aVar3 = new a(aVarRemove);
            ArrayList arrayList5 = aVar3.f10770a;
            int size2 = arrayList5.size() - 1;
            while (size2 >= 0) {
                p1 p1Var2 = (p1) arrayList5.get(size2);
                if (p1Var2.f10761c) {
                    if (p1Var2.f10760a == i2) {
                        p1Var2.f10761c = false;
                        arrayList5.remove(size2 - 1);
                        size2--;
                    } else {
                        int i9 = p1Var2.b.mContainerId;
                        p1Var2.f10760a = i3;
                        p1Var2.f10761c = false;
                        for (int i10 = size2 - 1; i10 >= 0; i10--) {
                            p1 p1Var3 = (p1) arrayList5.get(i10);
                            if (p1Var3.f10761c && p1Var3.b.mContainerId == i9) {
                                arrayList5.remove(i10);
                                size2--;
                            }
                        }
                    }
                }
                size2--;
                i2 = 8;
                i3 = 2;
            }
            arrayList4.set(size - iFindBackStackIndex, new BackStackRecordState(aVar3));
            aVarRemove.u = true;
            arrayList.add(aVarRemove);
            arrayList2.add(Boolean.TRUE);
            size--;
            i2 = 8;
            i3 = 2;
        }
        this.mBackStackStates.put(str, backStackState);
        return true;
    }

    public Fragment.SavedState saveFragmentInstanceState(@NonNull Fragment fragment) {
        o1 o1Var = this.mFragmentStore;
        FragmentStateManager fragmentStateManager = (FragmentStateManager) o1Var.b.get(fragment.mWho);
        if (fragmentStateManager == null || !fragmentStateManager.getFragment().equals(fragment)) {
            throwException(new IllegalStateException(androidx.compose.ui.unit.a.l(fragment, "Fragment ", " is not currently in the FragmentManager")));
        }
        return fragmentStateManager.saveInstanceState();
    }

    public void scheduleCommit() {
        synchronized (this.mPendingActions) {
            try {
                if (this.mPendingActions.size() == 1) {
                    this.mHost.f10731c.removeCallbacks(this.mExecCommit);
                    this.mHost.f10731c.post(this.mExecCommit);
                    updateOnBackPressedCallbackEnabled();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setExitAnimationOrder(@NonNull Fragment fragment, boolean z) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer == null || !(fragmentContainer instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) fragmentContainer).setDrawDisappearingViewsLast(!z);
    }

    public void setFragmentFactory(@NonNull i0 i0Var) {
        this.mFragmentFactory = i0Var;
    }

    public final void setFragmentResult(@NonNull String str, @NonNull Bundle bundle) {
        c1 c1Var = this.mResultListeners.get(str);
        if (c1Var == null || !c1Var.a(Lifecycle.State.STARTED)) {
            this.mResults.put(str, bundle);
        } else {
            c1Var.c(bundle, str);
        }
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    @SuppressLint({"SyntheticAccessor"})
    public final void setFragmentResultListener(@NonNull String str, @NonNull LifecycleOwner lifecycleOwner, @NonNull l1 l1Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        u0 u0Var = new u0(this, str, l1Var, lifecycle);
        c1 c1VarPut = this.mResultListeners.put(str, new c1(lifecycle, l1Var, u0Var));
        if (c1VarPut != null) {
            c1VarPut.b();
        }
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + l1Var);
        }
        lifecycle.addObserver(u0Var);
    }

    public void setMaxLifecycle(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (fragment.equals(findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
        } else {
            retrofit2.b.b("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public void setPrimaryNavigationFragment(Fragment fragment) {
        if (fragment != null && (!fragment.equals(findActiveFragment(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this))) {
            retrofit2.b.b("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
            return;
        }
        Fragment fragment2 = this.mPrimaryNav;
        this.mPrimaryNav = fragment;
        dispatchParentPrimaryNavigationFragmentChanged(fragment2);
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    public void setSpecialEffectsControllerFactory(@NonNull i2 i2Var) {
        this.mSpecialEffectsControllerFactory = i2Var;
    }

    public void setStrictModePolicy(androidx.fragment.app.strictmode.a aVar) {
        this.mStrictModePolicy = aVar;
    }

    public void showFragment(@NonNull Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Log.v(TAG, "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.mParent;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.mParent)));
            sb.append("}");
        } else {
            j0 j0Var = this.mHost;
            if (j0Var != null) {
                sb.append(j0Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.mHost)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public void unregisterFragmentLifecycleCallbacks(@NonNull a1 a1Var) {
        o0 o0Var = this.mLifecycleCallbacksDispatcher;
        synchronized (o0Var.f10754a) {
            try {
                int size = o0Var.f10754a.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (((n0) o0Var.f10754a.get(i2)).f10751a == a1Var) {
                        o0Var.f10754a.remove(i2);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void popBackStack(String str, int i2) {
        enqueueAction(new f1(this, str, -1, i2), false);
    }

    public void popBackStack(int i2, int i3) {
        popBackStack(i2, i3, false);
    }

    public void popBackStack() {
        enqueueAction(new f1(this, null, -1, 0), false);
    }

    public boolean popBackStackImmediate(String str, int i2) {
        return popBackStackImmediate(str, -1, i2);
    }

    public boolean popBackStackImmediate(int i2, int i3) {
        if (i2 >= 0) {
            return popBackStackImmediate(null, i2, i3);
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Bad id: "));
        return false;
    }

    public boolean popBackStackImmediate() {
        return popBackStackImmediate(null, -1, 0);
    }
}
