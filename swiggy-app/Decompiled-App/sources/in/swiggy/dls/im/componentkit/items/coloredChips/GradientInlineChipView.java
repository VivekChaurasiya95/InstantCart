package in.swiggy.dls.im.componentkit.items.coloredChips;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.c;
import com.google.android.material.textview.MaterialTextView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.f;
import in.swiggy.android.instamart_widgets_kit.bindingadapters.n;
import in.swiggy.android.mxn.coloredChips.b;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.im.componentkit.databinding.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0010B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/coloredChips/GradientInlineChipView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/mxn/coloredChips/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/mxn/coloredChips/b;", "model", "", "setDataModel", "(Lin/swiggy/android/mxn/coloredChips/b;)V", "in/swiggy/dls/im/componentkit/items/coloredChips/a", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GradientInlineChipView extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f83779c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f83780a;
    public b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientInlineChipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, GradientInlineChipView$binding$1.b);
        aVarO.getClass();
        this.f83780a = (d) aVarO;
    }

    public static void l(AppCompatImageView appCompatImageView, String str) {
        if (str == null || StringsKt.T(str)) {
            appCompatImageView.setVisibility(8);
            appCompatImageView.setImageDrawable(null);
        } else {
            appCompatImageView.setVisibility(0);
            c.d(appCompatImageView.getContext()).t(str).P(appCompatImageView);
        }
    }

    public final float m(b bVar) {
        Integer num = bVar.f58379e.f58372c;
        return TypedValue.applyDimension(1, num != null ? num.intValue() : 8, getResources().getDisplayMetrics());
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0147  */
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
    public void setDataModel(@NotNull b model) {
        int iG0;
        int i2;
        Object failure;
        int iIntValue;
        Drawable drawable;
        a aVar;
        Object failure2;
        model.getClass();
        Integer num = model.f58377c;
        this.b = model;
        d dVar = this.f83780a;
        MaterialTextView materialTextView = dVar.f83631c;
        LinearLayoutCompat linearLayoutCompat = dVar.b;
        materialTextView.setText(model.f58376a);
        MaterialTextView materialTextView2 = dVar.f83631c;
        in.swiggy.android.mxn.coloredChips.a aVar2 = model.f58379e;
        boolean z = aVar2.f58374e;
        materialTextView2.setLetterSpacing(z ? -0.024615385f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        l lVar = model.f58382h;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        materialTextView2.setPadding((int) TypedValue.applyDimension(1, lVar.f79671a, displayMetrics), (int) TypedValue.applyDimension(1, lVar.b, displayMetrics), (int) TypedValue.applyDimension(1, lVar.f79672c, displayMetrics), (int) TypedValue.applyDimension(1, lVar.f79673d, displayMetrics));
        int iApplyDimension = (int) TypedValue.applyDimension(1, num.intValue(), getResources().getDisplayMetrics());
        float fM = m(model);
        List list = aVar2.f58373d;
        Integer num2 = model.f58383i;
        if (num2 != null) {
            iG0 = num2.intValue();
        } else {
            Context context = getContext();
            context.getClass();
            iG0 = in.swiggy.android.feature.logout.a.g0(context, f.colorBackgroundPrimary);
        }
        if (!model.f58378d || list.isEmpty()) {
            i2 = 0;
            String str = (String) CollectionsKt.firstOrNull(list);
            if (str != null) {
                try {
                    k kVar = Result.b;
                    failure = Integer.valueOf(Color.parseColor(str));
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                Integer num3 = (Integer) failure;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                iIntValue = 0;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iG0);
            if (iApplyDimension > 0) {
                gradientDrawable.setStroke(iApplyDimension, iIntValue);
            }
            gradientDrawable.setCornerRadius(fM);
            drawable = gradientDrawable;
        } else {
            List<String> listW0 = CollectionsKt.w0(list, 3);
            ArrayList arrayList = new ArrayList();
            for (String str2 : listW0) {
                try {
                    k kVar3 = Result.b;
                    failure2 = Integer.valueOf(Color.parseColor(str2));
                } catch (Throwable th2) {
                    k kVar4 = Result.b;
                    failure2 = new Result.Failure(th2);
                }
                if (failure2 instanceof Result.Failure) {
                    failure2 = null;
                }
                Integer num4 = (Integer) failure2;
                if (num4 != null) {
                    arrayList.add(num4);
                }
            }
            i2 = 0;
            int[] iArrD0 = CollectionsKt.D0(arrayList);
            if (iArrD0.length == 0) {
                iArrD0 = null;
            }
            if (iArrD0 == null) {
                iArrD0 = new int[]{0, 0};
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArrD0);
            gradientDrawable2.setCornerRadius(fM);
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setColor(iG0);
            float f2 = fM - iApplyDimension;
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 0.0f;
            }
            gradientDrawable3.setCornerRadius(f2);
            LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable2, gradientDrawable3});
            layerDrawable.setLayerInset(1, iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
            drawable = layerDrawable;
        }
        linearLayoutCompat.setBackground(drawable);
        int i3 = z ? 1 : i2;
        float fApplyDimension = (int) TypedValue.applyDimension(1, num.intValue(), getResources().getDisplayMetrics());
        if (i3 != 0) {
            float fM2 = m(model) - fApplyDimension;
            if (fM2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fM2 = 0.0f;
            }
            aVar = new a(fM2, fApplyDimension, getResources().getDisplayMetrics().density * 10.0f);
        } else {
            aVar = null;
        }
        linearLayoutCompat.setForeground(aVar);
        List list2 = aVar2.f58371a;
        String str3 = (String) CollectionsKt.W(i2, list2);
        if (str3 == null) {
            str3 = "#FFFFFFFF";
        }
        String str4 = (String) CollectionsKt.W(1, list2);
        if (str4 == null) {
            str4 = str3;
        }
        String str5 = (String) CollectionsKt.W(2, list2);
        if (str5 == null) {
            str5 = str3;
        }
        int i4 = aVar2.b;
        if (i4 > 0) {
            materialTextView2.setTextSize(1, i4);
        }
        Float f3 = aVar2.f58375f;
        materialTextView2.setLetterSpacing(f3 != null ? f3.floatValue() / materialTextView2.getTextSize() : 0.0f);
        n.a(materialTextView2, str3, str4, str5);
        l(dVar.f83632d, model.f58380f);
        l(dVar.f83633e, model.f58381g);
        dVar.f83630a.setOnClickListener(new q(model, 23));
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m479getDataModel() {
        return this.b;
    }

    public /* synthetic */ GradientInlineChipView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
