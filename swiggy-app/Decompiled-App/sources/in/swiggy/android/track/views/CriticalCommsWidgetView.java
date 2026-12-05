package in.swiggy.android.track.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.camera.view.l;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import com.google.android.material.tabs.j;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.track.databinding.m0;
import in.swiggy.android.track.k;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.dls.componentkit.progresswheel.DlsCkProgressWheel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R!\u0010!\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lin/swiggy/android/track/views/CriticalCommsWidgetView;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/android/track/v4/data/criticalcomms/model/f;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/android/track/v4/data/criticalcomms/model/f;", "model", "", "setDataModel", "(Lin/swiggy/android/track/v4/data/criticalcomms/model/f;)V", "", "timerText", "setTimerText", "(Ljava/lang/String;)V", "Lin/swiggy/android/track/v4/data/criticalcomms/model/a;", "borderData", "setupBorder", "(Lin/swiggy/android/track/v4/data/criticalcomms/model/a;)V", "Lin/swiggy/android/dls/textview/DlsTextView;", "j", "Lkotlin/Lazy;", "getButtonLabelMeasureView", "()Lin/swiggy/android/dls/textview/DlsTextView;", "getButtonLabelMeasureView$annotations", "()V", "buttonLabelMeasureView", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CriticalCommsWidgetView extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f67863k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f67864a;
    public ThemeColorMode b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.criticalcomms.model.f f67865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f67866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f67867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f67868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.criticalcomms.model.f f67869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f67870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f67871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final Lazy buttonLabelMeasureView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CriticalCommsWidgetView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i3 = m0.O;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        m0 m0Var = (m0) z.s(layoutInflaterFrom, k.view_critical_comms_widget, this, true, null);
        m0Var.getClass();
        this.f67864a = m0Var;
        this.buttonLabelMeasureView = LazyKt.lazy(new in.swiggy.android.commons.utils.z(context, 8));
    }

    public static final void a(CriticalCommsWidgetView criticalCommsWidgetView) {
        in.swiggy.android.dls.imageloading.e eVar;
        in.swiggy.android.track.v4.data.criticalcomms.model.f fVar = criticalCommsWidgetView.f67865c;
        if (fVar == null || (eVar = fVar.b) == null) {
            return;
        }
        String str = eVar.f45173a;
        int width = criticalCommsWidgetView.f67864a.I.getWidth();
        int height = criticalCommsWidgetView.f67864a.I.getHeight();
        if (width <= 0 || height <= 0 || Intrinsics.e(criticalCommsWidgetView.f67870h, str)) {
            return;
        }
        criticalCommsWidgetView.f67870h = str;
        ImageView imageView = criticalCommsWidgetView.f67864a.G;
        imageView.getClass();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = width;
        layoutParams2.height = height;
        imageView.setLayoutParams(layoutParams2);
        ImageView imageView2 = criticalCommsWidgetView.f67864a.G;
        imageView2.getClass();
        if (width <= 0 || height <= 0) {
            return;
        }
        eVar.f45174c.a(eVar.b.b(height, width, str), imageView2, new c(imageView2, criticalCommsWidgetView, eVar));
    }

    public static void b(DlsTextView dlsTextView, String str, LabelFont labelFont, TextStyleV2 textStyleV2, TextColor textColor) {
        if (labelFont == null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        } else {
            o.l(dlsTextView, labelFont);
        }
        if (str != null && in.swiggy.android.dlsutils.e.i(str)) {
            textColor = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), textColor);
        }
        dlsTextView.setTextColor(textColor);
    }

    private final DlsTextView getButtonLabelMeasureView() {
        return (DlsTextView) this.buttonLabelMeasureView.getF87262a();
    }

    private static /* synthetic */ void getButtonLabelMeasureView$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    private final void setupBorder(in.swiggy.android.track.v4.data.criticalcomms.model.a borderData) {
        int[] iArr;
        int iG0;
        Integer numValueOf;
        g();
        this.f67864a.z.setForeground(null);
        this.f67867e = null;
        if (borderData == null) {
            return;
        }
        List list = borderData.f66437a;
        if (list.isEmpty()) {
            return;
        }
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (String str : list2) {
            if (in.swiggy.android.dlsutils.e.i(str)) {
                int iF = in.swiggy.android.dlsutils.e.f(str, "button_background_primary");
                Context context = this.f67864a.f10142e.getContext();
                context.getClass();
                int iG1 = in.swiggy.android.feature.logout.a.g0(context, iF);
                numValueOf = Integer.valueOf(iG1);
                if (iG1 == 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return;
            } else {
                arrayList.add(numValueOf);
            }
        }
        int[] iArrD0 = CollectionsKt.D0(arrayList);
        List list3 = borderData.b;
        list3.getClass();
        if (iArrD0.length != 1) {
            int length = iArrD0.length;
            iArr = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2] = in.swiggy.android.instamart_widgets.di.b.l(iArrD0[i2], (Float) CollectionsKt.W(i2, list3));
            }
        } else {
            int iO = x.O(iArrD0);
            if (list3.isEmpty()) {
                iArr = new int[]{iO, iO};
            } else {
                int size = list3.size();
                int[] iArr2 = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr2[i3] = in.swiggy.android.instamart_widgets.di.b.l(iO, (Float) list3.get(i3));
                }
                iArr = size == 1 ? new int[]{x.O(iArr2), x.O(iArr2)} : iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, Math.min(iArr.length, 4));
        Integer numB = x.B(4, iArrD0);
        if (numB != null) {
            iG0 = numB.intValue();
        } else {
            Context context2 = this.f67864a.f10142e.getContext();
            context2.getClass();
            iG0 = in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorBorderTertiary);
        }
        f fVar = new f(iArrCopyOf, iG0, getResources().getDimensionPixelSize(in.swiggy.android.track.h.critical_comms_card_corner_radius), getResources().getDimension(in.swiggy.android.track.h.critical_comms_border_stroke_width));
        this.f67867e = fVar;
        this.f67864a.z.setForeground(fVar);
        f();
    }

    public final void c(ComposeView composeView, y yVar, float f2, int i2) {
        if (yVar == null) {
            composeView.e();
            return;
        }
        ViewGroup.LayoutParams layoutParams = composeView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.width = 0;
        layoutParams2.weight = f2;
        layoutParams2.setMarginEnd(i2);
        layoutParams2.bottomMargin = 0;
        composeView.setLayoutParams(layoutParams2);
        y yVarA = y.a(yVar, new in.swiggy.android.dls.compose.superbutton.o(null), null, null, null, null, 4094);
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(12, this, yVarA), true, 571488670));
    }

    public final float d(y yVar) {
        getButtonLabelMeasureView().setText(yVar.f44526h);
        getButtonLabelMeasureView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return (getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium) * 2) + getButtonLabelMeasureView().getMeasuredWidth();
    }

    public final void e(in.swiggy.android.track.v4.data.criticalcomms.model.f fVar) {
        Pair pair;
        Float fValueOf = Float.valueOf(1.0f);
        y yVar = fVar.f66463d;
        y yVar2 = fVar.f66463d;
        y yVar3 = fVar.f66464e;
        boolean z = (yVar == null && yVar3 == null) ? false : true;
        LinearLayout linearLayout = this.f67864a.x;
        linearLayout.getClass();
        linearLayout.setVisibility(z ? 0 : 8);
        ComposeView composeView = this.f67864a.M;
        composeView.getClass();
        composeView.setVisibility(yVar3 != null ? 0 : 8);
        ComposeView composeView2 = this.f67864a.L;
        composeView2.getClass();
        composeView2.setVisibility(yVar2 != null ? 0 : 8);
        this.f67869g = fVar;
        boolean z2 = (yVar3 == null || yVar2 == null) ? false : true;
        int width = this.f67864a.x.getWidth();
        int dimensionPixelSize = z2 ? getResources().getDimensionPixelSize(in.swiggy.android.track.h.critical_comms_buttons_gap) : 0;
        if (!z2 || width <= dimensionPixelSize) {
            pair = new Pair(fValueOf, fValueOf);
        } else {
            float fD = yVar3 != null ? d(yVar3) : 0.0f;
            float fD2 = yVar2 != null ? d(yVar2) : 0.0f;
            float f2 = width - dimensionPixelSize;
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fD <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fD2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                pair = new Pair(fValueOf, fValueOf);
            } else {
                float f3 = f2 / 2.0f;
                pair = (fD > f3 || fD2 > f3) ? new Pair(Float.valueOf(fD), Float.valueOf(fD2)) : new Pair(fValueOf, fValueOf);
            }
        }
        ComposeView composeView3 = this.f67864a.M;
        composeView3.getClass();
        c(composeView3, yVar3, ((Number) pair.f87263a).floatValue(), dimensionPixelSize);
        ComposeView composeView4 = this.f67864a.L;
        composeView4.getClass();
        c(composeView4, yVar2, ((Number) pair.b).floatValue(), 0);
    }

    public final void f() {
        f fVar;
        if (isAttachedToWindow() && (fVar = this.f67867e) != null) {
            ValueAnimator valueAnimator = this.f67866d;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f);
                valueAnimatorOfFloat.setDuration(2500L);
                valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f));
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.setRepeatMode(1);
                valueAnimatorOfFloat.addUpdateListener(new l(fVar, 26));
                valueAnimatorOfFloat.start();
                this.f67866d = valueAnimatorOfFloat;
            }
        }
    }

    public final void g() {
        ValueAnimator valueAnimator = this.f67866d;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f67866d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f67866d = null;
    }

    public final void h() {
        in.swiggy.android.track.v4.data.criticalcomms.model.d dVar;
        in.swiggy.android.track.v4.data.criticalcomms.model.f fVar = this.f67865c;
        String str = (fVar == null || (dVar = fVar.f66469j) == null) ? null : dVar.f66448a;
        int dimensionPixelSize = 0;
        boolean z = str == null || StringsKt.T(str);
        FrameLayout frameLayout = this.f67864a.H;
        frameLayout.getClass();
        in.swiggy.android.track.v4.data.criticalcomms.model.f fVar2 = this.f67865c;
        frameLayout.setVisibility(((fVar2 != null ? fVar2.b : null) == null || this.f67871i || (z && this.f67868f == null)) ? 8 : 0);
        DlsTextView dlsTextView = this.f67864a.J;
        dlsTextView.getClass();
        dlsTextView.setVisibility(this.f67868f != null ? 0 : 8);
        String str2 = this.f67868f;
        if (str2 == null) {
            str2 = "";
        }
        if (!Intrinsics.e(this.f67864a.J.getText().toString(), str2)) {
            this.f67864a.J.setText(str2);
        }
        if (!z && this.f67868f != null) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.track.h.critical_comms_pill_text_gap);
        }
        ViewGroup.LayoutParams layoutParams = this.f67864a.J.getLayoutParams();
        layoutParams.getClass();
        if (((LinearLayout.LayoutParams) layoutParams).getMarginStart() != dimensionPixelSize) {
            DlsTextView dlsTextView2 = this.f67864a.J;
            dlsTextView2.getClass();
            ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                return;
            } else {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                layoutParams3.setMarginStart(dimensionPixelSize);
                dlsTextView2.setLayoutParams(layoutParams3);
            }
        }
        FrameLayout frameLayout2 = this.f67864a.H;
        frameLayout2.getClass();
        if (frameLayout2.getVisibility() == 0) {
            LinearLayout linearLayout = this.f67864a.I;
            linearLayout.getClass();
            if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
                linearLayout.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(this, 9));
            } else {
                a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        in.swiggy.android.track.v4.data.criticalcomms.model.b bVar;
        super.onAttachedToWindow();
        f();
        DlsCkProgressWheel dlsCkProgressWheel = this.f67864a.B;
        dlsCkProgressWheel.getClass();
        in.swiggy.android.track.v4.data.criticalcomms.model.f fVar = this.f67865c;
        boolean z = (fVar == null || (bVar = fVar.f66465f) == null || !bVar.f66440d) ? false : true;
        dlsCkProgressWheel.setBarStrokeCap(Paint.Cap.ROUND);
        if (!z || !isAttachedToWindow()) {
            dlsCkProgressWheel.w = false;
            dlsCkProgressWheel.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dlsCkProgressWheel.v = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dlsCkProgressWheel.invalidate();
            return;
        }
        if (dlsCkProgressWheel.w) {
            return;
        }
        dlsCkProgressWheel.s = SystemClock.uptimeMillis();
        dlsCkProgressWheel.w = true;
        dlsCkProgressWheel.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        g();
        DlsCkProgressWheel dlsCkProgressWheel = this.f67864a.B;
        dlsCkProgressWheel.w = false;
        dlsCkProgressWheel.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dlsCkProgressWheel.v = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        dlsCkProgressWheel.invalidate();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        in.swiggy.android.track.v4.data.criticalcomms.model.f fVar = this.f67869g;
        if (fVar != null) {
            e(fVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0101  */
    /* JADX WARN: Code duplicated, block: B:44:0x010c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0115  */
    /* JADX WARN: Code duplicated, block: B:62:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /* JADX WARN: Code duplicated, block: B:76:0x0192  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a5  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setDataModel(@NotNull in.swiggy.android.track.v4.data.criticalcomms.model.f model) {
        int i2;
        boolean z;
        m0 m0Var;
        ImageView imageView;
        in.swiggy.android.dls.imageloading.e eVar;
        m0 m0Var2;
        model.getClass();
        in.swiggy.android.track.v4.data.criticalcomms.model.f fVar = this.f67865c;
        ThemeColorMode themeColorMode = model.f66468i;
        in.swiggy.android.track.v4.data.criticalcomms.model.a aVar = model.f66467h;
        in.swiggy.android.dls.imageloading.e eVar2 = model.b;
        in.swiggy.android.dls.imageloading.e eVar3 = model.f66461a;
        ThemeColorMode themeColorMode2 = this.b;
        float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (themeColorMode2 == themeColorMode) {
            z = false;
        } else {
            int i3 = b.f67896a[themeColorMode.ordinal()];
            if (i3 != 1) {
                i2 = i3 != 2 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Instamart_Light;
            } else {
                i2 = q.Theme_Swiggy_Storefront_Toing;
            }
            g();
            DlsCkProgressWheel dlsCkProgressWheel = this.f67864a.B;
            dlsCkProgressWheel.w = false;
            dlsCkProgressWheel.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dlsCkProgressWheel.v = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dlsCkProgressWheel.invalidate();
            this.f67864a.L.e();
            this.f67864a.M.e();
            removeAllViews();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(new androidx.appcompat.view.d(getContext(), i2));
            DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
            m0 m0Var3 = (m0) z.s(layoutInflaterFrom, k.view_critical_comms_widget, this, true, null);
            m0Var3.getClass();
            this.f67864a = m0Var3;
            this.b = themeColorMode;
            z = true;
        }
        this.f67865c = model;
        Padding padding = model.f66466g;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iQ = com.google.android.play.core.appupdate.b.Q(padding != null ? padding.getLeft() : 0.0f, getContext());
        Context context = getContext();
        if (padding != null) {
            top = padding.getTop();
        }
        marginLayoutParams.setMargins(iQ, com.google.android.play.core.appupdate.b.Q(top, context), com.google.android.play.core.appupdate.b.Q(padding != null ? padding.getRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getContext()), com.google.android.play.core.appupdate.b.Q(padding != null ? padding.getBottom() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getContext()));
        setLayoutParams(marginLayoutParams);
        this.f67864a.y.setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.track.h.critical_comms_card_corner_radius), in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        if (z || fVar == null) {
            this.f67864a.E.setImageDrawable(null);
            m0Var = this.f67864a;
            if (eVar3 == null) {
                ImageView imageView2 = m0Var.E;
                imageView2.getClass();
                imageView2.setVisibility(8);
            } else {
                String str = eVar3.f45173a;
                ImageView imageView3 = m0Var.E;
                imageView3.getClass();
                imageView3.setVisibility(0);
                imageView = this.f67864a.E;
                imageView.getClass();
                if (imageView.isLaidOut() || imageView.isLayoutRequested()) {
                    imageView.addOnLayoutChangeListener(new j(4, (Object) this, (Object) eVar3));
                } else {
                    in.swiggy.android.track.v4.data.criticalcomms.model.f fVar2 = this.f67865c;
                    if (Intrinsics.e((fVar2 == null || (eVar = fVar2.f66461a) == null) ? null : eVar.f45173a, str)) {
                        int width = imageView.getWidth();
                        int height = imageView.getHeight();
                        if (width > 0 && height > 0) {
                            eVar3.f45174c.a(eVar3.b.b(height, width, str), imageView, new c(imageView, this, eVar3));
                        }
                    }
                }
            }
        } else {
            in.swiggy.android.dls.imageloading.e eVar4 = fVar.f66461a;
            if (!Intrinsics.e(eVar4 != null ? eVar4.f45173a : null, eVar3 != null ? eVar3.f45173a : null)) {
                this.f67864a.E.setImageDrawable(null);
                m0Var = this.f67864a;
                if (eVar3 == null) {
                    ImageView imageView4 = m0Var.E;
                    imageView4.getClass();
                    imageView4.setVisibility(8);
                } else {
                    String str2 = eVar3.f45173a;
                    ImageView imageView5 = m0Var.E;
                    imageView5.getClass();
                    imageView5.setVisibility(0);
                    imageView = this.f67864a.E;
                    imageView.getClass();
                    if (imageView.isLaidOut()) {
                        imageView.addOnLayoutChangeListener(new j(4, (Object) this, (Object) eVar3));
                    } else {
                        imageView.addOnLayoutChangeListener(new j(4, (Object) this, (Object) eVar3));
                    }
                }
            }
        }
        if (z || fVar == null) {
            this.f67864a.G.setImageDrawable(null);
            this.f67870h = null;
            this.f67871i = false;
            m0Var2 = this.f67864a;
            if (eVar2 == null) {
                ImageView imageView6 = m0Var2.G;
                imageView6.getClass();
                imageView6.setVisibility(8);
                FrameLayout frameLayout = this.f67864a.H;
                frameLayout.getClass();
                frameLayout.setVisibility(8);
            } else {
                ImageView imageView7 = m0Var2.G;
                imageView7.getClass();
                imageView7.setVisibility(0);
            }
        } else {
            in.swiggy.android.dls.imageloading.e eVar5 = fVar.b;
            if (!Intrinsics.e(eVar5 != null ? eVar5.f45173a : null, eVar2 != null ? eVar2.f45173a : null)) {
                this.f67864a.G.setImageDrawable(null);
                this.f67870h = null;
                this.f67871i = false;
                m0Var2 = this.f67864a;
                if (eVar2 == null) {
                    ImageView imageView8 = m0Var2.G;
                    imageView8.getClass();
                    imageView8.setVisibility(8);
                    FrameLayout frameLayout2 = this.f67864a.H;
                    frameLayout2.getClass();
                    frameLayout2.setVisibility(8);
                } else {
                    ImageView imageView9 = m0Var2.G;
                    imageView9.getClass();
                    imageView9.setVisibility(0);
                }
            }
        }
        m0 m0Var4 = this.f67864a;
        DlsTextView dlsTextView = m0Var4.F;
        DlsTextView dlsTextView2 = m0Var4.N;
        dlsTextView.getClass();
        in.swiggy.android.track.v4.data.criticalcomms.model.d dVar = model.f66462c;
        String str3 = dVar.f66448a;
        dlsTextView.setVisibility(str3.length() > 0 ? 0 : 8);
        String str4 = dVar.f66450d;
        dlsTextView.setText(str3);
        b(dlsTextView, dVar.b, dVar.f66449c, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        dlsTextView2.getClass();
        dlsTextView2.setVisibility(str4.length() > 0 ? 0 : 8);
        dlsTextView2.setText(str4);
        String str5 = dVar.f66451e;
        LabelFont labelFont = dVar.f66452f;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
        TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        b(dlsTextView2, str5, labelFont, textStyleV2, textColor);
        e(model);
        LinearLayout linearLayout = this.f67864a.x;
        linearLayout.getClass();
        if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
            linearLayout.addOnLayoutChangeListener(new j(5, (Object) this, (Object) model));
        } else {
            e(model);
        }
        in.swiggy.android.track.v4.data.criticalcomms.model.b bVar = model.f66465f;
        boolean z2 = bVar != null && bVar.f66440d;
        String str6 = bVar != null ? bVar.f66438a : null;
        boolean z3 = str6 == null || StringsKt.T(str6);
        LinearLayout linearLayout2 = this.f67864a.A;
        linearLayout2.getClass();
        linearLayout2.setVisibility((z2 || !z3) ? 0 : 8);
        Space space = this.f67864a.w;
        space.getClass();
        LinearLayout linearLayout3 = this.f67864a.A;
        linearLayout3.getClass();
        space.setVisibility(linearLayout3.getVisibility() == 0 ? 8 : 0);
        Space space2 = this.f67864a.w;
        space2.getClass();
        if (space2.getVisibility() == 0) {
            int i4 = (model.f66463d == null && model.f66464e == null) ? in.swiggy.android.track.h.critical_comms_no_action_bottom_space : in.swiggy.android.track.h.critical_comms_button_footer_gap;
            Space space3 = this.f67864a.w;
            space3.getClass();
            ViewGroup.LayoutParams layoutParams2 = space3.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams2.height = getResources().getDimensionPixelSize(i4);
                space3.setLayoutParams(layoutParams2);
            }
        }
        FrameLayout frameLayout3 = this.f67864a.C;
        frameLayout3.getClass();
        frameLayout3.setVisibility(z2 ? 0 : 8);
        FrameLayout frameLayout4 = this.f67864a.C;
        frameLayout4.getClass();
        ViewGroup.LayoutParams layoutParams3 = frameLayout4.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            return;
        }
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        layoutParams4.setMarginEnd(!z3 ? getResources().getDimensionPixelSize(in.swiggy.android.track.h.critical_comms_footer_loader_gap) : 0);
        frameLayout4.setLayoutParams(layoutParams4);
        DlsCkProgressWheel dlsCkProgressWheel2 = this.f67864a.B;
        dlsCkProgressWheel2.getClass();
        dlsCkProgressWheel2.setBarStrokeCap(Paint.Cap.ROUND);
        if (!z2 || !isAttachedToWindow()) {
            dlsCkProgressWheel2.w = false;
            dlsCkProgressWheel2.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dlsCkProgressWheel2.v = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dlsCkProgressWheel2.invalidate();
        } else if (!dlsCkProgressWheel2.w) {
            dlsCkProgressWheel2.s = SystemClock.uptimeMillis();
            dlsCkProgressWheel2.w = true;
            dlsCkProgressWheel2.invalidate();
        }
        m0 m0Var5 = this.f67864a;
        if (bVar == null) {
            m0Var5.D.setText("");
            DlsTextView dlsTextView3 = this.f67864a.D;
            dlsTextView3.getClass();
            dlsTextView3.setVisibility(8);
        } else {
            DlsTextView dlsTextView4 = m0Var5.D;
            String str7 = bVar.f66438a;
            if (str7 == null) {
                str7 = "";
            }
            dlsTextView4.setText(str7);
            DlsTextView dlsTextView5 = this.f67864a.D;
            dlsTextView5.getClass();
            dlsTextView5.setVisibility(!z3 ? 0 : 8);
            DlsTextView dlsTextView6 = this.f67864a.D;
            dlsTextView6.getClass();
            b(dlsTextView6, bVar.b, bVar.f66439c, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, textColor);
        }
        if (z || fVar == null || !Intrinsics.e(fVar.f66467h, aVar) || fVar.f66468i != themeColorMode) {
            setupBorder(aVar);
        }
        in.swiggy.android.track.v4.data.criticalcomms.model.d dVar2 = model.f66469j;
        String str8 = dVar2 != null ? dVar2.f66448a : null;
        String str9 = str8 != null ? str8 : "";
        DlsTextView dlsTextView7 = this.f67864a.K;
        dlsTextView7.getClass();
        dlsTextView7.setVisibility(StringsKt.T(str9) ? 8 : 0);
        this.f67864a.K.setText(str9);
        DlsTextView dlsTextView8 = this.f67864a.K;
        dlsTextView8.getClass();
        String str10 = dVar2 != null ? dVar2.b : null;
        LabelFont labelFont2 = dVar2 != null ? dVar2.f66449c : null;
        TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_BOLD;
        b(dlsTextView8, str10, labelFont2, textStyleV3, TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE);
        DlsTextView dlsTextView9 = this.f67864a.J;
        dlsTextView9.getClass();
        b(dlsTextView9, dVar2 != null ? dVar2.f66451e : null, dVar2 != null ? dVar2.f66452f : null, textStyleV3, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
        h();
    }

    public final void setTimerText(String timerText) {
        this.f67868f = timerText;
        h();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.track.v4.data.criticalcomms.model.f m312getDataModel() {
        return this.f67865c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CriticalCommsWidgetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CriticalCommsWidgetView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ CriticalCommsWidgetView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
