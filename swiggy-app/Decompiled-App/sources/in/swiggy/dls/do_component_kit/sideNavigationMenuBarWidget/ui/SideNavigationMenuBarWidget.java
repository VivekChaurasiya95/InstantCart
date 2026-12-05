package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.activity.q;
import androidx.databinding.h;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.m;
import androidx.work.impl.model.p;
import com.google.mlkit.common.MlKitException;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.do_component_kit.databinding.m1;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.GradientType;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.c;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.e;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f;
import in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.RevealDirection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.f0;
import kotlin.collections.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00038B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"Lin/swiggy/dls/do_component_kit/sideNavigationMenuBarWidget/ui/SideNavigationMenuBarWidget;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/do_component_kit/sideNavigationMenuBarWidget/model/f;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/sideNavigationMenuBarWidget/model/f;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/sideNavigationMenuBarWidget/model/f;)V", "Lin/swiggy/dls/do_component_kit/sideNavigationMenuBarWidget/model/b;", "getCurrentSelectedCategory", "()Lin/swiggy/dls/do_component_kit/sideNavigationMenuBarWidget/model/b;", "", "getCurrentParentTypeId", "()Ljava/lang/String;", "", "keepCategoriesVisible", "setupRecyclerView", "(Z)V", "value", "getModel", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SideNavigationMenuBarWidget extends FrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f83226j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b f83227a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f83228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f83229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f83230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f83231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PathInterpolator f83232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f83233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m1 f83234i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideNavigationMenuBarWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f83230e = -1;
        this.f83232g = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.f83234i = (m1) h.d(LayoutInflater.from(context), g.dls_ck_side_navigation_menu_bar_widget, this, true, null);
    }

    public static int[] e(int[] iArr) {
        if (iArr.length >= 2) {
            return new int[]{iArr[0], iArr[1]};
        }
        if (iArr.length != 1) {
            return new int[0];
        }
        int i2 = iArr[0];
        return new int[]{i2, i2};
    }

    public static int[] g(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            int color = 0;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            str.getClass();
            try {
                color = Color.parseColor(str);
            } catch (Exception unused) {
            }
            Integer numValueOf = Integer.valueOf(color);
            if (color == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        if (arrayList.isEmpty()) {
            return new int[0];
        }
        return arrayList.size() == 1 ? new int[]{((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(0)).intValue()} : CollectionsKt.D0(arrayList);
    }

    /* JADX INFO: renamed from: getModel, reason: from getter */
    private final f getF83233h() {
        return this.f83233h;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    private final void setModel(f fVar) {
        d dVar;
        GradientDrawable.Orientation orientation;
        this.f83233h = fVar;
        if (fVar != null) {
            if (this.f83227a == null) {
                in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b bVar = new in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b(fVar.f83219e, fVar.f83220f, fVar.b, fVar.f83217c, new q0(15, this, fVar));
                this.f83234i.x.setAdapter(bVar);
                this.f83227a = bVar;
            }
            e eVar = fVar.f83218d;
            List list = fVar.f83216a;
            String str = null;
            c cVar = eVar != null ? eVar.f83215a : null;
            if (cVar != null) {
                int[] iArrG = g(cVar.f83211a);
                if (iArrG.length == 0) {
                    a(null, null);
                } else {
                    int i2 = ((cVar.b % 360) + 360) % 360;
                    if (i2 == 0) {
                        orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                    } else if (i2 == 45) {
                        orientation = GradientDrawable.Orientation.BL_TR;
                    } else if (i2 == 90) {
                        orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                    } else if (i2 == 135) {
                        orientation = GradientDrawable.Orientation.BR_TL;
                    } else if (i2 == 180) {
                        orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                    } else if (i2 == 225) {
                        orientation = GradientDrawable.Orientation.TR_BL;
                    } else if (i2 != 270) {
                        orientation = i2 != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
                    } else {
                        orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    }
                    b(cVar.f83212c, iArrG, orientation);
                }
            } else {
                a(null, null);
            }
            String str2 = this.b;
            if (str2 != null) {
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            str2 = null;
                            break;
                        }
                    } while (!Intrinsics.e(((d) it.next()).f83213a, str2));
                } else {
                    str2 = null;
                    break;
                }
                if (str2 != null) {
                    str = str2;
                } else {
                    dVar = (d) CollectionsKt.firstOrNull(list);
                    if (dVar != null) {
                        str = dVar.f83213a;
                    }
                }
            } else {
                dVar = (d) CollectionsKt.firstOrNull(list);
                if (dVar != null) {
                    str = dVar.f83213a;
                }
            }
            if (str != null) {
                d(str);
            }
        }
    }

    private final void setupRecyclerView(boolean keepCategoriesVisible) {
        RecyclerView recyclerView = this.f83234i.x;
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.h(new in.swiggy.dls.componentkit.util.c(recyclerView.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_100dp), (byte) 0, 2));
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setVisibility(keepCategoriesVisible ? 0 : 4);
        recyclerView.setHasFixedSize(true);
        a1 itemAnimator = recyclerView.getItemAnimator();
        m mVar = itemAnimator instanceof m ? (m) itemAnimator : null;
        if (mVar != null) {
            mVar.f11608g = false;
        }
    }

    public final void a(int[] iArr, GradientDrawable.Orientation orientation) {
        if (iArr == null) {
            iArr = g(a0.j("#06558C", "#022740"));
        }
        if (orientation == null) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        b(GradientType.GRADIENT_TYPE_OVERALL, iArr, orientation);
    }

    public final void b(GradientType gradientType, int[] iArr, GradientDrawable.Orientation orientation) {
        GradientDrawable gradientDrawable;
        int i2 = a.f83235a[gradientType.ordinal()];
        m1 m1Var = this.f83234i;
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                m1Var.f10142e.setBackground(new GradientDrawable(orientation, new int[]{x.G(iArr), x.G(iArr)}));
                m1Var.y.setBackground(new GradientDrawable(orientation, iArr));
                return;
            } else if (i2 == 4) {
                a(iArr, orientation);
                return;
            } else {
                p.j();
                return;
            }
        }
        int[] iArrE = e(iArr);
        int[] iArrE2 = e(iArr);
        m1Var.f10142e.setBackground(new GradientDrawable(orientation, iArrE));
        View view = m1Var.y;
        if (iArrE2.length < 2) {
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArrE2);
        } else {
            int iG = x.G(iArrE2);
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.argb(r.d(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, 0, 255), Color.red(iG), Color.green(iG), Color.blue(iG)), iG, iG, iG});
        }
        view.setBackground(gradientDrawable);
    }

    public final void c() {
        ValueAnimator valueAnimator = this.f83231f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f83231f = null;
        this.f83234i.x.C0();
    }

    public final void d(String str) {
        Object next;
        str.getClass();
        f f83233h = getF83233h();
        if (f83233h == null) {
            return;
        }
        List list = f83233h.f83216a;
        this.b = str;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((d) next).f83213a, str));
        d dVar = (d) next;
        List list2 = dVar != null ? dVar.f83214c : null;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        j(list2, true);
        if (dVar != null) {
            Iterator it2 = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.e(((d) it2.next()).f83213a, str)) {
                    break;
                } else {
                    i2++;
                }
            }
            Integer numValueOf = i2 >= 0 ? Integer.valueOf(i2) : null;
            if (numValueOf != null) {
                f83233h.f83222h.invoke(Integer.valueOf(numValueOf.intValue()), dVar);
            }
        }
    }

    public final boolean f() {
        if (!isAttachedToWindow()) {
            return false;
        }
        RecyclerView recyclerView = this.f83234i.x;
        return (!recyclerView.s || this.f83227a == null || recyclerView.getLayoutManager() == null) ? false : true;
    }

    /* JADX INFO: renamed from: getCurrentParentTypeId, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public final in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b getCurrentSelectedCategory() {
        f f83233h = getF83233h();
        if (f83233h != null) {
            List list = f83233h.f83216a;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f0.u(((d) it.next()).f83214c, arrayList);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) it2.next()).getClass();
            }
        }
        return null;
    }

    public final void h(String str) {
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b bVar;
        str.getClass();
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b bVar2 = this.f83227a;
        if (bVar2 != null) {
            bVar2.x(str);
        }
        if (f() && (bVar = this.f83227a) != null) {
            RecyclerView recyclerView = this.f83234i.x;
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            List list = bVar.f11495d.f11413f;
            list.getClass();
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) it.next()).f83207a, str)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1 || i2 == this.f83230e) {
                return;
            }
            this.f83230e = i2;
            c();
            if (f() && linearLayoutManager == recyclerView.getLayoutManager()) {
                linearLayoutManager.D0(i2);
                recyclerView.post(new q(this, linearLayoutManager, i2, 23));
            }
        }
    }

    public final void i() {
        m1 m1Var = this.f83234i;
        m1Var.x.setVisibility(0);
        RecyclerView recyclerView = m1Var.x;
        recyclerView.getClass();
        LinkedHashMap linkedHashMap = in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.b.f83274a;
        RevealDirection revealDirection = RevealDirection.BOTTOM_TO_TOP;
        revealDirection.getClass();
        LinkedHashMap linkedHashMap2 = in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.b.f83274a;
        in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.a aVar = (in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.a) linkedHashMap2.get(Integer.valueOf(recyclerView.hashCode()));
        if (aVar != null) {
            aVar.f83272a.cancel();
            recyclerView.setOutlineProvider(aVar.f83273c);
            recyclerView.setClipToOutline(false);
        }
        linkedHashMap2.remove(Integer.valueOf(recyclerView.hashCode()));
        ViewOutlineProvider outlineProvider = recyclerView.getOutlineProvider();
        in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.d dVar = new in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.d(revealDirection);
        recyclerView.setClipToOutline(true);
        recyclerView.setOutlineProvider(dVar);
        recyclerView.setLayerType(2, null);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new androidx.core.view.d1(11, dVar, recyclerView));
        valueAnimatorOfFloat.addListener(new in.swiggy.android.clusterwidget.b(18, recyclerView, outlineProvider));
        linkedHashMap2.put(Integer.valueOf(recyclerView.hashCode()), new in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.a(valueAnimatorOfFloat, dVar, outlineProvider));
        valueAnimatorOfFloat.start();
    }

    public final void j(List list, boolean z) {
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b bVar = this.f83227a;
        String str = null;
        if (bVar != null) {
            androidx.recyclerview.widget.d dVar = bVar.f11495d;
            int i2 = bVar.f83205j;
            if (i2 >= 0 && i2 < dVar.f11413f.size()) {
                str = ((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) dVar.f11413f.get(i2)).f83207a;
            }
        }
        String str2 = str;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b bVar2 = this.f83227a;
        if (bVar2 != null) {
            if (z) {
                int i3 = bVar2.f83205j;
                bVar2.f83205j = -1;
                if (i3 != -1) {
                    bVar2.i(i3);
                }
            }
            bVar2.f11495d.b(list, new in.swiggy.android.discovery.splash.a(list, str2, z, bVar2, this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b bVar;
        super.onDetachedFromWindow();
        c();
        this.f83230e = -1;
        m1 m1Var = this.f83234i;
        m1Var.x.removeCallbacks(null);
        RecyclerView recyclerView = m1Var.x;
        recyclerView.getClass();
        LinkedHashMap linkedHashMap = in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.b.f83274a;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.a) ((Map.Entry) it.next()).getValue()).f83272a.cancel();
        }
        linkedHashMap.clear();
        if (this.f83229d && (bVar = this.f83228c) != null) {
            recyclerView.o0(bVar);
        }
        this.f83228c = null;
        this.f83229d = false;
        this.f83227a = null;
        this.f83233h = null;
    }

    public void setDataModel(f model) {
        c();
        if (model == null) {
            this.f83233h = null;
            return;
        }
        m1 m1Var = this.f83234i;
        if (m1Var.x.getLayoutManager() == null) {
            RecyclerView recyclerView = m1Var.x;
            recyclerView.getClass();
            setupRecyclerView(recyclerView.getVisibility() == 0);
        }
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: merged with bridge method [inline-methods] */
    public f m465getDataModel() {
        return getF83233h();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SideNavigationMenuBarWidget(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ SideNavigationMenuBarWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
