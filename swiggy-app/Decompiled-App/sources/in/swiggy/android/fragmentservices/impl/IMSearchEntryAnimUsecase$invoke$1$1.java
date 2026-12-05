package in.swiggy.android.fragmentservices.impl;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.android.material.appbar.AppBarLayout;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commonapp.databinding.g4;
import in.swiggy.android.commonapp.databinding.n6;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.feature.search.v;
import in.swiggy.android.fragments.SearchFragment;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragmentservices.impl.IMSearchEntryAnimUsecase$invoke$1$1", f = "IMSearchEntryAnimUsecase.kt", l = {57}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMSearchEntryAnimUsecase$invoke$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51535a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SearchFragment f51536c;

    /* JADX INFO: renamed from: in.swiggy.android.fragmentservices.impl.IMSearchEntryAnimUsecase$invoke$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragmentservices.impl.IMSearchEntryAnimUsecase$invoke$1$1$1", f = "IMSearchEntryAnimUsecase.kt", l = {65, 67, JPAKEParticipant.STATE_ROUND_3_VALIDATED}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n6 f51537a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f51538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ c f51540e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ SearchFragment f51541f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, SearchFragment searchFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f51540e = cVar;
            this.f51541f = searchFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f51540e, this.f51541f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:117:0x02c8  */
        /* JADX WARN: Code duplicated, block: B:135:0x02f0  */
        /* JADX WARN: Code duplicated, block: B:136:0x02fb  */
        /* JADX WARN: Code duplicated, block: B:160:0x035a  */
        /* JADX WARN: Code duplicated, block: B:162:0x0387  */
        /* JADX WARN: Code duplicated, block: B:163:0x038a  */
        /* JADX WARN: Code duplicated, block: B:166:0x03a4  */
        /* JADX WARN: Code duplicated, block: B:167:0x03a7  */
        /* JADX WARN: Code duplicated, block: B:170:0x03c4  */
        /* JADX WARN: Code duplicated, block: B:171:0x03c7  */
        /* JADX WARN: Code duplicated, block: B:188:0x044a  */
        /* JADX WARN: Code restructure failed: missing block: B:173:0x0409, code lost:
        
            if (kotlinx.coroutines.n.l(300, r22) == r1) goto L174;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            DlsIcon dlsIcon;
            float f2;
            n6 n6Var;
            float f3;
            g4 g4Var;
            View view;
            AppCompatImageView appCompatImageView;
            androidx.compose.runtime.internal.b bVar;
            androidx.compose.runtime.internal.b bVar2;
            ViewStub viewStub;
            FrameLayout frameLayout;
            AppBarLayout appBarLayout;
            final n6 n6Var2;
            n6 n6Var3;
            g4 g4Var2;
            g4 g4Var3;
            g4 g4Var4;
            g4 g4Var5;
            c2 c2Var;
            int i2;
            c2 c2Var2;
            g4 g4Var6;
            g4 g4Var7;
            g4 g4Var8;
            g4 g4Var9;
            g4 g4Var10;
            dagger.a aVar;
            g4 g4Var11;
            AppCompatImageView appCompatImageView2;
            g4 g4Var12;
            AppCompatImageView appCompatImageView3;
            g4 g4Var13;
            Object obj2;
            AppCompatImageView appCompatImageView4;
            FrameLayout frameLayout2;
            AppCompatImageView appCompatImageView5;
            AppCompatImageView appCompatImageView6;
            g4 g4Var14;
            View view2;
            ViewGroup.LayoutParams layoutParams;
            View view3;
            FrameLayout frameLayout3;
            AppBarLayout appBarLayout2;
            CardView cardView;
            ConstraintLayout constraintLayout;
            ConstraintLayout constraintLayout2;
            SwiggyEditTextView swiggyEditTextView;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.f51539d;
            final int i4 = 1;
            final int i5 = 0;
            SearchFragment searchFragment = this.f51541f;
            c cVar = this.f51540e;
            if (i3 == 0) {
                dlsIcon = null;
                kotlin.l.b(obj);
                PathInterpolator pathInterpolator = c.f51548g;
                ((v) searchFragment.u1()).c5().C0(false);
                c2 c2Var3 = cVar.f51552e;
                if (c2Var3 != null && (appBarLayout = c2Var3.W) != null) {
                    appBarLayout.setVisibility(8);
                }
                c2 c2Var4 = cVar.f51552e;
                if (c2Var4 != null && (frameLayout = c2Var4.L) != null) {
                    frameLayout.setVisibility(8);
                }
                c2 c2Var5 = cVar.f51552e;
                if (c2Var5 != null && (bVar2 = c2Var5.Z) != null && (viewStub = (ViewStub) bVar2.f6552a) != null) {
                    viewStub.setVisibility(0);
                }
                c2 c2Var6 = cVar.f51552e;
                z zVar = (c2Var6 == null || (bVar = c2Var6.Z) == null) ? null : (z) bVar.b;
                final n6 n6Var4 = zVar instanceof n6 ? (n6) zVar : null;
                if (n6Var4 != null) {
                    g4 g4Var15 = n6Var4.x;
                    g4Var15.F.setVisibility(0);
                    g4Var15.z.setCardBackgroundColor(-1);
                    g4Var15.x.setCursorVisible(false);
                    g4Var15.w.setVisibility(8);
                    ((v) searchFragment.u1()).d5().R.f(in.swiggy.android.commonapp.g.im_search_bar_bg_anim);
                }
                if (Boolean.valueOf(searchFragment.L1()).equals(Boolean.TRUE) && n6Var4 != null) {
                    g4 g4Var16 = n6Var4.x;
                    g4Var16.B.setVisibility(8);
                    g4Var16.A.setVisibility(8);
                    View view4 = g4Var16.f10142e;
                    view4.getClass();
                    ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                    if (layoutParams2 == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        return null;
                    }
                    androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams2;
                    eVar.N = (int) cVar.a();
                    eVar.v = -1;
                    view4.setLayoutParams(eVar);
                }
                g4 g4Var17 = cVar.f51553f;
                if (g4Var17 != null && (appCompatImageView = g4Var17.w) != null) {
                    appCompatImageView.setVisibility(8);
                }
                float fQ = com.google.android.play.core.appupdate.b.Q(16.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).f31949a);
                Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).u().z();
                numZ.getClass();
                float fFloatValue = numZ.floatValue() + fQ;
                Bundle arguments = searchFragment.getArguments();
                float f4 = arguments != null ? arguments.getInt("yPosition", 0) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                Bundle arguments2 = searchFragment.getArguments();
                if (arguments2 != null) {
                    arguments2.putInt("yPosition", -1);
                }
                if (n6Var4 != null && (g4Var = n6Var4.x) != null && (view = g4Var.f10142e) != null) {
                    view.setY(f4);
                }
                ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(0, -1);
                valueAnimatorOfArgb.setDuration(50L);
                valueAnimatorOfArgb.setInterpolator(c.f51548g);
                valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.fragmentservices.impl.a
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ConstraintLayout constraintLayout3;
                        g4 g4Var18;
                        int i6 = i5;
                        view = null;
                        View view5 = null;
                        n6 n6Var5 = n6Var4;
                        switch (i6) {
                            case 0:
                                valueAnimator.getClass();
                                if (n6Var5 != null && (constraintLayout3 = n6Var5.w) != null) {
                                    Object animatedValue = valueAnimator.getAnimatedValue();
                                    Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
                                    constraintLayout3.setBackgroundColor(num != null ? num.intValue() : 0);
                                    break;
                                }
                                break;
                            default:
                                int iIntValue = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                                if (n6Var5 != null && (g4Var18 = n6Var5.x) != null) {
                                    view5 = g4Var18.f10142e;
                                }
                                if (view5 != null) {
                                    ViewGroup.LayoutParams layoutParams3 = view5.getLayoutParams();
                                    layoutParams3.width = iIntValue;
                                    view5.setLayoutParams(layoutParams3);
                                }
                                break;
                        }
                    }
                });
                cVar.b = valueAnimatorOfArgb;
                valueAnimatorOfArgb.start();
                this.f51537a = n6Var4;
                this.b = fFloatValue;
                this.f51538c = f4;
                this.f51539d = 1;
                if (n.l(50L, this) != coroutineSingletons) {
                    f2 = fFloatValue;
                    n6Var = n6Var4;
                    f3 = f4;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                dlsIcon = null;
                f3 = this.f51538c;
                float f5 = this.b;
                n6 n6Var5 = this.f51537a;
                kotlin.l.b(obj);
                f2 = f5;
                n6Var = n6Var5;
            } else if (i3 == 2) {
                f3 = this.f51538c;
                dlsIcon = null;
                f2 = this.b;
                n6Var3 = this.f51537a;
                kotlin.l.b(obj);
                PathInterpolator pathInterpolator2 = c.f51548g;
                if (n6Var3 != null && (constraintLayout2 = n6Var3.w) != null) {
                    constraintLayout2.clearAnimation();
                }
                if (n6Var3 != null && (constraintLayout = n6Var3.w) != null) {
                    constraintLayout.setVisibility(8);
                }
                g4Var5 = cVar.f51553f;
                if (g4Var5 != null && (cardView = g4Var5.z) != null) {
                    cardView.setCardBackgroundColor(-1);
                }
                c2Var = cVar.f51552e;
                if (c2Var != null || (appBarLayout2 = c2Var.W) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    appBarLayout2.setVisibility(0);
                }
                c2Var2 = cVar.f51552e;
                if (c2Var2 != null && (frameLayout3 = c2Var2.L) != null) {
                    frameLayout3.setVisibility(i2);
                }
                g4Var6 = cVar.f51553f;
                if (g4Var6 != null && (view3 = g4Var6.A) != null) {
                    view3.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                if (n6Var3 != null && (g4Var14 = n6Var3.x) != null && (view2 = g4Var14.f10142e) != null) {
                    layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        return dlsIcon;
                    }
                    androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams;
                    eVar2.N = 0;
                    eVar2.v = 0;
                    view2.setLayoutParams(eVar2);
                }
                g4Var7 = cVar.f51553f;
                if (g4Var7 != null && (appCompatImageView6 = g4Var7.w) != null) {
                    appCompatImageView6.setVisibility(0);
                }
                g4Var8 = cVar.f51553f;
                if (g4Var8 != null && (appCompatImageView5 = g4Var8.w) != null) {
                    appCompatImageView5.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                g4Var9 = cVar.f51553f;
                if (g4Var9 != null && (frameLayout2 = g4Var9.G) != null) {
                    frameLayout2.setTranslationX(-com.google.android.play.core.appupdate.b.Q(28.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).f31949a));
                }
                g4Var10 = cVar.f51553f;
                if (g4Var10 != null && (appCompatImageView4 = g4Var10.w) != null) {
                    appCompatImageView4.setTranslationX(com.google.android.play.core.appupdate.b.Q(28.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).f31949a));
                }
                aVar = searchFragment.U1;
                if (aVar != null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(-1, ((in.swiggy.android.mvvm.services.k) aVar.get()).a(in.swiggy.android.dls.g.slate05));
                valueAnimatorOfArgb2.setDuration(200L);
                PathInterpolator pathInterpolator3 = c.f51548g;
                valueAnimatorOfArgb2.setInterpolator(pathInterpolator3);
                valueAnimatorOfArgb2.addUpdateListener(new androidx.camera.view.l(cVar, 14));
                g4Var11 = cVar.f51553f;
                if (g4Var11 != null) {
                    appCompatImageView2 = g4Var11.w;
                } else {
                    appCompatImageView2 = dlsIcon;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) View.ALPHA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.setInterpolator(pathInterpolator3);
                g4Var12 = cVar.f51553f;
                if (g4Var12 != null) {
                    appCompatImageView3 = g4Var12.w;
                } else {
                    appCompatImageView3 = dlsIcon;
                }
                Property property = View.TRANSLATION_X;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatImageView3, (Property<AppCompatImageView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(pathInterpolator3);
                g4Var13 = cVar.f51553f;
                if (g4Var13 != null) {
                    obj2 = g4Var13.G;
                } else {
                    obj2 = dlsIcon;
                }
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(obj2, (Property<Object, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                objectAnimatorOfFloat3.setDuration(300L);
                objectAnimatorOfFloat3.setInterpolator(pathInterpolator3);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfArgb2, objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2);
                animatorSet.addListener(new androidx.camera.view.n(searchFragment, 16));
                animatorSet.start();
                cVar.f51551d = animatorSet;
                this.f51537a = dlsIcon;
                this.b = f2;
                this.f51538c = f3;
                this.f51539d = 3;
            } else {
                if (i3 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            PathInterpolator pathInterpolator4 = c.f51548g;
            if (searchFragment.isAdded() && searchFragment.getView() != null) {
                searchFragment.H1();
                searchFragment.I1();
                ((v) searchFragment.u1()).c5().l2 = false;
                g4 g4Var18 = cVar.f51553f;
                if (g4Var18 != null && (swiggyEditTextView = g4Var18.x) != null) {
                    swiggyEditTextView.requestFocus();
                }
                ((v) searchFragment.u1()).c5().C0(true);
            }
            return Unit.f87273a;
            SearchFragment searchFragment2 = cVar.f51549a;
            DlsIcon dlsIcon2 = (n6Var == null || (g4Var4 = n6Var.x) == null) ? dlsIcon : g4Var4.F;
            Property property2 = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(dlsIcon2, (Property<DlsIcon, Float>) property2, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat4.setDuration(200L);
            PathInterpolator pathInterpolator5 = c.f51548g;
            objectAnimatorOfFloat4.setInterpolator(pathInterpolator5);
            objectAnimatorOfFloat4.addListener(new b(n6Var, 2));
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat((n6Var == null || (g4Var3 = n6Var.x) == null) ? dlsIcon : g4Var3.A, (Property<View, Float>) property2, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat5.setDuration(200L);
            objectAnimatorOfFloat5.setInterpolator(pathInterpolator5);
            objectAnimatorOfFloat5.addListener(new b(n6Var, 0));
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat((n6Var == null || (g4Var2 = n6Var.x) == null) ? dlsIcon : g4Var2.f10142e, "y", f2);
            n6 n6Var6 = n6Var;
            objectAnimatorOfFloat6.setDuration(200L);
            objectAnimatorOfFloat6.setInterpolator(pathInterpolator5);
            ArrayList arrayListL = a0.l(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            if (searchFragment2.L1()) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) cVar.a(), (int) (((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment2.D1().get())).b.d() - com.google.android.play.core.appupdate.b.Q(32.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment2.D1().get())).f31949a)));
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.setInterpolator(pathInterpolator5);
                n6Var2 = n6Var6;
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.fragmentservices.impl.a
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ConstraintLayout constraintLayout3;
                        g4 g4Var19;
                        int i6 = i4;
                        view5 = null;
                        View view5 = null;
                        n6 n6Var7 = n6Var2;
                        switch (i6) {
                            case 0:
                                valueAnimator.getClass();
                                if (n6Var7 != null && (constraintLayout3 = n6Var7.w) != null) {
                                    Object animatedValue = valueAnimator.getAnimatedValue();
                                    Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
                                    constraintLayout3.setBackgroundColor(num != null ? num.intValue() : 0);
                                    break;
                                }
                                break;
                            default:
                                int iIntValue = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                                if (n6Var7 != null && (g4Var19 = n6Var7.x) != null) {
                                    view5 = g4Var19.f10142e;
                                }
                                if (view5 != null) {
                                    ViewGroup.LayoutParams layoutParams3 = view5.getLayoutParams();
                                    layoutParams3.width = iIntValue;
                                    view5.setLayoutParams(layoutParams3);
                                }
                                break;
                        }
                    }
                });
                valueAnimatorOfInt.addListener(new b(n6Var2, 1));
                arrayListL.add(valueAnimatorOfInt);
            } else {
                n6Var2 = n6Var6;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(CollectionsKt.E0(arrayListL));
            animatorSet2.start();
            cVar.f51550c = animatorSet2;
            this.f51537a = n6Var2;
            this.b = f2;
            this.f51538c = f3;
            this.f51539d = 2;
            if (n.l(200L, this) != coroutineSingletons) {
                n6Var3 = n6Var2;
                PathInterpolator pathInterpolator6 = c.f51548g;
                if (n6Var3 != null) {
                    constraintLayout2.clearAnimation();
                }
                if (n6Var3 != null) {
                    constraintLayout.setVisibility(8);
                }
                g4Var5 = cVar.f51553f;
                if (g4Var5 != null) {
                    cardView.setCardBackgroundColor(-1);
                }
                c2Var = cVar.f51552e;
                if (c2Var != null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
                c2Var2 = cVar.f51552e;
                if (c2Var2 != null) {
                    frameLayout3.setVisibility(i2);
                }
                g4Var6 = cVar.f51553f;
                if (g4Var6 != null) {
                    view3.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                if (n6Var3 != null) {
                    layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        return dlsIcon;
                    }
                    androidx.constraintlayout.widget.e eVar3 = (androidx.constraintlayout.widget.e) layoutParams;
                    eVar3.N = 0;
                    eVar3.v = 0;
                    view2.setLayoutParams(eVar3);
                }
                g4Var7 = cVar.f51553f;
                if (g4Var7 != null) {
                    appCompatImageView6.setVisibility(0);
                }
                g4Var8 = cVar.f51553f;
                if (g4Var8 != null) {
                    appCompatImageView5.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                g4Var9 = cVar.f51553f;
                if (g4Var9 != null) {
                    frameLayout2.setTranslationX(-com.google.android.play.core.appupdate.b.Q(28.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).f31949a));
                }
                g4Var10 = cVar.f51553f;
                if (g4Var10 != null) {
                    appCompatImageView4.setTranslationX(com.google.android.play.core.appupdate.b.Q(28.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).f31949a));
                }
                aVar = searchFragment.U1;
                if (aVar != null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                ValueAnimator valueAnimatorOfArgb3 = ValueAnimator.ofArgb(-1, ((in.swiggy.android.mvvm.services.k) aVar.get()).a(in.swiggy.android.dls.g.slate05));
                valueAnimatorOfArgb3.setDuration(200L);
                PathInterpolator pathInterpolator7 = c.f51548g;
                valueAnimatorOfArgb3.setInterpolator(pathInterpolator7);
                valueAnimatorOfArgb3.addUpdateListener(new androidx.camera.view.l(cVar, 14));
                g4Var11 = cVar.f51553f;
                if (g4Var11 != null) {
                    appCompatImageView2 = g4Var11.w;
                } else {
                    appCompatImageView2 = dlsIcon;
                }
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(appCompatImageView2, (Property<AppCompatImageView, Float>) View.ALPHA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                objectAnimatorOfFloat7.setDuration(200L);
                objectAnimatorOfFloat7.setInterpolator(pathInterpolator7);
                g4Var12 = cVar.f51553f;
                if (g4Var12 != null) {
                    appCompatImageView3 = g4Var12.w;
                } else {
                    appCompatImageView3 = dlsIcon;
                }
                Property property3 = View.TRANSLATION_X;
                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(appCompatImageView3, (Property<AppCompatImageView, Float>) property3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                objectAnimatorOfFloat8.setDuration(300L);
                objectAnimatorOfFloat8.setInterpolator(pathInterpolator7);
                g4Var13 = cVar.f51553f;
                if (g4Var13 != null) {
                    obj2 = g4Var13.G;
                } else {
                    obj2 = dlsIcon;
                }
                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(obj2, (Property<Object, Float>) property3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                objectAnimatorOfFloat9.setDuration(300L);
                objectAnimatorOfFloat9.setInterpolator(pathInterpolator7);
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(valueAnimatorOfArgb3, objectAnimatorOfFloat7, objectAnimatorOfFloat9, objectAnimatorOfFloat8);
                animatorSet3.addListener(new androidx.camera.view.n(searchFragment, 16));
                animatorSet3.start();
                cVar.f51551d = animatorSet3;
                this.f51537a = dlsIcon;
                this.b = f2;
                this.f51538c = f3;
                this.f51539d = 3;
            }
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSearchEntryAnimUsecase$invoke$1$1(c cVar, SearchFragment searchFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f51536c = searchFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMSearchEntryAnimUsecase$invoke$1$1(this.b, this.f51536c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMSearchEntryAnimUsecase$invoke$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51535a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a.f87714d;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f51536c, null);
            this.f51535a = 1;
            if (n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
