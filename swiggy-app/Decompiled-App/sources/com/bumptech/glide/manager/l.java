package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.appcompat.app.w;
import androidx.core.view.d2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import com.bumptech.glide.load.resource.bitmap.t;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Handler.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.material.shape.e f15501k = new com.google.android.material.shape.e(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.o f15502a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f15504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.material.shape.e f15505e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f15509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.work.impl.model.m f15510j;
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f15503c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.g f15506f = new androidx.collection.g(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.g f15507g = new androidx.collection.g(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f15508h = new Bundle();

    public l(com.google.android.material.shape.e eVar, w wVar) {
        eVar = eVar == null ? f15501k : eVar;
        this.f15505e = eVar;
        this.f15504d = new Handler(Looper.getMainLooper(), this);
        androidx.work.impl.model.m mVar = new androidx.work.impl.model.m();
        mVar.f12634a = new HashMap();
        mVar.b = eVar;
        this.f15510j = mVar;
        this.f15509i = (t.f15432h && t.f15431g) ? ((Map) wVar.f330a).containsKey(com.bumptech.glide.f.class) ? new e() : new in.swiggy.android.commonsui.ui.fragment.e(19) : new com.moengage.firebase.a(15);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void c(List list, Map map) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                c(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    public final void b(FragmentManager fragmentManager, androidx.collection.g gVar) {
        android.app.Fragment fragment;
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment2 : fragmentManager.getFragments()) {
                if (fragment2.getView() != null) {
                    gVar.put(fragment2.getView(), fragment2);
                    b(fragment2.getChildFragmentManager(), gVar);
                }
            }
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            Bundle bundle = this.f15508h;
            bundle.putInt(PayU3DS2Constants.KEY, i2);
            try {
                fragment = fragmentManager.getFragment(bundle, PayU3DS2Constants.KEY);
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                gVar.put(fragment.getView(), fragment);
                b(fragment.getChildFragmentManager(), gVar);
            }
            i2 = i3;
        }
    }

    public final com.bumptech.glide.o d(Activity activity, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z) {
        RequestManagerFragment requestManagerFragmentI = i(fragmentManager, fragment);
        com.bumptech.glide.o oVarB = requestManagerFragmentI.b();
        if (oVarB != null) {
            return oVarB;
        }
        com.bumptech.glide.o oVarF = this.f15505e.f(com.bumptech.glide.c.a(activity), requestManagerFragmentI.a(), requestManagerFragmentI.c(), activity);
        if (z) {
            oVarF.onStart();
        }
        requestManagerFragmentI.f(oVarF);
        return oVarF;
    }

    public final com.bumptech.glide.o e(Activity activity) {
        if (com.bumptech.glide.util.n.i()) {
            return f(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return h((FragmentActivity) activity);
        }
        if (activity.isDestroyed()) {
            com.google.gson.internal.c.t("You cannot start a load for a destroyed activity");
            return null;
        }
        this.f15509i.getClass();
        FragmentManager fragmentManager = activity.getFragmentManager();
        Activity activityA = a(activity);
        return d(activity, fragmentManager, null, activityA == null || !activityA.isFinishing());
    }

    public final com.bumptech.glide.o f(Context context) {
        if (context == null) {
            com.google.gson.internal.c.t("You cannot start a load on a null Context");
            return null;
        }
        char[] cArr = com.bumptech.glide.util.n.f15618a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return h((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return e((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f15502a == null) {
            synchronized (this) {
                try {
                    if (this.f15502a == null) {
                        this.f15502a = this.f15505e.f(com.bumptech.glide.c.a(context.getApplicationContext()), new in.swiggy.android.discovery.sheets.a(18), new com.moengage.core.internal.utils.a(19), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f15502a;
    }

    public final com.bumptech.glide.o g(Fragment fragment) {
        com.bumptech.glide.e.h(fragment.getF30397e(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (com.bumptech.glide.util.n.i()) {
            return f(fragment.getF30397e().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            fragment.getActivity();
            this.f15509i.getClass();
        }
        androidx.fragment.app.FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getF30397e();
        return this.f15510j.d(context, com.bumptech.glide.c.a(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    public final com.bumptech.glide.o h(FragmentActivity fragmentActivity) {
        if (com.bumptech.glide.util.n.i()) {
            return f(fragmentActivity.getApplicationContext());
        }
        if (fragmentActivity.isDestroyed()) {
            com.google.gson.internal.c.t("You cannot start a load for a destroyed activity");
            return null;
        }
        this.f15509i.getClass();
        Activity activityA = a(fragmentActivity);
        return this.f15510j.d(fragmentActivity, com.bumptech.glide.c.a(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), activityA == null || !activityA.isFinishing());
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        Object obj2;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = message.arg1 == 1;
        int i2 = message.what;
        Handler handler = this.f15504d;
        Object objRemove = null;
        if (i2 != 1) {
            if (i2 != 2) {
                z = false;
            } else {
                androidx.fragment.app.FragmentManager fragmentManager = (androidx.fragment.app.FragmentManager) message.obj;
                HashMap map = this.f15503c;
                SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) map.get(fragmentManager);
                SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
                if (supportRequestManagerFragment2 != supportRequestManagerFragment) {
                    if (z3 || fragmentManager.isDestroyed()) {
                        if (fragmentManager.isDestroyed()) {
                            if (Log.isLoggable("RMRetriever", 5)) {
                                LogInstrumentation.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                            }
                        } else if (Log.isLoggable("RMRetriever", 6)) {
                            LogInstrumentation.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
                        }
                        supportRequestManagerFragment.t1().b();
                    } else {
                        q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
                        q1VarBeginTransaction.g(0, supportRequestManagerFragment, "com.bumptech.glide.manager", 1);
                        if (supportRequestManagerFragment2 != null) {
                            q1VarBeginTransaction.i(supportRequestManagerFragment2);
                        }
                        q1VarBeginTransaction.f();
                        handler.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
                        if (Log.isLoggable("RMRetriever", 3)) {
                            LogInstrumentation.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                        }
                        z2 = true;
                        z = false;
                    }
                }
                objRemove = map.remove(fragmentManager);
                obj = fragmentManager;
                z2 = true;
                obj2 = obj;
            }
            obj2 = null;
        } else {
            FragmentManager fragmentManager2 = (FragmentManager) message.obj;
            HashMap map2 = this.b;
            RequestManagerFragment requestManagerFragment = (RequestManagerFragment) map2.get(fragmentManager2);
            RequestManagerFragment requestManagerFragment2 = (RequestManagerFragment) fragmentManager2.findFragmentByTag("com.bumptech.glide.manager");
            if (requestManagerFragment2 != requestManagerFragment) {
                if (requestManagerFragment2 != null && requestManagerFragment2.b() != null) {
                    d2.i("We've added two fragments with requests! Old: ", requestManagerFragment2, " New: ", requestManagerFragment);
                    return false;
                }
                if (z3 || fragmentManager2.isDestroyed()) {
                    if (Log.isLoggable("RMRetriever", 5)) {
                        if (fragmentManager2.isDestroyed()) {
                            LogInstrumentation.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                        } else {
                            LogInstrumentation.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                        }
                    }
                    requestManagerFragment.a().b();
                } else {
                    FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().add(requestManagerFragment, "com.bumptech.glide.manager");
                    if (requestManagerFragment2 != null) {
                        fragmentTransactionAdd.remove(requestManagerFragment2);
                    }
                    fragmentTransactionAdd.commitAllowingStateLoss();
                    handler.obtainMessage(1, 1, 0, fragmentManager2).sendToTarget();
                    if (Log.isLoggable("RMRetriever", 3)) {
                        LogInstrumentation.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                    }
                    z2 = true;
                    z = false;
                    obj2 = null;
                }
            }
            objRemove = map2.remove(fragmentManager2);
            obj = fragmentManager2;
            z2 = true;
            obj2 = obj;
        }
        if (Log.isLoggable("RMRetriever", 5) && z && objRemove == null) {
            LogInstrumentation.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z2;
    }

    public final RequestManagerFragment i(FragmentManager fragmentManager, android.app.Fragment fragment) {
        HashMap map = this.b;
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) map.get(fragmentManager);
        if (requestManagerFragment != null) {
            return requestManagerFragment;
        }
        RequestManagerFragment requestManagerFragment2 = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (requestManagerFragment2 != null) {
            return requestManagerFragment2;
        }
        RequestManagerFragment requestManagerFragment3 = new RequestManagerFragment();
        requestManagerFragment3.e(fragment);
        map.put(fragmentManager, requestManagerFragment3);
        fragmentManager.beginTransaction().add(requestManagerFragment3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.f15504d.obtainMessage(1, fragmentManager).sendToTarget();
        return requestManagerFragment3;
    }
}
