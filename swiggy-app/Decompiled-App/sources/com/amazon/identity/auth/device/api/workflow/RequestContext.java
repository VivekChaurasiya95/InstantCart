package com.amazon.identity.auth.device.api.workflow;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.amazon.identity.auth.device.interactive.InteractiveAPI;
import com.amazon.identity.auth.device.interactive.InteractiveListener;
import com.amazon.identity.auth.device.interactive.InteractiveRequest;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.google.gson.internal.c;
import defpackage.w;
import i.a;
import i.b;
import i.d;
import i.e;
import i.f;
import i.g;
import i.h;
import i.i;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class RequestContext {
    public final e b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Intent f14735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.browser.customtabs.e f14736e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f14733a = UUID.randomUUID();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f14734c = new HashMap();

    public RequestContext(e eVar, Intent intent, androidx.browser.customtabs.e eVar2) {
        this.b = eVar;
        this.f14735d = intent;
        this.f14736e = eVar2;
    }

    public static RequestContext create(Activity activity) {
        return a(new f(activity), null, null);
    }

    public final HashSet a(String str, Class cls) throws ListenerNotFoundException {
        Set set;
        if (str == null) {
            c.t("requestType must be non-null");
            return null;
        }
        synchronized (this.f14734c) {
            set = (Set) this.f14734c.get(str);
        }
        if (set == null || set.isEmpty()) {
            StringBuilder sbV = w.v("No listeners were registered with type \"", str, "\" for RequestContext ");
            sbV.append(this.f14733a);
            sbV.append(". Listener types present: ");
            sbV.append(this.f14734c.keySet());
            throw new ListenerNotFoundException(sbV.toString());
        }
        if (cls == null) {
            return null;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            try {
                hashSet.add(cls.cast((InteractiveListener) it.next()));
            } catch (ClassCastException e2) {
                throw new ListenerNotFoundException("Failed to retrieve listener of class type \"" + cls.toString() + "\" for request type \"" + str + "\"", e2);
            }
        }
        return hashSet;
    }

    public void assertListenerPresent(InteractiveAPI interactiveAPI) throws ListenerNotFoundException {
        if (interactiveAPI != null) {
            a(interactiveAPI.getRequestType(), null);
        } else {
            c.t("api must be non-null");
        }
    }

    public <T extends InteractiveListener<S, U, V>, S, U, V> InteractiveListener<S, U, V> getAggregateListener(InteractiveRequest<T, S, U, V> interactiveRequest) throws ListenerNotFoundException {
        return new a(interactiveRequest.getRequestType(), getListeners(interactiveRequest, interactiveRequest.getListenerClass()));
    }

    public Context getContext() {
        return this.b.a();
    }

    public androidx.browser.customtabs.e getCustomTabsIntent() {
        return this.f14736e;
    }

    public Intent getInvokingIntent() {
        return this.f14735d;
    }

    public <T> Set<T> getListeners(InteractiveAPI interactiveAPI, Class<T> cls) {
        if (interactiveAPI == null) {
            c.t("api must be non-null");
            return null;
        }
        if (cls != null) {
            return a(interactiveAPI.getRequestType(), cls);
        }
        c.t("listenerClass must be non-null");
        return null;
    }

    public void onResume() {
        Objects.toString(this.f14733a);
        b bVarC = this.b.c();
        if (bVarC == null) {
            Objects.toString(this.f14733a);
            return;
        }
        synchronized (bVarC) {
            try {
                boolean z = bVarC.f27498c.size() > 0;
                boolean z2 = bVarC.b.f14705a.size() > 0;
                if (z && z2) {
                    LinkedList linkedList = new LinkedList();
                    for (InteractiveRequestRecord interactiveRequestRecord : bVarC.f27498c) {
                        String requestId = interactiveRequestRecord.getRequestId();
                        if (bVarC.b.hasPendingResponseForRequest(requestId)) {
                            Bundle bundle = interactiveRequestRecord.f14823c;
                            Object objH = bundle != null ? ((d) bVarC.f27499d.get()).h(bundle) : null;
                            if (objH == null) {
                                objH = ((d) bVarC.f27499d.get()).b();
                            }
                            RequestContext requestContext = (RequestContext) ((WeakHashMap) bVarC.f27497a.b).get(objH);
                            if (requestContext == this) {
                                Objects.toString(bVarC.f27500e);
                                requestContext.processResponse(interactiveRequestRecord, bVarC.b.removePendingResponse(requestId));
                                linkedList.add(interactiveRequestRecord);
                            }
                        }
                    }
                    bVarC.f27498c.removeAll(linkedList);
                } else {
                    Objects.toString(bVarC.f27500e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onStartRequest(InteractiveRequestRecord interactiveRequestRecord) {
        if (interactiveRequestRecord == null) {
            c.t("request must be non-null");
            return;
        }
        Objects.toString(this.f14733a);
        interactiveRequestRecord.getRequestId();
        this.b.a(interactiveRequestRecord);
    }

    public void processResponse(InteractiveRequestRecord interactiveRequestRecord, Uri uri) {
        if (interactiveRequestRecord == null) {
            c.t("request must be non-null");
            return;
        }
        if (uri == null) {
            c.t("uri must be non-null");
            return;
        }
        Objects.toString(this.f14733a);
        uri.toString();
        j.a.b.execute(new androidx.appcompat.view.menu.f(this, this.b.a(), uri, interactiveRequestRecord, 2));
    }

    public void registerListener(InteractiveListener<?, ?, ?> interactiveListener) {
        if (interactiveListener == null) {
            c.t("listener must be non-null");
            return;
        }
        String requestType = interactiveListener.getRequestType();
        Objects.toString(this.f14733a);
        interactiveListener.toString();
        synchronized (this.f14734c) {
            try {
                Set hashSet = (Set) this.f14734c.get(requestType);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    this.f14734c.put(requestType, hashSet);
                }
                hashSet.add(interactiveListener);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean unregisterListener(InteractiveListener<?, ?, ?> interactiveListener) {
        if (interactiveListener == null) {
            c.t("listener must be non-null");
            return false;
        }
        String requestType = interactiveListener.getRequestType();
        Objects.toString(this.f14733a);
        interactiveListener.toString();
        synchronized (this.f14734c) {
            try {
                Set set = (Set) this.f14734c.get(requestType);
                if (set == null) {
                    return false;
                }
                return set.remove(interactiveListener);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static RequestContext create(Activity activity, Intent intent, androidx.browser.customtabs.e eVar) {
        return a(new f(activity), intent, eVar);
    }

    @SuppressLint({"NewApi"})
    public static RequestContext create(Fragment fragment, Intent intent, androidx.browser.customtabs.e eVar) {
        return a(new h(fragment), intent, eVar);
    }

    @SuppressLint({"NewApi"})
    public static RequestContext create(Fragment fragment) {
        return a(new h(fragment), null, null);
    }

    public static RequestContext create(FragmentActivity fragmentActivity, Intent intent, androidx.browser.customtabs.e eVar) {
        return a(new g(fragmentActivity), intent, eVar);
    }

    public static RequestContext create(FragmentActivity fragmentActivity) {
        return a(new g(fragmentActivity), null, null);
    }

    public static RequestContext create(androidx.fragment.app.Fragment fragment, Intent intent, androidx.browser.customtabs.e eVar) {
        return a(new i(fragment), intent, eVar);
    }

    public static RequestContext create(androidx.fragment.app.Fragment fragment) {
        return a(new i(fragment), null, null);
    }

    public static RequestContext a(e eVar, Intent intent, androidx.browser.customtabs.e eVar2) {
        Object objB = eVar.b();
        RequestContext requestContext = (RequestContext) ((WeakHashMap) i.c.C().b).get(objB);
        if (requestContext == null) {
            RequestContext requestContext2 = new RequestContext(eVar, intent, eVar2);
            ((WeakHashMap) i.c.C().b).put(objB, requestContext2);
            Objects.toString(requestContext2.f14733a);
            Objects.toString(eVar.b());
            return requestContext2;
        }
        Objects.toString(requestContext.f14733a);
        Objects.toString(eVar.b());
        return requestContext;
    }
}
