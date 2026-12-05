package in.swiggy.dls.componentkit.basecrouton.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.basecrouton.models.a0;
import in.swiggy.dls.componentkit.basecrouton.models.k0;
import in.swiggy.dls.componentkit.basecrouton.models.o0;
import in.swiggy.dls.componentkit.basecrouton.models.x;
import in.swiggy.dls.componentkit.basecrouton.models.y;
import in.swiggy.dls.componentkit.basecrouton.models.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.SetBuilder;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class CroutonsHalfCard extends ConstraintLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f80194m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f80195a;
    public final in.swiggy.android.commonsui.ui.databinding.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f80196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f80197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f80198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f80199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f80200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f80201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f80202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f80203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a0 f80204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f80205l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CroutonsHalfCard(Context context, AttributeSet attributeSet) {
        View viewU;
        View viewU2;
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.componentkit.i.dls_ck_croutons_half_card, this);
        int i2 = in.swiggy.dls.componentkit.g.btn_close;
        CardView cardView = (CardView) com.facebook.appevents.c.u(this, i2);
        if (cardView != null) {
            i2 = in.swiggy.dls.componentkit.g.btn_primary;
            CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(this, i2);
            if (cardContainer != null) {
                i2 = in.swiggy.dls.componentkit.g.btn_secondary;
                CardContainer cardContainer2 = (CardContainer) com.facebook.appevents.c.u(this, i2);
                if (cardContainer2 != null) {
                    i2 = in.swiggy.dls.componentkit.g.footer_container;
                    ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                    if (constraintLayout != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.dls.componentkit.g.footer_shadow))) != null) {
                        i2 = in.swiggy.dls.componentkit.g.label_primary_subtitle;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                        if (dlsTextView != null) {
                            i2 = in.swiggy.dls.componentkit.g.label_primary_title;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                            if (dlsTextView2 != null) {
                                i2 = in.swiggy.dls.componentkit.g.label_secondary_title;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView3 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.rv_items;
                                    RecyclerView recyclerView = (RecyclerView) com.facebook.appevents.c.u(this, i2);
                                    if (recyclerView != null && (viewU2 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.dls.componentkit.g.scrim))) != null) {
                                        i2 = in.swiggy.dls.componentkit.g.sheet_root;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                        if (constraintLayout2 != null) {
                                            i2 = in.swiggy.dls.componentkit.g.vertical_guide;
                                            Guideline guideline = (Guideline) com.facebook.appevents.c.u(this, i2);
                                            if (guideline != null) {
                                                this.b = new in.swiggy.android.commonsui.ui.databinding.q(this, cardView, cardContainer, cardContainer2, constraintLayout, viewU, dlsTextView, dlsTextView2, dlsTextView3, recyclerView, viewU2, constraintLayout2, guideline);
                                                o oVar = new o(m.f80226c, 0);
                                                this.f80196c = oVar;
                                                EmptyList emptyList = EmptyList.f87280a;
                                                this.f80202i = emptyList;
                                                this.f80203j = emptyList;
                                                this.f80205l = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new in.swiggy.android.commons.utils.z(context, 26));
                                                recyclerView.setAdapter(oVar);
                                                recyclerView.setItemAnimator(null);
                                                this.f80195a = true;
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final q getDashedItemDecoration() {
        return (q) this.f80205l.getF87262a();
    }

    public static void l(ArrayList arrayList, CroutonsHalfCard croutonsHalfCard, RecyclerView recyclerView, ArrayList arrayList2, ValueAnimator valueAnimator) {
        float fFloatValue = 1.0f - ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            ((View) obj).getLayoutParams().height = (int) (((Number) arrayList2.get(i2)).floatValue() * fFloatValue);
            i2 = i3;
        }
        for (View view : croutonsHalfCard.f80203j) {
            q dashedItemDecoration = croutonsHalfCard.getDashedItemDecoration();
            dashedItemDecoration.getClass();
            view.getClass();
            dashedItemDecoration.f80235e.put(view, Float.valueOf(r.c(fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f)));
        }
        recyclerView.X();
    }

    private final void setupBackground(z zVar) {
        float f2 = zVar.f80180g.f80164c * getResources().getDisplayMetrics().density;
        in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
        ((RecyclerView) qVar.f32435l).setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(f2, 13));
        ((RecyclerView) qVar.f32435l).setClipToOutline(true);
    }

    private final void setupBackgroundClick(z zVar) {
        l lVar = new l(this, zVar.f80178e, 1);
        in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
        ((ConstraintLayout) qVar.f32436m).setOnClickListener(lVar);
        qVar.f32429f.setOnClickListener(lVar);
    }

    private final void setupCloseButton(z zVar) {
        in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
        CardView cardView = (CardView) qVar.f32431h;
        Function0 function0 = zVar.f80177d;
        cardView.setVisibility(0);
        ((CardView) qVar.f32431h).setOnClickListener(new l(this, zVar.f80177d, 0));
    }

    private final void setupFooter(final z zVar) {
        int i2;
        y yVar = zVar.f80180g;
        x xVar = zVar.b;
        in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
        View view = qVar.b;
        CardContainer cardContainer = (CardContainer) qVar.f32432i;
        CardContainer cardContainer2 = (CardContainer) qVar.f32433j;
        ConstraintLayout constraintLayout = (ConstraintLayout) qVar.f32434k;
        boolean z = yVar.f80163a;
        final int i3 = 0;
        view.setVisibility(z ? 0 : 8);
        if (z && (i2 = yVar.b) != 0) {
            qVar.b.setBackgroundResource(i2);
        }
        k0 k0Var = yVar.f80166e;
        Integer num = k0Var.f80067a;
        int iIntValue = num != null ? num.intValue() : constraintLayout.getPaddingLeft();
        Integer num2 = k0Var.b;
        int iIntValue2 = num2 != null ? num2.intValue() : constraintLayout.getPaddingTop();
        Integer num3 = k0Var.f80068c;
        int iIntValue3 = num3 != null ? num3.intValue() : constraintLayout.getPaddingRight();
        Integer num4 = k0Var.f80069d;
        constraintLayout.setPadding(iIntValue, iIntValue2, iIntValue3, num4 != null ? num4.intValue() : constraintLayout.getPaddingBottom());
        cardContainer2.setDataModel(yVar.f80169h);
        cardContainer2.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.basecrouton.ui.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                z zVar2 = zVar;
                switch (i4) {
                    case 0:
                        int i5 = CroutonsHalfCard.f80194m;
                        zVar2.f80176c.f80162c.invoke();
                        break;
                    default:
                        int i6 = CroutonsHalfCard.f80194m;
                        zVar2.b.f80162c.invoke();
                        break;
                }
            }
        });
        DlsTextView dlsTextView = qVar.f32428e;
        dlsTextView.setText(zVar.f80176c.f80161a.f80107a);
        dlsTextView.setTextColor(yVar.f80174m);
        dlsTextView.setTextStyleV2(yVar.n);
        cardContainer.setDataModel(yVar.f80168g);
        final int i4 = 1;
        cardContainer.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.basecrouton.ui.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i4;
                z zVar2 = zVar;
                switch (i5) {
                    case 0:
                        int i6 = CroutonsHalfCard.f80194m;
                        zVar2.f80176c.f80162c.invoke();
                        break;
                    default:
                        int i7 = CroutonsHalfCard.f80194m;
                        zVar2.b.f80162c.invoke();
                        break;
                }
            }
        });
        DlsTextView dlsTextView2 = qVar.f32427d;
        dlsTextView2.setText(xVar.f80161a.f80107a);
        dlsTextView2.setTextColor(yVar.f80170i);
        dlsTextView2.setTextStyleV2(yVar.f80171j);
        DlsTextView dlsTextView3 = qVar.f32426c;
        o0 o0Var = xVar.b;
        dlsTextView3.setVisibility(o0Var != null ? 0 : 8);
        if (o0Var != null) {
            dlsTextView3.setText(o0Var.f80107a);
            dlsTextView3.setTextColor(yVar.f80172k);
            dlsTextView3.setTextStyleV2(yVar.f80173l);
        }
    }

    private final void setupList(z zVar) {
        y yVar = zVar.f80180g;
        List list = zVar.f80175a;
        if (zVar.f80179f == null) {
            this.f80204k = null;
        }
        in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
        RecyclerView recyclerView = (RecyclerView) qVar.f32435l;
        k0 k0Var = yVar.f80165d;
        Integer num = k0Var.f80067a;
        int iIntValue = num != null ? num.intValue() : recyclerView.getPaddingLeft();
        Integer num2 = k0Var.b;
        int iIntValue2 = num2 != null ? num2.intValue() : recyclerView.getPaddingTop();
        Integer num3 = k0Var.f80068c;
        int iIntValue3 = num3 != null ? num3.intValue() : recyclerView.getPaddingRight();
        Integer num4 = k0Var.f80069d;
        recyclerView.setPadding(iIntValue, iIntValue2, iIntValue3, num4 != null ? num4.intValue() : recyclerView.getPaddingBottom());
        int i2 = 0;
        recyclerView.setClipToPadding(false);
        Iterable iterableK = r.k(0, recyclerView.getItemDecorationCount());
        if (!(iterableK instanceof Collection) || !((Collection) iterableK).isEmpty()) {
            Iterator it = iterableK.iterator();
            do {
                if (!((kotlin.ranges.j) it).f87490c) {
                    recyclerView.h(getDashedItemDecoration());
                    break;
                }
            } while (recyclerView.V(((kotlin.collections.k0) it).nextInt()) != getDashedItemDecoration());
        } else {
            recyclerView.h(getDashedItemDecoration());
            break;
        }
        o oVar = this.f80196c;
        androidx.recyclerview.widget.d dVar = oVar.f11495d;
        androidx.recyclerview.widget.d dVar2 = oVar.f11495d;
        List list2 = dVar.f11413f;
        list2.getClass();
        if (list2.isEmpty() || list.size() >= dVar2.f11413f.size()) {
            this.f80201h++;
            ValueAnimator valueAnimator = this.f80200g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            n();
            dVar2.b(list, new in.swiggy.android.splashrevamped.helper.e(17, this, zVar));
            return;
        }
        a0 a0Var = zVar.f80179f;
        RecyclerView recyclerView2 = (RecyclerView) qVar.f32435l;
        int i3 = this.f80201h + 1;
        this.f80201h = i3;
        ValueAnimator valueAnimator2 = this.f80200g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        n();
        List<in.swiggy.dls.componentkit.basecrouton.models.i> list3 = dVar2.f11413f;
        list3.getClass();
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        for (Object obj : list3) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.dls.componentkit.basecrouton.models.i iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) obj;
            Integer numValueOf = Integer.valueOf(i4);
            List<in.swiggy.dls.componentkit.basecrouton.models.i> list4 = list;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                for (in.swiggy.dls.componentkit.basecrouton.models.i iVar2 : list4) {
                    iVar.getClass();
                    if (in.swiggy.android.widget.clustercard.di.a.t(iVar, iVar2)) {
                        numValueOf = null;
                        break;
                    }
                }
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
            i4 = i5;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            w1 w1VarL = recyclerView2.L(((Number) it2.next()).intValue());
            View view = w1VarL != null ? w1VarL.f11577a : null;
            if (view != null) {
                arrayList2.add(view);
            }
        }
        if (!arrayList2.isEmpty() && arrayList2.size() == arrayList.size()) {
            if (!arrayList2.isEmpty()) {
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((View) it3.next()).getHeight() <= 0) {
                        }
                    }
                }
            }
            this.f80202i = arrayList2;
            in.swiggy.dls.componentkit.basecrouton.models.i iVar3 = (in.swiggy.dls.componentkit.basecrouton.models.i) CollectionsKt.d0(list);
            int i6 = -1;
            if (iVar3 != null) {
                for (in.swiggy.dls.componentkit.basecrouton.models.i iVar4 : list3) {
                    iVar4.getClass();
                    if (in.swiggy.android.widget.clustercard.di.a.t(iVar4, iVar3)) {
                        i6 = i2;
                        break;
                    }
                    i2++;
                }
            }
            SetBuilder setBuilder = new SetBuilder();
            for (Object obj2 : arrayList) {
                if (((Number) obj2).intValue() < list3.size() - 1) {
                    setBuilder.add(obj2);
                }
            }
            if (i6 >= 0 && i6 < list3.size() - 1 && !arrayList.isEmpty()) {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    if (((Number) it4.next()).intValue() > i6) {
                        setBuilder.add(Integer.valueOf(i6));
                        break;
                    }
                }
            }
            SetBuilder setBuilderA = x0.a(setBuilder);
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = setBuilderA.iterator();
            while (((kotlin.collections.builders.f) it5).hasNext()) {
                w1 w1VarL2 = recyclerView2.L(((Number) ((kotlin.collections.builders.f) it5).next()).intValue());
                View view2 = w1VarL2 != null ? w1VarL2.f11577a : null;
                if (view2 != null) {
                    arrayList3.add(view2);
                }
            }
            this.f80203j = arrayList3;
            ArrayList arrayList4 = new ArrayList(b0.q(arrayList2, 10));
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                arrayList4.add(Integer.valueOf(((View) it6.next()).getHeight()));
            }
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.dodigitalmenu.view.a(arrayList2, this, recyclerView2, arrayList4, 3));
            valueAnimatorOfFloat.addListener(new p(this, ref$BooleanRef, i3, list, a0Var));
            valueAnimatorOfFloat.start();
            this.f80200g = valueAnimatorOfFloat;
            return;
        }
        dVar2.b(list, new in.swiggy.android.splashrevamped.helper.e(19, this, a0Var));
    }

    private final void setupMaxHeight(z zVar) {
        ((Guideline) this.b.n).setGuidelinePercent(1.0f - r.c(zVar.f80180g.f80167f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
    }

    public final z getDataModel() {
        return this.f80197d;
    }

    public final void m(Function0 function0, Function0 function1) {
        if (this.f80199f) {
            return;
        }
        boolean zIsAttachedToWindow = isAttachedToWindow();
        in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
        if (zIsAttachedToWindow) {
            ConstraintLayout constraintLayout = (ConstraintLayout) qVar.f32436m;
            View view = qVar.f32429f;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) qVar.f32436m;
            if (constraintLayout.getHeight() > 0) {
                this.f80199f = true;
                this.f80198e = false;
                constraintLayout2.animate().cancel();
                view.animate().cancel();
                view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new AccelerateInterpolator()).start();
                constraintLayout2.animate().translationY(constraintLayout2.getHeight()).setDuration(300L).setInterpolator(new AccelerateInterpolator()).withStartAction(new androidx.compose.foundation.text.contextmenu.internal.c(11, function1)).withEndAction(new in.swiggy.android.splashrevamped.helper.e(18, this, function0)).start();
                return;
            }
        }
        ((ConstraintLayout) qVar.f32436m).setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        qVar.f32429f.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (function1 != null) {
            function1.invoke();
        }
        function0.invoke();
    }

    public final void n() {
        boolean zIsEmpty = this.f80203j.isEmpty();
        boolean z = false;
        for (View view : this.f80202i) {
            if (view.getLayoutParams().height != -2) {
                view.getLayoutParams().height = -2;
                z = true;
            }
        }
        EmptyList emptyList = EmptyList.f87280a;
        this.f80202i = emptyList;
        this.f80203j = emptyList;
        getDashedItemDecoration().f80235e.clear();
        if (z || !zIsEmpty) {
            ((RecyclerView) this.b.f32435l).X();
        }
    }

    public final void o() {
        if (this.f80195a && isAttachedToWindow() && getVisibility() == 0 && !this.f80198e && !this.f80199f) {
            this.f80198e = true;
            in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
            ConstraintLayout constraintLayout = (ConstraintLayout) qVar.f32436m;
            if (!constraintLayout.isLaidOut() || constraintLayout.isLayoutRequested()) {
                constraintLayout.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(this, 10));
                return;
            }
            if (!isAttachedToWindow() || getVisibility() != 0 || this.f80199f) {
                this.f80198e = false;
                return;
            }
            constraintLayout.animate().cancel();
            constraintLayout.setTranslationY(constraintLayout.getHeight());
            constraintLayout.setAlpha(1.0f);
            constraintLayout.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
            View view = qVar.f32429f;
            view.animate().cancel();
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.animate().alpha(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
        ((ConstraintLayout) qVar.f32436m).animate().cancel();
        qVar.f32429f.animate().cancel();
        ValueAnimator valueAnimator = this.f80200g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        n();
        this.f80198e = false;
        this.f80199f = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        view.getClass();
        super.onVisibilityChanged(view, i2);
        if (this.f80195a && view == this) {
            in.swiggy.android.commonsui.ui.databinding.q qVar = this.b;
            if (i2 == 0) {
                ((ConstraintLayout) qVar.f32436m).setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                qVar.f32429f.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                o();
                return;
            }
            this.f80198e = false;
            this.f80199f = false;
            ConstraintLayout constraintLayout = (ConstraintLayout) qVar.f32436m;
            View view2 = qVar.f32429f;
            constraintLayout.animate().cancel();
            view2.animate().cancel();
            ((ConstraintLayout) qVar.f32436m).setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    public final void p(a0 a0Var) {
        if (a0Var == null || this.f80204k == a0Var) {
            return;
        }
        this.f80204k = a0Var;
        m(a0Var.b, a0Var.f79991a);
    }

    public final void setDataModel(z zVar) {
        if (zVar == null) {
            return;
        }
        this.f80197d = zVar;
        setupMaxHeight(zVar);
        setupBackground(zVar);
        setupCloseButton(zVar);
        setupList(zVar);
        setupFooter(zVar);
        setupBackgroundClick(zVar);
    }

    public /* synthetic */ CroutonsHalfCard(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
