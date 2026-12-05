package com.facebook.appevents.aam;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.appevents.codeless.internal.e;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15942a = new b();

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void a(HashMap map, String str, String str2) {
        HashMap map2 = d.f15946e;
        switch (str.hashCode()) {
            case 3585:
                if (str.equals("r3")) {
                    str2 = (!x.x(str2, "m", false) && !x.x(str2, "b", false) && !x.x(str2, "ge", false)) ? "f" : "m";
                }
                break;
            case 3586:
                if (str.equals("r4")) {
                    str2 = com.airbnb.lottie.compose.a.m("[^a-z]+", str2, "");
                }
                break;
            case 3587:
                if (str.equals("r5")) {
                    str2 = com.airbnb.lottie.compose.a.m("[^a-z]+", str2, "");
                }
                break;
            case 3588:
                if (str.equals("r6") && StringsKt.K(str2, "-", false)) {
                    str2 = ((String[]) new Regex("-").i(str2).toArray(new String[0]))[0];
                }
                break;
        }
        map.put(str, str2);
    }

    public static final ArrayList b(View view) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(b.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupI = e.i(view);
            if (viewGroupI != null) {
                for (View view2 : e.b(viewGroupI)) {
                    if (view != view2) {
                        arrayList.addAll(f15942a.d(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, b.class);
            return null;
        }
    }

    public static final ArrayList c(View view) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(b.class)) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add(e.h(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    resourceName.getClass();
                    String[] strArr = (String[]) new Regex(RemoteSettings.FORWARD_SLASH_STRING).i(resourceName).toArray(new String[0]);
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    lowerCase.getClass();
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, b.class);
            return null;
        }
    }

    public static final boolean e(ArrayList arrayList, ArrayList arrayList2) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(b.class)) {
            try {
                arrayList.getClass();
                arrayList2.getClass();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    b bVar = f15942a;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(bVar)) {
                        try {
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                if (StringsKt.K(str, (String) it2.next(), false)) {
                                    return true;
                                }
                            }
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, bVar);
                        }
                    }
                }
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, b.class);
                return false;
            }
        }
        return false;
    }

    public static void f(Activity activity) {
        View viewA;
        int iHashCode = activity.hashCode();
        HashMap map = null;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(d.class)) {
            try {
                map = d.f15946e;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, d.class);
            }
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        Object dVar = map.get(numValueOf);
        if (dVar == null) {
            dVar = new d(activity);
            map.put(numValueOf, dVar);
        }
        d dVar2 = (d) dVar;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(d.class)) {
            return;
        }
        try {
            if (set.contains(dVar2)) {
                return;
            }
            try {
                if (!dVar2.f15949d.getAndSet(true) && (viewA = com.facebook.appevents.internal.e.A((Activity) dVar2.f15948c.get())) != null) {
                    ViewTreeObserver viewTreeObserver = viewA.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalFocusChangeListener(dVar2);
                        return;
                    }
                    return;
                    com.facebook.internal.instrument.crashshield.a.a(th, d.class);
                }
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, dVar2);
            }
        } catch (Throwable th3) {
            com.facebook.internal.instrument.crashshield.a.a(th3, d.class);
        }
    }

    public ArrayList d(View view) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0 && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    lowerCase.getClass();
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator it = e.b(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(d((View) it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }
}
