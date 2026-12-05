package in.swiggy.android.view.filtergroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.track.v4.service.a0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class FilterGroup extends ConstraintLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f68211g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.filters.databinding.j f68212a;
    public final in.swiggy.android.filtergroup.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i1 f68214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f68216f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        in.swiggy.android.filters.databinding.j jVar = (in.swiggy.android.filters.databinding.j) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.android.filters.g.view_filter_group, this, true, null);
        this.f68212a = jVar;
        in.swiggy.android.filtergroup.b bVar = new in.swiggy.android.filtergroup.b();
        this.b = bVar;
        this.f68216f = new a0(7);
        int[] iArr = in.swiggy.android.filters.j.FilterGroup;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(in.swiggy.android.filters.j.FilterGroup_filterGroupFadeColor, 0);
        bVar.f50688a = resourceId;
        if (resourceId != 0) {
            bVar.b = true;
            bVar.f50689c = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{getContext().getColor(bVar.f50688a), 16777215});
        }
        typedArrayObtainStyledAttributes.recycle();
        context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium);
        bVar.o.f(context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium));
        jVar.Z(bVar);
        setClipToPadding(false);
        setClipChildren(false);
    }

    @NotNull
    public final SwiggyCommonRecyclerView getRecyclerView() {
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.f68212a.w;
        swiggyCommonRecyclerView.getClass();
        return swiggyCommonRecyclerView;
    }

    public final boolean getShowTooltip() {
        return this.f68215e;
    }

    @NotNull
    public final Function0<Unit> getToolTipVisibilityCallback() {
        return this.f68216f;
    }

    public final void l(List list, String str, FilterUiType filterUiType, boolean z) {
        Object obj;
        Object next;
        String str2;
        String str3;
        list.getClass();
        filterUiType.getClass();
        if (!list.isEmpty()) {
            setRecyclerViewHeight(list);
        }
        List<u> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (u uVar : list2) {
            Context context = getContext();
            context.getClass();
            arrayList.add(in.swiggy.android.utils.m.d(context, uVar));
        }
        boolean z2 = this.f68213c;
        in.swiggy.android.filtergroup.b bVar = this.b;
        if (z2) {
            bVar.f50696j.f(0);
            bVar.f50697k.f(0);
        }
        bVar.f50691e = str;
        ObservableBoolean observableBoolean = bVar.n;
        ObservableField observableField = bVar.f50699m;
        ObservableInt observableInt = bVar.f50698l;
        ObservableArrayList observableArrayList = bVar.f50690d;
        ObservableBoolean observableBoolean2 = bVar.f50695i;
        bVar.f50692f.f(filterUiType);
        bVar.f50693g.f(z);
        observableArrayList.clear();
        if (arrayList.size() > 1) {
            arrayList.get(0);
        }
        observableArrayList.addAll(arrayList);
        if (isShown()) {
            observableBoolean2.f(true);
            observableBoolean2.b();
        }
        if (this.f68215e) {
            this.f68216f.invoke();
            Iterator<T> it = observableArrayList.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) next;
                if ((aVar instanceof k) && (str3 = ((k) aVar).f68241e) != null && !StringsKt.T(str3)) {
                    break;
                }
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) next;
            if (aVar2 != null) {
                observableInt.f(observableArrayList.indexOf(aVar2));
                String str4 = ((k) aVar2).f68241e;
                if (str4 == null) {
                    str4 = "";
                }
                observableField.f(str4);
                observableBoolean.f(true);
            }
            for (Object obj2 : observableArrayList) {
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj2;
                if ((aVar3 instanceof e) && (str2 = ((e) aVar3).f68218c) != null && !StringsKt.T(str2)) {
                    obj = obj2;
                    break;
                }
            }
            in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) obj;
            if (aVar4 != null) {
                observableInt.f(observableArrayList.indexOf(aVar4));
                String str5 = ((e) aVar4).f68218c;
                observableField.f(str5 != null ? str5 : "");
                observableBoolean.f(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        i1 i1Var = this.f68214d;
        if (i1Var != null) {
            this.f68212a.w.p0(i1Var);
        }
        this.f68214d = null;
        super.onDetachedFromWindow();
    }

    public final void setAnalyticsImpressionHandler(in.swiggy.android.commonsui.bindingadapters.h hVar) {
        if (hVar != null) {
            this.b.f50694h.f(hVar);
        }
    }

    public final void setCheckFilterId(String str) {
        boolean z;
        if (str != null) {
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            ObservableArrayList observableArrayList = this.b.f50690d;
            ArrayList<k> arrayList2 = new ArrayList();
            for (Object obj2 : observableArrayList) {
                if (obj2 instanceof k) {
                    arrayList2.add(obj2);
                }
            }
            for (k kVar : arrayList2) {
                if (arrayList.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (StringsKt.K(kVar.b(), (String) it.next(), false)) {
                        z = true;
                        break;
                    }
                }
                kVar.b = z;
                ObservableInt observableInt = kVar.f68242f;
                if (!z) {
                    if (observableInt != null) {
                        observableInt.f(0);
                    }
                    if (observableInt != null) {
                        observableInt.b();
                    }
                }
            }
        }
    }

    public final void setOnScrollListener(@NotNull i1 i1Var) {
        i1Var.getClass();
        i1 i1Var2 = this.f68214d;
        in.swiggy.android.filters.databinding.j jVar = this.f68212a;
        if (i1Var2 != null) {
            jVar.w.p0(i1Var2);
        }
        jVar.w.l(i1Var);
        this.f68214d = i1Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:35:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x004a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final void setRecyclerViewHeight(@NotNull List<? extends u> list) {
        in.swiggy.android.viewmodels.h hVar;
        list.getClass();
        List<? extends u> list2 = list;
        boolean z = list2 instanceof Collection;
        in.swiggy.android.filters.databinding.j jVar = this.f68212a;
        if (z && list2.isEmpty()) {
            if (z) {
                for (u uVar : list2) {
                    if (uVar instanceof in.swiggy.android.viewmodels.h) {
                        hVar = (in.swiggy.android.viewmodels.h) uVar;
                        if (hVar.a2().length() > 0) {
                            continue;
                        }
                    }
                }
            } else {
                while (r6.hasNext()) {
                    if (uVar instanceof in.swiggy.android.viewmodels.h) {
                        hVar = (in.swiggy.android.viewmodels.h) uVar;
                        if (hVar.a2().length() > 0) {
                            continue;
                        }
                    }
                }
            }
            jVar.w.getLayoutParams().height = -2;
            jVar.w.requestLayout();
            return;
        }
        for (u uVar2 : list2) {
            if (uVar2 instanceof in.swiggy.android.viewmodels.e) {
                in.swiggy.android.viewmodels.e eVar = (in.swiggy.android.viewmodels.e) uVar2;
                if (eVar.a2().length() <= 0 || eVar.f68467c) {
                }
            }
        }
        if (z || !list2.isEmpty()) {
            while (r6.hasNext()) {
                if (uVar instanceof in.swiggy.android.viewmodels.h) {
                    hVar = (in.swiggy.android.viewmodels.h) uVar;
                    if (hVar.a2().length() > 0 || hVar.f68499l) {
                    }
                }
            }
        }
        jVar.w.getLayoutParams().height = -2;
        jVar.w.requestLayout();
        return;
        jVar.w.getLayoutParams().height = getContext().getResources().getDimensionPixelSize(in.swiggy.android.filters.d.dimen_44dp);
        jVar.w.requestLayout();
    }

    public final void setResetScrollPositionOnDataChanged(boolean z) {
        this.f68213c = z;
    }

    public final void setShowTooltip(boolean z) {
        this.f68215e = z;
    }

    public final void setToolTipVisibilityCallback(@NotNull Function0<Unit> function0) {
        function0.getClass();
        this.f68216f = function0;
    }

    public final void setTooltipVisibility(boolean z) {
        this.f68215e = z;
    }

    public final void setTooltipVisibilityCallback(@NotNull Function0<Unit> function0) {
        function0.getClass();
        this.f68216f = function0;
    }

    public final void setViewModels(@NotNull List<? extends u> list) {
        list.getClass();
        l(list, null, FilterUiType.Old, true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FilterGroup(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ FilterGroup(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
