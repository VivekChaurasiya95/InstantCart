package in.swiggy.dls.do_component_kit.dineout.rdp.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dinersone.dineoutHalfCard.j;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.widget.multisizemxn.item.e;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.do_component_kit.databinding.x;
import in.swiggy.dls.do_component_kit.g;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/do_component_kit/dineout/rdp/ui/DineoutRestaurantHighlightWidgetV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/dineout/rdp/datamodel/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/dineout/rdp/datamodel/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/dineout/rdp/datamodel/b;)V", "value", "a", "Lin/swiggy/dls/do_component_kit/dineout/rdp/datamodel/b;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutRestaurantHighlightWidgetV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f82771c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.b model;
    public final x b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutRestaurantHighlightWidgetV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (x) h.d(LayoutInflater.from(context), g.dls_ck_dineout_rx_highlight_widget_v2, this, true, null);
    }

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
    private final void setModel(in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.b bVar) {
        this.model = bVar;
        if (bVar != null) {
            l lVar = bVar.f82762g;
            x xVar = this.b;
            xVar.z.setPadding((int) lVar.f79671a, (int) lVar.b, (int) lVar.f79672c, (int) lVar.f79673d);
            CornerRadius cornerRadius = bVar.f82763h;
            Float f2 = cornerRadius.f79598a;
            float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = cornerRadius.b;
            float fFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = cornerRadius.f79600d;
            float fFloatValue3 = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = cornerRadius.f79599c;
            float fFloatValue4 = f5 != null ? f5.floatValue() : 0.0f;
            float[] fArr = {fFloatValue, fFloatValue, fFloatValue2, fFloatValue2, fFloatValue3, fFloatValue3, fFloatValue4, fFloatValue4};
            int i2 = bVar.f82761f;
            int i3 = i2 / 2;
            ConstraintLayout constraintLayout = xVar.w;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadii(fArr);
            Context context = constraintLayout.getContext();
            context.getClass();
            gradientDrawable.setStroke(i2, in.swiggy.android.foodcartcommons.services.c.i0(context, bVar.f82760e));
            Context context2 = constraintLayout.getContext();
            context2.getClass();
            gradientDrawable.setColor(in.swiggy.android.foodcartcommons.services.c.i0(context2, bVar.f82759d));
            constraintLayout.setBackground(gradientDrawable);
            constraintLayout.setPadding(i2, i2, i2, i2);
            View view = xVar.y;
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            Context context3 = view.getContext();
            context3.getClass();
            GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{0, in.swiggy.android.foodcartcommons.services.c.i0(context3, CardThemeColor.CANVAS_PRIMARY)});
            gradientDrawable2.setShape(0);
            float f6 = i3;
            float fMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue2 - f6);
            float fMax2 = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fFloatValue3 - f6);
            gradientDrawable2.setCornerRadii(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fMax, fMax, fMax2, fMax2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO});
            view.setBackground(gradientDrawable2);
            view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            view.setClipToOutline(true);
            RecyclerView recyclerView = xVar.x;
            GradientDrawable gradientDrawableD = x0.d(0);
            ArrayList arrayList = new ArrayList(8);
            for (int i4 = 0; i4 < 8; i4++) {
                arrayList.add(Float.valueOf(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fArr[i4] - f6)));
            }
            gradientDrawableD.setCornerRadii(CollectionsKt.B0(arrayList));
            recyclerView.setBackground(gradientDrawableD);
            recyclerView.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            recyclerView.setClipToOutline(true);
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), bVar.b, 0, false));
            recyclerView.setAdapter(new j(4, bVar.f82757a));
            recyclerView.setOverScrollMode(2);
            recyclerView.post(new e(this, 20));
            recyclerView.l(new in.swiggy.android.widget.clustercard.h(this, 5));
        }
    }

    public final void l() {
        x xVar = this.b;
        RecyclerView recyclerView = xVar.x;
        recyclerView.getClass();
        boolean z = recyclerView.computeHorizontalScrollRange() > recyclerView.computeHorizontalScrollExtent();
        View view = xVar.y;
        view.getClass();
        boolean z2 = z && recyclerView.canScrollHorizontally(1);
        if (z2 && view.getVisibility() != 0) {
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(200L).start();
        } else {
            if (z2 || view.getVisibility() != 0) {
                return;
            }
            view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view, 27)).start();
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.b model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.dineout.rdp.datamodel.b m439getDataModel() {
        return this.model;
    }

    public /* synthetic */ DineoutRestaurantHighlightWidgetV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
