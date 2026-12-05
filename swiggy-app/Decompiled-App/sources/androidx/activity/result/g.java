package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.text.selection.y0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.sequences.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f208a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f209c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f210d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f211e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f212f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f213g = new Bundle();

    public final boolean a(int i2, int i3, Intent intent) {
        String str = (String) this.f208a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.f211e.get(str);
        if ((dVar != null ? dVar.f203a : null) != null) {
            ArrayList arrayList = this.f210d;
            if (arrayList.contains(str)) {
                dVar.f203a.a(dVar.b.c(intent, i3));
                arrayList.remove(str);
                return true;
            }
        }
        this.f212f.remove(str);
        this.f213g.putParcelable(str, new ActivityResult(intent, i3));
        return true;
    }

    public abstract void b(int i2, androidx.activity.result.contract.a aVar, Object obj);

    public final f c(String str, androidx.activity.result.contract.a aVar, a aVar2) {
        str.getClass();
        e(str);
        this.f211e.put(str, new d(aVar, aVar2));
        LinkedHashMap linkedHashMap = this.f212f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            aVar2.a(obj);
        }
        Bundle bundle = this.f213g;
        ActivityResult activityResult = (ActivityResult) com.bumptech.glide.e.v(bundle, str, ActivityResult.class);
        if (activityResult != null) {
            bundle.remove(str);
            aVar2.a(aVar.c(activityResult.b, activityResult.f189a));
        }
        return new f(this, str, aVar, 1);
    }

    public final f d(final String str, LifecycleOwner lifecycleOwner, final androidx.activity.result.contract.a aVar, final a aVar2) {
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(lifecycleOwner);
            Lifecycle.State state = lifecycle.getState();
            sb.append(" is attempting to register while current state is ");
            sb.append(state);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        e(str);
        LinkedHashMap linkedHashMap = this.f209c;
        e eVar = (e) linkedHashMap.get(str);
        if (eVar == null) {
            eVar = new e(lifecycle);
        }
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: androidx.activity.result.c
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                lifecycleOwner2.getClass();
                event.getClass();
                Lifecycle.Event event2 = Lifecycle.Event.ON_START;
                g gVar = this.f193a;
                String str2 = str;
                if (event2 != event) {
                    if (Lifecycle.Event.ON_STOP == event) {
                        gVar.f211e.remove(str2);
                        return;
                    } else {
                        if (Lifecycle.Event.ON_DESTROY == event) {
                            gVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = gVar.f211e;
                Bundle bundle = gVar.f213g;
                LinkedHashMap linkedHashMap3 = gVar.f212f;
                androidx.activity.result.contract.a aVar3 = aVar;
                a aVar4 = aVar2;
                linkedHashMap2.put(str2, new d(aVar3, aVar4));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    aVar4.a(obj);
                }
                ActivityResult activityResult = (ActivityResult) com.bumptech.glide.e.v(bundle, str2, ActivityResult.class);
                if (activityResult != null) {
                    bundle.remove(str2);
                    aVar4.a(aVar3.c(activityResult.b, activityResult.f189a));
                }
            }
        };
        eVar.f204a.addObserver(lifecycleEventObserver);
        eVar.b.add(lifecycleEventObserver);
        linkedHashMap.put(str, eVar);
        return new f(this, str, aVar, 0);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        defpackage.h hVar = new defpackage.h(1);
        for (Number number : new kotlin.sequences.a(new l(hVar, new y0(4, hVar)))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f208a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        com.google.gson.internal.c.u("Sequence contains no element matching the predicate.");
    }

    public final void f(String str) {
        Integer num;
        str.getClass();
        if (!this.f210d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.f208a.remove(num);
        }
        this.f211e.remove(str);
        LinkedHashMap linkedHashMap = this.f212f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder sbV = w.v("Dropping pending result for request ", str, ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbV.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", sbV.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f213g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ComposeSessionReplayConstants.Formats.COLON_SPACE + ((ActivityResult) com.bumptech.glide.e.v(bundle, str, ActivityResult.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f209c;
        e eVar = (e) linkedHashMap2.get(str);
        if (eVar != null) {
            ArrayList arrayList = eVar.b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar.f204a.removeObserver((LifecycleEventObserver) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
