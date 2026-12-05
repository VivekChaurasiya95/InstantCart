package in.swiggy.dls.componentkit.orderitemscallout;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.o;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.databinding.q1;
import in.swiggy.dls.componentkit.l;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\nB\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/componentkit/orderitemscallout/DlsCkOrderItemsCalloutView;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/componentkit/orderitemscallout/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/componentkit/orderitemscallout/b;", "listener", "", "setListener", "(Lin/swiggy/dls/componentkit/orderitemscallout/b;)V", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/orderitemscallout/d;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/orderitemscallout/d;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DlsCkOrderItemsCalloutView extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f81422c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1 f81423a;
    public d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkOrderItemsCalloutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, DlsCkOrderItemsCalloutView$binding$1.b);
        aVarO.getClass();
        q1 q1Var = (q1) aVarO;
        this.f81423a = q1Var;
        q1Var.f80654g.setDataModel(new in.swiggy.android.dls.cardcontainer.a(o.b, new in.swiggy.android.dls.cardcontainer.d(h.corner_radius_x_large), new in.swiggy.android.dls.cardcontainer.g(h.elevation_skim), CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        setContentDescription(context.getString(l.dls_ck_order_items_card_cd));
    }

    public final DlsTextView a(in.swiggy.android.dls.span.e eVar, TextStyleV2 textStyleV2, TextColor textColor, int i2) {
        Context context = getContext();
        context.getClass();
        DlsTextView dlsTextView = new DlsTextView(context, null, 2, null);
        Context context2 = dlsTextView.getContext();
        context2.getClass();
        dlsTextView.setText(eVar.a(context2));
        dlsTextView.setTextStyleV2(textStyleV2);
        dlsTextView.setTextColor(textColor);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = i2;
        dlsTextView.setLayoutParams(layoutParams);
        return dlsTextView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View, android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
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
    public void setDataModel(@NotNull d model) {
        Throwable th;
        SpannableStringBuilder spannableStringBuilderA;
        int i2;
        ?? A;
        ?? A2;
        ?? A3;
        ?? A4;
        DlsCkOrderItemsCalloutView dlsCkOrderItemsCalloutView = this;
        model.getClass();
        dlsCkOrderItemsCalloutView.b = model;
        f fVar = model.f81433a;
        q1 q1Var = dlsCkOrderItemsCalloutView.f81423a;
        DlsTextView dlsTextView = q1Var.f80652e;
        ComposeView composeView = q1Var.b;
        ?? r6 = q1Var.f80655h;
        ?? r7 = q1Var.f80658k;
        ?? r8 = q1Var.f80657j;
        ?? r9 = q1Var.f80653f;
        ?? r10 = q1Var.f80650c;
        View view = q1Var.f80656i;
        DlsTextView dlsTextView2 = q1Var.f80651d;
        dlsTextView.setVisibility(fVar != null ? 0 : 8);
        if (fVar == null) {
            th = null;
        } else {
            in.swiggy.android.dls.span.e eVar = fVar.b;
            DlsTextView dlsTextView3 = q1Var.f80652e;
            in.swiggy.android.dls.span.e eVar2 = fVar.f81438a;
            th = null;
            Context context = dlsCkOrderItemsCalloutView.getContext();
            context.getClass();
            dlsTextView3.setText(eVar2.a(context));
            dlsTextView2.setVisibility(eVar != null ? 0 : 8);
            if (eVar != null) {
                Context context2 = dlsCkOrderItemsCalloutView.getContext();
                context2.getClass();
                spannableStringBuilderA = eVar.a(context2);
            } else {
                spannableStringBuilderA = null;
            }
            dlsTextView2.setText(spannableStringBuilderA);
        }
        ArrayList arrayList = model.b;
        r9.setVisibility(!arrayList.isEmpty() ? 0 : 8);
        r9.removeAllViews();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                int dimensionPixelSize = dlsCkOrderItemsCalloutView.getResources().getDimensionPixelSize(h.spacing_small);
                in.swiggy.android.dls.span.e eVar3 = aVar.f81424a;
                if (eVar3 != null) {
                    r9.addView(dlsCkOrderItemsCalloutView.a(eVar3, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, dimensionPixelSize / 2));
                }
                in.swiggy.android.dls.span.e eVar4 = aVar.b;
                if (eVar4 != null) {
                    r9.addView(dlsCkOrderItemsCalloutView.a(eVar4, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, dimensionPixelSize / 2));
                }
                Iterator it2 = aVar.f81425c.iterator();
                int i3 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        a0.p();
                        throw th;
                    }
                    c cVar = (c) next;
                    Context context3 = getContext();
                    context3.getClass();
                    DlsCkOrderItemRowView dlsCkOrderItemRowView = new DlsCkOrderItemRowView(context3);
                    Iterator it3 = it;
                    Iterator it4 = it2;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    if (i3 > 0) {
                        layoutParams.topMargin = dimensionPixelSize;
                    }
                    dlsCkOrderItemRowView.setLayoutParams(layoutParams);
                    dlsCkOrderItemRowView.setDataModel(cVar);
                    r9.addView(dlsCkOrderItemRowView);
                    i3 = i4;
                    it = it3;
                    it2 = it4;
                }
                Iterator it5 = it;
                if (aVar.f81426d) {
                    View view2 = new View(getContext());
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, view2.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp));
                    layoutParams2.topMargin = view2.getResources().getDimensionPixelSize(h.spacing_x_small);
                    layoutParams2.bottomMargin = view2.getResources().getDimensionPixelSize(h.spacing_x_small);
                    view2.setLayoutParams(layoutParams2);
                    TypedArray typedArrayObtainStyledAttributes = view2.getContext().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.dividerColor});
                    typedArrayObtainStyledAttributes.getClass();
                    view2.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
                    typedArrayObtainStyledAttributes.recycle();
                    r9.addView(view2);
                }
                dlsCkOrderItemsCalloutView = this;
                it = it5;
            }
        }
        g gVar = model.f81434c;
        if (gVar == null) {
            view.setVisibility(8);
            r8.setVisibility(8);
            r7.setVisibility(8);
            r6.setVisibility(8);
            i2 = 0;
        } else {
            in.swiggy.android.dls.span.e eVar5 = gVar.f81440c;
            in.swiggy.android.dls.span.e eVar6 = gVar.b;
            in.swiggy.android.dls.span.e eVar7 = gVar.f81439a;
            boolean z = gVar.f81441d;
            view.setVisibility(z ? 0 : 8);
            if (z) {
                TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.dividerColor});
                typedArrayObtainStyledAttributes2.getClass();
                i2 = 0;
                view.setBackgroundColor(typedArrayObtainStyledAttributes2.getColor(0, 0));
                typedArrayObtainStyledAttributes2.recycle();
            } else {
                i2 = 0;
            }
            r8.setVisibility(eVar7 != null ? i2 : 8);
            if (eVar7 != null) {
                Context context4 = getContext();
                context4.getClass();
                A = eVar7.a(context4);
            } else {
                A = th;
            }
            r8.setText(A);
            r7.setVisibility(eVar6 != null ? i2 : 8);
            if (eVar6 != null) {
                Context context5 = getContext();
                context5.getClass();
                A2 = eVar6.a(context5);
            } else {
                A2 = th;
            }
            r7.setText(A2);
            r6.setVisibility(eVar5 != null ? i2 : 8);
            if (eVar5 != null) {
                Context context6 = getContext();
                context6.getClass();
                A3 = eVar5.a(context6);
            } else {
                A3 = th;
            }
            r6.setText(A3);
        }
        e eVar8 = model.f81435d;
        ThemeColorMode themeColorMode = model.f81436e;
        if (themeColorMode == null) {
            themeColorMode = ThemeColorMode.Light;
        }
        if (eVar8 == null) {
            r10.setVisibility(8);
            composeView.setVisibility(8);
            return;
        }
        in.swiggy.android.dls.span.e eVar9 = eVar8.f81437a;
        r10.setVisibility(eVar9 != null ? i2 : 8);
        if (eVar9 != null) {
            Context context7 = getContext();
            context7.getClass();
            A4 = eVar9.a(context7);
        } else {
            A4 = th;
        }
        r10.setText(A4);
        y yVar = eVar8.b;
        composeView.setVisibility(yVar != null ? i2 : 8);
        if (yVar != null) {
            composeView.setViewCompositionStrategy(n2.f8101a);
            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.track.v4.viewmodels.openboxdelivery.a(themeColorMode, yVar, 1), true, 1651486872));
        }
    }

    public final void setListener(b listener) {
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public d m390getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DlsCkOrderItemsCalloutView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DlsCkOrderItemsCalloutView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
