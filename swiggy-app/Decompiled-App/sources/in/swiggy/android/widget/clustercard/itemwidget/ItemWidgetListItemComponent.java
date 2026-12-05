package in.swiggy.android.widget.clustercard.itemwidget;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.SemiSmallAddButtonV2;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/widget/clustercard/itemwidget/ItemWidgetListItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/clustercard/itemwidget/j;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setDetails", "(Lin/swiggy/android/widget/clustercard/itemwidget/j;)V", "setImage", "getDataModel", "()Lin/swiggy/android/widget/clustercard/itemwidget/j;", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "setDataModel", "Lin/swiggy/android/widget/clustercard/itemwidget/f;", "setActionButton", "(Lin/swiggy/android/widget/clustercard/itemwidget/f;)V", "Lin/swiggy/android/widget/clustercard/itemwidget/a0;", "a", "Lkotlin/Lazy;", "getSizeConfig", "()Lin/swiggy/android/widget/clustercard/itemwidget/a0;", "sizeConfig", "widget-cluster-card"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemWidgetListItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f69320e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Lazy sizeConfig;
    public final in.swiggy.android.widget.clustercard.databinding.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f69322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f69323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemWidgetListItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.sizeConfig = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new g(this, 0));
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, ItemWidgetListItemComponent$binding$1.b);
        aVarO.getClass();
        in.swiggy.android.widget.clustercard.databinding.b bVar = (in.swiggy.android.widget.clustercard.databinding.b) aVarO;
        this.b = bVar;
        this.f69323d = new ArrayList();
        bVar.f69282l.setTextStyleV2(getSizeConfig().f69352a);
        bVar.n.setTextStyleV2(getSizeConfig().b);
        bVar.f69283m.setTextStyleV2(getSizeConfig().f69353c);
        bVar.o.setTextStyleV2(getSizeConfig().f69354d);
        LinearLayout linearLayout = bVar.f69277g;
        if (linearLayout.getLayoutParams().width != getSizeConfig().f69355e) {
            linearLayout.getLayoutParams().width = getSizeConfig().f69355e;
        }
        bVar.f69272a.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(17, this, bVar));
    }

    private final a0 getSizeConfig() {
        return (a0) this.sizeConfig.getF87262a();
    }

    private final void setDetails(j model) {
        in.swiggy.android.widget.clustercard.databinding.b bVar = this.b;
        DlsTextView dlsTextView = bVar.f69282l;
        DlsTextView dlsTextView2 = bVar.n;
        String string = dlsTextView.getText().toString();
        String str = model.f69373a;
        String str2 = model.b;
        if (!Intrinsics.e(string, str)) {
            bVar.f69282l.setText(model.f69373a);
        }
        if (Intrinsics.e(dlsTextView2.getText().toString(), str2 == null ? "" : str2)) {
            return;
        }
        dlsTextView2.setText(str2);
    }

    private final void setImage(j model) {
        in.swiggy.android.dls.imageloading.e eVar = model.f69374c;
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        hVar.getClass();
        gVar.getClass();
        in.swiggy.android.widget.clustercard.databinding.b bVar = this.b;
        ImageCard imageCard = bVar.f69276f;
        ImageCard imageCard2 = bVar.f69276f;
        int i2 = imageCard.getLayoutParams().height;
        int i3 = model.f69380i;
        if (i2 != i3 || imageCard2.getLayoutParams().width != i3) {
            ViewGroup.LayoutParams layoutParams = imageCard2.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.height = i3;
                layoutParams.width = i3;
                imageCard2.setLayoutParams(layoutParams);
            }
        }
        String str = model.f69374c.f45173a;
        str.getClass();
        o6.w(imageCard2, gVar, hVar.b(imageCard2.getLayoutParams().height, imageCard2.getLayoutParams().width, str), imageCard2.getImageView$lib_release());
    }

    @NotNull
    public final View getEntryView() {
        View view = this.b.f69272a;
        view.getClass();
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setActionButton(f model) {
        in.swiggy.android.widget.clustercard.databinding.b bVar = this.b;
        FrameLayout frameLayout = bVar.b;
        DlsTextView dlsTextView = bVar.f69279i;
        frameLayout.setVisibility(8);
        SemiSmallAddButtonV2 semiSmallAddButtonV2 = bVar.f69273c;
        semiSmallAddButtonV2.setVisibility(8);
        SelectableButton selectableButton = bVar.f69278h;
        selectableButton.setVisibility(8);
        FrameLayout frameLayout2 = bVar.f69280j;
        frameLayout2.setVisibility(8);
        Object[] objArr = 0;
        if (model instanceof b) {
            frameLayout.setVisibility(0);
            semiSmallAddButtonV2.setVisibility(0);
            j jVar = this.f69322c;
            semiSmallAddButtonV2.setEnabled(jVar != null ? jVar.f69375d : false);
            semiSmallAddButtonV2.setDataModel(((b) model).b);
            return;
        }
        if (!(model instanceof d)) {
            if (Intrinsics.e(model, e.f69359a)) {
                frameLayout.setVisibility(0);
                frameLayout2.setVisibility(0);
                dlsTextView.setText(getContext().getString(in.swiggy.android.widget.clustercard.z.item_widget_sold_out));
                frameLayout2.setOnClickListener(null);
                return;
            }
            if (!(model instanceof c)) {
                if (model == null) {
                    return;
                }
                androidx.work.impl.model.p.j();
                return;
            } else {
                frameLayout.setVisibility(0);
                frameLayout2.setVisibility(0);
                dlsTextView.setText(getContext().getString(in.swiggy.android.widget.clustercard.z.item_widget_add));
                frameLayout2.setOnClickListener(new h((c) model, 0));
                return;
            }
        }
        frameLayout.setVisibility(0);
        selectableButton.setVisibility(0);
        j jVar2 = this.f69322c;
        selectableButton.setEnabled(jVar2 != null ? jVar2.f69375d : false);
        d dVar = (d) model;
        selectableButton.setDataModel(dVar.f69358a);
        Function1 function1 = dVar.b;
        final WeakReference weakReference = new WeakReference(bVar.f69274d);
        ArrayList arrayList = this.f69323d;
        arrayList.clear();
        CKToolTipType cKToolTipType = CKToolTipType.RE_X_PRESELECT_AWARENESS;
        final Object[] objArr2 = objArr == true ? 1 : 0;
        Function0 function0 = new Function0(weakReference, this, objArr2) { // from class: in.swiggy.android.widget.clustercard.itemwidget.i

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f69372a;
            public final /* synthetic */ WeakReference b;

            {
                this.f69372a = objArr2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = this.f69372a;
                WeakReference weakReference2 = this.b;
                switch (i2) {
                    case 0:
                        int i3 = ItemWidgetListItemComponent.f69320e;
                        ConstraintLayout constraintLayout = (ConstraintLayout) weakReference2.get();
                        if (constraintLayout == null) {
                            return null;
                        }
                        in.swiggy.android.commonsui.model.e eVarQ = in.swiggy.android.dovoucher.di.a.q(constraintLayout);
                        int i4 = eVarQ.f32302a;
                        int i5 = eVarQ.b;
                        return new RectF(i4, i5, i4 + eVarQ.f32303c, i5 + eVarQ.f32304d);
                    default:
                        int i6 = ItemWidgetListItemComponent.f69320e;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) weakReference2.get();
                        if (constraintLayout2 == null) {
                            return null;
                        }
                        in.swiggy.android.commonsui.model.e eVarQ2 = in.swiggy.android.dovoucher.di.a.q(constraintLayout2);
                        int i7 = eVarQ2.f32302a;
                        int i8 = eVarQ2.b;
                        return new RectF(i7, i8, i7 + eVarQ2.f32303c, i8 + eVarQ2.f32304d);
                }
            }
        };
        final int i2 = 1;
        arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(cKToolTipType, null, function0, new g(this, 1)));
        arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.RE_X_PRESELECT_INTERACTION, null, new Function0(weakReference, this, i2) { // from class: in.swiggy.android.widget.clustercard.itemwidget.i

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f69372a;
            public final /* synthetic */ WeakReference b;

            {
                this.f69372a = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = this.f69372a;
                WeakReference weakReference2 = this.b;
                switch (i3) {
                    case 0:
                        int i4 = ItemWidgetListItemComponent.f69320e;
                        ConstraintLayout constraintLayout = (ConstraintLayout) weakReference2.get();
                        if (constraintLayout == null) {
                            return null;
                        }
                        in.swiggy.android.commonsui.model.e eVarQ = in.swiggy.android.dovoucher.di.a.q(constraintLayout);
                        int i5 = eVarQ.f32302a;
                        int i6 = eVarQ.b;
                        return new RectF(i5, i6, i5 + eVarQ.f32303c, i6 + eVarQ.f32304d);
                    default:
                        int i7 = ItemWidgetListItemComponent.f69320e;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) weakReference2.get();
                        if (constraintLayout2 == null) {
                            return null;
                        }
                        in.swiggy.android.commonsui.model.e eVarQ2 = in.swiggy.android.dovoucher.di.a.q(constraintLayout2);
                        int i8 = eVarQ2.f32302a;
                        int i9 = eVarQ2.b;
                        return new RectF(i8, i9, i8 + eVarQ2.f32303c, i9 + eVarQ2.f32304d);
                }
            }
        }, new g(this, 2)));
        ((ItemWidgetReXStoreViewModel$setActionButton$button$1) function1).invoke(arrayList);
    }

    public void setDataModel(@NotNull j model) {
        model.getClass();
        this.f69322c = model;
        boolean z = model.f69375d;
        float f2 = z ? 1.0f : 0.5f;
        in.swiggy.android.widget.clustercard.databinding.b bVar = this.b;
        ImageCard imageCard = bVar.f69276f;
        LinearLayout linearLayout = bVar.f69277g;
        AppCompatImageView appCompatImageView = bVar.f69281k;
        imageCard.setAlpha(f2);
        appCompatImageView.setAlpha(f2);
        bVar.f69275e.setAlpha(f2);
        linearLayout.setAlpha(f2);
        bVar.b.setAlpha(1.0f);
        appCompatImageView.setVisibility(!z ? 0 : 8);
        setImage(model);
        setDetails(model);
        j jVar = this.f69322c;
        if (jVar == null) {
            linearLayout.setVisibility(8);
            return;
        }
        String str = jVar.f69379h;
        String str2 = jVar.f69378g;
        DlsTextView dlsTextView = bVar.f69283m;
        DlsStrikethroughTextView dlsStrikethroughTextView = bVar.o;
        linearLayout.setVisibility(0);
        dlsStrikethroughTextView.setVisibility(str2.equals(str) ? 8 : 0);
        if (!Intrinsics.e(dlsStrikethroughTextView.getText().toString(), str2)) {
            dlsStrikethroughTextView.setText(str2);
        }
        dlsTextView.setVisibility(0);
        if (Intrinsics.e(dlsTextView.getText().toString(), str)) {
            return;
        }
        dlsTextView.setText(str);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public j m313getDataModel() {
        return this.f69322c;
    }
}
