package in.swiggy.android.screenshotcapture.internal.capture;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import in.swiggy.android.screenshotcapture.kit.SkipReason;
import in.swiggy.android.screenshotcapture.kit.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.r;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.capture.WindowFrameGrabber$grab$prepared$outcome$1", f = "WindowFrameGrabber.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/screenshotcapture/internal/capture/h;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/screenshotcapture/internal/capture/h;"}, k = 3, mv = {2, 2, 0})
final class WindowFrameGrabber$grab$prepared$outcome$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super h>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f63029a;
    public final /* synthetic */ Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63030c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowFrameGrabber$grab$prepared$outcome$1(l lVar, Activity activity, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63029a = lVar;
        this.b = activity;
        this.f63030c = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WindowFrameGrabber$grab$prepared$outcome$1(this.f63029a, this.b, this.f63030c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowFrameGrabber$grab$prepared$outcome$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:240:0x0425  */
    /* JADX WARN: Code duplicated, block: B:242:0x042d  */
    /* JADX WARN: Code duplicated, block: B:243:0x0430  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object failure;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        com.airbnb.lottie.model.animatable.c cVar;
        ViewGroup.LayoutParams layoutParams;
        WindowManager.LayoutParams layoutParams2;
        char c2;
        float f2;
        int i3;
        int i4;
        WindowManager.LayoutParams attributes;
        Object next;
        Activity activity;
        Object next2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        l lVar = this.f63029a;
        Activity activity2 = this.b;
        int i5 = this.f63030c;
        lVar.getClass();
        List listB = curtains.a.b();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listB) {
            View view = (View) obj2;
            if (view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0) {
                arrayList3.add(obj2);
            }
        }
        boolean zIsEmpty = arrayList3.isEmpty();
        Throwable th = null;
        List listC = arrayList3;
        if (zIsEmpty) {
            try {
                kotlin.k kVar = Result.b;
                failure = activity2.getWindow().peekDecorView();
            } catch (Throwable th2) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th2);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            View view2 = (View) failure;
            if (view2 == null || !view2.isAttachedToWindow() || view2.getWidth() <= 0 || view2.getHeight() <= 0) {
                return new g(new d(SkipReason.NO_VISIBLE_WINDOW));
            }
            listC = z.c(view2);
        }
        List<View> listJ0 = listC;
        int i6 = 0;
        int i7 = 1;
        if (listJ0.size() > 1) {
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            List<View> list = listJ0;
            for (View view3 : list) {
                ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                WindowManager.LayoutParams layoutParams4 = layoutParams3 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams3 : null;
                if ((layoutParams4 != null ? layoutParams4.type : 0) >= 1000) {
                    arrayList5.add(view3);
                } else {
                    arrayList4.add(view3);
                }
            }
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((View) next).hasWindowFocus());
            View view4 = (View) next;
            if (view4 == null) {
                listJ0 = CollectionsKt.j0(arrayList5, arrayList4);
            } else {
                Context context = view4.getContext();
                context.getClass();
                while (true) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                    context.getClass();
                }
                if (activity != null) {
                    Iterator it3 = arrayList4.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                    } while (!(((View) next2).getContext() == activity));
                    View view5 = (View) next2;
                    if (view5 != null) {
                        arrayList4.remove(view5);
                        arrayList4.add(view5);
                    }
                }
                if (view4.getContext() != activity) {
                    ArrayList arrayList6 = arrayList5.contains(view4) ? arrayList5 : arrayList4;
                    arrayList6.remove(view4);
                    arrayList6.add(view4);
                }
                listJ0 = CollectionsKt.j0(arrayList5, arrayList4);
            }
        }
        for (View view6 : listJ0) {
            Window windowA = curtains.h.a(view6);
            if (windowA == null || (attributes = windowA.getAttributes()) == null) {
                ViewGroup.LayoutParams layoutParams5 = view6.getLayoutParams();
                WindowManager.LayoutParams layoutParams6 = layoutParams5 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    i4 = layoutParams6.flags;
                } else {
                    continue;
                }
            } else {
                i4 = attributes.flags;
            }
            if ((i4 & 8192) != 0) {
                return new g(new d(SkipReason.SECURE_WINDOW));
            }
        }
        List list2 = listJ0;
        ArrayList arrayList7 = new ArrayList(b0.q(list2, 10));
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            int[] iArr = new int[2];
            ((View) it4.next()).getLocationOnScreen(iArr);
            arrayList7.add(iArr);
        }
        Iterator it5 = arrayList7.iterator();
        if (!it5.hasNext()) {
            retrofit2.b.a();
            return null;
        }
        int i8 = ((int[]) it5.next())[0];
        while (it5.hasNext()) {
            int i9 = ((int[]) it5.next())[0];
            if (i8 > i9) {
                i8 = i9;
            }
        }
        Iterator it6 = arrayList7.iterator();
        if (!it6.hasNext()) {
            retrofit2.b.a();
            return null;
        }
        int i10 = ((int[]) it6.next())[1];
        while (it6.hasNext()) {
            int i11 = ((int[]) it6.next())[1];
            if (i10 > i11) {
                i10 = i11;
            }
        }
        ArrayList arrayList8 = new ArrayList(b0.q(list2, 10));
        int i12 = 0;
        for (Object obj3 : list2) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                a0.p();
                throw null;
            }
            arrayList8.add(Integer.valueOf(((View) obj3).getWidth() + ((int[]) arrayList7.get(i12))[0]));
            i12 = i13;
        }
        Integer num = (Integer) CollectionsKt.e0(arrayList8);
        int iIntValue = num != null ? num.intValue() : 0;
        ArrayList arrayList9 = new ArrayList(b0.q(list2, 10));
        int i14 = 0;
        for (Object obj4 : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                a0.p();
                throw null;
            }
            arrayList9.add(Integer.valueOf(((View) obj4).getHeight() + ((int[]) arrayList7.get(i14))[1]));
            i14 = i15;
        }
        Integer num2 = (Integer) CollectionsKt.e0(arrayList9);
        int i16 = iIntValue - i8;
        int iIntValue2 = (num2 != null ? num2.intValue() : 0) - i10;
        if (i16 <= 0 || iIntValue2 <= 0) {
            return new g(new d(SkipReason.NO_VISIBLE_WINDOW));
        }
        int iMax = Math.max(i16, iIntValue2);
        float f3 = 1 <= i5 && i5 < iMax ? i5 / iMax : 1.0f;
        int i17 = (int) (i16 * f3);
        int i18 = i17 < 1 ? 1 : i17;
        int i19 = (int) (iIntValue2 * f3);
        int i20 = i19 < 1 ? 1 : i19;
        ArrayList arrayList10 = new ArrayList(b0.q(list2, 10));
        Iterator it7 = list2.iterator();
        int i21 = 0;
        while (it7.hasNext()) {
            Object next3 = it7.next();
            int i22 = i21 + 1;
            if (i21 < 0) {
                Throwable th3 = th;
                a0.p();
                throw th3;
            }
            View view7 = (View) next3;
            int[] iArr2 = (int[]) arrayList7.get(i21);
            int i23 = i6;
            int i24 = (int) ((iArr2[i6] - i8) * f3);
            int i25 = (int) ((iArr2[i7] - i10) * f3);
            Throwable th4 = th;
            int width = (int) (view7.getWidth() * f3);
            int i26 = width < i7 ? i7 : width;
            int height = (int) (view7.getHeight() * f3);
            int i27 = height < i7 ? i7 : height;
            Set<in.swiggy.android.screenshotcapture.kit.b0> set = in.swiggy.android.screenshotcapture.kit.z.f63384a;
            synchronized (set) {
                try {
                    i2 = i7;
                    arrayList = new ArrayList();
                    for (in.swiggy.android.screenshotcapture.kit.b0 b0Var : set) {
                        b0Var.getClass();
                        Rect rect = b0Var.o;
                        Rect rect2 = !rect.isEmpty() ? rect : th4;
                        Object rect3 = rect2 != 0 ? new Rect(rect2) : th4;
                        if (rect3 != null) {
                            arrayList.add(rect3);
                        }
                        arrayList7 = arrayList7;
                    }
                    arrayList2 = arrayList7;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            ArrayList arrayList11 = new ArrayList(arrayList);
            r rVar = new r();
            int[] iArr3 = new int[2];
            rVar.addLast(view7);
            int i28 = i23;
            while (true) {
                if (rVar.isEmpty()) {
                    it = it7;
                    cVar = new com.airbnb.lottie.model.animatable.c(arrayList11);
                    break;
                }
                it = it7;
                if (i28 >= 300) {
                    cVar = new com.airbnb.lottie.model.animatable.c(arrayList11);
                    break;
                }
                View view8 = (View) rVar.removeFirst();
                int i29 = i28 + 1;
                if (view8.getVisibility() != 0 || view8.getWidth() <= 0 || view8.getHeight() <= 0) {
                    i3 = i24;
                    i29 = i29;
                } else {
                    i3 = i24;
                    if ((view8 instanceof EditText) || c0.f63332a.contains(view8)) {
                        i29 = i29;
                        view8.getLocationInWindow(iArr3);
                        int i30 = iArr3[i23];
                        rVar = rVar;
                        arrayList11.add(new Rect(i30, iArr3[i2], view8.getWidth() + i30, view8.getHeight() + iArr3[i2]));
                    } else if (view8 instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view8;
                        int childCount = viewGroup.getChildCount();
                        int i31 = i23;
                        while (i31 < childCount) {
                            int i32 = childCount;
                            View childAt = viewGroup.getChildAt(i31);
                            if (childAt != null) {
                                rVar.addLast(childAt);
                            }
                            i31++;
                            childCount = i32;
                        }
                    }
                    i28 = i29;
                    i24 = i3;
                    rVar = rVar;
                    i25 = i25;
                    it7 = it;
                }
                i28 = i29;
                i24 = i3;
                rVar = rVar;
                i25 = i25;
                it7 = it;
            }
            Window windowA2 = curtains.h.a(view7);
            if (windowA2 != null) {
                WindowManager.LayoutParams attributes2 = windowA2.getAttributes();
                layoutParams2 = attributes2;
                if (attributes2 == null) {
                    layoutParams = view7.getLayoutParams();
                    if (layoutParams instanceof WindowManager.LayoutParams) {
                        layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    } else {
                        layoutParams2 = th4;
                    }
                }
            } else {
                layoutParams = view7.getLayoutParams();
                if (layoutParams instanceof WindowManager.LayoutParams) {
                    layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                } else {
                    layoutParams2 = th4;
                }
            }
            if (layoutParams2 != 0) {
                c2 = 2;
                if ((layoutParams2.flags & 2) != 0) {
                    f2 = layoutParams2.dimAmount;
                }
                float f4 = f2;
                Window windowA3 = curtains.h.a(view7);
                view7.getWidth();
                view7.getHeight();
                arrayList10.add(new j(windowA3, view7, i26, i27, i24, i25, cVar.f14318a, f4));
                i6 = i23;
                th = th4;
                i21 = i22;
                i7 = i2;
                arrayList7 = arrayList2;
                it7 = it;
            } else {
                c2 = 2;
            }
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f5 = f2;
            Window windowA4 = curtains.h.a(view7);
            view7.getWidth();
            view7.getHeight();
            arrayList10.add(new j(windowA4, view7, i26, i27, i24, i25, cVar.f14318a, f5));
            i6 = i23;
            th = th4;
            i21 = i22;
            i7 = i2;
            arrayList7 = arrayList2;
            it7 = it;
        }
        return new f(new i(f3, i18, i20, i16, iIntValue2, arrayList10));
    }
}
