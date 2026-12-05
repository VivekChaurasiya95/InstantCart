package androidx.navigation.fragment;

import android.util.Log;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f10959a;

    public d(e eVar) {
        this.f10959a = eVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int iNextIndex;
        lifecycleOwner.getClass();
        event.getClass();
        int i2 = c.f10958a[event.ordinal()];
        e eVar = this.f10959a;
        if (i2 == 1) {
            DialogFragment dialogFragment = (DialogFragment) lifecycleOwner;
            Iterable iterable = (Iterable) eVar.b().f11062e.f87960a.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e(((androidx.navigation.l) it.next()).f11053f, dialogFragment.getTag())) {
                        return;
                    }
                }
            }
            dialogFragment.dismiss();
            return;
        }
        Object obj = null;
        if (i2 == 2) {
            DialogFragment dialogFragment2 = (DialogFragment) lifecycleOwner;
            for (Object obj2 : (Iterable) eVar.b().f11063f.f87960a.getValue()) {
                if (Intrinsics.e(((androidx.navigation.l) obj2).f11053f, dialogFragment2.getTag())) {
                    obj = obj2;
                }
            }
            androidx.navigation.l lVar = (androidx.navigation.l) obj;
            if (lVar != null) {
                eVar.b().c(lVar);
                return;
            }
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            }
            DialogFragment dialogFragment3 = (DialogFragment) lifecycleOwner;
            for (Object obj3 : (Iterable) eVar.b().f11063f.f87960a.getValue()) {
                if (Intrinsics.e(((androidx.navigation.l) obj3).f11053f, dialogFragment3.getTag())) {
                    obj = obj3;
                }
            }
            androidx.navigation.l lVar2 = (androidx.navigation.l) obj;
            if (lVar2 != null) {
                eVar.b().c(lVar2);
            }
            dialogFragment3.getLifecycle().removeObserver(this);
            return;
        }
        DialogFragment dialogFragment4 = (DialogFragment) lifecycleOwner;
        if (dialogFragment4.requireDialog().isShowing()) {
            return;
        }
        List list = (List) eVar.b().f11062e.f87960a.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (Intrinsics.e(((androidx.navigation.l) listIterator.previous()).f11053f, dialogFragment4.getTag())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        androidx.navigation.l lVar3 = (androidx.navigation.l) CollectionsKt.W(iNextIndex, list);
        if (!Intrinsics.e(CollectionsKt.d0(list), lVar3)) {
            Log.i("DialogFragmentNavigator", "Dialog " + dialogFragment4 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
        }
        if (lVar3 != null) {
            eVar.l(iNextIndex, lVar3, false);
        }
    }
}
