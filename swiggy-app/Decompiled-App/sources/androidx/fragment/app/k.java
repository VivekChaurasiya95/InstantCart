package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.camera.camera2.internal.l2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f10740a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10743e;

    public k(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.f10740a = viewGroup;
        this.b = new ArrayList();
        this.f10741c = new ArrayList();
    }

    public static void a(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (androidx.core.view.z0.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                a(childAt, arrayList);
            }
        }
    }

    public static void e(androidx.collection.g gVar, View view) {
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        String strF = androidx.core.view.o0.f(view);
        if (strF != null) {
            gVar.put(strF, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    e(gVar, childAt);
                }
            }
        }
    }

    public static final k h(ViewGroup viewGroup, FragmentManager fragmentManager) {
        viewGroup.getClass();
        fragmentManager.getClass();
        fragmentManager.getSpecialEffectsControllerFactory().getClass();
        Object tag = viewGroup.getTag(androidx.fragment.b.special_effects_controller_view_tag);
        if (tag instanceof k) {
            return (k) tag;
        }
        k kVar = new k(viewGroup);
        viewGroup.setTag(androidx.fragment.b.special_effects_controller_view_tag, kVar);
        return kVar;
    }

    public final void b(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, FragmentStateManager fragmentStateManager) {
        synchronized (this.b) {
            androidx.core.os.f fVar = new androidx.core.os.f();
            Fragment fragment = fragmentStateManager.getFragment();
            fragment.getClass();
            c2 c2VarF = f(fragment);
            if (c2VarF != null) {
                c2VarF.c(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact);
                return;
            }
            final c2 c2Var = new c2(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact, fragmentStateManager, fVar);
            this.b.add(c2Var);
            final int i2 = 0;
            c2Var.f10689d.add(new Runnable(this) { // from class: androidx.fragment.app.b2
                public final /* synthetic */ k b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = i2;
                    c2 c2Var2 = c2Var;
                    k kVar = this.b;
                    switch (i3) {
                        case 0:
                            if (kVar.b.contains(c2Var2)) {
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = c2Var2.f10687a;
                                View view = c2Var2.f10688c.mView;
                                view.getClass();
                                specialEffectsController$Operation$State2.applyState(view);
                            }
                            break;
                        default:
                            kVar.b.remove(c2Var2);
                            kVar.f10741c.remove(c2Var2);
                            break;
                    }
                }
            });
            final int i3 = 1;
            c2Var.f10689d.add(new Runnable(this) { // from class: androidx.fragment.app.b2
                public final /* synthetic */ k b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    c2 c2Var2 = c2Var;
                    k kVar = this.b;
                    switch (i4) {
                        case 0:
                            if (kVar.b.contains(c2Var2)) {
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = c2Var2.f10687a;
                                View view = c2Var2.f10688c.mView;
                                view.getClass();
                                specialEffectsController$Operation$State2.applyState(view);
                            }
                            break;
                        default:
                            kVar.b.remove(c2Var2);
                            kVar.f10741c.remove(c2Var2);
                            break;
                    }
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:246:0x0761  */
    /* JADX WARN: Code duplicated, block: B:248:0x076e  */
    /* JADX WARN: Code duplicated, block: B:249:0x0772  */
    /* JADX WARN: Code duplicated, block: B:251:0x077b  */
    /* JADX WARN: Code duplicated, block: B:252:0x077f  */
    /* JADX WARN: Code duplicated, block: B:254:0x0783  */
    /* JADX WARN: Code duplicated, block: B:255:0x0787  */
    /* JADX WARN: Code duplicated, block: B:257:0x079b  */
    /* JADX WARN: Code duplicated, block: B:259:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:262:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:264:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:265:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:268:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:271:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:276:0x0827  */
    /* JADX WARN: Code duplicated, block: B:280:0x083d  */
    /* JADX WARN: Code duplicated, block: B:285:0x085d  */
    /* JADX WARN: Code duplicated, block: B:289:0x0882  */
    /* JADX WARN: Code duplicated, block: B:291:0x0886  */
    /* JADX WARN: Code duplicated, block: B:293:0x088c  */
    /* JADX WARN: Code duplicated, block: B:294:0x0893  */
    /* JADX WARN: Code duplicated, block: B:296:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:305:0x08e0 A[LOOP:10: B:303:0x08da->B:305:0x08e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:308:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:348:0x0855 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0837 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0875 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x08d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x08ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0857 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:259:0x07a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:271:0x07ee, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:280:0x083d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:285:0x085d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:296:0x08ac, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:308:0x08fc, please report this as an issue */
    public final void c(ArrayList arrayList, boolean z) {
        Object next;
        Object objPrevious;
        ArrayList<f> arrayList2;
        String str;
        ArrayList arrayList3;
        boolean z2;
        String str2;
        Iterator it;
        View view;
        View view2;
        Rect rect;
        String str3;
        ArrayList arrayList4;
        x1 x1Var;
        x1 x1Var2;
        int i2;
        Rect rect2;
        View view3;
        int i3;
        int i4;
        boolean zContainsValue;
        Context context;
        ArrayList<f> arrayList5;
        boolean z3;
        boolean z4;
        c2 c2VarB;
        Fragment fragment;
        View view4;
        e0 e0VarE;
        Animation animation;
        e0 e0VarE2;
        final Animator animator;
        final c2 c2VarB2;
        Fragment fragment2;
        boolean z5;
        ArrayList arrayList6;
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            c2 c2Var = (c2) next;
            e2 e2Var = SpecialEffectsController$Operation$State.Companion;
            View view5 = c2Var.f10688c.mView;
            view5.getClass();
            e2Var.getClass();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA = e2.a(view5);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State && c2Var.f10687a != specialEffectsController$Operation$State) {
                break;
            }
        }
        c2 c2Var2 = (c2) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            c2 c2Var3 = (c2) objPrevious;
            e2 e2Var2 = SpecialEffectsController$Operation$State.Companion;
            View view6 = c2Var3.f10688c.mView;
            view6.getClass();
            e2Var2.getClass();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA2 = e2.a(view6);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$StateA2 != specialEffectsController$Operation$State2 && c2Var3.f10687a == specialEffectsController$Operation$State2) {
                break;
            }
        }
        c2 c2Var4 = (c2) objPrevious;
        int i5 = 2;
        boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(2);
        String str4 = " to ";
        String str5 = FragmentManager.TAG;
        if (zIsLoggingEnabled) {
            Log.v(FragmentManager.TAG, "Executing operations from " + c2Var2 + " to " + c2Var4);
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList<h> arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList(arrayList);
        Fragment fragment3 = ((c2) CollectionsKt.c0(arrayList)).f10688c;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            x xVar = ((c2) it3.next()).f10688c.mAnimationInfo;
            x xVar2 = fragment3.mAnimationInfo;
            xVar.b = xVar2.b;
            xVar.f10816c = xVar2.f10816c;
            xVar.f10817d = xVar2.f10817d;
            xVar.f10818e = xVar2.f10818e;
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            c2 c2Var5 = (c2) it4.next();
            androidx.core.os.f fVar = new androidx.core.os.f();
            c2Var5.d();
            LinkedHashSet linkedHashSet = c2Var5.f10690e;
            linkedHashSet.add(fVar);
            int i6 = i5;
            arrayList7.add(new f(c2Var5, fVar, z));
            androidx.core.os.f fVar2 = new androidx.core.os.f();
            c2Var5.d();
            linkedHashSet.add(fVar2);
            arrayList8.add(new h(c2Var5, fVar2, z, !z ? c2Var5 != c2Var4 : c2Var5 != c2Var2));
            c2Var5.f10689d.add(new c(arrayList9, c2Var5, this));
            i5 = i6;
        }
        int i7 = i5;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList10 = new ArrayList();
        for (Object obj : arrayList8) {
            if (!((h) obj).d()) {
                arrayList10.add(obj);
            }
        }
        ArrayList<h> arrayList11 = new ArrayList();
        for (Object obj2 : arrayList10) {
            if (((h) obj2).e() != null) {
                arrayList11.add(obj2);
            }
        }
        x1 x1Var3 = null;
        for (h hVar : arrayList11) {
            x1 x1VarE = hVar.e();
            if (x1Var3 != null && x1VarE != x1Var3) {
                StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb.append(hVar.b().f10688c);
                Object objH = hVar.h();
                sb.append(" returned Transition ");
                sb.append(objH);
                sb.append(" which uses a different Transition type than other Fragments.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            x1Var3 = x1VarE;
        }
        ViewGroup viewGroup = this.f10740a;
        if (x1Var3 == null) {
            for (h hVar2 : arrayList8) {
                linkedHashMap.put(hVar2.b(), Boolean.FALSE);
                hVar2.a();
            }
            arrayList2 = arrayList7;
            str = " to ";
            arrayList3 = arrayList9;
        } else {
            View view7 = new View(viewGroup.getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList12 = new ArrayList();
            ArrayList arrayList13 = new ArrayList();
            arrayList2 = arrayList7;
            androidx.collection.g gVar = new androidx.collection.g(0);
            Object obj3 = null;
            View view8 = null;
            boolean z6 = false;
            for (h hVar3 : arrayList8) {
                if (!hVar3.i() || c2Var2 == null) {
                    rect = rect3;
                    str3 = str4;
                    arrayList4 = arrayList9;
                    rect3 = rect;
                    x1Var3 = x1Var3;
                    arrayList13 = arrayList13;
                    str4 = str3;
                    view8 = view8;
                    arrayList9 = arrayList4;
                    gVar = gVar;
                } else {
                    str3 = str4;
                    Fragment fragment4 = c2Var2.f10688c;
                    if (c2Var4 != null) {
                        Fragment fragment5 = c2Var4.f10688c;
                        View view9 = view8;
                        Object objT = x1Var3.t(x1Var3.f(hVar3.g()));
                        arrayList4 = arrayList9;
                        ArrayList<String> sharedElementSourceNames = fragment5.getSharedElementSourceNames();
                        sharedElementSourceNames.getClass();
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        ArrayList<String> sharedElementSourceNames2 = fragment4.getSharedElementSourceNames();
                        sharedElementSourceNames2.getClass();
                        View view10 = view7;
                        ArrayList<String> sharedElementTargetNames = fragment4.getSharedElementTargetNames();
                        sharedElementTargetNames.getClass();
                        Rect rect4 = rect3;
                        int size = sharedElementTargetNames.size();
                        ArrayList arrayList14 = arrayList13;
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = size;
                            int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i8));
                            if (iIndexOf != -1) {
                                sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i8));
                            }
                            i8++;
                            size = i9;
                        }
                        ArrayList<String> sharedElementTargetNames2 = fragment5.getSharedElementTargetNames();
                        sharedElementTargetNames2.getClass();
                        Pair pair = !z ? new Pair(fragment4.getExitTransitionCallback(), fragment5.getEnterTransitionCallback()) : new Pair(fragment4.getEnterTransitionCallback(), fragment5.getExitTransitionCallback());
                        androidx.core.app.i1 i1Var = (androidx.core.app.i1) pair.f87263a;
                        androidx.core.app.i1 i1Var2 = (androidx.core.app.i1) pair.b;
                        int i10 = 0;
                        for (int size2 = sharedElementSourceNames.size(); i10 < size2; size2 = size2) {
                            gVar.put(sharedElementSourceNames.get(i10), sharedElementTargetNames2.get(i10));
                            i10++;
                        }
                        if (FragmentManager.isLoggingEnabled(i7)) {
                            Log.v(FragmentManager.TAG, ">>> entering view names <<<");
                            Iterator<String> it5 = sharedElementTargetNames2.iterator();
                            while (true) {
                                Iterator<String> it6 = it5;
                                if (!it5.hasNext()) {
                                    break;
                                }
                                Log.v(FragmentManager.TAG, "Name: " + it6.next());
                                it5 = it6;
                                x1Var3 = x1Var3;
                            }
                            x1Var = x1Var3;
                            Log.v(FragmentManager.TAG, ">>> exiting view names <<<");
                            for (Iterator<String> it7 = sharedElementSourceNames.iterator(); it7.hasNext(); it7 = it7) {
                                Log.v(FragmentManager.TAG, "Name: " + it7.next());
                            }
                        } else {
                            x1Var = x1Var3;
                        }
                        androidx.collection.g gVar2 = new androidx.collection.g(0);
                        View view11 = fragment4.mView;
                        view11.getClass();
                        e(gVar2, view11);
                        gVar2.n(sharedElementSourceNames);
                        if (i1Var != null) {
                            if (FragmentManager.isLoggingEnabled(i7)) {
                                Log.v(FragmentManager.TAG, "Executing exit callback for operation " + c2Var2);
                            }
                            i1Var.a(sharedElementSourceNames, gVar2);
                            int size3 = sharedElementSourceNames.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i11 = size3 - 1;
                                    String str6 = sharedElementSourceNames.get(size3);
                                    View view12 = (View) gVar2.get(str6);
                                    if (view12 == null) {
                                        gVar.remove(str6);
                                        i4 = i11;
                                    } else {
                                        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                                        i4 = i11;
                                        if (!Intrinsics.e(str6, androidx.core.view.o0.f(view12))) {
                                            gVar.put(androidx.core.view.o0.f(view12), (String) gVar.remove(str6));
                                        }
                                    }
                                    if (i4 < 0) {
                                        break;
                                    } else {
                                        size3 = i4;
                                    }
                                }
                            }
                        } else {
                            gVar.n(gVar2.keySet());
                        }
                        androidx.collection.g gVar3 = new androidx.collection.g(0);
                        View view13 = fragment5.mView;
                        view13.getClass();
                        e(gVar3, view13);
                        gVar3.n(sharedElementTargetNames2);
                        gVar3.n(gVar.values());
                        if (i1Var2 != null) {
                            if (FragmentManager.isLoggingEnabled(i7)) {
                                Log.v(FragmentManager.TAG, "Executing enter callback for operation " + c2Var4);
                            }
                            i1Var2.a(sharedElementTargetNames2, gVar3);
                            int size4 = sharedElementTargetNames2.size() - 1;
                            if (size4 >= 0) {
                                while (true) {
                                    int i12 = size4 - 1;
                                    String str7 = sharedElementTargetNames2.get(size4);
                                    View view14 = (View) gVar3.get(str7);
                                    if (view14 == null) {
                                        str7.getClass();
                                        String strB = r1.b(gVar, str7);
                                        if (strB != null) {
                                            gVar.remove(strB);
                                        }
                                        i3 = i12;
                                    } else {
                                        WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
                                        i3 = i12;
                                        if (!Intrinsics.e(str7, androidx.core.view.o0.f(view14))) {
                                            str7.getClass();
                                            String strB2 = r1.b(gVar, str7);
                                            if (strB2 != null) {
                                                gVar.put(strB2, androidx.core.view.o0.f(view14));
                                            }
                                        }
                                    }
                                    if (i3 < 0) {
                                        break;
                                    } else {
                                        size4 = i3;
                                    }
                                }
                            }
                        } else {
                            r1.c(gVar, gVar3);
                        }
                        final Set setKeySet = gVar.keySet();
                        kotlin.collections.f0.x(gVar2.entrySet(), new Function1<Map.Entry<String, View>, Boolean>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                Map.Entry entry = (Map.Entry) obj4;
                                entry.getClass();
                                Collection collection = setKeySet;
                                View view15 = (View) entry.getValue();
                                WeakHashMap weakHashMap3 = androidx.core.view.x0.f10008a;
                                return Boolean.valueOf(CollectionsKt.N(collection, androidx.core.view.o0.f(view15)));
                            }
                        }, false);
                        final Collection collectionValues = gVar.values();
                        gVar = gVar;
                        kotlin.collections.f0.x(gVar3.entrySet(), new Function1<Map.Entry<String, View>, Boolean>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                Map.Entry entry = (Map.Entry) obj4;
                                entry.getClass();
                                Collection collection = collectionValues;
                                View view15 = (View) entry.getValue();
                                WeakHashMap weakHashMap3 = androidx.core.view.x0.f10008a;
                                return Boolean.valueOf(CollectionsKt.N(collection, androidx.core.view.o0.f(view15)));
                            }
                        }, false);
                        if (gVar.isEmpty()) {
                            arrayList12.clear();
                            arrayList14.clear();
                            x1Var3 = x1Var;
                            arrayList13 = arrayList14;
                            str4 = str3;
                            view8 = view9;
                            arrayList9 = arrayList4;
                            linkedHashMap = linkedHashMap2;
                            view7 = view10;
                            rect3 = rect4;
                            gVar = gVar;
                            obj3 = null;
                        } else {
                            r1.a(fragment5, fragment4, z, gVar2);
                            androidx.core.view.z.a(viewGroup, new e(c2Var4, c2Var2, z, gVar3));
                            arrayList12.addAll(gVar2.values());
                            if (sharedElementSourceNames.isEmpty()) {
                                obj3 = objT;
                                x1Var2 = x1Var;
                                i2 = 0;
                                view8 = view9;
                            } else {
                                i2 = 0;
                                View view15 = (View) gVar2.get(sharedElementSourceNames.get(0));
                                obj3 = objT;
                                x1Var2 = x1Var;
                                x1Var2.n(view15, obj3);
                                view8 = view15;
                            }
                            arrayList14.addAll(gVar3.values());
                            if (sharedElementTargetNames2.isEmpty() || (view3 = (View) gVar3.get(sharedElementTargetNames2.get(i2))) == null) {
                                rect2 = rect4;
                            } else {
                                rect2 = rect4;
                                androidx.core.view.z.a(viewGroup, new c(x1Var2, view3, rect2));
                                z6 = true;
                            }
                            view7 = view10;
                            x1Var2.r(obj3, view7, arrayList12);
                            x1Var2.m(obj3, null, null, obj3, arrayList14);
                            Boolean bool = Boolean.TRUE;
                            linkedHashMap = linkedHashMap2;
                            linkedHashMap.put(c2Var2, bool);
                            linkedHashMap.put(c2Var4, bool);
                            x1 x1Var4 = x1Var2;
                            rect3 = rect2;
                            x1Var3 = x1Var4;
                            arrayList13 = arrayList14;
                            str4 = str3;
                            arrayList9 = arrayList4;
                            gVar = gVar;
                        }
                    } else {
                        rect = rect3;
                        arrayList4 = arrayList9;
                        rect3 = rect;
                        x1Var3 = x1Var3;
                        arrayList13 = arrayList13;
                        str4 = str3;
                        view8 = view8;
                        arrayList9 = arrayList4;
                        gVar = gVar;
                    }
                }
            }
            Rect rect5 = rect3;
            x1 x1Var5 = x1Var3;
            androidx.collection.g gVar4 = gVar;
            View view16 = view8;
            str = str4;
            arrayList3 = arrayList9;
            ArrayList arrayList15 = arrayList13;
            ArrayList arrayList16 = new ArrayList();
            Iterator it8 = arrayList8.iterator();
            Object objJ = null;
            Object objJ2 = null;
            while (it8.hasNext()) {
                h hVar4 = (h) it8.next();
                if (hVar4.d()) {
                    it = it8;
                    linkedHashMap.put(hVar4.b(), Boolean.FALSE);
                    hVar4.a();
                } else {
                    it = it8;
                    Object objF = x1Var5.f(hVar4.h());
                    c2 c2VarB3 = hVar4.b();
                    boolean z7 = obj3 != null && (c2VarB3 == c2Var2 || c2VarB3 == c2Var4);
                    if (objF != null) {
                        ArrayList arrayList17 = arrayList15;
                        ArrayList arrayList18 = new ArrayList();
                        ArrayList arrayList19 = arrayList12;
                        Fragment fragment6 = c2VarB3.f10688c;
                        String str8 = str5;
                        View view17 = fragment6.mView;
                        view17.getClass();
                        a(view17, arrayList18);
                        if (z7) {
                            if (c2VarB3 == c2Var2) {
                                arrayList18.removeAll(CollectionsKt.I0(arrayList19));
                            } else {
                                arrayList18.removeAll(CollectionsKt.I0(arrayList17));
                            }
                        }
                        if (arrayList18.isEmpty()) {
                            x1Var5.a(view7, objF);
                            view = view7;
                        } else {
                            x1Var5.b(objF, arrayList18);
                            x1Var5.m(objF, objF, arrayList18, null, null);
                            view = view7;
                            if (c2VarB3.f10687a == SpecialEffectsController$Operation$State.GONE) {
                                arrayList3.remove(c2VarB3);
                                ArrayList arrayList20 = new ArrayList(arrayList18);
                                arrayList20.remove(fragment6.mView);
                                x1Var5.l(objF, fragment6.mView, arrayList20);
                                androidx.core.view.z.a(viewGroup, new androidx.activity.o(arrayList18, 22));
                            }
                        }
                        if (c2VarB3.f10687a == SpecialEffectsController$Operation$State.VISIBLE) {
                            arrayList16.addAll(arrayList18);
                            if (z6) {
                                x1Var5.o(objF, rect5);
                            }
                            view2 = view16;
                        } else {
                            view2 = view16;
                            x1Var5.n(view2, objF);
                        }
                        linkedHashMap.put(c2VarB3, Boolean.TRUE);
                        if (hVar4.j()) {
                            objJ = x1Var5.j(objJ, objF);
                        } else {
                            objJ2 = x1Var5.j(objJ2, objF);
                        }
                        it8 = it;
                        view16 = view2;
                        view7 = view;
                        arrayList15 = arrayList17;
                        arrayList12 = arrayList19;
                        str5 = str8;
                    } else if (!z7) {
                        linkedHashMap.put(c2VarB3, Boolean.FALSE);
                        hVar4.a();
                    }
                }
                it8 = it;
            }
            ArrayList arrayList21 = arrayList15;
            String str9 = str5;
            ArrayList arrayList22 = arrayList12;
            Object objI = x1Var5.i(objJ, objJ2, obj3);
            if (objI != null) {
                ArrayList<h> arrayList23 = new ArrayList();
                for (Object obj4 : arrayList8) {
                    if (!((h) obj4).d()) {
                        arrayList23.add(obj4);
                    }
                }
                for (h hVar5 : arrayList23) {
                    Object objH2 = hVar5.h();
                    c2 c2VarB4 = hVar5.b();
                    boolean z8 = obj3 != null && (c2VarB4 == c2Var2 || c2VarB4 == c2Var4);
                    if (objH2 != null || z8) {
                        WeakHashMap weakHashMap3 = androidx.core.view.x0.f10008a;
                        if (viewGroup.isLaidOut()) {
                            str2 = str9;
                            x1Var5.p(objI, hVar5.c(), new c(hVar5, c2VarB4));
                        } else {
                            if (FragmentManager.isLoggingEnabled(i7)) {
                                str2 = str9;
                                Log.v(str2, "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + c2VarB4);
                            } else {
                                str2 = str9;
                            }
                            hVar5.a();
                        }
                    } else {
                        str2 = str9;
                    }
                    str9 = str2;
                }
                str5 = str9;
                WeakHashMap weakHashMap4 = androidx.core.view.x0.f10008a;
                if (viewGroup.isLaidOut()) {
                    r1.d(4, arrayList16);
                    ArrayList arrayListK = x1.k(arrayList21);
                    if (FragmentManager.isLoggingEnabled(i7)) {
                        Log.v(str5, ">>>>> Beginning transition <<<<<");
                        Log.v(str5, ">>>>> SharedElementFirstOutViews <<<<<");
                        for (Object obj5 : arrayList22) {
                            obj5.getClass();
                            View view18 = (View) obj5;
                            Log.v(str5, "View: " + view18 + " Name: " + androidx.core.view.o0.f(view18));
                        }
                        Log.v(str5, ">>>>> SharedElementLastInViews <<<<<");
                        for (Object obj6 : arrayList21) {
                            obj6.getClass();
                            View view19 = (View) obj6;
                            Log.v(str5, "View: " + view19 + " Name: " + androidx.core.view.o0.f(view19));
                        }
                    }
                    x1Var5.c(viewGroup, objI);
                    x1.q(viewGroup, arrayList22, arrayList21, arrayListK, gVar4);
                    z2 = false;
                    r1.d(0, arrayList16);
                    x1Var5.s(obj3, arrayList22, arrayList21);
                }
                zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
                context = viewGroup.getContext();
                arrayList5 = new ArrayList();
                z3 = z2;
                for (f fVar3 : arrayList2) {
                    if (fVar3.d()) {
                        fVar3.a();
                    } else {
                        context.getClass();
                        e0VarE2 = fVar3.e(context);
                        if (e0VarE2 == null) {
                            fVar3.a();
                        } else {
                            animator = e0VarE2.b;
                            if (animator == null) {
                                arrayList5.add(fVar3);
                            } else {
                                c2VarB2 = fVar3.b();
                                fragment2 = c2VarB2.f10688c;
                                if (Intrinsics.e(linkedHashMap.get(c2VarB2), Boolean.TRUE)) {
                                    if (FragmentManager.isLoggingEnabled(i7)) {
                                        Log.v(str5, "Ignoring Animator set on " + fragment2 + " as this Fragment was involved in a Transition.");
                                    }
                                    fVar3.a();
                                } else {
                                    if (c2VarB2.f10687a == SpecialEffectsController$Operation$State.GONE) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    arrayList6 = arrayList3;
                                    if (z5) {
                                        arrayList6.remove(c2VarB2);
                                    }
                                    View view20 = fragment2.mView;
                                    viewGroup.startViewTransition(view20);
                                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                                    boolean z9 = zContainsValue;
                                    animator.addListener(new i(this, view20, z5, c2VarB2, fVar3));
                                    animator.setTarget(view20);
                                    animator.start();
                                    if (FragmentManager.isLoggingEnabled(i7)) {
                                        Log.v(str5, "Animator from operation " + c2VarB2 + " has started.");
                                    }
                                    fVar3.c().a(new androidx.core.os.e() { // from class: androidx.fragment.app.d
                                        @Override // androidx.core.os.e
                                        public final void onCancel() {
                                            animator.end();
                                            if (FragmentManager.isLoggingEnabled(2)) {
                                                Log.v(FragmentManager.TAG, "Animator from operation " + c2VarB2 + " has been canceled.");
                                            }
                                        }
                                    });
                                    zContainsValue = z9;
                                    arrayList3 = arrayList6;
                                    linkedHashMap = linkedHashMap3;
                                    z3 = true;
                                }
                            }
                        }
                    }
                }
                z4 = zContainsValue;
                ArrayList<c2> arrayList24 = arrayList3;
                for (f fVar4 : arrayList5) {
                    c2VarB = fVar4.b();
                    fragment = c2VarB.f10688c;
                    if (z4) {
                        if (FragmentManager.isLoggingEnabled(i7)) {
                            Log.v(str5, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Transitions.");
                        }
                        fVar4.a();
                    } else if (z3) {
                        if (FragmentManager.isLoggingEnabled(i7)) {
                            Log.v(str5, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Animators.");
                        }
                        fVar4.a();
                    } else {
                        view4 = fragment.mView;
                        context.getClass();
                        e0VarE = fVar4.e(context);
                        if (e0VarE != null) {
                            defpackage.e.f("Required value was null.");
                            return;
                        }
                        animation = e0VarE.f10701a;
                        if (animation != null) {
                            defpackage.e.f("Required value was null.");
                            return;
                        }
                        if (c2VarB.f10687a != SpecialEffectsController$Operation$State.REMOVED) {
                            view4.startAnimation(animation);
                            fVar4.a();
                        } else {
                            viewGroup.startViewTransition(view4);
                            f0 f0Var = new f0(animation, viewGroup, view4);
                            f0Var.setAnimationListener(new j(c2VarB, this, view4, fVar4));
                            view4.startAnimation(f0Var);
                            if (FragmentManager.isLoggingEnabled(i7)) {
                                Log.v(str5, "Animation from operation " + c2VarB + " has started.");
                            }
                        }
                        fVar4.c().a(new l2(view4, this, fVar4, c2VarB));
                    }
                }
                for (c2 c2Var6 : arrayList24) {
                    View view21 = c2Var6.f10688c.mView;
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State3 = c2Var6.f10687a;
                    view21.getClass();
                    specialEffectsController$Operation$State3.applyState(view21);
                }
                arrayList24.clear();
                if (FragmentManager.isLoggingEnabled(i7)) {
                    Log.v(str5, "Completed executing operations from " + c2Var2 + str + c2Var4);
                }
            }
            str5 = str9;
        }
        z2 = false;
        zContainsValue = linkedHashMap.containsValue(Boolean.TRUE);
        context = viewGroup.getContext();
        arrayList5 = new ArrayList();
        z3 = z2;
        while (r15.hasNext()) {
            if (fVar3.d()) {
                fVar3.a();
            } else {
                context.getClass();
                e0VarE2 = fVar3.e(context);
                if (e0VarE2 == null) {
                    fVar3.a();
                } else {
                    animator = e0VarE2.b;
                    if (animator == null) {
                        arrayList5.add(fVar3);
                    } else {
                        c2VarB2 = fVar3.b();
                        fragment2 = c2VarB2.f10688c;
                        if (Intrinsics.e(linkedHashMap.get(c2VarB2), Boolean.TRUE)) {
                            if (FragmentManager.isLoggingEnabled(i7)) {
                                Log.v(str5, "Ignoring Animator set on " + fragment2 + " as this Fragment was involved in a Transition.");
                            }
                            fVar3.a();
                        } else {
                            if (c2VarB2.f10687a == SpecialEffectsController$Operation$State.GONE) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            arrayList6 = arrayList3;
                            if (z5) {
                                arrayList6.remove(c2VarB2);
                            }
                            View view22 = fragment2.mView;
                            viewGroup.startViewTransition(view22);
                            LinkedHashMap linkedHashMap4 = linkedHashMap;
                            boolean z10 = zContainsValue;
                            animator.addListener(new i(this, view22, z5, c2VarB2, fVar3));
                            animator.setTarget(view22);
                            animator.start();
                            if (FragmentManager.isLoggingEnabled(i7)) {
                                Log.v(str5, "Animator from operation " + c2VarB2 + " has started.");
                            }
                            fVar3.c().a(new androidx.core.os.e() { // from class: androidx.fragment.app.d
                                @Override // androidx.core.os.e
                                public final void onCancel() {
                                    animator.end();
                                    if (FragmentManager.isLoggingEnabled(2)) {
                                        Log.v(FragmentManager.TAG, "Animator from operation " + c2VarB2 + " has been canceled.");
                                    }
                                }
                            });
                            zContainsValue = z10;
                            arrayList3 = arrayList6;
                            linkedHashMap = linkedHashMap4;
                            z3 = true;
                        }
                    }
                }
            }
        }
        z4 = zContainsValue;
        ArrayList<c2> arrayList25 = arrayList3;
        while (r0.hasNext()) {
            c2VarB = fVar4.b();
            fragment = c2VarB.f10688c;
            if (z4) {
                if (FragmentManager.isLoggingEnabled(i7)) {
                    Log.v(str5, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Transitions.");
                }
                fVar4.a();
            } else if (z3) {
                if (FragmentManager.isLoggingEnabled(i7)) {
                    Log.v(str5, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Animators.");
                }
                fVar4.a();
            } else {
                view4 = fragment.mView;
                context.getClass();
                e0VarE = fVar4.e(context);
                if (e0VarE != null) {
                    defpackage.e.f("Required value was null.");
                    return;
                }
                animation = e0VarE.f10701a;
                if (animation != null) {
                    defpackage.e.f("Required value was null.");
                    return;
                }
                if (c2VarB.f10687a != SpecialEffectsController$Operation$State.REMOVED) {
                    view4.startAnimation(animation);
                    fVar4.a();
                } else {
                    viewGroup.startViewTransition(view4);
                    f0 f0Var2 = new f0(animation, viewGroup, view4);
                    f0Var2.setAnimationListener(new j(c2VarB, this, view4, fVar4));
                    view4.startAnimation(f0Var2);
                    if (FragmentManager.isLoggingEnabled(i7)) {
                        Log.v(str5, "Animation from operation " + c2VarB + " has started.");
                    }
                }
                fVar4.c().a(new l2(view4, this, fVar4, c2VarB));
            }
        }
        while (r0.hasNext()) {
            View view23 = c2Var6.f10688c.mView;
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State4 = c2Var6.f10687a;
            view23.getClass();
            specialEffectsController$Operation$State4.applyState(view23);
        }
        arrayList25.clear();
        if (FragmentManager.isLoggingEnabled(i7)) {
            Log.v(str5, "Completed executing operations from " + c2Var2 + str + c2Var4);
        }
    }

    public final void d() {
        if (this.f10743e) {
            return;
        }
        ViewGroup viewGroup = this.f10740a;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        if (!viewGroup.isAttachedToWindow()) {
            g();
            this.f10742d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    ArrayList<c2> arrayListG0 = CollectionsKt.G0(this.f10741c);
                    this.f10741c.clear();
                    for (c2 c2Var : arrayListG0) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Log.v(FragmentManager.TAG, "SpecialEffectsController: Cancelling operation " + c2Var);
                        }
                        c2Var.a();
                        if (!c2Var.f10692g) {
                            this.f10741c.add(c2Var);
                        }
                    }
                    j();
                    ArrayList arrayListG1 = CollectionsKt.G0(this.b);
                    this.b.clear();
                    this.f10741c.addAll(arrayListG1);
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = arrayListG1.iterator();
                    while (it.hasNext()) {
                        ((c2) it.next()).d();
                    }
                    c(arrayListG1, this.f10742d);
                    this.f10742d = false;
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final c2 f(Fragment fragment) {
        Object next;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            c2 c2Var = (c2) next;
            if (Intrinsics.e(c2Var.f10688c, fragment) && !c2Var.f10691f) {
                return (c2) next;
            }
        }
        next = null;
        return (c2) next;
    }

    public final void g() {
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f10740a;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.b) {
            try {
                j();
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((c2) it.next()).d();
                }
                for (c2 c2Var : CollectionsKt.G0(this.f10741c)) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f10740a + " is not attached to window. ") + "Cancelling running operation " + c2Var);
                    }
                    c2Var.a();
                }
                for (c2 c2Var2 : CollectionsKt.G0(this.b)) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f10740a + " is not attached to window. ") + "Cancelling pending operation " + c2Var2);
                    }
                    c2Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        Object objPrevious;
        synchronized (this.b) {
            try {
                j();
                ArrayList arrayList = this.b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    c2 c2Var = (c2) objPrevious;
                    e2 e2Var = SpecialEffectsController$Operation$State.Companion;
                    View view = c2Var.f10688c.mView;
                    view.getClass();
                    e2Var.getClass();
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA = e2.a(view);
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State = c2Var.f10687a;
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
                    if (specialEffectsController$Operation$State == specialEffectsController$Operation$State2 && specialEffectsController$Operation$StateA != specialEffectsController$Operation$State2) {
                        break;
                    }
                }
                c2 c2Var2 = (c2) objPrevious;
                Fragment fragment = c2Var2 != null ? c2Var2.f10688c : null;
                this.f10743e = fragment != null ? fragment.isPostponed() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        for (c2 c2Var : this.b) {
            if (c2Var.b == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                View viewRequireView = c2Var.f10688c.requireView();
                viewRequireView.getClass();
                e2 e2Var = SpecialEffectsController$Operation$State.Companion;
                int visibility = viewRequireView.getVisibility();
                e2Var.getClass();
                c2Var.c(e2.b(visibility), SpecialEffectsController$Operation$LifecycleImpact.NONE);
            }
        }
    }
}
