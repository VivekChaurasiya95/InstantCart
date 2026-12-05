package in.swiggy.dls.componentkit.transitioningsearchbar.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.searchpagecommons.k;
import in.swiggy.dls.componentkit.databinding.s2;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\rR\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\"0.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R$\u0010:\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lin/swiggy/dls/componentkit/transitioningsearchbar/views/TransitioningSearchBar;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/componentkit/transitioningsearchbar/datamodel/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/transitioningsearchbar/datamodel/c;)V", "", "getText", "()Ljava/lang/String;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "setText", "(Ljava/lang/String;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/transitioningsearchbar/datamodel/c;", "a", "Lin/swiggy/dls/componentkit/transitioningsearchbar/datamodel/c;", "getModel", "setModel", "Lin/swiggy/dls/componentkit/databinding/s2;", "b", "Lin/swiggy/dls/componentkit/databinding/s2;", "getViewBinding", "()Lin/swiggy/dls/componentkit/databinding/s2;", "setViewBinding", "(Lin/swiggy/dls/componentkit/databinding/s2;)V", "viewBinding", "", "c", "I", "getStrokeWidth", "()I", "strokeWidth", "Landroid/widget/EditText;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "editText", "", "e", "Ljava/util/List;", "getBlNotSelectedState", "()Ljava/util/List;", "blNotSelectedState", "f", "Ljava/lang/Integer;", "getBlId", "()Ljava/lang/Integer;", "setBlId", "(Ljava/lang/Integer;)V", "blId", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TransitioningSearchBar extends FrameLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f82221g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c model;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public s2 viewBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int strokeWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final EditText editText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final List blNotSelectedState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Integer blId;

    /* JADX INFO: renamed from: in.swiggy.dls.componentkit.transitioningsearchbar.views.TransitioningSearchBar$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Integer num;
            int iIntValue = ((Number) obj).intValue();
            TransitioningSearchBar transitioningSearchBar = (TransitioningSearchBar) this.receiver;
            int i2 = transitioningSearchBar.strokeWidth;
            if (iIntValue != g.bl_visibles || (num = transitioningSearchBar.blId) == null) {
                if (iIntValue == g.bl_1_collapsed || iIntValue == g.bl_2_collapsed || iIntValue == g.bl3_collapsed) {
                    EditText editText = transitioningSearchBar.viewBinding.f80702e;
                    editText.requestFocus();
                    InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(editText, 1);
                    }
                }
                Drawable background = transitioningSearchBar.viewBinding.b.getBackground();
                GradientDrawable gradientDrawableD = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawableD == null) {
                    gradientDrawableD = x0.d(0);
                }
                in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar = transitioningSearchBar.model;
                if (cVar != null) {
                    Function1 function1 = cVar.f82217e;
                    ArrayList arrayList = cVar.f82214a;
                    if (iIntValue == g.bl_1_collapsed) {
                        Context context = transitioningSearchBar.getContext();
                        context.getClass();
                        gradientDrawableD.setStroke(i2, in.swiggy.android.feature.logout.a.g0(context, ((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) arrayList.get(0)).f82207a.f82209c));
                    } else if (iIntValue == g.bl_2_collapsed) {
                        Context context2 = transitioningSearchBar.getContext();
                        context2.getClass();
                        gradientDrawableD.setStroke(i2, in.swiggy.android.feature.logout.a.g0(context2, ((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) arrayList.get(1)).f82207a.f82209c));
                    } else if (iIntValue == g.bl3_collapsed) {
                        Context context3 = transitioningSearchBar.getContext();
                        context3.getClass();
                        gradientDrawableD.setStroke(i2, in.swiggy.android.feature.logout.a.g0(context3, ((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) arrayList.get(2)).f82207a.f82209c));
                    }
                    if (iIntValue == g.bl_1_collapsed) {
                        function1.invoke(((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) arrayList.get(0)).f82207a.f82211e);
                    } else if (iIntValue == g.bl_2_collapsed) {
                        function1.invoke(((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) arrayList.get(1)).f82207a.f82211e);
                    } else if (iIntValue == g.bl3_collapsed) {
                        function1.invoke(((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) arrayList.get(2)).f82207a.f82211e);
                    } else if (iIntValue == g.bl_visibles || iIntValue == g.start) {
                        transitioningSearchBar.viewBinding.f80702e.setText("");
                        function1.invoke(null);
                    }
                    in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar2 = transitioningSearchBar.model;
                    if (cVar2 != null) {
                        boolean zA = transitioningSearchBar.a();
                        s2 s2Var = transitioningSearchBar.viewBinding;
                        if (zA) {
                            s2Var.f80708k.setText(cVar2.b);
                        } else {
                            s2Var.f80708k.setText(cVar2.f82215c);
                        }
                    }
                }
            } else {
                ((BusinessLineIndicator) transitioningSearchBar.findViewById(num.intValue())).callOnClick();
                transitioningSearchBar.blId = null;
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.dls.componentkit.transitioningsearchbar.views.TransitioningSearchBar$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            ((Number) obj).intValue();
            int iIntValue = ((Number) obj2).intValue();
            float fFloatValue = ((Number) obj3).floatValue();
            TransitioningSearchBar transitioningSearchBar = (TransitioningSearchBar) this.receiver;
            in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar = transitioningSearchBar.model;
            List list = transitioningSearchBar.blNotSelectedState;
            if (cVar != null) {
                String str = cVar.f82215c;
                String str2 = cVar.b;
                if (!list.contains(Integer.valueOf(iIntValue)) && fFloatValue > 0.5f && !Intrinsics.e(transitioningSearchBar.viewBinding.f80708k.getText(), str2)) {
                    transitioningSearchBar.viewBinding.f80708k.setText(str2);
                    transitioningSearchBar.viewBinding.f80708k.requestLayout();
                } else if (fFloatValue < 0.75f && !Intrinsics.e(transitioningSearchBar.viewBinding.f80708k.getText(), str) && !list.contains(Integer.valueOf(iIntValue))) {
                    transitioningSearchBar.viewBinding.f80708k.setText(str);
                    transitioningSearchBar.viewBinding.f80708k.requestLayout();
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitioningSearchBar(Context context, AttributeSet attributeSet) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        super(context, attributeSet);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(i.dls_ck_transitioning_search_bar, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = g.barrier_bottom;
        if (((Barrier) com.facebook.appevents.c.u(viewInflate, i2)) != null) {
            i2 = g.business_line_indicator_1;
            if (((BusinessLineIndicator) com.facebook.appevents.c.u(viewInflate, i2)) != null) {
                i2 = g.business_line_indicator_2;
                if (((BusinessLineIndicator) com.facebook.appevents.c.u(viewInflate, i2)) != null) {
                    i2 = g.business_line_indicator_3;
                    if (((BusinessLineIndicator) com.facebook.appevents.c.u(viewInflate, i2)) != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i2 = g.card_container))) != null) {
                        i2 = g.close;
                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewInflate, i2);
                        if (imageView != null && (viewU2 = com.facebook.appevents.c.u(viewInflate, (i2 = g.divider))) != null) {
                            i2 = g.edit_text;
                            EditText editText = (EditText) com.facebook.appevents.c.u(viewInflate, i2);
                            if (editText != null) {
                                MotionLayout motionLayout = (MotionLayout) viewInflate;
                                i2 = g.shimmer_view;
                                View viewU6 = com.facebook.appevents.c.u(viewInflate, i2);
                                if (viewU6 != null && (viewU3 = com.facebook.appevents.c.u(viewInflate, (i2 = g.spacer_extra))) != null && (viewU4 = com.facebook.appevents.c.u(viewInflate, (i2 = g.spacer_view))) != null && (viewU5 = com.facebook.appevents.c.u(viewInflate, (i2 = g.top_space))) != null) {
                                    i2 = g.top_text;
                                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i2);
                                    if (dlsTextView != null) {
                                        this.viewBinding = new s2(motionLayout, viewU, imageView, viewU2, editText, motionLayout, viewU6, viewU3, viewU4, viewU5, dlsTextView);
                                        this.strokeWidth = getResources().getDimensionPixelSize(e.dls_ck_dimen_1point5dp);
                                        this.editText = this.viewBinding.f80702e;
                                        this.blNotSelectedState = a0.j(Integer.valueOf(g.start), Integer.valueOf(g.bl_visibles));
                                        setClipToPadding(false);
                                        setClipChildren(false);
                                        List listJ = a0.j(Integer.valueOf(g.business_line_indicator_1), Integer.valueOf(g.business_line_indicator_2), Integer.valueOf(g.business_line_indicator_3));
                                        List listJ2 = a0.j(Integer.valueOf(g.bl_1_collapsed), Integer.valueOf(g.bl_2_collapsed), Integer.valueOf(g.bl3_collapsed));
                                        int i3 = 0;
                                        for (Object obj : listJ) {
                                            int i4 = i3 + 1;
                                            if (i3 < 0) {
                                                a0.p();
                                                throw null;
                                            }
                                            ((BusinessLineIndicator) findViewById(((Number) obj).intValue())).setOnClickListener(new in.swiggy.android.widget.multisizemxn.view.c(this, listJ2, i3, listJ));
                                            i3 = i4;
                                        }
                                        this.viewBinding.f80700c.setOnClickListener(new q(this, 6));
                                        MotionLayout motionLayout2 = this.viewBinding.f80703f;
                                        motionLayout2.getClass();
                                        motionLayout2.setTransitionListener(new m(25, new AnonymousClass4(3, this, TransitioningSearchBar.class, "onTransitionChange", "onTransitionChange(IIF)V", 0), new AnonymousClass3(1, this, TransitioningSearchBar.class, "onTransitionCompleted", "onTransitionCompleted(I)V", 0)));
                                        final GradientDrawable gradientDrawable = new GradientDrawable();
                                        gradientDrawable.setShape(0);
                                        int i5 = this.strokeWidth;
                                        gradientDrawable.setStroke(i5, Color.parseColor("#000000"));
                                        gradientDrawable.setCornerRadius(getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp));
                                        final GradientDrawable gradientDrawable2 = new GradientDrawable();
                                        gradientDrawable2.setShape(0);
                                        Context context2 = getContext();
                                        context2.getClass();
                                        gradientDrawable2.setStroke(i5, in.swiggy.android.feature.logout.a.g0(context2, f.colorBorderSecondary));
                                        gradientDrawable2.setCornerRadius(getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp));
                                        View view = this.viewBinding.b;
                                        GradientDrawable gradientDrawableD = x0.d(0);
                                        int dimensionPixelSize = getResources().getDimensionPixelSize(e.dls_ck_dimen_1point5dp);
                                        Context context3 = getContext();
                                        context3.getClass();
                                        gradientDrawableD.setStroke(dimensionPixelSize, in.swiggy.android.feature.logout.a.g0(context3, f.colorBorderSecondary));
                                        gradientDrawableD.setCornerRadius(getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp));
                                        view.setBackground(gradientDrawableD);
                                        this.viewBinding.f80702e.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: in.swiggy.dls.componentkit.transitioningsearchbar.views.c
                                            @Override // android.view.View.OnFocusChangeListener
                                            public final void onFocusChange(View view2, boolean z) {
                                                s2 s2Var = this.f82229a.viewBinding;
                                                if (z) {
                                                    s2Var.b.setBackground(gradientDrawable);
                                                } else {
                                                    s2Var.b.setBackground(gradientDrawable2);
                                                }
                                            }
                                        });
                                        EditText editText2 = this.viewBinding.f80702e;
                                        editText2.setLongClickable(false);
                                        editText2.setTextIsSelectable(false);
                                        editText2.setCustomSelectionActionModeCallback(new in.swiggy.android.searchcommons.c(1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    public final boolean a() {
        return !this.blNotSelectedState.contains(Integer.valueOf(this.viewBinding.f80703f.getCurrentState()));
    }

    public final Integer getBlId() {
        return this.blId;
    }

    @NotNull
    public final List<Integer> getBlNotSelectedState() {
        return this.blNotSelectedState;
    }

    @NotNull
    public final EditText getEditText() {
        return this.editText;
    }

    public final in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c getModel() {
        return this.model;
    }

    public final int getStrokeWidth() {
        return this.strokeWidth;
    }

    @NotNull
    public final String getText() {
        return this.editText.getText().toString();
    }

    @NotNull
    public final s2 getViewBinding() {
        return this.viewBinding;
    }

    public final void setBlId(Integer num) {
        this.blId = num;
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c model) {
        String strB0;
        in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar;
        model.getClass();
        ArrayList arrayList = model.f82214a;
        in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar2 = this.model;
        if (cVar2 != null) {
            ArrayList arrayList2 = cVar2.f82214a;
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) it.next()).f82207a.f82211e);
            }
            strB0 = CollectionsKt.b0(arrayList3, null, null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(28), 31);
        } else {
            strB0 = "";
        }
        this.model = model;
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) it2.next()).f82207a.f82211e);
        }
        String strB1 = CollectionsKt.b0(arrayList4, null, null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(29), 31);
        in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar3 = this.model;
        if (cVar3 != null) {
            boolean zA = a();
            s2 s2Var = this.viewBinding;
            if (zA) {
                s2Var.f80708k.setText(cVar3.b);
            } else {
                s2Var.f80708k.setText(cVar3.f82215c);
            }
        }
        in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar4 = this.model;
        int i2 = 0;
        int i3 = 8;
        int i4 = 1;
        if (cVar4 != null) {
            ArrayList arrayList5 = cVar4.f82214a;
            ArrayList arrayListL = a0.l(Integer.valueOf(g.business_line_indicator_1), Integer.valueOf(g.business_line_indicator_2), Integer.valueOf(g.business_line_indicator_3));
            ArrayList arrayList6 = new ArrayList();
            int size = 3 - arrayList5.size();
            for (int i5 = 0; i5 < size; i5++) {
                int iIntValue = ((Number) CollectionsKt.c0(arrayListL)).intValue();
                arrayList6.add(Integer.valueOf(iIntValue));
                arrayListL.remove(Integer.valueOf(iIntValue));
            }
            int i6 = 0;
            for (Object obj : arrayListL) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    a0.p();
                    throw null;
                }
                ((BusinessLineIndicator) findViewById(((Number) obj).intValue())).setDataModel(((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) arrayList5.get(i6)).f82207a);
                i6 = i7;
            }
            int[] constraintSetIds = this.viewBinding.f80703f.getConstraintSetIds();
            constraintSetIds.getClass();
            int length = constraintSetIds.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = constraintSetIds[i8];
                androidx.constraintlayout.widget.q qVarW = this.viewBinding.f80703f.w(i9);
                if (qVarW != null) {
                    Iterator it3 = arrayList6.iterator();
                    while (it3.hasNext()) {
                        qVarW.x(((Number) it3.next()).intValue(), i3);
                    }
                    if (this.blNotSelectedState.contains(Integer.valueOf(i9))) {
                        Iterator it4 = arrayListL.iterator();
                        while (it4.hasNext()) {
                            qVarW.x(((Number) it4.next()).intValue(), i2);
                        }
                        int size2 = arrayListL.size();
                        if (size2 == i4) {
                            int iIntValue2 = ((Number) arrayListL.get(i2)).intValue();
                            qVarW.w(iIntValue2, 6, getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp));
                            qVarW.w(iIntValue2, 7, getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp));
                        } else if (size2 == 2) {
                            int iIntValue3 = ((Number) arrayListL.get(i2)).intValue();
                            int iIntValue4 = ((Number) arrayListL.get(1)).intValue();
                            qVarW.w(iIntValue3, 6, getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp));
                            qVarW.w(iIntValue4, 6, getResources().getDimensionPixelSize(e.dls_ck_dimen_8dp));
                            qVarW.w(iIntValue4, 7, getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp));
                        } else if (size2 == 3) {
                            int iIntValue5 = ((Number) arrayListL.get(i2)).intValue();
                            int iIntValue6 = ((Number) arrayListL.get(i4)).intValue();
                            int iIntValue7 = ((Number) arrayListL.get(2)).intValue();
                            qVarW.w(iIntValue5, 6, getResources().getDimensionPixelSize(e.dls_ck_dimen_12dp));
                            qVarW.w(iIntValue6, 6, getResources().getDimensionPixelSize(e.dls_ck_dimen_4dp));
                            qVarW.w(iIntValue7, 6, getResources().getDimensionPixelSize(e.dls_ck_dimen_4dp));
                            qVarW.w(iIntValue7, 7, getResources().getDimensionPixelSize(e.dls_ck_dimen_12dp));
                        }
                    }
                }
                i8++;
                i2 = 0;
                i3 = 8;
                i4 = 1;
            }
        }
        if (a() || (cVar = this.model) == null || !cVar.f82216d) {
            this.viewBinding.f80704g.setVisibility(8);
        } else {
            int width = this.viewBinding.b.getWidth();
            s2 s2Var2 = this.viewBinding;
            if (width == 0) {
                s2Var2.b.post(new in.swiggy.android.widget.multisizemxn.item.e(this, 16));
            } else {
                l.I(s2Var2.b.getWidth(), s2Var2.f80704g, new b(this, 0));
            }
        }
        if (!a()) {
            this.viewBinding.f80703f.F(g.bl_visibles);
        }
        if (strB1.equals(strB0) || getVisibility() != 0) {
            return;
        }
        k kVar = model.f82218f;
        ArrayList arrayList7 = new ArrayList(b0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList7.add(((in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.a) it5.next()).f82207a.f82211e);
        }
        kVar.invoke(arrayList7);
    }

    public final void setModel(in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar) {
        this.model = cVar;
    }

    public final void setText(@NotNull String text) {
        text.getClass();
        this.editText.setText(text);
    }

    public final void setViewBinding(@NotNull s2 s2Var) {
        s2Var.getClass();
        this.viewBinding = s2Var;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c m419getDataModel() {
        return this.model;
    }
}
