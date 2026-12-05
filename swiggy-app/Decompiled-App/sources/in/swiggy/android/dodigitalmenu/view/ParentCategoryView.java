package in.swiggy.android.dodigitalmenu.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.camera.camera2.internal.s0;
import androidx.camera.view.l;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import androidx.work.impl.model.p;
import com.google.android.material.internal.m;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.clusterwidget.databinding.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dodigitalmenu.model.n;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.CategoryInfo;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryItem;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionData;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.IntRange;
import kotlin.sequences.s;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001$B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R<\u0010\u001b\u001a\u001c\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR0\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lin/swiggy/android/dodigitalmenu/view/ParentCategoryView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dodigitalmenu/model/n;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/android/dodigitalmenu/model/n;", "model", "", "setDataModel", "(Lin/swiggy/android/dodigitalmenu/model/n;)V", "Lkotlin/Function3;", "", "", "e", "Lkotlin/jvm/functions/c;", "getOnTransitionTrigger", "()Lkotlin/jvm/functions/c;", "setOnTransitionTrigger", "(Lkotlin/jvm/functions/c;)V", "onTransitionTrigger", "Lkotlin/Function1;", "f", "Lkotlin/jvm/functions/Function1;", "getOnShrinkProgress", "()Lkotlin/jvm/functions/Function1;", "setOnShrinkProgress", "(Lkotlin/jvm/functions/Function1;)V", "onShrinkProgress", "in/swiggy/android/dodigitalmenu/view/b", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ParentCategoryView extends ConstraintLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f46268j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f46269a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f46270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.dinersone.dineoutHalfCard.e f46271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public kotlin.jvm.functions.c onTransitionTrigger;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Function1 onShrinkProgress;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SoundPool f46274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f46275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f46276i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentCategoryView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.dodigitalmenu.d.layout_parent_category_view, (ViewGroup) this, true);
        try {
            SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).build();
            this.f46274g = soundPoolBuild;
            this.f46275h = soundPoolBuild != null ? soundPoolBuild.load(getContext(), in.swiggy.dls.dodigitalmenu.e.cr_parent_category_tap, 1) : 0;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static in.swiggy.android.dls.span.e o(List list, in.swiggy.android.dls.span.e eVar, String str) {
        Iterator it = list.iterator();
        while (true) {
            in.swiggy.android.dls.span.e eVarO = eVar;
            while (it.hasNext()) {
                in.swiggy.dls.common_component_kit.util.htmlparser.c cVar = (in.swiggy.dls.common_component_kit.util.htmlparser.c) it.next();
                if (cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.a) {
                    in.swiggy.dls.common_component_kit.util.htmlparser.a aVar = (in.swiggy.dls.common_component_kit.util.htmlparser.a) cVar;
                    List list2 = aVar.b;
                    String lowerCase = aVar.f79773a.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    eVarO = o(list2, eVar, lowerCase);
                } else {
                    if (!(cVar instanceof in.swiggy.dls.common_component_kit.util.htmlparser.b)) {
                        p.j();
                        return null;
                    }
                    if (Intrinsics.e(str, "strong") || Intrinsics.e(str, "b")) {
                        eVar.i(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a);
                        eVar.h(TextStyleV2.CAPTION_NEUTRAL_BOLD);
                        eVar.b(TextColor.TEXT_COLOR_DISABLED_INVERSE);
                    } else {
                        eVar.i(((in.swiggy.dls.common_component_kit.util.htmlparser.b) cVar).f79774a);
                        eVar.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM);
                        eVar.b(TextColor.TEXT_COLOR_DISABLED_INVERSE);
                    }
                }
            }
            return eVarO;
        }
    }

    public final Function1<Float, Unit> getOnShrinkProgress() {
        return this.onShrinkProgress;
    }

    public final kotlin.jvm.functions.c getOnTransitionTrigger() {
        return this.onTransitionTrigger;
    }

    public final void l(int i2, String str, Function0 function0) {
        ObjectAnimator objectAnimator;
        ParentCategoryView parentCategoryView = this;
        g gVar = parentCategoryView.b;
        if (gVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        RecyclerView recyclerView = (RecyclerView) gVar.f31141c;
        v0 adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return;
        }
        int iE = adapter.e();
        if (iE == 0) {
            function0.invoke();
            return;
        }
        char c2 = 1;
        parentCategoryView.f46270c = true;
        a1 itemAnimator = recyclerView.getItemAnimator();
        recyclerView.setItemAnimator(null);
        char c3 = 0;
        recyclerView.setEnabled(false);
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int i3 = iE - 1;
        View viewC = linearLayoutManager != null ? linearLayoutManager.C(i3) : null;
        if (linearLayoutManager == null || linearLayoutManager.G(i3) == null) {
            return;
        }
        float x = viewC != null ? viewC.getX() : recyclerView.getWidth();
        View viewC2 = linearLayoutManager.C(i2);
        int childCount = recyclerView.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = recyclerView.getChildAt(i4);
            childAt.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            childAt.setTranslationZ(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if (viewC2 != null) {
            viewC2.setElevation(100.0f);
        }
        if (viewC2 != null) {
            viewC2.setTranslationZ(100.0f);
        }
        if (viewC2 != null) {
            viewC2.bringToFront();
        }
        ArrayList arrayList = new ArrayList();
        int childCount2 = recyclerView.getChildCount();
        int i5 = 0;
        while (i5 < childCount2) {
            View childAt2 = recyclerView.getChildAt(i5);
            boolean zE = Intrinsics.e(childAt2, viewC2);
            float x2 = x - childAt2.getX();
            float[] fArr = new float[2];
            fArr[c3] = 0.0f;
            fArr[c2] = x2;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) ViewGroup.TRANSLATION_X, fArr);
            a1 a1Var = itemAnimator;
            objectAnimatorOfFloat.setDuration(500L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) ViewGroup.ALPHA, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) ViewGroup.SCALE_X, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) ViewGroup.SCALE_Y, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat2.setDuration(400L);
            objectAnimatorOfFloat3.setDuration(400L);
            objectAnimatorOfFloat4.setDuration(400L);
            objectAnimatorOfFloat2.setStartDelay(450L);
            objectAnimatorOfFloat3.setStartDelay(450L);
            objectAnimatorOfFloat4.setStartDelay(450L);
            if (zE) {
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                objectAnimatorOfFloat3.addUpdateListener(new l(parentCategoryView, 11));
                objectAnimator = objectAnimatorOfFloat4;
                objectAnimatorOfFloat2.addUpdateListener(new a(ref$BooleanRef, viewC2, parentCategoryView, str, 0));
            } else {
                objectAnimator = objectAnimatorOfFloat4;
            }
            arrayList.add(objectAnimatorOfFloat);
            arrayList.add(objectAnimatorOfFloat2);
            arrayList.add(objectAnimatorOfFloat3);
            arrayList.add(objectAnimator);
            i5++;
            parentCategoryView = this;
            itemAnimator = a1Var;
            c2 = 1;
            c3 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new c(recyclerView, itemAnimator, viewC2, this, function0));
        animatorSet.start();
    }

    public final int m(float f2) {
        return kotlin.math.c.b(getResources().getDisplayMetrics().density * f2);
    }

    public final int n(int i2) {
        return kotlin.math.c.b(getResources().getDisplayMetrics().density * i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i2 = in.swiggy.dls.dodigitalmenu.c.categories_recycler_view;
        RecyclerView recyclerView = (RecyclerView) com.facebook.appevents.c.u(this, i2);
        if (recyclerView != null) {
            i2 = in.swiggy.dls.dodigitalmenu.c.footer_text;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsTextView != null) {
                this.b = new g(this, recyclerView, dlsTextView, 8);
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                return;
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
    }

    public final void p() {
        ParentCategoryWithTransitionEntity parentCategoryWithTransitionEntity;
        ParentCategoryWithTransitionData data;
        if (this.f46276i) {
            return;
        }
        n nVar = this.f46269a;
        AnalyticsData analytics = (nVar == null || (parentCategoryWithTransitionEntity = nVar.f45995a) == null || (data = parentCategoryWithTransitionEntity.getData()) == null) ? null : data.getAnalytics();
        if (analytics != null && isAttachedToWindow() && getVisibility() == 0) {
            post(new in.swiggy.android.commonsui.bindingadapters.b(16, this, analytics));
        }
    }

    public void setDataModel(@NotNull n model) {
        List<ParentCategoryItem> info;
        String text;
        SpannableStringBuilder spannableStringBuilderA;
        model.getClass();
        this.f46269a = model;
        this.f46276i = false;
        this.onTransitionTrigger = model.f46001h;
        this.onShrinkProgress = model.f46002i;
        g gVar = this.b;
        if (gVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        ((RecyclerView) gVar.f31141c).setVisibility(0);
        g gVar2 = this.b;
        if (gVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        ((RecyclerView) gVar2.f31141c).setAlpha(1.0f);
        this.f46270c = false;
        ParentCategoryWithTransitionEntity parentCategoryWithTransitionEntity = model.f45995a;
        ContainerStyleV2 containerStyle = parentCategoryWithTransitionEntity.getData().getContainerStyle();
        if (containerStyle != null) {
            Padding padding = containerStyle.getPadding();
            if (padding != null) {
                setPadding(m(padding.getLeft()), m(padding.getTop()), m(padding.getRight()), m(padding.getBottom()));
            }
            WidgetMargin margin = containerStyle.getMargin();
            if (margin != null) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMargins(n(margin.getStart()), n(margin.getTop()), n(margin.getEnd()), n(margin.getBottom()));
                    setLayoutParams(marginLayoutParams);
                }
            }
        }
        ItemStyle dimension = parentCategoryWithTransitionEntity.getData().getDimension();
        int i2 = 2;
        if (dimension != null) {
            in.swiggy.android.listingkit.utils.c cVar = new in.swiggy.android.listingkit.utils.c(model.f45997d, dimension.getWidth(), dimension.getHeight(), new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
            cVar.d();
            s0 s0Var = new s0(this, cVar.c(), i2);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(this, s0Var);
            if (isAttachedToWindow()) {
                requestApplyInsets();
            } else {
                addOnAttachStateChangeListener(new m(3));
            }
            post(new in.swiggy.android.commonsui.swipeslider.e(this, 13));
        }
        FooterEntity footer = parentCategoryWithTransitionEntity.getData().getFooter();
        if (footer == null || (text = footer.getText()) == null) {
            g gVar3 = this.b;
            if (gVar3 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            ((DlsTextView) gVar3.f31142d).setVisibility(8);
        } else {
            in.swiggy.android.mndutils.interfaces.p pVar = model.b;
            try {
                List listO = s.o(Regex.c(new Regex("<a[^>]*href=[\"']([^\"']*)[\"'][^>]*>(.*?)</a>", RegexOption.IGNORE_CASE), text));
                List list = listO;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                Iterator it = list.iterator();
                int i3 = 0;
                while (true) {
                    int i4 = 1;
                    if (!it.hasNext()) {
                        Iterator it2 = CollectionsKt.n0(listO).iterator();
                        int i5 = 0;
                        String string = text;
                        while (true) {
                            int i6 = i4;
                            if (!it2.hasNext()) {
                                ArrayList arrayListB = new j(string, 14).B();
                                in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                                o(arrayListB, eVar, null);
                                Context context = getContext();
                                context.getClass();
                                spannableStringBuilderA = new SpannableStringBuilder(eVar.a(context));
                                int i7 = 0;
                                for (Object obj : arrayList) {
                                    int i8 = i7 + 1;
                                    if (i7 < 0) {
                                        a0.p();
                                        throw null;
                                    }
                                    b bVar = (b) obj;
                                    String str = "___LINK_" + i7 + "___";
                                    int iR = StringsKt.R(spannableStringBuilderA, str, 0, false, 6);
                                    if (iR >= 0) {
                                        spannableStringBuilderA.replace(iR, str.length() + iR, (CharSequence) bVar.b);
                                        int length = bVar.b.length() + iR;
                                        TextColor textColor = TextColor.TEXT_COLOR_DISABLED_INVERSE;
                                        Resources.Theme theme = getContext().getTheme();
                                        theme.getClass();
                                        spannableStringBuilderA.setSpan(new d(pVar, bVar, getContext().getColor(kotlin.jvm.internal.m.O(theme, textColor.getColorAttr()))), iR, length, 33);
                                    }
                                    i7 = i8;
                                }
                                break;
                            }
                            Object next = it2.next();
                            int i9 = i5 + 1;
                            if (i5 < 0) {
                                a0.p();
                                throw null;
                            }
                            int size = (listO.size() - 1) - i5;
                            IntRange intRangeB = ((MatchResult) next).b();
                            intRangeB.getClass();
                            string = StringsKt.b0(string, intRangeB.f87487a, intRangeB.b + 1, "___LINK_" + size + "___").toString();
                            i4 = i6;
                            i5 = i9;
                        }
                    } else {
                        Object next2 = it.next();
                        int i10 = i3 + 1;
                        if (i3 < 0) {
                            a0.p();
                            throw null;
                        }
                        MatchResult matchResult = (MatchResult) next2;
                        arrayList.add(new b((String) matchResult.a().get(1), CollectionsKt.b0(new j((String) matchResult.a().get(i2), 14).B(), "", null, null, new in.swiggy.android.dodigitalmenu.navigator.b(this, i4), 30), matchResult.b()));
                        i3 = i10;
                        i2 = 2;
                    }
                }
            } catch (Exception unused) {
                in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
                eVar2.i(text);
                eVar2.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM);
                eVar2.b(TextColor.TEXT_COLOR_DISABLED_INVERSE);
                Context context2 = getContext();
                context2.getClass();
                spannableStringBuilderA = eVar2.a(context2);
            }
            g gVar4 = this.b;
            if (gVar4 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            ((DlsTextView) gVar4.f31142d).setText(spannableStringBuilderA);
            g gVar5 = this.b;
            if (gVar5 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            ((DlsTextView) gVar5.f31142d).setMovementMethod(LinkMovementMethod.getInstance());
            g gVar6 = this.b;
            if (gVar6 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            ((DlsTextView) gVar6.f31142d).setVisibility(0);
        }
        CategoryInfo info2 = parentCategoryWithTransitionEntity.getData().getInfo();
        if (info2 == null || (info = info2.getInfo()) == null) {
            g gVar7 = this.b;
            if (gVar7 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            ((RecyclerView) gVar7.f31141c).setVisibility(8);
        } else {
            boolean zIsEmpty = info.isEmpty();
            g gVar8 = this.b;
            if (zIsEmpty) {
                if (gVar8 == null) {
                    Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                    throw null;
                }
                ((RecyclerView) gVar8.f31141c).setVisibility(8);
            } else {
                if (gVar8 == null) {
                    Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                    throw null;
                }
                ((RecyclerView) gVar8.f31141c).setVisibility(0);
                g gVar9 = this.b;
                if (gVar9 == null) {
                    Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                    throw null;
                }
                RecyclerView recyclerView = (RecyclerView) gVar9.f31141c;
                recyclerView.post(new in.swiggy.android.commonsui.bindingadapters.b(15, recyclerView, this));
            }
        }
        setVisibility(0);
        p();
    }

    public final void setOnShrinkProgress(Function1<? super Float, Unit> function1) {
        this.onShrinkProgress = function1;
    }

    public final void setOnTransitionTrigger(kotlin.jvm.functions.c cVar) {
        this.onTransitionTrigger = cVar;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public n m295getDataModel() {
        return this.f46269a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParentCategoryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParentCategoryView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ParentCategoryView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
